package com.mitac.mail;
 
import java.util.*; 
import java.util.Map.Entry;

import javax.mail.*;
import javax.mail.internet.*;
import javax.activation.*;  

public class Mail  
{

	//email members
	String                            from       = ""; //sender email address
	String                            host       = ""; //smtp server
	String                            subject    = ""; //email subject
	private String                    m_username = null; //smtp username
	private String                    m_userpass = null;//smtp password
	Vector<String>                    file       = new Vector<String>();//attached file names
	private String[]                  tos; //to: recipients email address
	private String 					  to="";
	private String                    message; //email content
	private String                    subjectCharset; //subject character set
	private String[]                  ccs        = null; //cc recipients email addresses
	private String[]                  bccs;//bcc recipients email addresses
	private boolean                   needAuth   = false; //does SMTP needd Authorization
	private String                    importance = "normal";             //mail importance flag
	private Hashtable<String, String> embeddedImages;                    //for sava cid and image path 

	public Hashtable<String, String> getEmbeddedImages()
	{
		return embeddedImages;
	}

	public void setEmbeddedImages(Hashtable<String, String> embeddedImages)
	{
		this.embeddedImages = embeddedImages;
	}


	public void setTos(String[] tos)
	{
		this.tos = tos;
	}

	public String[] getTos()
	{
		return tos;
	}

	public String getTo()
	{
		return to;
	}

	public void setTo(String to)
	{
		this.to = to;
	}
	public void setMessage(String message)
	{
		this.message = message;
	}

	public String getMessage()
	{
		return message;
	}

	public void setSubjectCharset(String subjectCharset)
	{
		this.subjectCharset = subjectCharset;
	}

	public String getSubjectCharset()
	{
		return subjectCharset;
	}

	public void setCcs(String[] ccs)
	{
		this.ccs = ccs;
	}

	public String[] getCcs()
	{
		return ccs;
	}

	public void setBccs(String[] bccs)
	{
		this.bccs = bccs;
	}

	public String[] getBccs()
	{
		return bccs;
	}

	public String getFrom()
	{
		return from;
	}

	public String getHost()
	{
		return host;
	}

	public String getSubject()
	{
		return subject;
	}

	public void setSubject(String subject)
	{
		this.subject = subject;
	}

	public void setHost(String host)
	{
		this.host = host;
	}

	public void setFrom(String from)
	{
		this.from = from;
	}

	/**
	 * mail constructor
	 */
	public Mail()
	{
		this.host = "";
	}
	//Ò»Ô´ËµÈ²Ä¹

	public Mail(String smtpServer)
	{
		this.host = smtpServer;
	}

	//Ã·Õ¼
	public void attachfile(String fname)
	{
		file.addElement(fname);
	}

	/**
	 * convert email address from string to internet address
	 * @param emailAddr
	 * @return array of internet address
	 * @throws AddressException 
	 */
	private InternetAddress [] convetEmailAddress(String []emailAddr) throws AddressException
	{
		if(null==emailAddr)return null;//check null
		InternetAddress[] iA = new InternetAddress[emailAddr.length];
		for(int iPtr=0;iPtr<emailAddr.length;iPtr++)
			iA[iPtr] = new InternetAddress(emailAddr[iPtr]);
		return iA;
	}
	/**
	 * start to send an email to recipients
	 * @return
	 * @throws Exception 
	 */
	public boolean startSend() 
	{
		//Properties
		Properties props = System.getProperties();
		// begin to set props
		Session session; //SMTP Session
		if (needAuth == true)
		{
			props.put("mail.smtp.host", host);
			props.put("mail.smtp.auth", "true");//Ê¹smtpÖ¤
			session = Session.getDefaultInstance(props, null);
			session.setPasswordAuthentication(new URLName("smtp", host, 25, "INBOX", m_username, m_userpass),
			                new PasswordAuthentication(m_username, m_userpass));
		}
		else
		{
			props.put("mail.smtp.host", host);
			props.put("mail.smtp.auth", "false");//Ê¹smtpÖ¤
			session = Session.getDefaultInstance(props, null);
			session.setDebug(false);
		}

		try
		{
			//Ò»Ï¢Ê¼Ï¢Ä¸Ôª
			MimeMessage msg = new MimeMessage(session);
			msg.setHeader("Importance", getImportance());
			msg.setFrom(new InternetAddress(from));
			InternetAddress[] address = null;
		
//			MailFilterBean fb = new MailFilterBean();
	 		
			
			//Recipients
			if (to != null && !to.isEmpty())
			{
				address = convetEmailAddress(new String[]{to});
				msg.setRecipients(Message.RecipientType.TO, address);
			}			
			if (this.tos != null)
			{ 
				address = convetEmailAddress(tos);
				if(address!=null)
					msg.setRecipients(Message.RecipientType.TO, address);
			}
			//
			if (this.getCcs() != null)
			{ 
				address = convetEmailAddress(ccs);
				if(address!=null)
					msg.setRecipients(Message.RecipientType.CC, address);
			}
			if (this.getBccs() != null)
			{ 
				address =convetEmailAddress(bccs);
				if(address!=null)
					msg.setRecipients(Message.RecipientType.BCC, address);
			}

			//msg.setSubject(subject,"BIG5");//
			msg.setSubject(subject);

			if (this.subjectCharset != null)
			{
				msg.setSubject(subject, this.subjectCharset);
			}
			//BodyPartëµ½Ë´Multipart
			/** today */
			Multipart mp = new MimeMultipart();

			MimeBodyPart mbp2 = new MimeBodyPart();
			mbp2.setContent(this.getMessage(), "text/html;charset=UTF-8");
			mp.addBodyPart(mbp2);

			//Ã¶Ä±
			Enumeration<String> efile = file.elements();
			//Ç·Ð¸Ä¶
			String                            filename   = "";
			while (efile.hasMoreElements())
			{
				MimeBodyPart mbp = new MimeBodyPart();

				//Ñ¡Ã¿Ò»
				filename = efile.nextElement().toString();
				//ÃµÔ´

				FileDataSource fds = new FileDataSource(filename);
				//Ãµ?BodyPart
				mbp.setDataHandler(new DataHandler(fds));
				//ÃµÄ¼Í¬BodyPart
				mbp.setFileName(fds.getName());
				mp.addBodyPart(mbp);
			}
			//ß¼ÐµÔª

			file.removeAllElements();

			// for embed image with email content. 
			if (null != this.getEmbeddedImages())
			{

				for (Iterator<Entry<String, String>> it = this.getEmbeddedImages().entrySet().iterator(); it.hasNext();)
				{
					Entry<String, String> entry =   it.next();
					String imageCidStr = entry.getKey();
					String imagePathStr =entry.getValue();

					MimeBodyPart imagePart = new MimeBodyPart();
					DataSource fds = new FileDataSource(imagePathStr);
					imagePart.setDataHandler(new DataHandler(fds));
					// assign a cid to the image
					imagePart.addHeader("Content-ID", imageCidStr);
					mp.addBodyPart(imagePart);

				}
			}

			//Multipartëµ½Å¼
			msg.setContent(mp);
			//Å¼Í·Ä·
			msg.setSentDate(new Date());
			//Å¼
			Transport tr = session.getTransport("smtp");
			if (needAuth == true)
			{
				tr.connect(host, m_username, m_userpass);
				msg.saveChanges(); // don't forget this
				tr.sendMessage(msg, msg.getAllRecipients());

			}
			else
			{
				Transport.send(msg);
			}
			tr.close();
			//Transport.send(msg);
		}
		catch (MessagingException mex)
		{
			//  System.out.println("WRONG:::"+this.getSubject()+"::::"+mex.toString());
			mex.printStackTrace();
			Exception ex = null;
			if ((ex = mex.getNextException()) != null)
			{
				ex.printStackTrace();
			}
			return false;
		} 
		return true;
	}

	public PasswordAuthentication getPasswordAuthentication()
	{
		return new PasswordAuthentication(m_username, m_userpass);
	}

	public void setUsername(String username)
	{
		m_username = username;
	}

	public void setUserpass(String userpass)
	{
		m_userpass = userpass;
	}

	public void setNeedAuth(boolean dd)
	{
		needAuth = dd;
	}

 

	public String getImportance()
	{
		return importance;
	}

}
