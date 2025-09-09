package com.example.finalapp.repository;

import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.finalapp.dto.UserDTO;

import lombok.RequiredArgsConstructor;

@Repository //Spring이 이 클래스를 DAO(데이터 접근 레이어)로 관리
@RequiredArgsConstructor //FINAL 필드인 JdbcTemplate을 생성자 주입
public class JdbcUserRepository implements UserRepository{
   
   private final JdbcTemplate jdbc;

   @Override
   public void insertUser(UserDTO user) {
      // TODO Auto-generated method stub
      //시퀀스 번호 미리 가져오기
      Long userId = jdbc.queryForObject("SELECT SEQ_USER.NEXTVAL FROM DUAL", Long.class);
      user.setUserId(userId);
      
      //Insert 실행
      String sql = "INSERT INTO TBL_USER (USER_ID, LOGIN_ID, PASSWORD, GENDER, EMAIL, ADDRESS, ADDRESS_DETAIL, ZIPCODE) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
      
      jdbc.update(sql,
            user.getUserId(),
            user.getLoginId(),
            user.getPassword(),
            user.getGender(),
            user.getEmail(),
            user.getAddress(),
            user.getAddressDetail(),
            user.getZipcode()
         );
   }

   @Override
   public Optional<Long> findUserNumber(String loginId, String password) {
      // TODO Auto-generated method stub
      return Optional.empty();
   }

  
   
   
   
   

}
