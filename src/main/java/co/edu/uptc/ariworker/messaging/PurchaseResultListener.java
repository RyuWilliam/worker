package co.edu.uptc.ariworker.messaging;

import co.edu.uptc.ariworker.config.RabbitConfig;
import co.edu.uptc.ariworker.service.EmailService;
import co.edu.uptc.ariworker.service.MessageGeneratorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class PurchaseResultListener {

    private static final Logger log = LoggerFactory.getLogger(PurchaseResultListener.class);

    private final MessageGeneratorService messageGeneratorService;
    private final EmailService emailService;

    public PurchaseResultListener(MessageGeneratorService messageGeneratorService,
                                  EmailService emailService) {
        this.messageGeneratorService = messageGeneratorService;
        this.emailService = emailService;
    }

    @RabbitListener(
            queues = RabbitConfig.PURCHASE_RESULT_QUEUE,
            containerFactory = "rabbitListenerContainerFactory"
    )
    public void handle(EventEnvelope<PurchaseResultEvent> envelope) {
        if (envelope == null || envelope.getPayload() == null) {
            log.warn("Evento nulo recibido");
            return;
        }

        PurchaseResultEvent event = envelope.getPayload();

        log.info("Evento recibido: correlationId={} status={} email={}",
                envelope.getCorrelationId(),
                event.getPaymentStatus(),
                event.getUserEmail());

        String subject = messageGeneratorService.buildSubject(event);
        String body = messageGeneratorService.buildBody(event);

        log.info("SUBJECT: {}", subject);
        log.info("BODY:\n{}", body);

        try {
            emailService.send(event.getUserEmail(), subject, body);
            log.info("Correo enviado a {}", event.getUserEmail());
        } catch (Exception e) {
            log.error("Error enviando correo a {}: {}", event.getUserEmail(), e.getMessage(), e);
        }
    }
}