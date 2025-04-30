package de.fhms.sweng.contactlist.inbound.mapping;

import java.util.List;
import java.util.stream.Collectors;

import de.fhms.sweng.contactlist.inbound.dto.FriendListDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;

public class FriendListMapper {
    
    public static FriendListDTO toDTO(FriendList entity) {
        FriendListDTO dto = new FriendListDTO();
        dto.setId(entity.getId());
        dto.setId(entity.getUser().getId());
        return dto;
    }

    //TODO DAS IST NOCH SO SCHEISSE 
    public static FriendList toEntity(UserDTO newFriend) {
        FriendList entity = new FriendList();
        User user = new User();
        user.setId(newFriend.getUserId());
        entity.setId(newFriend.getId());
        entity.setUser(user);
        return entity;
    }
}
