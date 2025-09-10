package modelo;

import java.util.Properties;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class NotificacionCorreo {
	
	

	 /**
    * Método que envía una notificación por correo al remitente configurado.
    * El contenido del correo se define en el parámetro cuerpo.
    */
	public void enviarNotificacion(String asunto, String cuerpo) {
		
		final String remitente = "tgcaicedoperez03@gmail.com";
		final String claveApp = "hxoo bvma zpmc aley"; // No uses tu contraseña normal

		Properties props = new Properties();
		props.put("mail.smtp.host", "smtp.gmail.com");
		props.put("mail.smtp.port", "587");
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");

		 // Crea una sesión autenticada con el servidor SMTP
		Session sesion = Session.getInstance(props, new Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(remitente, claveApp);
			}
		});

		try {
			MimeMessage mensaje = new MimeMessage(sesion);
			mensaje.setFrom(new InternetAddress(remitente));
			mensaje.addRecipient(Message.RecipientType.TO, new InternetAddress(remitente));
			mensaje.setSubject(asunto);
			mensaje.setText(cuerpo);

		
			Transport.send(mensaje);
			System.out.println("Correo enviado con éxito.");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
