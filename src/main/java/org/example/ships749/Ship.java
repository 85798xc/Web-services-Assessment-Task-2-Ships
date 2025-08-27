package org.example.ships749;

import jakarta.persistence.*;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

import java.util.List;

@Entity
@Table(name = "ship")
@XmlRootElement
@XmlType(propOrder = {"id", "name", "model", "registry", "manufacturer", "yearBuilt", "crew"})

public class Ship {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    private int id;
    private String name;
    private String model;
    private String registry;
    private String manufacturer;
    private int yearBuilt;

    @OneToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "Ship_CrewMember",
            joinColumns = @JoinColumn(name = "ship_id"),
            inverseJoinColumns = @JoinColumn(name = "crew_member_id")
    )

    private List<CrewMember> crew;

    public Ship(){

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

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public List<CrewMember> getCrew() {
        return crew;
    }

    public void setCrew(List<CrewMember> crew) {
        this.crew = crew;
    }

    public String getRegistry() {
        return registry;
    }

    public void setRegistry(String registry) {
        this.registry = registry;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public int getYearBuilt() {
        return yearBuilt;
    }

    public void setYearBuilt(int yearBuilt) {
        this.yearBuilt = yearBuilt;
    }

    @Override
    public String toString() {
        return "\n\tShip:" +
                "\n\t\tid=" + id +
                "\n\t\tname=" + name +
                "\n\t\tmodel=" + model +
                "\n\t\tregistry=" + registry +
                "\n\t\tmanufacturer=" + manufacturer +
                "\n\t\tyearBuilt=" + yearBuilt +
                "\n\t\tcrew=" + crew;
    }

}