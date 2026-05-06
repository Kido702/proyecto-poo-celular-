s//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Celular celular1 = new Celular();

        Celular celular1 = new Celular("xiaomi", "Redmi 10A", "326GB", "2 GB", "4G");
Celular celular2 = new Celular("Apple","iphone 15","128GB","6 GB","5G");

        System.out.println(celular1);
        System.out.println(celular2);


        System.out.println("Marca: "+ celular1.getMarca());


        System.out.println("Modelo "+ celular1.getModelo());
        System.out.println("Memoria "+ celular1.getMemoria());
        System.out.println("Ram "+ celular1.getRam());
        System.out.println("Conectividad "+ celular1.getConectividad());


        System.out.println("Marca: "+ celular2.getMarca());

        System.out.println("Modelo "+ celular2.getModelo());
        System.out.println("Memoria "+ celular2.getMemoria());
        System.out.println("Ram "+ celular2.getRam());
        System.out.println("Conectividad "+ celular2.getConectividad());

    }
}