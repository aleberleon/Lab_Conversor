<%-- 
    Document   : index
    Created on : 14-dic-2025, 22:18:25
    Author     : alexb
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>

        <h1>Laboratorio conversión moneda</h1><br>
        1:Dólar<br>
        2:Libra<br>
        3:Euro<br>

        <form action="ServletConversor">

            Cantidad: <input type="text" name="cantidad" value="" /><br>
            Moneda 1: <input type="text" name="moneda1" value="" /><br>
            Moneda 2: <input type="text" name="moneda2" value="" /><br>
            <input type="submit" value="Calcular" />
            
        </form>

    </body>
</html>
