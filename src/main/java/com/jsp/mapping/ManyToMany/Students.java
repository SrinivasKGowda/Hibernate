package com.jsp.mapping.ManyToMany;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import java.util.List;

@Entity
public class Students {

    @Id
    private int usn;

    private String name;
    private int age;

    @ManyToMany(cascade = CascadeType.ALL)
    private List<Subjects> subjects;

    public int getUsn() {
        return usn;
    }

    public void setUsn(int usn) {
        this.usn = usn;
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


    public List<Subjects> getSubjects() {
        return subjects;
    }


    public void setSubjects(List<Subjects> subjects) {
        this.subjects = subjects;
    }
}