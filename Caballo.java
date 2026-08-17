public class Caballo extends MascotaVirtual{
    public Caballo (String nombreElegido){
        super (nombreElegido);
    }

    @Override
    public void hacerSonido(){
        System.out.println(nombre + " dice :¡Hiiiiiii!");
    }
 @Override
    public void dibujar(){
        System.out.println(Colores.CAFE);
        System.out.println(" ;';;;,,_____ ");
        System.out.println(" |/~~( ,  (  )~;");
        System.out.println("    .--'-- \\ \\ ` ");
        System.out.println("    ` |    /  \\ ");
        System.out.println(Colores.RESET);



}
}




