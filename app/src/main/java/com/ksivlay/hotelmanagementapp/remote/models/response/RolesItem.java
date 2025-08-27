package com.ksivlay.hotelmanagementapp.remote.models.response;

import com.google.gson.annotations.SerializedName;

public class RolesItem{

	@SerializedName("name")
	private String name;

	@SerializedName("id")
	private int id;

	public String getName(){
		return name;
	}

	public int getId(){
		return id;
	}
}