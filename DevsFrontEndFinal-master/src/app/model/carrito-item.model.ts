// carrito-item.model.ts
import { Carrito } from "./carrito.model";
import { Producto } from "./producto.model";

export interface CarritoItem {
  idCarritoItem: number;
  cantidad: number;
  carrito: Carrito;
  total: number;
  precioUnitario: number;
  producto: Producto;
}
