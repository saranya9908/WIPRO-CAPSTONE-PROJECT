package com.sk.wipro.config.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.sk.wipro.dto.AuditLogRequest;
import com.sk.wipro.feign.AuditClient;
import com.sk.wipro.model.PaymentEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j  
@Service
@RequiredArgsConstructor
public class NotificationListener {

	private final JavaMailSender mailSender;
	private final AuditClient auditClient;

    @KafkaListener(topics = "payment-events", groupId = "notification-group", containerFactory = "kafkaListenerContainerFactory")
    public void handlePaymentEvent(PaymentEvent event) {
    	log.info("Received payment event: {}", event);
    	
    	if ("COMPLETED".equalsIgnoreCase(event.getPaymentStatus())) {
            sendEmailNotification(event);
        }
    }

    private void sendEmailNotification(PaymentEvent event) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo("19551a0435@gmail.com"); // Replace with actual recipient or configure dynamically
        mailMessage.setSubject("Payment Notification");
        mailMessage.setText(String.format(
                "Payment of ₹%.2f from %s to %s was successful. Ref: %s on %s",
                event.getAmount(),
                event.getFromAccountNumber(),
                event.getToAccountNumber(),
                event.getPaymentReference(),
                event.getTransactionDate()
        ));
        mailSender.send(mailMessage);
        
     // Send audit log
        auditClient.logAction(new AuditLogRequest(
            "NotificationService",
            "Send Email Notification",
            "Sent email for payment " + event.getPaymentReference()
        ));
        
        
        
        log.info("Email sent for payment reference: {}", event.getPaymentReference());  // Optional: log email sent
    }
}