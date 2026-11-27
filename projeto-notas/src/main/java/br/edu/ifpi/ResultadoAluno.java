package br.edu.ifpi;

public class ResultadoAluno {

    // Método original da aula anterior (preservado)
    public String classificar(double nota) {
        if (nota >= 7.0) {
            return "Aprovado";
        }
        return "Reprovado";
    }

    // Desafio 01: Cálculo da média de duas avaliações

    public double calcularMedia(double nota1, double nota2) {
        return (nota1 + nota2) / 2.0;
    }

    // Desafio 02: Classificação de desempenho por faixas
    public String classificarDesempenho(double media) {
        if (media < 5.0) {
            return "Insuficiente";
        } else if (media < 7.0) {
            return "Regular";
        } else if (media < 9.0) {
            return "Bom";
        } else {
            return "Excelente";
        }
    }

    // Desafio 03: Verificação de aprovação acadêmica (Tabela de Decisão)

    public boolean verificarAprovacao(double media, double frequencia, boolean atividadesEntregues) {
        return media >= 7.0 && frequencia >= 75.0 && atividadesEntregues;
    }
}