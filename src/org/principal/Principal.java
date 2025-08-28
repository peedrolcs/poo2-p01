package org.principal;

import org.model.Marca;
import org.model.Modelo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        Modelo mod1 = new Modelo(1, "M3", new Date(),10);
        Modelo mod2 = new Modelo(2, "M5", new Date(), 10);
        List<Modelo> modelos = new ArrayList<>();

        modelos.add(mod1);
        modelos.add(mod2);

        mod1.setId(3);
        mod1.setNome("SVJ");
        mod1.setAnoModelo(new Date());
        mod1.setQtModelo(45);

        System.out.println(mod1.getId());
        System.out.println(mod1.getNome());
        System.out.println(mod1.getAnoModelo());
        System.out.println(mod1.getQtModelo());

        //Marca marc1 = new Marca(1, "BMW", modelos);
        //System.out.println(marc1.toString());
        //System.out.println(mod1.toString());
        //System.out.println(mod2.toString());


    }
}
