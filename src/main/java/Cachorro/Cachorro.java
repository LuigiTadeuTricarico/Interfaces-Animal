package Cachorro;

import Animal.Animal;

public class Cachorro implements Animal {
    String nome;

    public Cachorro(String nome) {
        this.nome = nome;
    }

    @Override
    public void produzirSom() {
        System.out.println("Latir");
    }

    @Override
    public void mover() {
        System.out.println("Andar");
    }
}