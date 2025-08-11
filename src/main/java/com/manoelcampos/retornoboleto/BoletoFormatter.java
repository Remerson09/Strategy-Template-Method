package com.manoelcampos.retornoboleto;

public class BoletoFormatter {

    public static String formatar(Boleto boleto) {
        String str = String.format("Id: %10d Banco: %3s", boleto.getId(), boleto.getCodBanco());

        if (boleto.getAgencia() != null && !boleto.getAgencia().isEmpty()
                && boleto.getContaBancaria() != null && !boleto.getContaBancaria().isEmpty()) {
            str += String.format(" Ag: %6s CC: %10s", boleto.getAgencia(), boleto.getContaBancaria());
        }

        str += String.format(" Venc: %s Pag: %s Valor: %10.2f",
                LeituraRetorno.FORMATO_DATA.format(boleto.getDataVencimento()),
                LeituraRetorno.FORMATO_DATA_HORA.format(boleto.getDataPagamento()),
                boleto.getValor());

        if (boleto.getMulta() > 0) {
            str += String.format(" Multa: %10.2f", boleto.getMulta());
        }

        if (boleto.getJuros() > 0) {
            str += String.format(" Juros: %10.2f", boleto.getJuros());
        }

        return str;
    }
}
