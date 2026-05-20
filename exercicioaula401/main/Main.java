package exercicioaula401.main;
import exercicioaula401.models.Produto;

public class Main {

    public static void main(String[] args) {
        Produto p1 = new Produto("Tesoura", 35.00);
        Produto p2 = new Produto("Bola", 50.00);
        p1.exibir();
        p2.exibir();
    }
}
