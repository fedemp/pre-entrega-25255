package main;

public interface ManejoStock {
  int agregarStock(int cantidad);

  int venderStock(int cantidad);

  int getStock();

  void setStock();

  void setStock(int val);
}
