import com.manoelcampos.retornoboleto.LeituraRetorno;
import com.manoelcampos.retornoboleto.LeituraRetornoBancoBrasil;
import com.manoelcampos.retornoboleto.LeituraRetornoBradesco;
import com.manoelcampos.retornoboleto.ProcessadorBoletos;

import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Paths;
import java.util.function.Function;

/**
 * Classe para ver o funcionamento da leitura de boletos.
 *
 * @author Manoel Campos da Silva Filho
 */
import java.io.File;
import java.net.URI;
import java.util.Scanner;
import java.util.function.Function;

public class Principal {
    public static void main(String[] args) {
        System.out.println("Lendo arquivo do Banco do Brasil");
        ProcessadorBoletos processadorBB = new ProcessadorBoletos(new LeituraRetornoBancoBrasil());
        processadorBB.processar("banco-brasil-1.csv");

        System.out.println("\nLendo arquivo do Bradesco");
        ProcessadorBoletos processadorBradesco = new ProcessadorBoletos(new LeituraRetornoBradesco());
        processadorBradesco.processar("bradesco-1.csv");
    }
}


