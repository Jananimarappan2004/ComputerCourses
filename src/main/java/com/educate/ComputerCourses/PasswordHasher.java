package com.educate.ComputerCourses;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

//public class PasswordHasher {
//    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
//    String password = "Janani123";
//    String hashedPass = hash(password);
//    public String hash(String str) {
//        return encoder.encode(str);
//    }
//    System.out.println("");
//
// }
public class PasswordHasher {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
        String password = "Dhivya123";
        String hashedPass = encoder.encode(password);
        System.out.println("Hashed Password: " + hashedPass+ " : ");
    }
}
