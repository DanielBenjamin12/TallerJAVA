//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {
    public static void main(String[] args) {
        // Instancia de la clase Estudiante

        Estudiante estudiante1 = new Estudiante();

        estudiante1.Saludar();
        int valor = 0;
        valor = estudiante1.sumarNumeros(10, 20);
        System.out.println("El resultado de la suma es: " + valor);

    }
}