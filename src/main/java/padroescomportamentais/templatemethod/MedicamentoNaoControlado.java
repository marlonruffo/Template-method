package padroescomportamentais.templatemethod;

public class MedicamentoNaoControlado extends Medicamento {

    public MedicamentoNaoControlado(String nome, int quantidadeEstoque) {
        super(nome, false, quantidadeEstoque);
    }

    @Override
    protected boolean validarRequisitos(boolean possuiReceita) {
        return true;
    }

    @Override
    public String getTipo() {
        return "MedicamentoNaoControlado";
    }
}
