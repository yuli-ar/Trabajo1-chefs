package com.chef.trabajo1.controladores;

import com.chef.trabajo1.modelos1.Chef;
import com.chef.trabajo1.modelos1.ChefPastelero;
import com.chef.trabajo1.modelos1.ChefItaliano;
import com.chef.trabajo1.modelos1.ChefJapones;
import com.chef.trabajo1.modelos2.ChefAbstract;
import com.chef.trabajo1.modelos2.ChefPasteleroAbstract;
import com.chef.trabajo1.modelos2.ChefItalianoAbstract;
import com.chef.trabajo1.modelos2.ChefJaponesAbstract;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;



@RestController
public class Controlador1 {

    @GetMapping("/modelos1")
    public String moledos1() {

        List<Chef> chefs = new ArrayList<>();
        chefs.add(new ChefPastelero());
        chefs.add(new ChefItaliano());
        chefs.add(new ChefJapones());

        StringBuilder resultado = new StringBuilder();
        resultado.append("<h1> -- CHEFS DEL MUNDO -- </h1>");
        for (Chef chef : chefs) {
            resultado.append(chef.prepararPlato()).append("<br><br>");
        }
        return resultado.toString();
    }

    @GetMapping("/modelos2")
    public String modelos2() {
        List<ChefAbstract> chefs = new ArrayList<>();
        chefs.add(new ChefPasteleroAbstract());
        chefs.add(new ChefItalianoAbstract());
        chefs.add(new ChefJaponesAbstract());

        StringBuilder resultado = new StringBuilder();
        resultado.append("<h1> *** CHEFS *** </h1>");
        for (ChefAbstract chef : chefs) {
            resultado.append(chef.prepararPlato()).append("<br><br>");
        }
        return resultado.toString();
    }

}

