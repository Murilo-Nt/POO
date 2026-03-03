public class TesteCelular {

    public static void main(String[] args) {
        // Instância do objeto com valores específicos
        Celular c1 = new Celular("iPhone", 12, 6.1);

        // Exibe o estado atual do objeto
        System.out.println(c1);

        // Verifica a condição de bateria
        System.out.println("Necessita carga: " + c1.precisaCarregar());
        
        // Atualiza o valor da bateria via setter
        c1.setBateria(100);
        System.out.println("Carga atualizada: " + c1.getBateria() + "%");
    }
}