package br.com.autocare.email.Model;

import br.com.autocare.email.Enums.EmailStatus;
import jakarta.persistence.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tb_email")
public class EmailModel implements Serializable {
    private final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID emailId;
    private Long userId;
    private String emailDe;
    private String emailPara;
    private String assuntoEmail;
    @Column(columnDefinition = "TEXT")
    private String mensagem;
    private LocalDateTime dataEnvio;
    @Enumerated(EnumType.STRING)
    private EmailStatus statusEmail;

    public EmailModel(Long userId, String emailDe, String emailPara, String assuntoEmail, String mensagem, LocalDateTime dataEnvio, EmailStatus statusEmail) {
        this.userId = userId;
        this.emailDe = emailDe;
        this.emailPara = emailPara;
        this.assuntoEmail = assuntoEmail;
        this.mensagem = mensagem;
        this.dataEnvio = dataEnvio;
        this.statusEmail = statusEmail;
    }

    public EmailModel() {
    }

    public long getSerialVersionUID() {
        return serialVersionUID;
    }

    public UUID getEmailId() {
        return emailId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getEmailDe() {
        return emailDe;
    }

    public void setEmailDe(String emailDe) {
        this.emailDe = emailDe;
    }

    public String getEmailPara() {
        return emailPara;
    }

    public void setEmailPara(String emailPara) {
        this.emailPara = emailPara;
    }

    public String getAssuntoEmail() {
        return assuntoEmail;
    }

    public void setAssuntoEmail(String assuntoEmail) {
        this.assuntoEmail = assuntoEmail;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public LocalDateTime getDataEnvio() {
        return dataEnvio;
    }

    public void setDataEnvio(LocalDateTime dataEnvio) {
        this.dataEnvio = dataEnvio;
    }

    public EmailStatus getStatusEmail() {
        return statusEmail;
    }

    public void setStatusEmail(EmailStatus statusEmail) {
        this.statusEmail = statusEmail;
    }
}