class CreadorObjetos {

    public static void main (String[] args){

    MascotaVirtual [] refugio = {
        new Perro ("Rocky"),
        new Gato ("Michi"),
        new Perro ("Luna"),
        new Caballo ("Susi")
    };

    for (MascotaVirtual m: refugio){
        m.hacerSonido();
        m.MostrarEstado();
        m.dibujar();
    }
    
    
} } 
