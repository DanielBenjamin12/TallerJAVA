public class Video5_taller {
    public static void main(String[] args) {
        // Instancia de la clase Estudiante

        Estudiante2 estudiante1 = new Estudiante2();

        //estudiante1.nombre = "Daniel B";
        //estudiante1.Apellido = "De Los Santos R.";
        //estudiante1.edad = 19;

        estudiante1.setNombre("Daniel B");
        estudiante1.setApellido("De Los Santos R.");
        estudiante1.setEdad((byte) 19);

        //Esta linea de codigo dara error porque la propiedad es privada
        //System.out.println("El nombre del estudiante es: " + estudiante1.nombre);
        System.out.println("El nombre del estudiante es: " + estudiante1.getNombre());
        System.out.println("La matrícula del estudiante es: " + estudiante1.getMatricula());
        System.out.println("El apellido del estudiante es: " + estudiante1.getApellido());
        System.out.println("La edad del estudiante es: " + estudiante1.getEdad());

        estudiante1.Saludar();
        int valor = 0;
        valor = estudiante1.sumarNumeros(10, 20);
        System.out.println("El resultado de la suma es: " + valor);
    }
}
