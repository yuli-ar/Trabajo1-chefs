package com.chef.trabajo1.modelos2;

public class ChefPasteleroAbstract extends ChefAbstract{
    public ChefPasteleroAbstract() {

        super("Chef Pastelero");
    }

    public String prepararPlato() {
        return nombre  + ":  Horneando un delicioso pastel para ti...\"\uD83C\uDF82 ";
    }
}
