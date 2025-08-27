package org.example.ships749.menu;


import org.example.ships749.Ship;
import org.example.ships749.Ships;
import org.example.ships749.db.ShipsRepository;
import org.example.ships749.service.TransformationService;
import org.example.ships749.service.XMLFileClient;
import org.example.ships749.service.XMLValidating;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class UserMenu {

    @Autowired
    private ShipsRepository shipsRepository;

    @Autowired
    private TransformationService transformationService;

    private static List<Ship> ships;

    private int displayMenu(Scanner input) {
        System.out.println("Make a selection");
        System.out.println("----------------");
        System.out.printf("| 1) + %10s \n", "Fetch data from DB ");
        System.out.printf("| 2) + %10s \n", "Transform to XML ");
        System.out.printf("| 3) + %10s \n", "Transform to POJO ");
        System.out.printf("| 4) + %10s \n", "Send to server");
        System.out.printf("| 5) + %10s \n", "Validate XML with XSD");
        System.out.printf("| 6) Quit %7s \n", " ");
        return input.nextInt();
    }

    public void showMenu() {
        Scanner input = new Scanner(System.in);
        int userChoice;
        do {
            userChoice = displayMenu(input);
            switch (userChoice) {
                case 1:
                    ships = shipsRepository.findAll();
                    for (Ship ship : ships) {
                        System.out.println(ship);
                    }
                    break;
                case 2:
                    Ships shipObject = new Ships(ships);
                    transformationService.transformToXML(shipObject);
                    break;
                case 3:
                    transformationService.transformToPojo();
                    break;
                case 4:
                    XMLFileClient.main(new String[]{});
                    break;
                case 5:
                    String xmlFile = "ships.xml";
                    String xsdFile = "ship.xsd";
                    XMLValidating.jaxbXmlFileToObject(xmlFile, xsdFile);
                    break;
                case 6:
                    System.out.println("Thank you and goodbye");
                    System.exit(0);
                    break;
            }
        } while (userChoice !=6 );
    }

}
