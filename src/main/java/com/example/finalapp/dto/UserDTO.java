package com.example.finalapp.dto;

import lombok.Data;

//@Getter, @Setter, @ToString, @EqualsAnsHashCode, @RequiredArgsConstructor 여러 유틸리티 이노테이션들을 하나로 묶은 어노테이션
//코드의 양을 줄일 수 있
@Data
public class UserDTO {
	private Long userId; //Long 래퍼클래스타입, 객체 타입(NULL값 저장 가능, DB의 NUMBER, BIGINT 컬럼과 매핑시 주로 )
	private String loginId;
	private String password;
	private String gender;
	private String email;
	private String address;
	private String addressDetail;
	private String zipcode;
	
}
