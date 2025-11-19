import com.sun.jna.Library; // Ferramenta para conectar Java com a DLL da impressora
import com.sun.jna.Native; // Carrega a DLL nativa
import java.util.Scanner; // Lê o que o usuário digita
import javax.swing.JFileChooser; // Não está em uso
import java.io.File; // Não está em uso
import java.io.IOException; // Lida com erros de arquivos
import java.nio.charset.StandardCharsets; // Define o texto como UTF-8
import java.io.FileInputStream; // Lê dados de arquivos

public class Main {

    // Interface que mapeia as funções da DLL
    public interface ImpressoraDLL extends Library {

        // Carrega o arquivo da DLL no sistema
        ImpressoraDLL INSTANCE = (ImpressoraDLL) Native.load(
                "C:\\Users\\Andressa\\Desktop\\Java-Aluno EM\\Java-Aluno EM\\E1_Impressora01.dll",
                ImpressoraDLL.class
        );

        // --- Funções da Impressora ---

        // Abre a conexão
        int AbreConexaoImpressora(int tipo, String modelo, String conexao, int param);
        // Fecha a conexão
        int FechaConexaoImpressora();
        // Imprime texto
        int ImpressaoTexto(String dados, int posicao, int estilo, int tamanho);
        // Corta o papel
        int Corte(int avanco);
        // Imprime QR Code
        int ImpressaoQRCode(String dados, int tamanho, int nivelCorrecao);
        // Imprime código de barras
        int ImpressaoCodigoBarras(int tipo, String dados, int altura, int largura, int HRI);
        // Avança papel
        int AvancaPapel(int linhas);
        // Pede o status da impressora
        int StatusImpressora(int param);
        // Abre gaveta Elgin
        int AbreGavetaElgin();
        // Abre gaveta genérica
        int AbreGaveta(int pino, int ti, int tf);
        // Faz um beep
        int SinalSonoro(int qtd, int tempoInicio, int tempoFim);
        // Entra no modo de página
        int ModoPagina();
        // Limpa o buffer de impressão
        int LimpaBufferModoPagina();
        // Imprime o conteúdo do modo de página
        int ImprimeModoPagina();
        // Volta ao modo normal
        int ModoPadrao();
        // Posição horizontal
        int PosicaoImpressaoHorizontal(int posicao);
        // Posição vertical
        int PosicaoImpressaoVertical(int posicao);
        // Imprime cupom SAT
        int ImprimeXMLSAT(String dados, int param);
        // Imprime cancelamento SAT
        int ImprimeXMLCancelamentoSAT(String dados, String assQRCode, int param);
    }

    // Variáveis de controle e configuração
    private static boolean conexaoAberta = false; // Estado da conexão
    private static int tipo; // Tipo de porta USB Serial Rede
    private static String modelo; // Modelo da impressora
    private static String conexao; // Porta ou IP
    private static int parametro; // Parâmetro adicional
    private static final Scanner scanner = new Scanner(System.in); // Leitor de entrada

    // Função para ler o que o usuário digita
    private static String capturarEntrada(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }

    // --- Métodos do Menu ---

    // Define as configurações de conexão da impressora
    public static void configurarConexao() {
        if (conexaoAberta) {
            System.out.println("⚠️ Conexão já está aberta. Feche antes de reconfigurar.");
            return;
        }

        try {
            System.out.println("\n--- Configurar Conexão ---");
            System.out.print("Digite o tipo 1=USB, 2=Serial, 3=Rede: ");
            tipo = Integer.parseInt(scanner.nextLine()); // Salva o tipo

            System.out.print("Digite o modelo ex: i9, i8: ");
            modelo = scanner.nextLine(); // Salva o modelo

            System.out.print("Digite a conexao ex: USB, COM1, 192.168.0.1: ");
            conexao = scanner.nextLine(); // Salva a conexão

            System.out.print("Digite o parametro ex: 0 para USB, 9600 para Serial: ");
            parametro = Integer.parseInt(scanner.nextLine()); // Salva o parâmetro

            System.out.println("✅ Configuração salva.");

        } catch (NumberFormatException e) {
            System.err.println("❌ Erro: Tipo e Parâmetro devem ser números.");
        }
    }

    // Tenta abrir a conexão com os dados salvos
    public static void AbreConexaoImpressora() {
        if (!conexaoAberta) {
            int retorno = ImpressoraDLL.INSTANCE.AbreConexaoImpressora(tipo, modelo, conexao, parametro);
            if (retorno == 0) {
                conexaoAberta = true;
                System.out.println("✅ Conexão aberta com sucesso.");
            } else {
                System.out.println("❌ Erro ao abrir conexão. Código de erro: " + retorno);
            }
        } else {
            System.out.println("⚠️ Conexão já está aberta.");
        }
    }

    // Tenta fechar a conexão
    public static void FechaConexaoImpressora() {
        if (conexaoAberta) {
            int retorno = ImpressoraDLL.INSTANCE.FechaConexaoImpressora();
            if (retorno == 0) {
                conexaoAberta = false;
                System.out.println("✅ Conexão fechada.");
            } else {
                System.err.println("❌ Erro ao fechar conexão. Código: " + retorno);
            }
        } else {
            System.out.println("⚠️ Conexão já estava fechada.");
        }
    }

    // Imprime um texto fixo "Teste de impressao"
    public static void ImpressaoTexto() {
        if (conexaoAberta) {
            // Imprime o texto Teste de impressao
            int retorno = ImpressoraDLL.INSTANCE.ImpressaoTexto("Teste de impressao", 1, 4, 0);

            if (retorno == 0) {
                System.out.println("✅ Impressão de texto realizada com sucesso.");
            } else {
                System.err.println("❌ Erro ao imprimir texto. Código: " + retorno);
            }
        } else {
            System.err.println("❌ Erro: Precisa abrir conexao primeiro.");
        }
    }

    // Faz o corte do papel (corte 2)
    public static void Corte() {
        if (conexaoAberta) {
            int retorno = ImpressoraDLL.INSTANCE.Corte(2);
            if (retorno == 0) {
                System.out.println("✅ Corte realizado com sucesso.");
            } else {
                System.err.println("❌ Erro ao realizar corte. Código: " + retorno);
            }
        } else {
            System.err.println("❌ Erro: Precisa abrir conexao primeiro.");
        }
    }

    // Imprime um QR Code com dados fixos
    public static void ImpressaoQRCode() {
        if (conexaoAberta) {
            String dados = "Teste de impressao";
            // Imprime o QR Code
            int retorno = ImpressoraDLL.INSTANCE.ImpressaoQRCode(dados, 6, 4);

            if (retorno == 0) {
                System.out.println("✅ Impressão de QR Code realizada com sucesso.");
            } else {
                System.err.println("❌ Erro ao imprimir QR Code. Código: " + retorno);
            }
        } else {
            System.err.println("❌ Erro: Precisa abrir conexao primeiro.");
        }
    }

    // Imprime um Código de Barras fixo EAN-13
    public static void ImpressaoCodigoBarras() {
        if (conexaoAberta) {
            String dados = "{A012345678912";
            // Imprime o código de barras tipo 8 é EAN-13
            int retorno = ImpressoraDLL.INSTANCE.ImpressaoCodigoBarras(8, dados, 100, 2, 3);

            if (retorno == 0) {
                System.out.println("✅ Impressão de Cód. Barras realizada com sucesso.");
            } else {
                System.err.println("❌ Erro ao imprimir Cód. Barras. Código: " + retorno);
            }
        } else {
            System.err.println("❌ Erro: Precisa abrir conexao primeiro.");
        }
    }

    // Avança 2 linhas de papel
    public static void AvancaPapel() {
        if (conexaoAberta) {
            int retorno = ImpressoraDLL.INSTANCE.AvancaPapel(2);
            if (retorno == 0) {
                System.out.println("✅ Papel avançado com sucesso.");
            } else {
                System.err.println("❌ Erro ao avançar papel. Código: " + retorno);
            }
        } else {
            System.err.println("❌ Erro: Precisa abrir conexao primeiro.");
        }
    }

    // Abre a gaveta de dinheiro modelo Elgin
    public static void AbreGavetaElgin() {
        if (conexaoAberta) {
            int retorno = ImpressoraDLL.INSTANCE.AbreGavetaElgin();
            if (retorno == 0) {
                System.out.println("✅ Gaveta Elgin acionada.");
            } else {
                System.err.println("❌ Erro ao acionar Gaveta Elgin. Código: " + retorno);
            }
        } else {
            System.err.println("❌ Erro: Precisa abrir conexao primeiro.");
        }
    }

    // Abre a gaveta de dinheiro genérica
    public static void AbreGaveta() {
        if (conexaoAberta) {
            // Parâmetros de tempo e pino
            int retorno = ImpressoraDLL.INSTANCE.AbreGaveta(1, 5, 10);
            if (retorno == 0) {
                System.out.println("✅ Gaveta Genérica acionada.");
            } else {
                System.err.println("❌ Erro ao acionar Gaveta Genérica. Código: " + retorno);
            }
        } else {
            System.err.println("❌ Erro: Precisa abrir conexao primeiro.");
        }
    }

    // Emite um som
    public static void SinalSonoro() {
        if (conexaoAberta) {
            // 4 beeps com tempos 5 e 5
            int retorno = ImpressoraDLL.INSTANCE.SinalSonoro(4, 5, 5);
            if (retorno == 0) {
                System.out.println("✅ Sinal sonoro emitido.");
            } else {
                System.err.println("❌ Erro ao emitir sinal sonoro. Código: " + retorno);
            }
        } else {
            System.err.println("❌ Erro: Precisa abrir conexao primeiro.");
        }
    }

    // Imprime o cupom fiscal SAT a partir de um XML no caminho fixo
    public static void ImprimeXMLSAT() {
        if(conexaoAberta){
            // Caminho fixo do XML
            String dados = "path=C:\\Users\\andressa_accacio\\Downloads\\Java-Aluno EM\\Java-Aluno EM\\Java-Aluno EM\\XMLSAT.xml";

            int retorno = ImpressoraDLL.INSTANCE.ImprimeXMLSAT(dados,0);

            if(retorno == 0){
                System.out.println("XML impresso com sucesso");
            }else{
                System.out.println("Erro. Retorno "+retorno);
            }

        }else{
            System.out.println("Precisa abrir a conexao primeiro");
        }
    }

    // Imprime o cancelamento SAT a partir de um XML no caminho fixo
    public static void ImprimeXMLCancelamentoSAT() {
        if(conexaoAberta){

            // Caminho fixo do XML
            String dados = "path=C:\\Users\\andressa_accacio\\Downloads\\Java-Aluno EM\\Java-Aluno EM\\Java-Aluno EM\\CANC_SAT.xml";
            // Assinatura QR Code
            String assQRCode = "Q5DLkpdRijIRGY6YSSNsTWK1TztHL1vD0V1Jc4spo/CEUqICEb9SFy82ym8EhBRZjbh3btsZhF+sjHqEMR159i4agru9x6KsepK/q0E2e5xlU5cv3m1woYfgHyOkWDNcSdMsS6bBh2Bpq6s89yJ9Q6qh/J8YHi306ce9Tqb/drKvN2XdE5noRSS32TAWuaQEVd7u+TrvXlOQsE3fHR1D5f1saUwQLPSdIv01NF6Ny7jZwjCwv1uNDgGZONJdlTJ6p0ccqnZvuE70aHOI09elpjEO6Cd+orI7XHHrFCwhFhAcbalc+ZfO5b/+vkyAHS6CYVFCDtYR9Hi5qgdk31v23w==";

            int retorno = ImpressoraDLL.INSTANCE.ImprimeXMLCancelamentoSAT(dados, assQRCode, 0);

            if(retorno == 0){
                System.out.println("XML impresso com sucesso");
            }else{
                System.out.println("Erro. Retorno "+retorno);
            }

        }else{
            System.out.println("Precisa abrir a conexao primeiro");
        }
    }

    // Função principal que roda o menu
    public static void main(String[] args) {
        // Loop para o menu
        while (true) {
            // Mostra o menu e o status da conexão
            System.out.println("\n*************************************************");
            System.out.println("**************** MENU IMPRESSORA *******************");
            System.out.println("      Conexão: " + (conexaoAberta ? "ABERTA" : "FECHADA") + "");
            System.out.println("*************************************************\n");

            System.out.println("1  - Configurar Conexao");
            System.out.println("2  - Abrir Conexao");
            System.out.println("-------------------------------------------------");
            System.out.println("3  - Impressao Texto");
            System.out.println("4  - Impressao QR Code");
            System.out.println("5  - Impressao Cod Barras");
            System.out.println("6  - Imprime XML SAT");
            System.out.println("7  - Imprime XML Cancelamento SAT");
            System.out.println("-------------------------------------------------");
            System.out.println("8  - Abrir Gaveta Elgin");
            System.out.println("9  - Abrir Gaveta Genérica");
            System.out.println("10 - Emitir Sinal Sonoro");
            System.out.println("\n0  - Fechar Conexao e Sair");

            String escolha = capturarEntrada("\nDigite a opção desejada: ");

            if (escolha.equals("0")) {
                FechaConexaoImpressora(); // Fecha a conexão
                System.out.println("Programa encerrado.");
                break; // Sai do loop
            }

            // Executa a opção
            switch (escolha) {
                case "1":
                    configurarConexao();
                    break;
                case "2":
                    AbreConexaoImpressora();
                    break;
                case "3":
                    ImpressoraDLL.INSTANCE.LimpaBufferModoPagina(); // Limpa o buffer
                    ImpressaoTexto();
                    ImpressoraDLL.INSTANCE.Corte(4); // Corta o papel
                    break;
                case "4":
                    ImpressaoQRCode();
                    ImpressoraDLL.INSTANCE.Corte(4);
                    break;
                case "5":
                    ImpressaoCodigoBarras();
                    ImpressoraDLL.INSTANCE.Corte(4);
                    break;
                case "6":
                    ImprimeXMLSAT();
                    ImpressoraDLL.INSTANCE.Corte(4);
                    break;
                case "7":
                    ImprimeXMLCancelamentoSAT();
                    ImpressoraDLL.INSTANCE.Corte(4);
                    break;
                case "8":
                    AbreGavetaElgin();
                    break;
                case "9":
                    AbreGaveta();
                    break;
                case "10":
                    SinalSonoro();
                    break;
                default:
                    System.out.println("OPÇÃO INVÁLIDA");
            }
        }

        scanner.close(); // Fecha o Scanner
    }

    // Função não usada para ler arquivo
    private static String lerArquivoComoString(String path) throws IOException {
        FileInputStream fis = new FileInputStream(path);
        byte[] data = fis.readAllBytes();
        fis.close();
        return new String(data, StandardCharsets.UTF_8);
    }
}