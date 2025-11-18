package padroescomportamentais.templatemethod;

public abstract class Medicamento {

    protected String nome;
    protected boolean receitaMedicaObrigatoria;
    protected int quantidadeEstoque;

    public Medicamento(String nome, boolean receitaMedicaObrigatoria, int quantidadeEstoque) {
        this.nome = nome;
        this.receitaMedicaObrigatoria = receitaMedicaObrigatoria;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public final String processarVenda(boolean possuiReceita) {
        if (!verificarEstoque()) {
            return "Venda negada: Sem estoque.";
        }

        if (!validarRequisitos(possuiReceita)) {
            return "Venda negada: Requisitos não atendidos.";
        }

        return "Venda autorizada: " + nome;
    }

    private boolean verificarEstoque() {
        return quantidadeEstoque > 0;
    }

    protected abstract boolean validarRequisitos(boolean possuiReceita);

    public String getInfo() {
        return getTipo() + " { " +
                "nome='" + nome + '\'' +
                ", estoque=" + quantidadeEstoque +
                " }";
    }

    public String getTipo() {
        return "Medicamento";
    }
}
