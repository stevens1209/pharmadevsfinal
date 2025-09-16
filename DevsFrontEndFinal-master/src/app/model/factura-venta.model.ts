import { Cliente } from "./cliente.model";

export interface FacturaVenta {
    idFacturaventa?: number;
    numFactura?: string;  // Cambio de 'NumFactura' a 'numFactura'
    fecha?: Date;
    totalNeto?: number;
    iva?: number;
    cliente?: Cliente;
    total?: number;  // Cambio de 'Total' a 'total'
    facventa?: string;

    [key: string]: any;
}
