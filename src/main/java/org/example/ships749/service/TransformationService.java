package org.example.ships749.service;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import org.example.ships749.Ships;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class TransformationService {

    public void transformToXML(Object object) {
        try {
            JAXBContext jaxbContext = JAXBContext.newInstance(object.getClass());
            Marshaller marshaller = jaxbContext.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            marshaller.marshal(object, System.out);
            File file = new File("ships.xml");
            marshaller.marshal(object,file);
        } catch (JAXBException e) {
            System.out.println(e.getLocalizedMessage() + e.getCause());
        }
    }

    public void transformToPojo() {
        try {
            JAXBContext jaxbContext = JAXBContext.newInstance(Ships.class);
            Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
            File xmlFile = new File("ships.xml");
            Ships ships = (Ships) jaxbUnmarshaller.unmarshal(xmlFile);
            System.out.println(ships);
        } catch (JAXBException e) {
            System.out.println(e.getLocalizedMessage() + e.getCause());
        }
    }
    }











/*
@Service
public class TransformationService {

    private static final String BASE_DIRECTORY = "C:\\Users\\domin\\IdeaProjects\\Praktinis_Client\\src\\main\\resources\\db\\changelog\\";

    public void transformToXML(Object object, String fileName) {
        try {
            File file = new File(BASE_DIRECTORY + fileName);
            JAXBContext jaxbContext = JAXBContext.newInstance(object.getClass());
            Marshaller marshaller = jaxbContext.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            marshaller.marshal(object, file);
            System.out.println("XML file created: " + file.getAbsolutePath());

            System.out.println("XML output:");
            marshaller.marshal(object, System.out);
        }
        catch (JAXBException e) {
            System.out.println("Error during XML transformation: " + e.getLocalizedMessage());
        }
    }

    public void transformToPojo(String fileName) {
        File xmlFile = new File(BASE_DIRECTORY + fileName);
        if (!xmlFile.exists()) {
            System.out.println("File not found: " + xmlFile.getAbsolutePath());
            return;
        }

        try {
            JAXBContext jaxbContext = JAXBContext.newInstance(Ships.class);
            Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
            Ships ships = (Ships) jaxbUnmarshaller.unmarshal(xmlFile);
            System.out.println("Successfully transformed from XML to POJO:");
            System.out.println(ships);
        } catch (JAXBException e) {
            System.out.println("Error during POJO transformation: " + e.getLocalizedMessage());
        }
    }

    public void userInputForFileName() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the XML file name (e.g., ships.xml): ");
        String fileName = scanner.nextLine();
        transformToPojo(fileName);
    }
}
*/