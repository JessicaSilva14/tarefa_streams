package br.com.jessica;

import br.com.jessica.model.Pessoa;
import br.com.jessica.service.PessoaService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PessoaService service = new PessoaService();
        List<String> entradas = new ArrayList<>();

        System.out.println("=== Cadastro de Pessoas ===");
        System.out.println("Digite o Nome e o Sexo separados por vírgula (Ex: Maria, Feminino).");
        System.out.println("Digite 'sair' para encerrar e processar.\n");

        while (true) {
            System.out.print("Digite os dados: ");
            String entrada = scanner.nextLine();

            if (entrada.equalsIgnoreCase("sair")) {
                break;
            }
            entradas.add(entrada);
        }

        // Processamento
        List<Pessoa> todasPessoas = service.converterDados(entradas);
        List<Pessoa> apenasMulheres = service.filtrarMulheres(todasPessoas);

        // Saída no console
        System.out.println("\n=== Lista de Mulheres Filtrada (Via Lambda/Streams) ===");
        if (apenasMulheres.isEmpty()) {
            System.out.println("Nenhuma mulher foi encontrada na lista.");
        } else {
            // Usando Lambda para imprimir cada elemento da nova lista
            apenasMulheres.forEach(mulher -> System.out.println(mulher));
        }

        scanner.close();
    }
}