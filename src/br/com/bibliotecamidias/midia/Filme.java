package br.com.bibliotecamidias.midia;

public class Filme extends Midia{
    private int minutos;
    //constructor
    public Filme(String titulo, String autor, int ano, int minutos){
        super(titulo, autor, ano);
        this.minutos = minutos;
    }
    //setters
    public void setMinutos(int minutos){this.minutos = minutos;}
    //getters
    public int getMinutos(){return minutos;}
    //methods
    @Override
    public void exibir(){
        System.out.println("Tipo: Filme\nTitulo: " + titulo + "\nDiretor: " + autor + "\nAno de publicação: " + ano + "\nDuração: " + minutos);
    }
}
