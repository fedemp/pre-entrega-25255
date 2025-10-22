package main;

import java.util.Scanner;

public class Main {
  private static CRUDProducto crudProductos = CRUDProducto.iniciar();
  private static CRUDCategoria crudCategorias = CRUDCategoria.iniciar();
  protected static final Scanner scanner = new Scanner(System.in);

  public static void main(String[] args) {
    System.out.println("Bienvenido al sistema de manejo de stock");

    String option;

    do {
      crudCategorias.setProductosGetter(crudProductos::getProductosPorCategoria);
      crudProductos.setCategoriaGetter(crudCategorias::elegirCategoriaHabilitada);

      mainMenu();
      System.out.print(Messages.CHOOSE_OPTION);
      option = scanner.nextLine().trim().toLowerCase();
      switch (option) {
        case "s":
          break;
        case "c":
          crudCategorias.main();
          break;
        case "p":
          if (crudCategorias.size() > 0) {
            crudProductos.main();
            break;
          } else {
            System.out.println("Debe crear una categoría antes de crear un producto.");
            break;
          }
        default:
          System.out.println(Messages.INVALID_OPTION);
      }
    } while (!option.equals("s"));

    System.out.println("Gracias por usar nuestro sistema.");
  }

  static void mainMenu() {
    System.out.println("[C]ategorias");
    System.out.println("[P]roductos");
    System.out.println(Messages.EXIT);
  }
}

final class Messages {
  public Messages() throws InstantiationError {
    throw new InstantiationError("Clase no instanciable");
  }

  public static final String INVALID_OPTION = "Opción no válida.";
  public static final String CHOOSE_OPTION = "Elija una opción: ";
  public static final String EXIT = "[S]alir";
  public static final String EXIT_NUM = "0. Salir";
  public static final String ONLY_NUMS = "Use sólo números, por favor.";
  public static final String ASK_NAME = "Ingrese nombre: ";
}
