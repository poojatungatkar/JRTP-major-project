package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;

@Service
public class SendEmail 
{
	@Autowired
	private JavaMailSender javaMailSender;
	
	public boolean sendPasswordToEmail(String toEmail,String sub, String body)
	{
		MimeMessage message=javaMailSender.createMimeMessage();
		MimeMessageHelper helper=new MimeMessageHelper(message);
		try {
			helper.setTo(toEmail);
			helper.setSubject(sub);
			helper.setText(body,true);
			
			javaMailSender.send(message);
			return true;
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return false;
		
	}
}
