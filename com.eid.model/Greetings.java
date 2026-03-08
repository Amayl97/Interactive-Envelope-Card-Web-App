
package com.eid.model;

public class Greetings{
	private long id;
	private String senderName;
	private String receiverName;
	private String message;
	private String shareableLink;
	
	
	public Greetings() {}
	
	public Greetings(String senderName, String receiverName, String message, String shareableLink) {
		this.senderName = senderName;
		this.receiverName = receiverName;
		this.message = message;
		this.shareableLink = shareableLink;
	}
	
	//getter setter
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	
	public String getSenderName() {
		return senderName;
	}
	public void setSenderName(String senderName) {
		this.senderName = senderName;
	}
	
	public String getReceiverName() {
		return receiverName;
	}
	public void setReceiverName(String receiverName) {
		this.receiverName = receiverName;
	}
	
	public void setMessage(String message) {
		this.message = message;
	}
	public String getMessage() {
		return message;
	}
	
	public void setShareableLink(String link) {
		this.shareableLink = link;
	}
	public String getShareableLink() {
		return shareableLink;
	}
}