/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package apoio;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Home
 */
public class ValidadorCPFTest {

    @Test
    @DisplayName("Caminho feliz: deve aceitar CPF válido com pontuação")
    void deveAceitarCpfValidoComPontuacao() {
        // Arrange
        String cpf = "529.982.247-25";
        // Act
        boolean resultado = ValidadorCPF.isValido(cpf);
        // Assert
        assertTrue(resultado);
    }

    @Test
    @DisplayName("Caminho feliz: deve aceitar CPF válido apenas com números")
    void deveAceitarCpfValidoSemPontuacao() {
        assertTrue(ValidadorCPF.isValido("52998224725"));
    }

    @Test
    @DisplayName("Borda: deve recusar CPF com todos os dígitos iguais")
    void deveRecusarCpfComDigitosRepetidos() {
        assertFalse(ValidadorCPF.isValido("111.111.111-11"));
    }

    @Test
    @DisplayName("Borda: deve recusar CPF com menos de 11 dígitos")
    void deveRecusarCpfCurto() {
        assertFalse(ValidadorCPF.isValido("1234567890"));
    }

    @Test
    @DisplayName("Entrada inválida: deve recusar CPF nulo ou vazio")
    void deveRecusarCpfNuloOuVazio() {
        assertFalse(ValidadorCPF.isValido(null));
        assertFalse(ValidadorCPF.isValido(""));
    }

    @Test
    @DisplayName("Entrada inválida: deve recusar CPF com dígito verificador incorreto")
    void deveRecusarCpfComDigitoInvalido() {
        assertFalse(ValidadorCPF.isValido("529.982.247-20"));
    }

}
