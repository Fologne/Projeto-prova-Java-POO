package br.com.bibliotecamidias.midia;

public class Livro extends Midia{
    private int paginas;
    //constructor
    public Livro(String titulo, String autor, int ano, int paginas){
        super(titulo, autor, ano);
        this.paginas = paginas;
    }
    //setters
    public void setPaginas(int paginas){this.paginas = paginas;}
    //getters
    public int getPaginas(){return paginas;}
    //metodos
    @Override
    public void exibir(){
        System.out.println("Tipo: Livro\nTitulo: " + titulo + "\nAutor: " + autor + "\nAno de publicação: " + ano + "\nNumero de paginas: " + paginas);
    }
}
