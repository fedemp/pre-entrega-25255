package main;

import java.util.UUID;

public class Categoria implements Nombrable {
  private String nombre;
  private UUID id = UUID.randomUUID();
  private boolean habilitada = true;

  public Categoria(String nombreInicial) {
    setNombre(nombreInicial);
    System.out.println("Categoria creada: " + nombreInicial);
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombreNuevo) {
    if (nombreNuevo.isEmpty() && nombre.isEmpty()) {
      throw new IllegalArgumentException("El nombre es obligatorio.");
    }
    if (!nombreNuevo.isEmpty()) {
      nombre = nombreNuevo;
    }
  }

  public UUID getId() {
    return id;
  }

  public void setHabilitada() {
    habilitada = !habilitada;
  }

  public void setHabilitada(boolean enabled) {
    habilitada = enabled;
  }

  public boolean getHabilitada() {
    return habilitada;
  }

  @Override
  public String toString() {
    return "Categoria: " + getNombre() + (getHabilitada() ? "" : " (deshabilitada)");
  }
}
