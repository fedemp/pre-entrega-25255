package main;

import java.util.ArrayList;
import java.util.function.Function;

class CRUDCategoria extends CRUDBase<Categoria> {
  private Function<Categoria, ArrayList<Producto>> getProductosRelacionados;

  private CRUDCategoria() {}

  private static CRUDCategoria singleton = null;

  static CRUDCategoria iniciar() {
    if (CRUDCategoria.singleton == null) {
      CRUDCategoria.singleton = new CRUDCategoria();
    }
    return CRUDCategoria.singleton;
  }

  public void setProductosGetter(Function<Categoria, ArrayList<Producto>> getter) {
    getProductosRelacionados = getter;
  }

  public void main() {
    String option;
    do {
      System.out.println();
      System.out.println("-- CATEGORÍAS");
      System.out.println("[C]rear categoría");
      if (listado.size() > 0) {
        System.out.println("[L]istar categorías");
        System.out.println("[I]nformacíón de una categoría");
        System.out.println("[M]odificar categoría");
        System.out.println("Re[H]abilitar categoría");
        System.out.println("[D]eshabilitar categoría");
      }
      System.out.println(Messages.EXIT);

      System.out.print(Messages.CHOOSE_OPTION);
      option = scanner.next().trim().toLowerCase();
      scanner.nextLine();

      switch (option) {
        case "c":
          crear();
          break;
        case "l":
          listar();
          break;
        case "i":
          info();
          break;
        case "m":
          modificar();
          break;
        case "h":
          habilitarCategoria();
          break;
        case "d":
          try {
            eliminar();
          } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
          }
          break;
      }
    } while (!option.equals("s"));
  }

  public void crear() {
    String name = preguntarNombre(true);

    if (name.isEmpty()) {
      return;
    }

    try {
      Categoria cat = new Categoria(name);
      listado.add(cat);
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
  }

  @Override
  void listar(ArrayList<? extends Categoria> lista) {
    for (int i = 0; i < lista.size(); i++) {
      Categoria cat = lista.get(i);
      System.out.print((i + 1) + ". " + cat.getNombre());
      if (!cat.getHabilitada()) {
        System.out.print(" (deshabilitada)");
      }
      System.out.println();
    }
  }

  public void info() {
    if (listado.size() == 0) {
      return;
    }

    Categoria categoria = elegir();
    if (categoria == null) {
      return;
    }

    System.out.println("Nombre de categoría: " + categoria.getNombre());
    System.out.println("Categoría " + (categoria.getHabilitada() ? "habilitada" : "deshabilitada"));
    System.out.println("Productos: " + getProductosRelacionados.apply(categoria));
  }

  public void modificar() {
    if (listado.size() == 0) {
      return;
    }

    Categoria categoria = elegir();
    if (categoria == null) {
      return;
    }

    categoria.setNombre(preguntarNombre(false));

    ArrayList<Producto> products = getProductosRelacionados.apply(categoria);

    if (products.size() > 0) {
      // No ofrecer la opción si no deberíamos poder deshabilitarla.
      return;
    }
    String prompt = categoria.getHabilitada() ? "Deshabilitar? s/N: " : "Habilitar? s/N";
    System.out.print(prompt);

    String habilitar = scanner.next().trim().toLowerCase();

    if (habilitar.equals("s")) {
      categoria.setHabilitada();
    }
  }

  public ArrayList<Categoria> getCategoriasHabilitadas() {
    ArrayList<Categoria> cats = new ArrayList<>();
    for (Categoria cat : listado) {
      if (cat.getHabilitada()) {
        cats.add(cat);
      }
    }
    return cats;
  }

  public boolean habilitarCategoria() {
    if (listado.size() == 0) {
      return false;
    }

    ArrayList<Categoria> cats = new ArrayList<>();
    for (Categoria cat : listado) {
      if (!cat.getHabilitada()) {
        cats.add(cat);
      }
    }
    if (cats.size() == 0) {
      return false;
    }

    Categoria categoria = elegir(cats);
    categoria.setHabilitada(true);
    return true;
  }

  /**
   * @throws Si la categoria tiene productos asociados.
   */
  @Override
  public boolean eliminar() {
    ArrayList<Categoria> cats = getCategoriasHabilitadas();
    if (cats.size() == 0) {
      return false;
    }

    Categoria option = elegir(cats);
    if (option == null) {
      return false;
    }
    if (getProductosRelacionados.apply(option).size() > 0) {
      throw new IllegalStateException("Error: La categoria tiene productos asociados");
    }
    option.setHabilitada(false);
    return true;
  }

  Categoria elegirCategoriaHabilitada() {
    return elegir(getCategoriasHabilitadas());
  }

  @Override
  int size() {
    return getCategoriasHabilitadas().size();
  }
}
