package mx.edu.utez.proyecto1a;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet (name = "MiPrimerServlet", value = "/miServlet")
public class MiPrimerServer extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("hola desde mi primer servlet");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String nombre = req.getParameter("name");
        String email = req.getParameter("email");

        //if (nombre == null || nombre.equals ("")){}

        Persona persona = new Persona (
                nombre, email
        );

        req.setAttribute("persona", persona);
        req.getRequestDispatcher( "/WEB-INF/views/mostrarInfo.jsp").forward(req,resp);

    }
}
