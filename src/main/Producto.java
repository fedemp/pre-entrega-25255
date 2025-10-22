package main;

import java.util.UUID;

public abstract class Producto implements Nombrable {
  private final UUID id;
  private String nombre;
  private Categoria categoria;
  private long precio;

  public Producto(String nombreInicial, Categoria categoriaInicial, Long precioInicial) {
    setNombre(nombreInicial);
    if (precioInicial == null) {
      throw new IllegalArgumentException("El precio no puede estar vacio.");
    }
    setPrecio(precioInicial);
    setCategoria(categoriaInicial);

    id = UUID.randomUUID();
    System.out.println("Producto creado: " + nombreInicial);
  }

  public UUID getId() {
    return id;
  }

  public Categoria getCategoria() {
    return categoria;
  }

  public void setCategoria(Categoria cat) {
    if (cat == null && categoria == null) {
      throw new IllegalArgumentException("La categoría es obligatoria.");
    }
    if (cat != null) {
      categoria = cat;
    }
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombreNuevo) {
    if ((nombreNuevo.isEmpty() && nombre.isEmpty())) {
      throw new IllegalArgumentException("El nombre es obligatorio.");
    }
    if (!nombreNuevo.isEmpty()) {
      nombre = nombreNuevo;
    }
  }

  public long getPrecio() {
    return precio;
  }

  /**
   * @param precioNuevo
   * @throws IllegalArgumentException - El precio debe ser mayor a 0.
   */
  public void setPrecio(Long nuevoPrecio) throws IllegalArgumentException {
    if (nuevoPrecio == null) {
      return;
    }

    if (nuevoPrecio <= 0) {
      // Captura precios vacios en el constructor.
      throw new IllegalArgumentException("El precio debe ser mayor a 0");
    }

    precio = nuevoPrecio;
  }

  /**
   * @param cantidad - Cantidad de unidades a vender.
   */
  public double calcularPrecioPorCantidad(int cantidad) {
    return precio * cantidad;
  }

  @Override
  public String toString() {
    String separator = System.lineSeparator();
    return "Producto: "
        + getNombre()
        + separator
        + "Precio: "
        + getPrecio()
        + separator
        + "Categoría: "
        + getCategoria().getNombre()
        + separator;
  }
}
