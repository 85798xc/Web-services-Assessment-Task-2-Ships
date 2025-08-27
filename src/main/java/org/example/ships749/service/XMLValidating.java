package org.example.ships749.service;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;

import org.example.ships749.Ships;
import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import java.io.File;

public class XMLValidating {

    public static void main(String[] args) {

        String xmlFile = "ships.xml";
        String xsdFile = "ship.xsd";

        jaxbXmlFileToObject(xmlFile, xsdFile);
    }

    public static void jaxbXmlFileToObject(String xmlFile, String xsdFile) {
        try{
            JAXBContext jaxbContext = JAXBContext.newInstance(Ships.class);

            Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();

            SchemaFactory sf = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema shipsSchema = sf.newSchema(new File(xsdFile));
            jaxbUnmarshaller.setSchema(shipsSchema);

            Ships ships = (Ships) jaxbUnmarshaller.unmarshal(new File(xmlFile));

            System.out.println(ships);
        } catch (JAXBException | SAXException e) {
            e.printStackTrace();
        }
    }
}
