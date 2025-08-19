package com.gorest.response;

import lombok.Data;

@Data
public class GetListUserResponseItem{
	private String gender;
	private String name;
	private int id;
	private String email;
	private String status;
}