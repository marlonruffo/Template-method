package padroescomportamentais.templatemethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MedicamentoTest {

    @Test
    void deveAutorizarVendaMedicamentoNaoControlado() {
        Medicamento dipirona = new MedicamentoNaoControlado("Dipirona", 10);
        assertEquals("Venda autorizada: Dipirona", dipirona.processarVenda(false));
    }

    @Test
    void deveNegarVendaMedicamentoControladoSemReceita() {
        Medicamento rivotril = new MedicamentoControlado("Rivotril", 5);
        assertEquals("Venda negada: Requisitos não atendidos.", rivotril.processarVenda(false));
    }

    @Test
    void deveAutorizarVendaMedicamentoControladoComReceita() {
        Medicamento rivotril = new MedicamentoControlado("Rivotril", 5);
        assertEquals("Venda autorizada: Rivotril", rivotril.processarVenda(true));
    }

    @Test
    void deveNegarVendaSemEstoque() {
        Medicamento paracetamol = new MedicamentoNaoControlado("Paracetamol", 0);
        assertEquals("Venda negada: Sem estoque.", paracetamol.processarVenda(false));
    }

    @Test
    void deveRetornarInformacoesMedicamentoControlado() {
        Medicamento med = new MedicamentoControlado("Morfina", 3);
        assertEquals(
                "MedicamentoControlado { nome='Morfina', estoque=3 }",
                med.getInfo()
        );
    }
}