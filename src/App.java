public class App {
    public static void main(String[] args) throws Exception {
        
        Carro carro1 = new Carro();
        carro1.marca = "Toyota";
        carro1.modelo = "Corolla";

        System.out.println("Marca: " + carro1.marca);
        System.out.println("Modelo: " + carro1.modelo);

        carro1.ligar();
        carro1.acelerar();
        carro1.frear();
        carro1.desligar();
    }
}
