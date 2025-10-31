package atividadesimplesheranca;

public class Main {
    static void main() {

        Cachorro cachorro = new Cachorro("Thor");
        Gato gato = new Gato("Kiara");


        System.out.println("Nome: " +  cachorro.getNome());
        cachorro.emitirSom();

        System.out.println("Nome: " +  gato.getNome());
        gato.emitirSom();
    }
}
