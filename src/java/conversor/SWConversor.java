/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package conversor;

import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;

/**
 *
 * @author alexb
 */
@WebService(serviceName = "SWConversor")
public class SWConversor {

    /**
     * This is a sample web service operation
     * @param moneda1
     * @param moneda2
     * @param cantidad
     * @return 
     */
    @WebMethod(operationName = "conversor")
    public double convert(@WebParam(name = "moneda1") byte moneda1, @WebParam(name = "moneda2") byte moneda2, @WebParam(name = "cantidad") double cantidad) {

        switch (moneda1) {
            case 1: //dolar
                switch (moneda2) {
                    case 1: //dolar
                        return cantidad;
                    case 2://libra
                        return cantidad * 0.88;
                    case 3://euro
                        return cantidad * 0.97;
                }
                break;
            case 2: // libra
                switch (moneda2) {
                    case 1://dolar
                        return cantidad * 1.27;
                    case 2: //libra
                        return cantidad;
                    case 3://euro
                        return cantidad * 1.03;
                }
                break;
            case 3: //euro
                switch (moneda2) {
                    case 1://dolar
                        return cantidad * 1.14;
                    case 2://libra
                        return cantidad * 0.89;
                    case 3: //euro
                        return cantidad;
                }
                break;
        }  
        return 0;
        
        
    }
}
