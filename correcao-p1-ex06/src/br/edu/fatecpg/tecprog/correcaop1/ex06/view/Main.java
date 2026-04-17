package br.edu.fatecpg.tecprog.correcaop1.ex06.view;

import br.edu.fatecpg.tecprog.correcaop1.ex06.model.Carro;

public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro();

        carro.marca = "Hyundai";
        carro.modelo = "HB20";
        carro.ano = 2000;

        System.out.println(carro.apresentacao());
        }
    }
