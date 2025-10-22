package main;

// Más que "libro" deberia existir
public class ProductoStockeable extends Producto implements ManejoStock {
  private int stock;
  private boolean enOferta;

  public ProductoStockeable(
      String nombre, Categoria categoria, long precio, int stock, boolean enOferta) {
    super(nombre, categoria, precio);
    setStock(stock);
    setEnOferta(enOferta);
  }

  @Override
  public void mostrarDetalles() {
    System.out.print("Producto: " + getNombre());
    if (enOferta) {
      System.out.print(" (en oferta!)");
    }
    System.out.println();
    System.out.println("Precio: " + getPrecio());
    System.out.println("Categoria: " + getCategoria().getNombre());
    System.out.println("Stock: " + getStock());

    if (getStock() <= 5) {
      System.out.println("El stock es menor a 6. Reponer pronto!");
    }
  }

  @Override
  public double calcularPrecioPorCantidad(int cantidad) {
    int descuento = 0;
    if (enOferta) {
      descuento = 10;
      if (cantidad > 100) {
        descuento = 15;
      }
    }
    return (100 - descuento) * (cantidad * getPrecio()) / 100;
  }

  public int getStock() {
    return stock;
  }

  public void setStock() {
    setStock(stock);
  }

  public void setStock(int val) {
    if (val < 0) {
      throw new IllegalArgumentException("El stock no puede ser negativo");
    }
    stock = val;
  }

  /**
   * @param ingreso - Cantidad de unidades que ingresan.
   * @throws IllegalArgumentException La cantidad debe ser mayor a 0.
   */
  public int agregarStock(int ingreso) throws IllegalArgumentException {
    if (ingreso < 1) {
      throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
    }
    stock += ingreso;
    return stock;
  }

  /**
   * @param egreso - Cantidad de unidades que egresan.
   * @throws IllegalArgumentException - La cantidad debe ser mayor a 0 y menor al stock.
   */
  public int venderStock(int egreso) {
    if (stock >= egreso && egreso > 0) {
      stock -= egreso;
    } else {
      throw new IllegalArgumentException("No es posible vender la cantidad ingresada: " + egreso);
    }
    return stock;
  }

  boolean getEnOferta() {
    return enOferta;
  }

  void setEnOferta() {
    enOferta = !enOferta;
  }

  void setEnOferta(boolean val) {
    enOferta = val;
  }
}
