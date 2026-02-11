
public class Album {

    String titulo;
    String artista;
    String genero ;
    int ano ;



    public Album (String titulo , String artista , String genero , int ano){
        this.titulo = titulo ;
        this.artista = artista;
        this.genero = genero;
        this.ano = ano;



    }

    public void mostrar (){
        System.out.println("---------------------");
        System.out.println("Nombre  :" + this.titulo);
        System.out.println("Genero : " + this.artista);
        System.out.println("Años  : "+ this.genero);
        System.out.println("Duracion :" + this.ano);
        System.out.println("---------------------");



    }

    }
