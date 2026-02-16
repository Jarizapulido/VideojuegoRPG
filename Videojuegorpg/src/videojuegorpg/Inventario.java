/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package videojuegorpg;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import static videojuegorpg.Jugador.teclado;

/**
 *
 * @author Alumno
 */
public class Inventario implements Serializable {

    private HashMap<String, Integer> objetosAtaque = new HashMap<>();
    private HashMap<String, Integer> objetosSalud = new HashMap<>();
    private HashMap<String, Integer> cantidadObjetos = new HashMap<>();
    private static final long serialVersionUID = 1L;

    public Inventario() {
    }

    public void agregarObjetoAtaque(String nombre, int PA) {

        // Verificar si una clave está presente
        if (objetosAtaque.containsKey(nombre)) {
            cantidadObjetos.put(nombre, cantidadObjetos.get(nombre) + 1);
        } else {
            cantidadObjetos.put(nombre, 1);
            objetosAtaque.put(nombre, PA);
        }

    }

    public void agregarObjetoVida(String nombre, int PV) {

        // Verificar si una clave está presente
        if (objetosSalud.containsKey(nombre)) {
            cantidadObjetos.put(nombre, cantidadObjetos.get(nombre) + 1);
        } else {
            cantidadObjetos.put(nombre, 1);
            objetosSalud.put(nombre, PV);
        }

    }

    public void mostrarInventario() {

        System.out.println("===============================================");
        System.out.println("  ___                      _             _       \n"
                + " |_ _|_ ____   _____ _ __ | |_ __ _ _ __(_) ___  \n"
                + "  | || '_ \\ \\ / / _ \\ '_ \\| __/ _` | '__| |/ _ \\ \n"
                + "  | || | | \\ V /  __/ | | | || (_| | |  | | (_) |\n"
                + " |___|_| |_|\\_/ \\___|_| |_|\\__\\__,_|_|  |_|\\___/ \n"
                + "                                                 ");
        System.out.println("===============================================\n");
        System.out.println(
                "    ESPADA["+cantidadObjetos.get("espada")+"]            COLLAR VIDA              ARMADURA                  BOTAS\n"
                + "     />                   __\\/__                    /========\\                ___     ___\n"
                + " (===(============>      /      \\                  |  [____]  |              |   |   |   |\n"
                + "     \\>                 |   <3   |                 |  |    |  |              |___|   |___|\n"
                + "                         \\______/                  |  |____|  |              (___)   (___)\n"
                + "                                                    \\________/                      \n"
        );

        System.out.println(
                " ANILLO MAGICO        POCION VIDA              POCION MANA               POCION RESIST. FUEGO\n"
                + "     ____                   (~~)                      (~~)                         (~~)\n"
                + "   /      \\                (    )                    (    )                       (    )\n"
                + "  |  (  )  |               ( VV )                    ( MM )                       ( FF )\n"
                + "   \\______/                (____)                    (____)                       (____)\n"
                + ""
                + "Pulsa enter para salir"
        );

        for (Map.Entry<String, Integer> entry : cantidadObjetos.entrySet()) {
            if (objetosAtaque.containsKey(entry.getKey())) {
                System.out.println("nombre: " + entry.getKey() + ", cantidad: " + entry.getValue() + " bonus stats: " + objetosAtaque.get(entry.getKey()));

            } else {
                System.out.println("nombre: " + entry.getKey() + ", cantidad: " + entry.getValue() + " bonus stats: " + objetosSalud.get(entry.getKey()));
            }

        }

    }

    public void usarObjeto(Jugador j1) {
        enum Objetos {
            VIDA,
            MANA,
            FUEGO,
            ESPADA,
            COLLAR,
            ARMADURA,
            BOTAS,
            ANILLO
        }

        String o = teclado.nextLine().toLowerCase();
        Objetos p;

        try {
            p = Objetos.valueOf(o.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Eso no es un objeto válido \n");
            return;
        }

        switch (p) {
            case VIDA:
                if (cantidadObjetos.containsKey("vida")) {
                    int cantidadVida = cantidadObjetos.get("vida");
                    System.out.println("Te has bebido una poción de vida \n");
                    int nuevaPS = j1.getPS() + objetosSalud.get("vida");
                    if (nuevaPS > j1.getPSMax()) {
                        j1.setPS(j1.getPSMax());
                    } else {
                        j1.setPS(nuevaPS);
                    }
                    if (cantidadVida > 1) {

                        cantidadVida--;
                        cantidadObjetos.put("vida", cantidadVida);
                    } else {
                        objetosSalud.remove("vida");
                        cantidadObjetos.remove("vida");
                        System.out.println("No tienes pociones de vida \n");
                    }
                } else {
                    System.out.println("No tienes pociones de vida \n");
                }
                break;

            case MANA:
                if (cantidadObjetos.containsKey("mana")) {
                    int cantidadMana = cantidadObjetos.get("mana");
                    System.out.println("Te has bebido una poción de mana \n");
                    int nuevoPM = j1.getPM() + objetosSalud.get("mana");
                    if (nuevoPM > j1.getPMMax()) {
                        j1.setPM(j1.getPMMax());
                    } else {
                        j1.setPM(nuevoPM);
                    }
                    if (cantidadMana > 1) {
                        cantidadMana--;
                        cantidadObjetos.put("mana", cantidadMana);
                    } else {
                        objetosSalud.remove("mana");
                        cantidadObjetos.remove("mana");
                        System.out.println("No tienes pociones de mana \n");
                    }
                } else {
                    System.out.println("No tienes pociones de mana \n");
                }
                break;

            case FUEGO:
                if (cantidadObjetos.containsKey("fuego")) {
                    int cantidadFuego = cantidadObjetos.get("fuego");
                    System.out.println("Te has usado una poción antiquemaduras \n");
                    j1.setQuemado(false);
                    if (cantidadFuego > 1) {
                        cantidadFuego--;
                        cantidadObjetos.put("fuego", cantidadFuego);
                    } else {
                        objetosSalud.remove("fuego");
                        cantidadObjetos.remove("fuego");
                        System.out.println("No tienes pociones antiquemaduras \n");
                    }
                } else {
                    System.out.println("No tienes pociones antiquemaduras \n");
                }
                break;

            case ESPADA:
                if (cantidadObjetos.containsKey("espada")) {
                    int cantidadEspadas = cantidadObjetos.get("espada");
                    j1.setPA(j1.getPA() + objetosAtaque.get("espada"));
                    System.out.println("Has equipado una espada. Daño aumentado en " + objetosAtaque.get("espada"));
                    if (cantidadEspadas > 1) {
                        cantidadEspadas--;
                        cantidadObjetos.put("espada", cantidadEspadas);
                    } else {
                        objetosAtaque.remove("espada");
                        cantidadObjetos.remove("espada");
                    }
                } else {
                    System.out.println("No tienes espadas para equipar \n");
                }
                break;

            case COLLAR:
                if (cantidadObjetos.containsKey("collar")) {
                    int cantidadCollares = cantidadObjetos.get("collar");
                    int psMaxActual = j1.getPSMax();
                    j1.setPSMax(psMaxActual + objetosAtaque.get("collar"));
                    System.out.println("Has equipado un collar. Vida máxima aumentada en " + objetosAtaque.get("collar"));
                    if (cantidadCollares > 1) {
                        cantidadCollares--;
                        cantidadObjetos.put("collar", cantidadCollares);
                    } else {
                        objetosAtaque.remove("collar");
                        cantidadObjetos.remove("collar");
                        System.out.println("No tienes collares para equipar \n");
                    }
                } else {
                    System.out.println("No tienes collares para equipar \n");
                }
                break;

            case ARMADURA:
                if (cantidadObjetos.containsKey("armadura")) {
                    int cantidadArmaduras = cantidadObjetos.get("armadura");
                    int armorActual = j1.getArmor();
                    j1.setArmor(armorActual + objetosAtaque.get("armadura"));
                    System.out.println("Has equipado una armadura. Armor aumentada en " + objetosAtaque.get("armadura"));
                    if (cantidadArmaduras > 1) {
                        cantidadArmaduras--;
                        cantidadObjetos.put("armadura", cantidadArmaduras);

                    } else {
                        objetosAtaque.remove("armadura");
                        cantidadObjetos.remove("armadura");
                        System.out.println("No tienes armaduras para equipar \n");
                    }

                } else {
                    System.out.println("No tienes armaduras para equipar \n");
                }
                break;

            case BOTAS:
                if (cantidadObjetos.containsKey("botas")) {
                    int cantidadBotas = cantidadObjetos.get("botas");
                    int velocidadActual = j1.getVel();
                    j1.setVel(velocidadActual + objetosAtaque.get("botas"));
                    System.out.println("Has equipado botas. Velocidad aumentada en " + objetosAtaque.get("botas"));
                    if (cantidadBotas > 1) {
                        cantidadBotas--;
                        cantidadObjetos.put("botas", cantidadBotas);
                    } else {
                        objetosAtaque.remove("botas");
                        cantidadObjetos.remove("botas");
                        System.out.println("No tienes botas para equipar \n");
                    }
                } else {
                    System.out.println("No tienes botas para equipar \n");
                }
                break;

            case ANILLO:
                if (cantidadObjetos.containsKey("anillo")) {
                    int cantidadAnillos = cantidadObjetos.get("anillo");
                    int pmMaxActual = j1.getPMMax();
                    j1.setPMMax(pmMaxActual + objetosAtaque.get("anillo"));
                    System.out.println("Has equipado un anillo. Mana máxima aumentada en " + objetosAtaque.get("anillo"));
                    if (cantidadAnillos > 1) {
                        cantidadAnillos--;
                        cantidadObjetos.put("anillo", cantidadAnillos);
                    } else {
                        objetosAtaque.remove("anillo");
                        cantidadObjetos.remove("anillo");
                        System.out.println("No tienes anillos para equipar \n");
                    }

                } else {
                    System.out.println("No tienes anillos para equipar \n");
                }
                break;

            default:
                System.out.println("Eso no es un objeto válido \n");
                break;
        }
    }

    /**
     * Método que permite que el jugador compre objetos y los almacene en su
     * inventario
     *
     * @param opcion Introduce la opción asociada con la tienda para elegir un
     * objeto
     */
    public void comprar(int opcion, Jugador j1) {
        switch (opcion) {
            case 1: // ESPADA
                if (j1.getGold() >= (5 + j1.getNivel())) {
                    j1.setGold(j1.getGold() - (5 + j1.getNivel()));

                    agregarObjetoAtaque("espada", 2);

                    System.out.println("Compraste una espada (Gold: " + j1.getGold() + ")");
                } else {
                    System.out.println("Te faltan monedas \n");
                }
                break;

            case 2: // COLLAR
                if (j1.getGold() >= (7 + j1.getNivel())) {
                    j1.setGold(j1.getGold() - (7 + j1.getNivel()));

                    agregarObjetoAtaque("collar", 5);
                    System.out.println("Compraste un colgante con forma de corazón (Gold: " + j1.getGold() + ")");
                } else {
                    System.out.println("Te faltan monedas \n");
                }
                break;

            case 3: // ARMADURA
                if (j1.getGold() >= (10 + j1.getNivel())) {
                    j1.setGold(j1.getGold() - (10 + j1.getNivel()));

                    agregarObjetoAtaque("armadura", 1);

                    System.out.println("Compraste una armadura (Gold: " + j1.getGold() + ")");
                } else {
                    System.out.println("Te faltan monedas \n");
                }
                break;

            case 4: // BOTAS
                if (j1.getGold() >= (6 + j1.getNivel())) {
                    j1.setGold(j1.getGold() - (6 + j1.getNivel()));

                    agregarObjetoAtaque("botas", 4);

                    System.out.println("Compraste unas botas (Gold: " + j1.getGold() + ")");
                } else {
                    System.out.println("Te faltan monedas \n");
                }
                break;

            case 5: // ANILLO
                if (j1.getGold() >= (10 + j1.getNivel())) {
                    j1.setGold(j1.getGold() - (10 + j1.getNivel()));

                    agregarObjetoAtaque("anillo", 5);

                    System.out.println("Compraste un anillo mágico (Gold: " + j1.getGold() + ")");
                } else {
                    System.out.println("Te faltan monedas \n");
                }
                break;

            case 6: // POCION VIDA
                if (j1.getGold() >= (8 + j1.getNivel())) {
                    j1.setGold(j1.getGold() - (8 + j1.getNivel()));

                    agregarObjetoVida("vida", 15);

                    System.out.println("Compraste una poción de vida (Gold: " + j1.getGold() + ")");
                } else {
                    System.out.println("Te faltan monedas \n");
                }
                break;

            case 7: // POCION MANA
                if (j1.getGold() >= (12 + j1.getNivel())) {
                    j1.setGold(j1.getGold() - (12 + j1.getNivel()));

                    agregarObjetoVida("mana", 15);

                    System.out.println("Compraste una poción de mana (Gold: " + j1.getGold() + ")");
                } else {
                    System.out.println("Te faltan monedas \n");
                }
                break;

            case 8: // POCION RESISTENCIA FUEGO
                if (j1.getGold() >= (15 + j1.getNivel())) {
                    j1.setGold(j1.getGold() - (15 + j1.getNivel()));

                    agregarObjetoAtaque("fuego", 1);

                    System.out.println("Compraste una poción de resistencia al fuego (Gold: " + j1.getGold() + ")");
                } else {
                    System.out.println("Te faltan monedas \n");
                }
                break;

            case 0: // SALIR
                System.out.println("");
                break;

            default:
                System.out.println("Illo compae, no me ralles la cabeza \n");
                break;
        }
    }

}
