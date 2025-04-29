package de.fhms.sweng.contactlist.inbound.mapping;

import java.time.LocalDateTime;

import de.fhms.sweng.contactlist.inbound.dto.FriendListDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.User;

public class userMapper {
   /*  private int id;
    private String firstname;
    private String lastname;
    private int age; // Default to -1 for validation purposes
    private String birthday;
    private String number;
    private String email;
    private String password;
    private String notes; */

    //private FriendListDTO friendListDTO; //every user has one friend list

     /**
    * Converts a User DTO into a User Entity
    * @param entity the DTO that should converted
    * @return a copy of the givin DTO but as a Entity Class
    */
   public static User toEntity(UserDTO dto) {
        User entity = new User();
        entity.setFirstname(dto.getFirstname());
        entity.setLastname(dto.getLastname());
        entity.setAge(dto.getAge());
        entity.setBirthday(dto.getBirthday());
        entity.setNumber(dto.getNumber());
        entity.setEmail(dto.getEmail());
        entity.setNotes(dto.getNotes());
        return entity;
    }


   /**
    * Converts a User Entity into a User DTO
    * @param entity the entity that should converted
    * @return a copy of the givin Enity but as a DTO Class
    */
    public static UserDTO toDTO(User entity) {
        UserDTO dto = new UserDTO();
        dto.setFirstname(entity.getFirstname());
        dto.setLastname(entity.getLastname());
        dto.setAge(entity.getAge());
        dto.setBirthday(entity.getBirthday());
        dto.setNumber(entity.getNumber());
        dto.setEmail(entity.getEmail());
        dto.setNotes(entity.getNotes());
        return dto;
    }

    
    /*public UserDTO toDTO(User user) {
        this.id = user.getId();
        this.firstname = user.getFirstname();
        this.lastname = user.getLastname();
        this.age = user.getAge();
        this.birthday = user.getBirthday();
        this.number = user.getNumber();
        this.email = user.getEmail();
        this.notes = user.getNotes();
    }*/
}
