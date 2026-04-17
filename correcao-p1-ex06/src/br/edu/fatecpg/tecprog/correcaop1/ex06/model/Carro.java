package br.edu.fatecpg.tecprog.correcaop1.ex06.model;
public class Carro {
    public String marca;
    public String modelo;
    public int ano;

    public String apresentacao(){
        return """
               Marca: %s
               Modelo: %s
               Ano: %d                
               """.formatted(this.marca, this.modelo, this.ano);
    }

}
