package org.example.ships749;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.List;

@XmlRootElement
public class Ships {

    private List<Ship> ships;

    public Ships(){

    }

    public Ships(List<Ship> ships) {
        this.ships = ships;
    }

    public List<Ship> getShips() {
        return ships;
    }

    @XmlElement(name = "ship")
    public void setShips(List<Ship> ships) {
        this.ships = ships;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Ships{\n");
        if (ships != null) {
            for (Ship ship : ships) {
                sb.append("  ").append(ship).append("\n");
            }
        } else {
            sb.append("  no ships\n");
        }
        sb.append("}");
        return sb.toString();
    }

}

