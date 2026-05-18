package br.com.jessica.service;

import br.com.jessica.model.Pessoa;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PessoaService {

    // Transforma a lista de Strings cruas em uma lista de objetos Pessoa
    public List<Pessoa> converterDados(List<String> dadosCrus) {
        List<Pessoa> pessoas = new ArrayList<>();
        
        for (String linha : dadosCrus) {
            // Usando if/else para garantir que a linha possui a vírgula separadora
            if (linha.contains(",")) {
                String[] partes = linha.split(",");
                pessoas.add(new Pessoa(partes[0], partes[1]));
            } else {
                System.out.println("⚠️ Linha inválida pulada (Formato correto: Nome, Sexo): " + linha);
            }
        }
        return pessoas;
    }

    // Filtra apenas as mulheres utilizando Expressões Lambda e Streams
    public List<Pessoa> filtrarMulheres(List<Pessoa> todasAsPessoas) {
        return todasAsPessoas.stream()
                .filter(pessoa -> {
                    // Utilizando lógica if/else dentro da expressão lambda conforme solicitado
                    if (pessoa.getSexo().equalsIgnoreCase("feminino") || pessoa.getSexo().equalsIgnoreCase("f")) {
                        return true;
                    } else {
                        return false;
                    }
                })
                .collect(Collectors.toList());
    }
}