package mrl_sch.WebAppCinebook.model;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private Long id;
    private String name;
    private String email;
    private String password;
    private Role role;

    public enum Role {
        SUPER_ADMIN,
        ADMIN_CINEMA,
        USER
    }
}
