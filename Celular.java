public class Celular {

    // Atributos da classe
    private String marca;
    private int bateria;
    private double tamanhoTela;

    // Construtor sem argumentos
    public Celular() {
    }

    // Construtor com inicialização de dados
    public Celular(String marca, int bateria, double tamanhoTela) {
        this.marca = marca;
        this.bateria = bateria;
        this.tamanhoTela = tamanhoTela;
    }

    // Retorna true se a bateria estiver abaixo de 15%
    public boolean precisaCarregar() {
        return bateria < 15;
    }

    // Métodos de acesso (Getters e Setters)
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public int getBateria() { return bateria; }
    public void setBateria(int bateria) { this.bateria = bateria; }

    public double getTamanhoTela() { return tamanhoTela; }
    public void setTamanhoTela(double tamanhoTela) { this.tamanhoTela = tamanhoTela; }

    // Retorna os dados do objeto formatados
    @Override
    public String toString() {
        return "Celular [Marca: " + marca + ", Bateria: " + bateria + "%, Tela: " + tamanhoTela + "]";
    }
}