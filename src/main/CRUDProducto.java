package main;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.function.Supplier;

public class CRUDProducto extends CRUDBase<Producto> {
  private CRUDProducto() {}

  private static CRUDProducto singleton = null;

  static CRUDProducto iniciar() {
    if (CRUDProducto.singleton == null) {
      CRUDProducto.singleton = new CRUDProducto();
    }
    return CRUDProducto.singleton;
  }

  private Supplier<Categoria> getCategoriaHabilitada;

  public void setCategoriaGetter(Supplier<Categoria> getter) {
    getCategoriaHabilitada = getter;
  }

  public void main() {
    String option;
    do {
      System.out.println("-- PRODUCTOS");
      System.out.println("[C]rear producto");
      if (listado.size() > 0) {
        System.out.println("[L]istar productos");
        System.out.println("[I]nformacíón de un producto");
        System.out.println("[M]odificar producto");
        System.out.println("[E]liminar producto");
        System.out.println("[A]gregar stock");
        System.out.println("[V]ender stock");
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
          System.out.println("-- Listado de productos");
          listar();
          System.out.println();
          break;
        case "i":
          System.out.println("-- Información de productos");
          info();
          break;
        case "m":
          System.out.println("-- Modificar producto");
          modificar();
          break;
        case "e":
          System.out.println("-- Eliminar producto");
          eliminar();
          break;
        case "a":
          System.out.println("-- Agregar stock");
          agregarStock();
          break;
        case "v":
          System.out.println("-- Vender stock");
          venderStock();
          break;
        case "s":
          break;
        default:
          System.out.println(Messages.INVALID_OPTION);
      }
    } while (!option.equals("s"));
  }

  public Long preguntarPrecio() {
    return preguntarPrecio(false);
  }

  public Long preguntarPrecio(Boolean required) {
    System.out.print("Ingrese precio: ");
    while (true) {
      if (required) {
        try {
          return scanner.nextLong();
        } catch (NumberFormatException e) {
          System.out.println(Messages.ONLY_NUMS);
        }
      } else {
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
          return null;
        }
        try {
          return Long.parseLong(input);
        } catch (NumberFormatException e) {
          System.out.println(Messages.ONLY_NUMS);
        }
      }
    }
  }

  public Categoria preguntarCategoria() {
    System.out.println("Elija una categoría: ");
    Categoria cat = getCategoriaHabilitada.get();
    return cat;
  }

  public int preguntarStock() {
    return preguntarStock(false);
  }

  public Integer preguntarStock(boolean required) {
    System.out.print("Ingrese stock: ");
    int stock;
    while (true) {
      if (required) {
        try {
          stock = scanner.nextInt();
          scanner.nextLine();
          return stock;
        } catch (InputMismatchException e) {
          scanner.nextLine();
          System.out.println(Messages.ONLY_NUMS);
        }
      } else {
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
          return null;
        }
        try {
          return Integer.parseInt(input);
        } catch (NumberFormatException e) {
          System.out.println(Messages.ONLY_NUMS);
        }
      }
    }
  }

  public boolean preguntarEnOferta() {
    System.out.print("En oferta? s/N:");
    return scanner.nextLine().trim().toLowerCase() == "s";
  }

  public void crear() {
    System.out.println("Tipo de producto?");
    System.out.println("1. Libro");
    System.out.println("2. Software");
    System.out.println(Messages.EXIT_NUM);

    int option = elegirOpcion();

    switch (option) {
      case 0:
        return;
      case 1:
        try {
          Producto product =
              new ProductoStockeable(
                  preguntarNombre(true),
                  preguntarCategoria(),
                  preguntarPrecio(true),
                  preguntarStock(true),
                  preguntarEnOferta());
          listado.add(product);
        } catch (InstantiationError e) {
          System.out.println(e.getMessage());
        }
        break;
      case 2:
        try {
          Producto product =
              new Software(preguntarNombre(true), preguntarCategoria(), preguntarPrecio(true));
          listado.add(product);
        } catch (InstantiationError e) {
          System.out.println(e.getMessage());
        }
        break;
      default:
        System.out.println(Messages.INVALID_OPTION);
    }
  }

  public void info() {
    if (listado.size() == 0) {
      return;
    }

    Producto producto = elegir();
    if (producto == null) {
      return;
    }
    System.out.println(producto);
  }

  public void modificar() {
    if (listado.size() == 0) {
      return;
    }

    Producto producto = elegir();
    if (producto == null) {
      return;
    }

    producto.setNombre(preguntarNombre());

    producto.setPrecio(preguntarPrecio());

    producto.setCategoria(preguntarCategoria());

    if (!(producto instanceof ProductoStockeable)) {
      return;
    }

    ProductoStockeable libro = ((ProductoStockeable) producto);

    libro.setStock(preguntarStock());

    String prompt = libro.getEnOferta() ? "Mantener en oferta? S/n" : "Poner en oferta? s/N";
    System.out.print(prompt);
    String resp = scanner.nextLine().trim().toLowerCase();
    if (!resp.isEmpty()) {
      if (libro.getEnOferta() && resp.equals("n")) {
        libro.setEnOferta(false);
      } else if (!libro.getEnOferta() && resp.equals("s")) {
        libro.setEnOferta(true);
      }
    }
  }

  public void agregarStock() {
    ProductoStockeable producto = (ProductoStockeable) elegir(getProductosStockeables());
    if (producto == null) {
      return;
    }

    try {
      producto.agregarStock(preguntarStock(true));
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  public void venderStock() {
    ProductoStockeable producto = (ProductoStockeable) elegir(getProductosStockeables());
    if (producto == null) {
      return;
    }

    try {
      int cantidad = preguntarStock(true);
      producto.venderStock(cantidad);
      System.out.println(
          "Ingresaron $"
              + producto.calcularPrecioPorCantidad(cantidad)
              + " por la venta de "
              + cantidad
              + " unidades");
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
  }

  public ArrayList<ProductoStockeable> getProductosStockeables() {
    ArrayList<ProductoStockeable> productos = new ArrayList<>();
    for (Producto p : listado) {
      if (p instanceof ProductoStockeable) {
        productos.add((ProductoStockeable) p);
      }
    }

    return productos;
  }

  public ArrayList<Producto> getProductosPorCategoria(Categoria cat) {
    ArrayList<Producto> productos = new ArrayList<>();
    for (Producto p : listado) {
      if (p.getCategoria() == cat) {
        productos.add(p);
      }
    }
    return productos;
  }
}
