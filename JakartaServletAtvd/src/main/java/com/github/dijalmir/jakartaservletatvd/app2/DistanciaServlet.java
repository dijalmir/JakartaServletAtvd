package com.github.dijalmir.jakartaservletatvd.app2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/distancia")
public class DistanciaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            out.println("<html><body>");
            out.println("<h1>Resultado da Distância</h1>");

            try {
                double x1 = Double.parseDouble(request.getParameter("x1"));
                double y1 = Double.parseDouble(request.getParameter("y1"));
                double x2 = Double.parseDouble(request.getParameter("x2"));
                double y2 = Double.parseDouble(request.getParameter("y2"));

                Ponto ponto1 = new Ponto(x1, y1);
                Ponto ponto2 = new Ponto(x2, y2);

                double distancia = ponto1.calcularDistancia(ponto2);

                out.println("<p>A distância entre o Ponto 1 " + ponto1 + " e o Ponto 2 " + ponto2 + " é:</p>");
                out.println("<h3>" + String.format("%.4f", distancia) + "</h3>");

            } catch (NumberFormatException | NullPointerException e) {
                out.println("<p style='color:red;'>Erro: Todas as coordenadas devem ser preenchidas com números válidos.</p>");
            }

            out.println("<br><a href='applicacao2.html'>Calcular Novamente</a>");
            out.println("</body></html>");
        }
    }
}