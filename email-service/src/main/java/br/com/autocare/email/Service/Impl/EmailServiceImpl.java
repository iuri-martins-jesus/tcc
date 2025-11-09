package br.com.autocare.email.Service.Impl;

import br.com.autocare.email.DTOs.Email;
import br.com.autocare.email.Enums.EmailStatus;
import br.com.autocare.email.Model.EmailModel;
import br.com.autocare.email.Repository.EmailRepository;
import br.com.autocare.email.Service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Service(value = "emailService")
public class EmailServiceImpl implements EmailService {

    @Value("${spring.mail.username}")
    private String emailDe;
    private final EmailRepository emailRepository;
    private JavaMailSender mailSender;
    private Logger log = LoggerFactory.getLogger(EmailServiceImpl.class);

    public void enviarEmail(Email emailDto) {
            EmailModel email = new EmailModel();
        try {
            SimpleMailMessage message = preencherEmail(emailDto);
            email = preencherEmailModel(email, emailDto);
            mailSender.send(message);
            emailRepository.save(email);
            log.info("Enviando email para " + emailDto.emailPra());
        } catch (Exception e) {
            email.setDataEnvio(null);
            email.setStatusEmail(EmailStatus.ERROR);
            emailRepository.save(email);
            log.error("Enviando email para {}", emailDto.emailPra(), e);
        }
    }

    private SimpleMailMessage preencherEmail(Email emailDto) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(emailDe.trim());
        message.setSubject(emailDto.emailAssunto());
        message.setTo(emailDto.emailPra());
        message.setText(emailDto.mensagem());
        return message;
    }

    private EmailModel preencherEmailModel(EmailModel email, Email emailDto) {
        email.setEmailDe(emailDe.trim());
        email.setEmailPara(emailDto.emailPra());
        email.setAssuntoEmail(emailDto.emailAssunto());
        email.setMensagem(emailDto.mensagem());
        email.setUserId(emailDto.userId());
        email.setDataEnvio(LocalDateTime.now(ZoneId.of("America/Sao_Paulo")));
        email.setStatusEmail(EmailStatus.ENVIADO);
        return email;
    }

    public EmailServiceImpl(EmailRepository emailRepository, JavaMailSender mailSender) {
        this.emailRepository = emailRepository;
        this.mailSender = mailSender;
    }
}
