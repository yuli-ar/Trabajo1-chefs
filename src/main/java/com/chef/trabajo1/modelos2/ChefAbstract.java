package com.chef.trabajo1.modelos2;

    public abstract class ChefAbstract {
        protected String nombre;

        public ChefAbstract(String nombre) {

            this.nombre = nombre;
        }

        public abstract String prepararPlato();
    }

