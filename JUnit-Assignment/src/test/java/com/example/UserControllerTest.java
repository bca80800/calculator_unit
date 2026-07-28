package com.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class UserControllerTest{

 UserController uc;

 @BeforeEach
 void setup(){
   uc=new UserController();
   uc.add(new User(1,"sam@test.com"));
   uc.add(new User(2,"alex@test.com"));
 }

 @Test
 void addTest(){
   uc.add(new User(3,"new@test.com"));
   assertNotNull(uc.findById(3));
 }

 @Test
 void removeTest(){
   uc.remove(2);
   assertNull(uc.findById(2));
 }

 @Test
 void findByEmailFound(){
   assertEquals("sam@test.com",uc.findByEmail("sam@test.com").getEmail());
 }

 @Test
 void findByEmailNotFound(){
   assertNull(uc.findByEmail("none@test.com"));
 }

 @Test
 void findByIdFound(){
   assertEquals(1,uc.findById(1).getId());
 }

 @Test
 void findByIdNotFound(){
   assertNull(uc.findById(99));
 }
}
