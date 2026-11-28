package revisado;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Classe responsável por consultar quantidades de produtos
 * em estoque e registrar suas movimentações em arquivos.
 */
public class EstoqueArquivo {

    /**
     * Armazena o código do produto da última movimentação registrada dentro do sistema.
     */
    private String ultimaMovimentacao = "";

    /**
     * Consulta a quantidade disponível de um produto no estoque.
     *
     * @param codigo código do produto que será consultado
     * @return quantidade disponível do produto ou zero caso o produto não seja encontrado no sistema
     * @throws IllegalArgumentException caso o código seja nulo
     */
    public int consultarQuantidade(String codigo) {

    	//Verificação se o codigo procurado é nulo
        if (codigo == null) {
            throw new IllegalArgumentException(
                    "O código do produto não pode ser nulo.");
        }

        int quantidade = 0;

        try (BufferedReader leitor = new BufferedReader(
                new FileReader("estoque.csv"))) {

            String linha;

            while ((linha = leitor.readLine()) != null) {

                String[] colunas = linha.split(";");

                if (colunas.length < 2) {
                    continue;
                }

                if (colunas[0].equals(codigo)) {

                    quantidade = Integer.parseInt(colunas[1]);
                    break;
                }
            }

        } 
        /**
         * Tratamento de erro e notificação para o usuário alertando o mesmo sobre o problema encontrado.
         */	
        catch (IOException e) {

            System.err.println(
                    "Erro ao ler o arquivo de estoque: "
                    + e.getMessage());

        }

        return quantidade;
    }

    /**
     * Registra a saída de um produto no arquivo de movimentações.
     *
     * @param codigo código do produto que será retirado
     * @param quantidade quantidade de unidades que serão retiradas
     * @return true caso a movimentação seja registrada;
     *         false caso não haja quantidade disponível
     *         ou ocorra uma falha na gravação
     * @throws IllegalArgumentException caso o código seja nulo
     */
    public boolean registrarSaida(String codigo, int quantidade) {

    	//Verificação se o codigo procurado é nulo
        if (codigo == null) {
            throw new IllegalArgumentException(
                    "O código do produto não pode ser nulo.");
        }

        int disponivel = consultarQuantidade(codigo);

        if (quantidade <= disponivel && quantidade > 0) {

            try (FileWriter escrita = new FileWriter(
                    "movimentacao.txt", true)) {

                escrita.write(codigo + ";" + quantidade + "\n");

                ultimaMovimentacao = codigo;

                return true;

            } catch (IOException e) {

                System.err.println(
                        "Erro ao registrar movimentação: "
                        + e.getMessage());
            }
        }

        return false;
    }

    /**
     * Retorna o código do produto da última movimentação registrada.
     *
     * @return código do último produto movimentado ou uma string
     *         vazia caso nenhuma movimentação tenha sido registrada
     */
    public String getUltimaMovimentacao() {
        return ultimaMovimentacao;
    }

}
