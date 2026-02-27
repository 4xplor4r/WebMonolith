package ru.explor4r.models.entities;
/* По аналогии с сущностью User создаются остальные таблицы */

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")  // Создается таблица users
public class User extends BaseEntity implements Serializable {
    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

    // Cмежная таблица users_roles
    // users -> users_roles <- roles со связью M:M
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "users_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    // Для User (владеющей стороны) приоритетнее иметь информацию о ролях,
    // чем для обратной стороны - Role
    private List<Role> roles = new ArrayList<>();  // Почему List а не Set?

    public User() {}  // Конструктор по умолчанию для JPA

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public List<Role> getRoles() { return roles; }
    public void setRoles(List<Role> roles) { this.roles = roles; }
}