class MascotaVirtual {
   public String nombre;
   private Integer energia;
   protected String color;
   public Integer felicidad;
   

   public void establecerFelicidad (Integer  felicidadElegida){

      if (felicidadElegida <= 100)
         felicidad=felicidadElegida;
      else
         System.out.println("ERROR:la felicidad solo se puede ser menor que 100");


   }
   
   public void jugar(){

   }

   private void alimentar(){

   }

   public MascotaVirtual( String nombreElegido ){

      nombre=nombreElegido;
      energia=100;
      felicidad = 100;
      
      System.out.print("Bienvenido al mundo ");
      System.out.println(nombreElegido);
   
   }
   
   public void hacerSonido(){
         System.out.println(nombre + "hace un sonido");
      }
   

    public void saltar(){
       
       System.out.println("La mascota esta saltando");

      energia=energia-5;
       System.out.print("El nivel de energia esta en;");
       System.out.println(energia);
        
   }
    public void girar(){
       
       System.out.println("La mascota esta girando");
     
       energia=energia-5;
       System.out.print("El nivel de energia esta en;");
       System.out.println(energia);
        
   }
    public void correr(){
       
       System.out.println("La mascota esta corriendo");
      
       energia=energia-5;
       System.out.print("El nivel de energia esta en;");
       System.out.println(energia);
        
   }
   
    public void saludar(MascotaVirtual otraMascota){

       System.out.print("Hola buen dia ");
       System.out.println( otraMascota.nombre );
       System.out.print("mi nombre es:" );
       System.out.println( nombre);

   }

   public void setEnergia(Integer energiaElegida){
     
      if (energiaElegida > 100 || energiaElegida < 1)
         
         System.out.println("ERROR:la energia debe estar entre 1-100");
         else
            energia=energiaElegida;

   } 

   public void getEnergia(){
      System.out.print("El nivel de energia de ");
      System.out.print(nombre);
      System.out.print(" es de ");
      System.out.println(energia);

   } 
   
   private void recuperarEnergia (int puntos){

      setEnergia (energia + puntos);

   }
 
   private void ajustarFelicidad (Integer puntos){

      felicidad= felicidad + puntos;

      if (felicidad > 100)
         felicidad = 100;

      if (felicidad < 0)
         felicidad = 0;

   }
   private boolean necesitaDescanso(){

      return energia < 30;

   }

   public void dormir(){

      if(!necesitaDescanso()){     
         System.out.println(nombre + " no tiene sueño");
         return;
   }
   recuperarEnergia(50);
   ajustarFelicidad(5);
   System.out.println(nombre + "durmio, desperto y se renovo");
   
   }

   
   public void MostrarEstado(){
      System.out.println(nombre);
      System.out.println("Energia:[" + barra(energia)+"]");
      System.out.println("Felicidad:[" + barra(felicidad)+"]");
   }

   private String barra(int valor){
      String color;
      if (valor>=60)
         color= Colores.VERDE;
      else if(valor>30)
         color=Colores.AMARILLO;
            else 
               color=Colores.ROJO;
        
   int llenos= valor/10;

   return color + "\u2588".repeat(llenos)+"\u2591".repeat(10-llenos)+" "+ Colores.RESET + valor;
  }

  public void dibujar (){
      System.out.println("(¿?");
      System.out.println("(¿?);<- mascota desconocida");
  }
  

}
