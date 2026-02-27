package ru.explor4r.models.entities;

import jakarta.persistence.*;
import ru.explor4r.models.enums.UserRoles;

@Entity
@Table(name = "roles")
public class Role extends BaseEntity {

    @Enumerated(EnumType.STRING)  // TODO: Поменять на численный тип
    @Column(name = "role_name", unique = true)
    private UserRoles name;

    public Role() {}

    public UserRoles getName() { return name; }
    public void setName(UserRoles Name) { this.name = name;}
}
