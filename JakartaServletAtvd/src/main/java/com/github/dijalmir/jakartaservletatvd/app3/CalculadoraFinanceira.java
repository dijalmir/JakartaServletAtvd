package com.github.dijalmir.jakartaservletatvd.app3;

import java.text.NumberFormat;
import java.util.Locale;

public class CalculadoraFinanceira {

    private double valorFinal;
    private double totalInvestido;
    private double totalJuros;

    public CalculadoraFinanceira(double valorInicial, double aporteMensal, double taxaJurosAnual, int periodoAnos) {
        double taxaJurosMensal = (taxaJurosAnual / 100) / 12;
        int periodoMeses = periodoAnos * 12;

        this.totalInvestido = valorInicial + (aporteMensal * periodoMeses);
        this.valorFinal = valorInicial;

        for (int i = 0; i < periodoMeses; i++) {
            this.valorFinal += this.valorFinal * taxaJurosMensal;
            this.valorFinal += aporteMensal;
        }

        this.totalJuros = this.valorFinal - this.totalInvestido;
    }

    public String getValorFinalFormatado() {
        return formatarMoeda(this.valorFinal);
    }

    public String getTotalInvestidoFormatado() {
        return formatarMoeda(this.totalInvestido);
    }

    public String getTotalJurosFormatado() {
        return formatarMoeda(this.totalJuros);
    }

    private String formatarMoeda(double valor) {
        Locale localeBrasil = new Locale("pt", "BR");
        NumberFormat formatadorMoeda = NumberFormat.getCurrencyInstance(localeBrasil);
        return formatadorMoeda.format(valor);
    }
}