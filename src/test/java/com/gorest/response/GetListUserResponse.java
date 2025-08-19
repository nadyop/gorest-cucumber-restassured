package com.gorest.response;

import java.util.List;
import lombok.Data;

@Data
public class GetListUserResponse{
	private List<GetListUserResponseItem> getListUserResponse;
}