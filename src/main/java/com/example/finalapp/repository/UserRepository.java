package com.example.finalapp.repository;

import java.util.Optional;

import com.example.finalapp.dto.UserDTO;

public interface UserRepository {
   //인터페이스는 메소드를 미완성된 메소드로 만든다(추상메소드)
   //선언부는 동일하게 작성 구현부의 {} 대신 ;을 붙인다
   
   //회원가입(새로운 사용자 저장)
   void insertUser(UserDTO user);
   //로그인 시 유저번호조회(PK)
   Optional<Long> findUserNumber(String loginId, String password);
   //Optional 어떤값이 있을 수도 있고 없을 수도 있음을 표현하는 컨테이너
   //호출하는 쪽에서 null 체크 대신 OptionalAPI를 사용하여 안정적으로 처리 가능
   // 로그인 성공 => Optional<Long>안에 값이 존재함, 로그인 실패 => 값이 없음(Optional.empty())
}
