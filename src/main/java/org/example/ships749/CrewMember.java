package org.example.ships749;

import jakarta.persistence.*;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@Entity
@Table(name = "crew_member")
@XmlRootElement
@XmlType(propOrder = {"id", "firstName", "lastName", "position", "rank", "age", "experienceYears"})
public class CrewMember {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private int id;
    private String firstName;
    private String lastName;
    private String position;
    private String rank;
    private int age;
    private int experienceYears;

    public CrewMember() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

    @Override
    public String toString() {
        return "\n\t\tCrewMember:" +
                "\n\t\t\tid=" + id +
                "\n\t\t\tfirstName=" + firstName +
                "\n\t\t\tlastName=" + lastName +
                "\n\t\t\tposition=" + position +
                "\n\t\t\trank=" + rank +
                "\n\t\t\tage=" + age +
                "\n\t\t\texperienceYears=" + experienceYears;
    }
}
