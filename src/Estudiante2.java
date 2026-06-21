public class Estudiante2 {
    // Atributos
    private String mstricula;
    private String nombre;
    private String Apellido;
    private Byte edad;

    // Funciones setters
    public void getMatricula(String matricula){
        this.mstricula = matricula;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setApellido(String Apellido){
        this.Apellido = Apellido;
    }

    public void setEdad(Byte edad){
        this.edad = edad;
    }

    // Funciones getters

    public String getMatricula(){
        return this.mstricula;
    }

    public String getNombre(){
        return this.nombre;
    }

    public String getApellido(){
        return this.Apellido;
    }

    public Byte getEdad(){
        return this.edad;
    }

    // Funcionaidades
    public void Saludar(){
        System.out.println("Hola, " + this.nombre + " " + this.Apellido);
    }

    public int sumarNumeros(int numero1, int numero2){
        int resultado = 0;
        resultado = numero1 + numero2;

        return resultado;
    }
}
