package main;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

abstract class CRUDBase<T extends Nombrable> {

  protected final ArrayList<T> listado = new ArrayList<>();
  protected static final Scanner scanner = new Scanner(System.in);

  static int elegirOpcion() {
    int option;
    while (true) {
      System.out.print(Messages.CHOOSE_OPTION);
      try {
        option = scanner.nextInt();
        scanner.nextLine();
        return option;
      } catch (Exception e) {
        scanner.nextLine();
        System.out.println(Messages.ONLY_NUMS);
      }
    }
  }

  static String preguntarNombre() {
    return preguntarNombre(false);
  }

  static String preguntarNombre(boolean required) {
    System.out.print(Messages.ASK_NAME);
    if (required) {
      String input;
      do {
        input = scanner.next().trim();
      } while (input.isEmpty());
      return input;
    }
    return scanner.nextLine().trim();
  }

  abstract void crear();

  abstract void modificar();

  abstract void info();

  public boolean eliminar() {
    if (listado.size() < 1) {
      return false;
    }
    return listado.remove(elegir());
  }

  void listar() {
    listar(listado);
  }

  void listar(ArrayList<? extends T> lista) {
    for (int i = 0; i < lista.size(); i++) {
      T item = lista.get(i);
      System.out.println((i + 1) + ". " + item.getNombre());
    }
  }

  T elegir() {
    return elegir(listado);
  }

  T elegir(ArrayList<? extends T> lista) {
    if (lista.size() < 1) {
      return null;
    }
    int index = -1;

    while (true) {
      listar(lista);
      System.out.println(Messages.EXIT_NUM);
      while (true) {
        try {
          System.out.print(Messages.CHOOSE_OPTION);
          index = scanner.nextInt();
          scanner.nextLine();
        } catch (InputMismatchException e) {
          scanner.nextLine();
          System.out.print(Messages.ONLY_NUMS);
          continue; // Probar otra vez.
        }
        if (index == 0) {
          return null; // Cancelar operación.
        }
        try {
          T option = lista.get(index - 1);
          return option;
        } catch (IndexOutOfBoundsException e) {
          System.out.print(Messages.INVALID_OPTION);
        }
      }
    }
  }

  int size() {
    return listado.size();
  }
}
