package co.chapterback.model.user;

import lombok.Data;

@Data
public class User {

    private String id;
    private String firstName;
    private String lastName;
    private String username;
    private String email;
    private int age;
}
