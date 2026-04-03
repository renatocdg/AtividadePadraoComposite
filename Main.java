package PadraoComposite;

public class Main {

    public static void main(String[] args) {

        // Produtos
        ItemLoja mouse = new Produto("Mouse", 80);
        ItemLoja teclado = new Produto("Teclado", 150);
        ItemLoja monitor = new Produto("Monitor", 900);
        ItemLoja mousepad = new Produto("Mousepad", 40);

        // Kit Periféricos
        Kit kitPerifericos = new Kit("Kit Periféricos");
        kitPerifericos.adicionar(mouse);
        kitPerifericos.adicionar(teclado);
        kitPerifericos.adicionar(mousepad);

        // Kit Setup
        Kit kitSetup = new Kit("Kit Setup");
        kitSetup.adicionar(monitor);
        kitSetup.adicionar(kitPerifericos);

        // Exibir estrutura
        kitSetup.exibir("");
    }
}
