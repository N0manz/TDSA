package mirea.tdsa1.DTO;

import jakarta.persistence.Column;
import jakarta.persistence.Id;

public class AppUserDTO {
    int id;
    String name;
    int age;
    boolean isAdult;

    public AppUserDTO(int id, String name, int age, boolean isAdult) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.isAdult = isAdult;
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

    public boolean isAdult() {
        return isAdult;
    }

    public void setAdult(boolean adult) {
        isAdult = adult;
    }
}
