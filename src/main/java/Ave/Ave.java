package Ave;

import Animal.Animal;

public class Ave implements Animal {
    String nome;

    public Ave(String nome) {
        this.nome = nome;
    }

    @Override
    public void produzirSom() {
        System.out.println("Cantar");
    }

    @Override
    public void mover() {
        System.out.println("Voar");
    }
}