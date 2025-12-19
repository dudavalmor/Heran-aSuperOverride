public abstract class Produto {

    private String nome;
    private double preco;


    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public double calculoTotal(int quantidade){
        return quantidade*preco;
    }

    @Override
    public String toString() {
        return nome + " - R$ " + preco;
    }
}
