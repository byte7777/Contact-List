
package de.fhms.sweng.contactlist.inbound.controller;

public class FindUserController {

    List<UserDTO> findUser(String firstname, String lastname) {
        service.findUser(firstname, lastname, birthday, kaka)
            repository.findUserByFirstNameOrLastNameOrBirthday(firstname, lastname, birthday)
    }
}
