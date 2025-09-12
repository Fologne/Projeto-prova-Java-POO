package br.com.bibliotecamidias.midia;

public class Midia{
    protected String titulo;
    protected String autor;
    protected int ano;
    private static int numeroMidias;
    //constructor
    public Midia(String titulo, String autor, int ano){
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        numeroMidias++;
    }
    //setters
    public void setTitulo(String titulo){this.titulo = titulo;}
    public void setAutor(String autor){this.autor = autor;}
    public void setAno(int ano){this.ano = ano;}
    //getters
    public String getTitulo(){return titulo;}
    public String getAutor(){return autor;}
    public int getAno(){return ano;}
    public static int getNumeroMidias(){return numeroMidias;}
    //metodos
    public void exibir(){
        System.out.println("Titulo: " + titulo + "\nAutor: " + autor + "\nAno de publicação: " + ano);
    }

}
