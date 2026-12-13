package org.example.springloginregistroactivmb.components;

import org.example.springloginregistroactivmb.common.utils.Constants;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class MailComponent {
    @Value(value = "${app.subject}")
    private String subject;


    private final JavaMailSender javaMailSender;

    public MailComponent(JavaMailSender javaMailSender) {
        this.javaMailSender = javaMailSender;
    }

    public void sendMail(String to, String subject, String body) {
        // enviar correo con mailsender
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);

        message.setSubject(subject);
        message.setText(body);
        try {
            javaMailSender.send(message);
        } catch (MailException e) {
            // Manejar la excepción de envío de correo
            System.err.println(Constants.ERROR_SEND_MAIL + e.getMessage());
            // Puedes lanzar una excepción personalizada o realizar alguna acción específica
        }

    }
}

