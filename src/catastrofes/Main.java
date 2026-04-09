package catastrofes;

import java.util.Scanner;

public class Main {
    static public void escribir_catastro(Scanner in, Gestion_Catastrofe g){
        String nombre;
        String direccion;
        double numero;
        System.out.println("Escribe un nombre");
        nombre=in.nextLine();
        System.out.println("Escribe la direccion");
        direccion=in.nextLine();
        System.out.println("Escribe metros");
        numero =Double.parseDouble(in.nextLine());
        g.anadir_catastro(nombre, direccion, numero);
    }

    static public void escribe_numero(Scanner in, Gestion_Catastrofe g){
        int numero;
        System.out.println("Danos su numero de catastro");
        numero= Integer.parseInt(in.nextLine());
        g.listar_un_catastro(numero);
    }

    static public void escribe_numero_borrar(Scanner in, Gestion_Catastrofe g){
        int numero;
        System.out.println("Danos su numero de catastro");
        numero= Integer.parseInt(in.nextLine());
        g.borrar_catastro(numero);
    }

    static public void escribe_numero_recuperar(Scanner in, Gestion_Catastrofe g){
        int numero;
        System.out.println("Danos su numero de catastro");
        numero= Integer.parseInt(in.nextLine());
        g.recuperar_catastro(numero);
    }


    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        int opcion;
        Gestion_Catastrofe gestor=new Gestion_Catastrofe();
        do {
            System.out.println("1. Añadir nuevo catastro");
            System.out.println("2. Modificar catastro");
            System.out.println("3. Listar todos los catastros");
            System.out.println("4. Listar un catastro");
            System.out.println("5. Borrar catastro");
            System.out.println("6. Recuperar catastro");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");

            opcion=Integer.parseInt(in.nextLine());

            switch (opcion){
                case 1->escribir_catastro(in,gestor);
                // case 2->
                case 3->gestor.listar_catastrofe();
                case 4->escribe_numero(in,gestor);
                case 5->escribe_numero_borrar(in, gestor);
                case 6->escribe_numero_recuperar(in,gestor);
                // case 7->
            }
            in.nextLine();
        }while (opcion!=7);
        in.close();
    }
}
