package com.github.dijalmir.jakartaservletatvd.app3;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/investimento")
public class FinanceiraServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html><html lang='pt-BR'><head>");
            out.println("<title>Resultado do Investimento</title>");
            out.println("<link rel='stylesheet' href='css/style.css'>");
            out.println("</head><body><div class='container'>");
            out.println("<h1>Resultado do Investimento</h1>");

            try {
                double valorInicial = Double.parseDouble(request.getParameter("valorInicial"));
                double aporteMensal = Double.parseDouble(request.getParameter("aporteMensal"));
                double taxaJuros = Double.parseDouble(request.getParameter("taxaJuros"));
                int periodoAnos = Integer.parseInt(request.getParameter("periodoAnos"));

                CalculadoraFinanceira calc = new CalculadoraFinanceira(valorInicial, aporteMensal, taxaJuros, periodoAnos);

                out.println("<h3>Resumo da Simulação:</h3>");
                out.println("<p><strong>Valor Final Bruto:</strong> " + calc.getValorFinalFormatado() + "</p>");
                out.println("<p><strong>Total Investido:</strong> " + calc.getTotalInvestidoFormatado() + "</p>");
                out.println("<p><strong>Total em Juros:</strong> " + calc.getTotalJurosFormatado() + "</p>");

            } catch (NumberFormatException | NullPointerException e) {
                out.println("<p style='color:red;'>Erro: Todos os campos devem ser preenchidos com números válidos.</p>");
            }

            out.println("<a href='aplicacao3.html'>Nova Simulação</a>");
            out.println("<a href='index.html' class='back-link'>Voltar</a>");
            out.println("</div></body></html>");
        }
    }
}