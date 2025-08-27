package com.ksivlay.hotelmanagementapp.remote.models.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;

public class BaseResponse <T>{

	@SerializedName("code")
	private String code;

	@SerializedName("data")
	private T data;

	@SerializedName("messageCh")
	private String messageCh;

	@SerializedName("message")
	private String message;

	@SerializedName("messageKh")
	private String messageKh;

	public void setCode(String code){
		this.code = code;
	}

	public String getCode(){
		return code;
	}

	public void setData(T data){
		this.data = data;
	}

	public T getData(){
		return data;
	}

	public void setMessageCh(String messageCh){
		this.messageCh = messageCh;
	}

	public String getMessageCh(){
		return messageCh;
	}

	public void setMessage(String message){
		this.message = message;
	}

	public String getMessage(){
		return message;
	}

	public void setMessageKh(String messageKh){
		this.messageKh = messageKh;
	}

	public String getMessageKh(){
		return messageKh;
	}

	@Override
 	public String toString(){
		return 
			"BaseResponse{" + 
			"code = '" + code + '\'' + 
			",data = '" + data + '\'' + 
			",messageCh = '" + messageCh + '\'' + 
			",message = '" + message + '\'' + 
			",messageKh = '" + messageKh + '\'' + 
			"}";
		}
}