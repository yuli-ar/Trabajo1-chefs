package com.chef.trabajo1.modelos2;

public class ChefJaponesAbstract extends ChefAbstract {
    public ChefJaponesAbstract() {

        super("Chef Japones");
    }


    public String prepararPlato() {
        return nombre + ": Preparando un sushi omakase...\uD83C\uDF63 ";
    }
}
