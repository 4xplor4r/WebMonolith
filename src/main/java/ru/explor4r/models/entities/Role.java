package ru.explor4r.models.entities;

import jakarta.persistence.*;
import ru.explor4r.models.enums.UserRoles;

@Entity
@Table(name = "roles")
public class Role extends BaseEntity {

    @Enumerated(EnumType.STRING)  // TODO: Поменять на численный тип
    @Column(name = "role_name", unique = true)
    private UserRoles roleName;

    public Role() {}

    public UserRoles getRoleName() { return roleName; }
    public void setRoleName(UserRoles roleName) { this.roleName = roleName;}
}
