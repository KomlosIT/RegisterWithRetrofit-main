package com.ksivlay.hotelmanagementapp.remote.models.response;

import java.util.List;
import com.google.gson.annotations.SerializedName;

public class User{

	@SerializedName("lastName")
	private String lastName;

	@SerializedName("profile")
	private String profile;

	@SerializedName("roles")
	private List<RolesItem> roles;

	@SerializedName("updateAt")
	private Object updateAt;

	@SerializedName("verifyEmail")
	private Object verifyEmail;

	@SerializedName("createAt")
	private String createAt;

	@SerializedName("changePassword")
	private String changePassword;

	@SerializedName("firstName")
	private String firstName;

	@SerializedName("createBy")
	private String createBy;

	@SerializedName("phoneNumber")
	private String phoneNumber;

	@SerializedName("updateBy")
	private Object updateBy;

	@SerializedName("id")
	private int id;

	@SerializedName("email")
	private String email;

	@SerializedName("username")
	private String username;

	@SerializedName("status")
	private String status;

	public String getLastName(){
		return lastName;
	}

	public String getProfile(){
		return profile;
	}

	public List<RolesItem> getRoles(){
		return roles;
	}

	public Object getUpdateAt(){
		return updateAt;
	}

	public Object getVerifyEmail(){
		return verifyEmail;
	}

	public String getCreateAt(){
		return createAt;
	}

	public String getChangePassword(){
		return changePassword;
	}

	public String getFirstName(){
		return firstName;
	}

	public String getCreateBy(){
		return createBy;
	}

	public String getPhoneNumber(){
		return phoneNumber;
	}

	public Object getUpdateBy(){
		return updateBy;
	}

	public int getId(){
		return id;
	}

	public String getEmail(){
		return email;
	}

	public String getUsername(){
		return username;
	}

	public String getStatus(){
		return status;
	}
}