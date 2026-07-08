package mx.edu.utez.proyecto1a;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet (name = "miprimerServlet", value = "/miServlet")
public class MiprimerServlet extends HttpServlet {


    @Override
    protected  void doGet(HttpServletRequest req, HttpServletResponse resp)  throws ServletException, IOException{
        System.out.println("Hola mundo es mi primer servlet");
    }

}




