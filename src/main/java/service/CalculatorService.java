package service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import model.CalculatorModel;

/**
 * CalculatorService is the SOAP web service endpoint.
 * It exposes arithmetic operations as web methods.
 */
@WebService(targetNamespace = "http://service/")
public class CalculatorService {

    private CalculatorModel model = new CalculatorModel();

    /**
     * Web method to add two numbers.
     * 
     * @param a first number
     * @param b second number
     * @return sum of a and b
     */
    @WebMethod
    public double add(@WebParam(name = "a") double a, @WebParam(name = "b") double b) {
        return model.add(a, b);
    }

    /**
     * Web method to subtract two numbers.
     * 
     * @param a first number
     * @param b second number
     * @return difference of a and b
     */
    @WebMethod
    public double sub(@WebParam(name = "a") double a, @WebParam(name = "b") double b) {
        return model.sub(a, b);
    }

    /**
     * Web method to multiply two numbers.
     * 
     * @param a first number
     * @param b second number
     * @return product of a and b
     */
    @WebMethod
    public double mul(@WebParam(name = "a") double a, @WebParam(name = "b") double b) {
        return model.mul(a, b);
    }

    /**
     * Web method to divide two numbers.
     * 
     * @param a numerator
     * @param b denominator
     * @return result of division
     */
    @WebMethod
    public double div(@WebParam(name = "a") double a, @WebParam(name = "b") double b) {
        return model.div(a, b);
    }

}
