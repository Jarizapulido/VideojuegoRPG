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
                "    ESPADA            COLLAR VIDA              ARMADURA                  BOTAS\n"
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
                    if (cantidadVida > 0) {
                        System.out.println("Te has bebido una poción de vida \n");
                        int nuevaPS = j1.getPS() + 10;
                        if (nuevaPS > j1.getPSMax()) {
                            j1.setPS(j1.getPSMax());
                        } else {
                            j1.setPS(nuevaPS);
                        }
                        cantidadVida--;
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
                    if (cantidadMana > 0) {
                        System.out.println("Te has bebido una poción de mana \n");
                        int nuevoPM = j1.getPM() + 15;
                        if (nuevoPM > j1.getPMMax()) {
                            j1.setPM(j1.getPMMax());
                        } else {
                            j1.setPM(nuevoPM);
                        }
                        cantidadMana--;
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
                    if (cantidadFuego > 0) {
                        System.out.println("Te has usado una poción antiquemaduras \n");
                        j1.setQuemado(false);
                        cantidadFuego--;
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
                    if (cantidadEspadas > 0) {
                        j1.setPA(j1.getPA() + 1);
                        System.out.println("Has equipado una espada. Daño aumentado en 1");
                        cantidadEspadas--;
                    } else {
                        objetosAtaque.remove("espada");
                        cantidadObjetos.remove("espada");
                        System.out.println("No tienes espadas para equipar \n");

                    }
                } else {
                    System.out.println("No tienes espadas para equipar \n");
                }
                break;

            case COLLAR:
                if (cantidadObjetos.containsKey("collar")) {
                    int cantidadCollares = cantidadObjetos.get("collar");
                    if (cantidadCollares > 0) {
                        int psMaxActual = j1.getPSMax();
                        j1.setPSMax(psMaxActual + cantidadCollares);
                        System.out.println("Has equipado un collar. Vida máxima aumentada en " + cantidadCollares);
                        cantidadCollares--;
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
                    if (cantidadArmaduras > 0) {
                        int armorActual = j1.getArmor();
                        j1.setArmor(armorActual + cantidadArmaduras);
                        System.out.println("Has equipado una armadura. Armor aumentada en " + cantidadArmaduras);
                        cantidadArmaduras--;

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
                    if (cantidadBotas > 0) {
                        int velocidadActual = j1.getVel();
                        j1.setVel(velocidadActual + cantidadBotas);
                        System.out.println("Has equipado botas. Velocidad aumentada en " + cantidadBotas);
                        cantidadBotas--;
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
                    if (cantidadAnillos > 0) {
                        int pmMaxActual = j1.getPMMax();
                        j1.setPMMax(pmMaxActual + cantidadAnillos);
                        System.out.println("Has equipado un anillo. Mana máxima aumentada en " + cantidadAnillos);
                        cantidadAnillos--;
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

                    int cantidadEspadas = 0;
                    if (cantidadObjetos.containsKey("espada")) {
                        cantidadEspadas = cantidadObjetos.get("espada");
                    }
                    cantidadEspadas++;
                    cantidadObjetos.put("espada", cantidadEspadas);

                    int dañoActual = 0;
                    if (objetosAtaque.containsKey("espada")) {
                        dañoActual = objetosAtaque.get("espada");
                    }
                    objetosAtaque.put("espada", dañoActual + cantidadEspadas);

                    System.out.println("Compraste una espada (Gold: " + j1.getGold() + ")");
                } else {
                    System.out.println("Te faltan monedas \n");
                }
                break;

            case 2: // COLLAR
                if (j1.getGold() >= (7 + j1.getNivel())) {
                    j1.setGold(j1.getGold() - (7 + j1.getNivel()));

                    int cantidadCollar = 0;
                    if (cantidadObjetos.containsKey("collar")) {
                        cantidadCollar = cantidadObjetos.get("collar");
                    }
                    cantidadCollar++;
                    cantidadObjetos.put("collar", cantidadCollar);

                    int psMaxActual = j1.getPSMax();
                    j1.setPSMax(psMaxActual + 3 + cantidadCollar);

                    System.out.println("Compraste un colgante con forma de corazón (Gold: " + j1.getGold() + ")");
                } else {
                    System.out.println("Te faltan monedas \n");
                }
                break;

            case 3: // ARMADURA
                if (j1.getGold() >= (10 + j1.getNivel())) {
                    j1.setGold(j1.getGold() - (10 + j1.getNivel()));

                    int cantidadArmadura = 0;
                    if (cantidadObjetos.containsKey("armadura")) {
                        cantidadArmadura = cantidadObjetos.get("armadura");
                    }
                    cantidadArmadura++;
                    cantidadObjetos.put("armadura", cantidadArmadura);

                    int armorActual = j1.getArmor();
                    j1.setArmor(armorActual + cantidadArmadura);

                    System.out.println("Compraste una armadura (Gold: " + j1.getGold() + ")");
                } else {
                    System.out.println("Te faltan monedas \n");
                }
                break;

            case 4: // BOTAS
                if (j1.getGold() >= (6 + j1.getNivel())) {
                    j1.setGold(j1.getGold() - (6 + j1.getNivel()));

                    int cantidadBotas = 0;
                    if (cantidadObjetos.containsKey("botas")) {
                        cantidadBotas = cantidadObjetos.get("botas");
                    }
                    cantidadBotas++;
                    cantidadObjetos.put("botas", cantidadBotas);

                    int velActual = j1.getVel();
                    j1.setVel(velActual + 2 + cantidadBotas);

                    System.out.println("Compraste unas botas (Gold: " + j1.getGold() + ")");
                } else {
                    System.out.println("Te faltan monedas \n");
                }
                break;

            case 5: // ANILLO
                if (j1.getGold() >= (10 + j1.getNivel())) {
                    j1.setGold(j1.getGold() - (10 + j1.getNivel()));

                    int cantidadAnillo = 0;
                    if (cantidadObjetos.containsKey("anillo")) {
                        cantidadAnillo = cantidadObjetos.get("anillo");
                    }
                    cantidadAnillo++;
                    cantidadObjetos.put("anillo", cantidadAnillo);

                    int pmMaxActual = j1.getPMMax();
                    j1.setPMMax(pmMaxActual + 5 + cantidadAnillo);

                    System.out.println("Compraste un anillo mágico (Gold: " + j1.getGold() + ")");
                } else {
                    System.out.println("Te faltan monedas \n");
                }
                break;

            case 6: // POCION VIDA
                if (j1.getGold() >= (8 + j1.getNivel())) {
                    j1.setGold(j1.getGold() - (8 + j1.getNivel()));

                    int cantidadVida = 0;
                    if (objetosSalud.containsKey("vida")) {
                        cantidadVida = objetosSalud.get("vida");
                    }
                    cantidadVida++;
                    objetosSalud.put("vida", cantidadVida);

                    System.out.println("Compraste una poción de vida (Gold: " + j1.getGold() + ")");
                } else {
                    System.out.println("Te faltan monedas \n");
                }
                break;

            case 7: // POCION MANA
                if (j1.getGold() >= (12 + j1.getNivel())) {
                    j1.setGold(j1.getGold() - (12 + j1.getNivel()));

                    int cantidadMana = 0;
                    if (objetosSalud.containsKey("mana")) {
                        cantidadMana = objetosSalud.get("mana");
                    }
                    cantidadMana++;
                    objetosSalud.put("mana", cantidadMana);

                    System.out.println("Compraste una poción de mana (Gold: " + j1.getGold() + ")");
                } else {
                    System.out.println("Te faltan monedas \n");
                }
                break;

            case 8: // POCION RESISTENCIA FUEGO
                if (j1.getGold() >= (15 + j1.getNivel())) {
                    j1.setGold(j1.getGold() - (15 + j1.getNivel()));

                    int cantidadFuego = 0;
                    if (objetosSalud.containsKey("fuego")) {
                        cantidadFuego = objetosSalud.get("fuego");
                    }
                    cantidadFuego++;
                    objetosSalud.put("fuego", cantidadFuego);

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
