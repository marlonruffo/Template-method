package padroescomportamentais.templatemethod;

public class MedicamentoControlado extends Medicamento {

    public MedicamentoControlado(String nome, int quantidadeEstoque) {
        super(nome, true, quantidadeEstoque);
    }

    @Override
    protected boolean validarRequisitos(boolean possuiReceita) {
        return possuiReceita;
    }

    @Override
    public String getTipo() {
        return "MedicamentoControlado";
    }
}
