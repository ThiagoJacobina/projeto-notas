package br.edu.ifpi;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ResultadoAlunoTest {

    private final ResultadoAluno aluno = new ResultadoAluno();

    @Test
    void deveAprovarNotaOito() {
        String resultado = aluno.classificar(8.0);
        assertEquals("Aprovado", resultado);
    }

    @Test
    void deveReprovarNotaSeis() {
        String resultado = aluno.classificar(6.0);
        assertEquals("Reprovado", resultado);
    }

    @Test
    void deveAprovarNotaSeteLimite() {
        String resultado = aluno.classificar(7.0);
        assertEquals("Aprovado", resultado);
    }


    // calcularMedia

    @Test
    void deveCalcularMediaNotasIguais() {
        assertEquals(8.0, aluno.calcularMedia(8.0, 8.0), 0.001);
    }

    @Test
    void deveCalcularMediaNotasDiferentes() {
        assertEquals(7.0, aluno.calcularMedia(6.0, 8.0), 0.001);
    }

    @Test
    void deveCalcularMediaNotasDecimais() {
        assertEquals(7.75, aluno.calcularMedia(7.5, 8.0), 0.001);
    }

    @Test
    void deveCalcularMediaExtremosValidos() {
        assertEquals(5.0, aluno.calcularMedia(0.0, 10.0), 0.001);
    }


    // classificarDesempenho (Equivalência e Limites)

    @Test
    void deveClassificarDesempenhoPorEquivalencia() {
        assertEquals("Insuficiente", aluno.classificarDesempenho(3.0));
        assertEquals("Regular", aluno.classificarDesempenho(6.0));
        assertEquals("Bom", aluno.classificarDesempenho(8.0));
        assertEquals("Excelente", aluno.classificarDesempenho(9.5));
    }

    @Test
    void deveClassificarDesempenhoNosValoresLimite() {
        // Fronteira 5.0
        assertEquals("Insuficiente", aluno.classificarDesempenho(4.9));
        assertEquals("Regular", aluno.classificarDesempenho(5.0));

        // Fronteira 7.0
        assertEquals("Regular", aluno.classificarDesempenho(6.9));
        assertEquals("Bom", aluno.classificarDesempenho(7.0));

        // Fronteira 9.0
        assertEquals("Bom", aluno.classificarDesempenho(8.9));
        assertEquals("Excelente", aluno.classificarDesempenho(9.0));
    }


    // verificarAprovacao (Tabela de Decisão R1 a R8)

    @Test
    void deveVerificarAprovacaoTabelaDecisao() {
        // R1: V, V, V -> true
        assertTrue(aluno.verificarAprovacao(8.0, 80.0, true));

        // R2: V, V, F -> false
        assertFalse(aluno.verificarAprovacao(8.0, 80.0, false));

        // R3: V, F, V -> false
        assertFalse(aluno.verificarAprovacao(8.0, 70.0, true));

        // R4: V, F, F -> false
        assertFalse(aluno.verificarAprovacao(8.0, 70.0, false));

        // R5: F, V, V -> false
        assertFalse(aluno.verificarAprovacao(6.0, 80.0, true));

        // R6: F, V, F -> false
        assertFalse(aluno.verificarAprovacao(6.0, 80.0, false));

        // R7: F, F, V -> false
        assertFalse(aluno.verificarAprovacao(6.0, 70.0, true));

        // R8: F, F, F -> false
        assertFalse(aluno.verificarAprovacao(6.0, 70.0, false));
    }
}