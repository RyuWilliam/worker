package co.edu.uptc.ariworker.service;

import co.edu.uptc.ariworker.messaging.PurchaseResultEvent;
import org.springframework.stereotype.Service;

@Service
public class MessageGeneratorService {

    public String buildSubject(PurchaseResultEvent event) {
        if ("APPROVED".equalsIgnoreCase(event.getPaymentStatus())) {
            return "Tu compra fue confirmada";
        }
        return "No pudimos completar tu compra";
    }

    public String buildBody(PurchaseResultEvent event) {
        if ("APPROVED".equalsIgnoreCase(event.getPaymentStatus())) {
            return "Hola " + safe(event.getUserName()) + ",\n\n"
                    + "Tu compra para " + safe(event.getEventName()) + " fue exitosa.\n"
                    + "Monto: " + event.getTotalAmount() + "\n"
                    + "Te recomendamos llegar con anticipación y revisar tu entrada antes del evento.\n\n"
                    + "Gracias por comprar con nosotros.";
        }

        return "Hola " + safe(event.getUserName()) + ",\n\n"
                + "No pudimos completar tu compra para " + safe(event.getEventName()) + ".\n"
                + "Motivo: " + safe(event.getPaymentReason()) + "\n"
                + "Intenta nuevamente verificando los datos del pago.\n\n"
                + "Seguimos atentos.";
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }
}
