/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package videojuegorpg;

import java.util.HashMap;
import java.util.Map;
import static videojuegorpg.Jugador.teclado;

/**
 *
 * @author Alumno
 */
public class Inventario {
    
    private HashMap<String, Integer> objetosAtaque = new HashMap<>();
    private HashMap<String, Integer> objetosSalud = new HashMap<>();
    private HashMap<String, Integer> cantidadObjetos = new HashMap<>();

    public Inventario() {
    }
    
    public void agregarObjetoAtaque(String nombre, int PA){
        
        // Verificar si una clave está presente
        if(objetosAtaque.containsKey(nombre))
        {
            cantidadObjetos.put(nombre, cantidadObjetos.get(nombre)+1);
        }
        else{
            cantidadObjetos.put(nombre, 1);
            objetosAtaque.put(nombre, PA);
        }
        
        
        
    }
    public void agregarObjetoVida(String nombre, int PV){
        
        // Verificar si una clave está presente
        if(objetosSalud.containsKey(nombre))
        {
            cantidadObjetos.put(nombre, cantidadObjetos.get(nombre)+1);
        }
        else{
            cantidadObjetos.put(nombre, 1);
            objetosSalud.put(nombre, PV);
        }
        
        
        
    }
    
    public void mostrarInventario(){
        for (Map.Entry<String, Integer> entry : cantidadObjetos.entrySet()) {
            System.out.println("Objeto: " + entry.getKey() + ", Cantidad: " + entry.getValue());
        }
    }
    
   public void usarObjeto(Jugador j1, String nombre){
       enum objetos {
            vida,
            mana,
            fuego,
            espada,
            collar,
            armadura,
            botas,
            anillo
            
        }
        objetos p;

        System.out.println("===============================================");
        System.out.println("  ___                      _             _       \n"
                + " |_ _|_ ____   _____ _ __ | |_ __ _ _ __(_) ___  \n"
                + "  | || '_ \\ \\ / / _ \\ '_ \\| __/ _` | '__| |/ _ \\ \n"
                + "  | || | | \\ V /  __/ | | | || (_| | |  | | (_) |\n"
                + " |___|_| |_|\\_/ \\___|_| |_|\\__\\__,_|_|  |_|\\___/ \n"
                + "                                                 ");
        System.out.println("===============================================\n");
        System.out.println(
                            "    1.ESPADA            2.COLLAR VIDA              3.ARMADURA                  4.BOTAS\n"
                            + "     />                   __\\/__                    /========\\                ___     ___\n"
                            + " (===(============>      /      \\                  |  [____]  |              |   |   |   |\n"
                            + "     \\>                 |   <3   |                 |  |    |  |              |___|   |___|\n"
                            + "                         \\______/                  |  |____|  |              (___)   (___)\n"
                            + "                                                    \\________/                      \n"
                    );

                    System.out.println(
                            " 5.ANILLO MAGICO        6.POCION VIDA              7.POCION MANA               8.POCION RESIST. FUEGO\n"
                            + "  (" + (10 + j1.getNivel()) + " de oro)            (" + (8 + j1.getNivel()) + " de oro)                 (" + (12 + j1.getNivel()) + " de oro)                (" + (15 + j1.getNivel()) + " de oro) \n"
                            + "     ____                   (~~)                      (~~)                         (~~)\n"
                            + "   /      \\                (    )                    (    )                       (    )\n"
                            + "  |  (  )  |               ( VV )                    ( MM )                       ( FF )\n"
                            + "   \\______/                (____)                    (____)                       (____)\n"
                    );
        String o = teclado.nextLine().toLowerCase();
        p = pociones.valueOf(o);

        switch (p) {
            case vida:
                if (inventario[0] > 0) {
                    System.out.println("Te has bebido una pocion de vida \n");
                    if (PS + 10 > PSMax) {
                        PS = PSMax;
                    } else {
                        PS += 10;
                    }
                    inventario[0]--;
                } else {
                    System.out.println("No tienes pociones de vida \n");
                }

                break;
            case mana:
                if (inventario[1] > 0) {
                    System.out.println("Te has bebido una pocion de mana \n");
                    if (PM + 15 > PMMax) {
                        PM = PMMax;

                    } else {
                        PM += 15;
                    }
                    inventario[1]--;
                } else {
                    System.out.println("No tienes pociones de mana \n");
                }

                break;

            case fuego:
                if (inventario[2] > 0) {
                    System.out.println("Te has bebido una pocion antiquemaduras \n");
                    quemado = false;
                    inventario[2]--;
                } else {
                    System.out.println("No tienes pociones antiquemaduras \n");
                }

                break;

            default:
                System.out.println("Eso no es una pocion, es una monster vacia \n");

                break;

        }
   }
    
    

    
    
    
    
    
}
