
import jakarta.xml.ws.Endpoint;

import service.CalculatorService;

/**
 * CalculatorApp is the main entry point for the SOAP Calculator service.
 * It publishes the endpoint at the specified URL.
 */
public class CalculatorApp {

    /**
     * Main method to start the SOAP service.
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        // Publishes the SOAP Web Service at the given endpoint URL
        Endpoint.publish("http://localhost:8080/calculator", new CalculatorService());
        System.out.println("Calculator SOAP Service running...");
    }

}
