package backend.model.services.emails;

public interface EmailService {

    void sendEmail(String recipient, String subject, String body);

}
