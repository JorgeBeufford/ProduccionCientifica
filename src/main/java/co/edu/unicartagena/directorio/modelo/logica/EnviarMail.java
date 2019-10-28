package co.edu.unicartagena.directorio.modelo.logica;

import co.edu.unicartagena.directorio.controlador.sesion.util.JsfUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import javax.mail.Address;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

/**
 *
 * @author JORGE HERNANDEZ
 */
public class EnviarMail implements Serializable {

    private int port;
    private String to;
    private String descr;
    private String subject;
    private String from;
    private String password;

    public EnviarMail() {
        this.port = 587; //25 Puerto 587 para que habilite el correo Gmail
        this.to = "jm.1126_hotmail.com";
        this.descr = "Se envio el mensaje";
        this.subject = "envío de mensajes";
        this.from = "beufford01@gmail.com";
        this.password = "66923246767120";
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getDescr() {
        return descr;
    }

    public void setDescr(String descr) {
        this.descr = descr;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subjetc) {
        this.subject = subjetc;
    }
    
    public void submitEmail() {
        Properties props = null;
        Session session = null;
        MimeMessage message = null;
        Address fromAddress = null;
        Address toAddress = null;

        props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", port);

        session = Session.getInstance(props,
                new javax.mail.Authenticator() {
                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(from, password);
                    }
                });

        try {
            message = new MimeMessage(session);
            message.setContent(getDescr(), "text/plain");
            message.setSubject(getSubject());
            fromAddress = new InternetAddress("jorgebeufford@hotmail.com");
            message.setFrom(fromAddress);
            //A quien le llega el mensaje
            toAddress = new InternetAddress(getTo());
            message.setRecipient(Message.RecipientType.TO, toAddress);
            message.saveChanges();

            Transport.send(message);

        } catch (MessagingException ex) {
            throw new RuntimeException(ex);
        }
    }
}
