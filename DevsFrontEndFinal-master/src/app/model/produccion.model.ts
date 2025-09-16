import { Producto } from "./producto.model";

export interface ProduccionDetalle {
  idDetalle?: number;
  materiaPrima: Producto;   
  cantidadUsada: number;    
}

export interface Produccion {
  idProduccion: number;
  fechaproduccion: Date;
  fechavencimiento: Date;
  lote: string;
  cantidadproducida: number;
  producto: Producto;       
  imagen?: string;         

  detalles?: ProduccionDetalle[]
}