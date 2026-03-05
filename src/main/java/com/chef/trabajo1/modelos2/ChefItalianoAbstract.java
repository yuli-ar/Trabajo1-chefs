package com.chef.trabajo1.modelos2;

public class ChefItalianoAbstract extends ChefAbstract {
    public ChefItalianoAbstract() {

        super("Chef Italiano");
    }


    public String prepararPlato() {

        return nombre + ":  Elaborando una pasta fresca...\uD83C\uDF5D ";
    }
}