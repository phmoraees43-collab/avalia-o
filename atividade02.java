public class atividade02 {
    public static void main(String[]args) {

//Temperatura fixa em celsius para exemplo

        double celsius = 30.0;

        // Conversões
        double fahrenheit = (celsius * 9 / 5) + 32;
        double kelvin = celsius + 273.15;

        //saida formatada
        System.out.println("\nPráticas\n");
        System.out.printf("temperatura em Celsius:%.1f°C\n",celsius);
        System.out.printf("temperatura em Fahrenheit:%.1f°F\n",fahrenheit);
        System.out.printf("temperatura em kelvin:%.2fk/n",kelvin);
    }
}