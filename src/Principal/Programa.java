package Principal;

import Modelos.Audi;
import Modelos.Bmw;
import Modelos.Mercedes;

public class Programa {
    public static void main(String[] args) {
        Audi audi = new Audi();

        audi.setNome("A3");
        audi.setPrecoAno1(216.822);
        audi.setPrecoAno2(222.662);
        audi.setPrecoAno3(260.984);

        Bmw bmw = new Bmw();

        bmw.setNome("I320");
        bmw.setPrecoAno1(246.625);
        bmw.setPrecoAno2(270.642);
        bmw.setPrecoAno3(314.850);

        Mercedes mercedes = new Mercedes();

        mercedes.setNome("GLA");
        mercedes.setPrecoAno1(274.220);
        mercedes.setPrecoAno2(295.034);
        mercedes.setPrecoAno3(300.155);

        audi.exibir();
        audi.maiorPreco();
        audi.menorPreco();


        bmw.exibir();
        bmw.maiorPreco();
        bmw.menorPreco();

        mercedes.exibir();
        mercedes.maiorPreco();
        mercedes.menorPreco();



    }
}
