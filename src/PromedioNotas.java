import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class PromedioNotas {
    public static void main(String[] args) {
        //final significa que esta variable nunca cambia
        final int NUM_NOTAS=5;
        int[] notas = new int[NUM_NOTAS];
        Scanner scanner = new Scanner(System.in);

        //int resultado=0;
        //Este for recorre todo el bucle y guarda las notas necesarias
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Dime la nota" + (i + 1));
            notas[i] = scanner.nextInt();

           /*if(notas<0 || notas>10){
                System.out.println("La nota tiene que ser mayor que ese numero!");
                continue;*/

        }

        int media = 0;
        /*for (int j=0; i <notas.length; j++){
         resultado +=j
         */
        for (int j : notas) {
            media += j;
        }
        media = media / NUM_NOTAS;
        System.out.println("Media: " + media);
        //Estos ifs imprimen distintos mensajes de pantalla dependiendo de que medi a tengamos
        if (media >= 9) {
            System.out.println("Excelente");
        } else if (media >= 7) {
            System.out.println("Buen trabajo");


        } else if (media >= 5) {
            System.out.println("Necesitas mejorar " + media);

        } else {
            System.out.println("has suspendido");

        }
//Este loop nos dice las notas que hemos introducido
        int i=0;
        while(i<notas.length){

            System.out.println("La nota " + (i+1) + " es " + notas[i]);
            i++;
        }
        scanner.close();
    }
}
