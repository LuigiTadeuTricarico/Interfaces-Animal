package Principal;

import Ave.Ave;
import Cachorro.Cachorro;

public class Principal {
    public static void main(String[] args) {
        Ave ave = new Ave("Papagaio");
        Cachorro cachorro = new Cachorro("Rex");

        ave.produzirSom();
        ave.mover();

        cachorro.produzirSom();
        cachorro.mover();
    }
}