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
public class Principal {
    public static void main(String[] args) {
        // Definir o diretório onde os arquivos estão localizados
        File diretorio = new File("src/main/resources/");

        // Processar arquivos do Banco do Brasil
        processarArquivos(diretorio, "banco-brasil", LeituraRetornoBancoBrasil::new);

        // Processar arquivos do Bradesco
        processarArquivos(diretorio, "bradesco", LeituraRetornoBradesco::new);
    }

    private static void processarArquivos(File diretorio, String identificadorBanco, Function<File, LeituraRetorno> leituraRetornoFactory) {
        for (File arquivo : diretorio.listFiles()) {
            if (arquivo.getName().contains(identificadorBanco)) {
                LeituraRetorno leituraRetorno = leituraRetornoFactory.apply(arquivo);
                ProcessadorBoletos processador = new ProcessadorBoletos(leituraRetorno);
                processador.processar(arquivo.toURI());
            }
        }
    }
}
