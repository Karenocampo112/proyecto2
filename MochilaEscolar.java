class MochilaEscolar {
   public String color;
   protected String marca;
   private Integer capacidad;
   public Double precio;

   
   private void abrir(){

   }

   public MochilaEscolar( String marcaElegida, String colorElegido, Integer capacidadElegida, Double precioElegido ){

      marca = marcaElegida;
      capacidad = capacidadElegida;
      color = colorElegido;
      precio = precioElegido;

      System.out.print(" Bienvenido a la mochila");
      System.out.println(marcaElegida);
      System.out.println(colorElegido);
      System.out.println(capacidadElegida);
      System.out.println(precioElegido);
         }
      

         
   }
