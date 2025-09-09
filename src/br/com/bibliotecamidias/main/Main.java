package br.com.bibliotecamidias.main;
import br.com.bibliotecamidias.midia.Filme;
import br.com.bibliotecamidias.midia.Livro;
import br.com.bibliotecamidias.midia.Midia;
import br.com.bibliotecamidias.utils.Teclado;

import java.util.Objects;

public class Main{
    public static void main(String[] args){
        Midia[] midias = new Midia[100];
        int escolha;
        do{
            escolha = Teclado.LerInteiro("Digite\n1 para cadastrar uma midia\n2 para alterar dados de uma midia\n3 para excluir uma midia\n4 para consultar todas as midias\n5 para consultar quantas midias foram cadastradas\n0 para sair");
            switch(escolha){
                case 1:
                    cadastro(midias);
                    break;
                case 2:
                    alterar(midias);
                    break;
                case 3:
                    excluir(midias);
                    break;
                case 4:
                    consultar(midias);
                    break;
                case 5:
                    listagem(midias);
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Escolha invalida");
                    break;
            }
        }while(escolha != 0);
    }
    public static void cadastro(Midia[] midias){
        int escolha;
        do{
            escolha = Teclado.LerInteiro("Digite\n1- Para cadastrar um Livro\n2- Para cadastrar um Filme\n0- Para retornar ao menu");
            switch(escolha){
                case 1:
                    for(int i = 0; i < midias.length; i++){
                        if(midias[i] == null){
                            String titulo = Teclado.LerString("Digite o nome do livro");
                            String autor = Teclado.LerString("Digite o autor do livro");
                            int ano = Teclado.LerInteiro("Digite o ano de publicação");
                            int paginas = Teclado.LerInteiro("Digite o número de página");
                            midias[i] = new Livro(titulo, autor, ano, paginas);
                            break;
                        }
                    }
                    break;
                case 2:
                    for(int i = 0; i < midias.length; i++){
                        if(midias[i] == null){
                            String titulo = Teclado.LerString("Digite o nome do filme");
                            String autor = Teclado.LerString("Digite o diretor do filme");
                            int ano = Teclado.LerInteiro("Digite o ano de publicação");
                            int minutos = Teclado.LerInteiro("Digite a minutagem do filme");
                            midias[i] = new Filme(titulo, autor, ano, minutos);
                            break;
                        }
                    }
                    break;
                case 0:
                    System.out.println("Retornando ao menu...");
                    break;
                default:
                    System.out.println("Escolha inválida");
                    break;
            }
        }while(escolha != 0);
    }
    public static void alterar(Midia[] midias){
        int escolha;
        int verifica = 0;
        for(int i = 0; i < midias.length; i++){
            if(midias[i] == null){
                verifica++;
            }
        }if(verifica == midias.length){System.out.println("Nenhuma midia cadastrada, retornando ao menu");return;}
        do{
            escolha = Teclado.LerInteiro("Digite\n1- Para alterar um Livro\n2- Para alterar um Filme\n0- para sair");
            switch(escolha){
                case 1:
                    String tituloL = Teclado.LerString("Digite o nome do livro");
                    for(int i = 0; i < midias.length; i++){
                        if(midias[i] instanceof Livro && Objects.equals(tituloL, midias[i].getTitulo())){
                            midias[i].setTitulo(Teclado.LerString("Digite o novo nome do livro"));
                            midias[i].setAutor(Teclado.LerString("Digite o novo nome do autor"));
                            midias[i].setAno(Teclado.LerInteiro("Digite o novo ano de publicação"));
                            Livro livro = (Livro) midias[i];
                            livro.setPaginas(Teclado.LerInteiro("Digite o novo número de páginas "));
                            return;
                        }
                    }
                    System.out.println("Não foi encontrado nenhum livro com esse nome");
                    break;
                case 2:
                    String tituloF = Teclado.LerString("Digite o nome do filme");
                    for(int i = 0; i < midias.length; i++){
                        if(midias[i] instanceof Filme && Objects.equals(tituloF, midias[i].getTitulo())){
                            midias[i].setTitulo(Teclado.LerString("Digite o novo nome do filme"));
                            midias[i].setAutor(Teclado.LerString("Digiet o novo nome do diretor do filme"));
                            midias[i].setAno(Teclado.LerInteiro("Digite o novo ano de publicação do filme"));
                            Filme filme = (Filme) midias[i];
                            filme.setMinutos(Teclado.LerInteiro("Digite a nova minutagem do filme"));
                            return;
                        }
                    }
                    System.out.println("Não foi encontrado nenhum filme com esse nome");
                    break;
                case 0:
                    System.out.println("Retornando ao menu");
                    break;
                default:
                    System.out.println("Escolha inválida");
                    break;
            }
        }while(escolha != 0);
    }
    public static void excluir(Midia[] midias){
        int escolha;
        int verifica = 0;
        for(int i = 0; i < midias.length; i++){
            if(midias[i] == null){
                verifica++;
            }
        }if(verifica == midias.length){System.out.println("Nenhuma midia cadastrada, retornando ao menu");return;}
        do{
            escolha = Teclado.LerInteiro("Digite\n1- Para excluir um Livro\n2- Para excluir um Filme\n0- Para sair");
            switch(escolha){
                case 1:
                    String tituloL = Teclado.LerString("Digite o titulo do livro");
                    for(int i = 0; i < midias.length; i++){
                        if(midias[i] instanceof Livro && Objects.equals(tituloL, midias[i].getTitulo())){
                            midias[i] = null;
                            return;
                        }
                    }
                    System.out.println("Não foi encontrado um livro com este nome");
                    break;
                case 2:
                    String tituloF = Teclado.LerString("Digite o titulo do filme");
                    for(int i = 0; i < midias.length; i++){
                        if(midias[i] instanceof Filme && Objects.equals(tituloF, midias[i].getTitulo())){
                            midias[i] = null;
                            return;
                        }
                    }
                    System.out.println("Não foi encontrado um filme com este nome");
                    break;
                case 0:
                    System.out.println("Retornando ao menu");
                    break;
                default:
                    System.out.println("Escolha inválida");
                    break;
            }
        }while(escolha != 0);
    }
    public static void consultar(Midia[] midias){
        int verifica = 0;
        for(int i = 0; i < midias.length; i++){
            if(midias[i] == null){
                verifica++;
            }
        }if(verifica == midias.length){System.out.println("Nenhuma midia cadastrada, retornando ao menu");return;}
        String nome = Teclado.LerString("Digite o nome da midia que deseja consultar");
        for (int i = 0; i < midias.length; i++){
            if(midias[i] instanceof Filme && Objects.equals(nome, midias[i].getTitulo())){
                    System.out.println("Tipo: Filme");
                    System.out.println("Nome: " + midias[i].getTitulo());
                    System.out.println("Diretor: " + midias[i].getAutor());
                    System.out.println("Ano de publicação: " + midias[i].getAno());
                    System.out.println("Minutagem: " + ((Filme) midias[i]).getMinutos());

            }
            if(midias[i] instanceof Livro && Objects.equals(nome, midias[i].getTitulo())){
                System.out.println("Tipo: Livro");
                System.out.println("Nome: " + midias[i].getTitulo());
                System.out.println("Autor: " + midias[i].getAutor());
                System.out.println("Ano de publicação: " + midias[i].getAno());
                System.out.println("Páginas: " + ((Livro) midias[i]).getPaginas());
            }
        }
    }
    public static void listagem(Midia[] midias){
        int verifica = 0;
        for(int i = 0; i < midias.length; i++){
            if(midias[i] == null){
                verifica++;
            }
        }if(verifica == midias.length){System.out.println("Nenhuma midia cadastrada, retornando ao menu");return;}
        for (int i = 0; i < midias.length; i++){
            if(midias[i] instanceof Filme){
                System.out.println("Tipo: Filme");
                System.out.println("Nome: " + midias[i].getTitulo());
                System.out.println("Diretor: " + midias[i].getAutor());
                System.out.println("Ano de publicação: " + midias[i].getAno());
                System.out.println("Minutagem: " + ((Filme) midias[i]).getMinutos() + "\n");
            }
            if(midias[i] instanceof Livro){
                System.out.println("Tipo: Livro");
                System.out.println("Nome: " + midias[i].getTitulo());
                System.out.println("Autor: " + midias[i].getAutor());
                System.out.println("Ano de publicação: " + midias[i].getAno());
                System.out.println("Páginas: " + ((Livro) midias[i]).getPaginas() + "\n");
            }
        }
    }
}
