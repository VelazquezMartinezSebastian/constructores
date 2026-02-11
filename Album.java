
public class Album {

    String titulo = "x";
    String artista = "x";
    String genero = "x";
    double ano = 0;



    public Album (String titulo , String artista , String genero , int ano){
        this.titulo = titulo ;
        this.artista = artista;
        this.genero = genero;
        this.ano = ano;



    }

    public void mostrar (){
        System.out.println("---------------------");
        System.out.println("Nombre  :" + this.titulo);
        System.out.println("Artista: " + this.artista);
        System.out.println("Generp : "+ this.genero);
        System.out.println("Año :" + this.ano);
        System.out.println("---------------------");



    }

    }
