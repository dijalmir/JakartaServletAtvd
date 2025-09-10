package com.github.dijalmir.jakartaservletatvd.app1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/calculadora")
public class CalculadoraServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            out.println("<html><body>");
            out.println("<h1>Resultados da Calculadora</h1>");

            String num1Str = request.getParameter("num1");
            String num2Str = request.getParameter("num2");

            if (num1Str == null || num1Str.trim().isEmpty() || num2Str == null || num2Str.trim().isEmpty()) {
                out.println("<p style='color:red;'>Erro: Por favor, preencha os dois números.</p>");
            } else {
                try {
                    double num1 = Double.parseDouble(num1Str);
                    double num2 = Double.parseDouble(num2Str);

                    Calculadora calc = new Calculadora();

                    out.println("<p>" + num1 + " + " + num2 + " = " + calc.somar(num1, num2) + "</p>");
                    out.println("<p>" + num1 + " - " + num2 + " = " + calc.subtrair(num1, num2) + "</p>");
                    out.println("<p>" + num1 + " * " + num2 + " = " + calc.multiplicar(num1, num2) + "</p>");

                    Double resultadoDivisao = calc.dividir(num1, num2);
                    if (resultadoDivisao != null) {
                        out.println("<p>" + num1 + " / " + num2 + " = " + resultadoDivisao + "</p>");
                    } else {
                        out.println("<p>" + num1 + " / " + num2 + " = Divisão por zero é impossível.</p>");
                    }

                } catch (NumberFormatException e) {
                    out.println("<p style='color:red;'>Erro: Os valores digitados devem ser números válidos.</p>");
                }
            }
            out.println("<br><a href='applicacao1.html'>Calcular Novamente</a>");
            out.println("</body></html>");
        }
    }
}