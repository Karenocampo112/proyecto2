public class Perro extends MascotaVirtual{
    public Perro(String nombreElegido){
        super (nombreElegido);
    }

    @Override
    public void hacerSonido(){
        System.out.println(nombre + " dice :GUAU");
    }
     @Override
    public void dibujar(){
        System.out.println(Colores.ROJO);
        System.out.println("   / \\__ ");
        System.out.println("  (    @\\___");
        System.out.println("  /         O");
        System.out.println(" /   (_____/");
        System.out.println("/_____/   U");
        System.out.println(Colores.RESET);


}
}