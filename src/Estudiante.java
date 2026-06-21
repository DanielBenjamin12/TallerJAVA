public class Estudiante {
    // Atributos
    String mstricula = "25-MIST-1-013";
    String nombre = "Daniel B.";
    String Apellido = "De Los Santos R.";
    Byte edad = 19;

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
