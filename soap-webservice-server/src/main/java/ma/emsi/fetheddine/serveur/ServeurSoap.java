package ma.emsi.fetheddine.serveur;

import jakarta.xml.ws.Endpoint;
import ma.emsi.fetheddine.service.ServiceStudent;

public class ServeurSoap {
    public static void main(String[] args) {
        String url = "http://localhost:8081/";
        Endpoint.publish(url, new ServiceStudent());
        System.out.println("Service Web SOAP démarré à : " + url + "serviceWeb?wsdl");
    }
}
