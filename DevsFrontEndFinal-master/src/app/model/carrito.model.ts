// carrito.model.ts
import { CarritoItem } from "./carrito-item.model";
import { Cliente } from "./cliente.model";

export interface Carrito {
  idCarrito?: number;
  subtotal: number;
  items: CarritoItem[];
  descuento: number;
  impuestos: number;
  total: number;
  actualizadoEn?: string;
  cliente?: Cliente;
}
