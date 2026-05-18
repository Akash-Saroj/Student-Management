package com.tys.dto;

import java.util.List;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class StudentDTO {
	private Integer id;
	private String name;
	private String email;
	private List<Integer> courseIds;


}
