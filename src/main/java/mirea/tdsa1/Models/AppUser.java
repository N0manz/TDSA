package mirea.tdsa1.Models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="APP_USERS")
public class AppUser {
    @Id
    int id;

    @Column(name="name",
            nullable = false,
            unique = true)
    String name;

    @Column(name="age",
            nullable = false)
    int age;

    public AppUser() {
    }

    public AppUser(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
