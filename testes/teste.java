package revisado;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class teste {

    private static int aprovados = 0;
    private static int falharam = 0;

    public static void main(String[] args) throws IOException {

        EstoqueArquivo estoque = new EstoqueArquivo();

        // CT01: Produto encontrado
        prepararEstoque("001;10\n002;5\n");

        verificar(
            "CT01 - Produto encontrado",
            estoque.consultarQuantidade("001") == 10
        );

        // CT02: Produto inexistente
        verificar(
            "CT02 - Produto inexistente",
            estoque.consultarQuantidade("999") == 0
        );

        // CT03: Arquivo de estoque vazio
        prepararEstoque("");

        verificar(
            "CT03 - Estoque vazio",
            estoque.consultarQuantidade("001") == 0
        );

        // CT04: Produto encontrado depois de outra linha
        prepararEstoque("002;5\n001;10\n");

        verificar(
            "CT04 - Produto na segunda linha",
            estoque.consultarQuantidade("001") == 10
        );

        // CT05: Código nulo
        try {
            estoque.consultarQuantidade(null);

            verificar("CT05 - Código nulo", false);

        } catch (IllegalArgumentException e) {
            verificar("CT05 - Código nulo", true);
        }

        // CT06: Saída com quantidade disponível
        prepararEstoque("001;10\n");

        Files.deleteIfExists(Path.of("movimentacao.txt"));

        boolean resultado = estoque.registrarSaida("001", 3);

        verificar(
            "CT06 - Saída válida",
            resultado
                && Files.readString(Path.of("movimentacao.txt"))
                    .contains("001;3")
        );

        // CT07: Saída maior que o estoque
        prepararEstoque("001;10\n");

        verificar(
            "CT07 - Estoque insuficiente",
            !estoque.registrarSaida("001", 11)
        );

        // CT08: Quantidade zero
        prepararEstoque("001;10\n");

        verificar(
            "CT08 - Quantidade zero",
            !estoque.registrarSaida("001", 0)
        );

        // CT09: Quantidade negativa
        prepararEstoque("001;10\n");

        verificar(
            "CT09 - Quantidade negativa",
            !estoque.registrarSaida("001", -2)
        );

        System.out.println("\nResumo dos testes:");
        System.out.println("Aprovados: " + aprovados);
        System.out.println("Falharam: " + falharam);
    }

    private static void prepararEstoque(String conteudo)
            throws IOException {

        Files.writeString(
            Path.of("estoque.csv"),
            conteudo
        );
    }

    private static void verificar(
            String nome,
            boolean resultado) {

        if (resultado) {
            System.out.println("[PASSOU] " + nome);
            aprovados++;
        } else {
            System.out.println("[FALHOU] " + nome);
            falharam++;
        }
    }
}
