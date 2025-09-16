// carrito.component.ts

import { Component, OnInit } from '@angular/core';
import { Carrito } from '../../model/carrito.model';
import { MatSnackBar } from '@angular/material/snack-bar';
import Swal from 'sweetalert2';
import { GuestCarritoService } from '../../services/guest-carrito';
import { CarritoItem } from '../../model/carrito-item.model';
import { GuesCheckoutService } from '../../services/guest-checkout';
import { FacturaVenta } from '../../model/factura-venta.model';

@Component({
  selector: 'app-carrito',
  standalone: false,
  templateUrl: './carrito.html',
  styleUrls: ['./carrito.css']
})
export class CarritoComponent implements OnInit {

carrito?: Carrito;
displayedColumns = ['producto', 'precioUnitario', 'cantidad', 'total', 'acciones'];
loading = false;

  constructor(
    private carritoService: GuestCarritoService,
    private checkoutService: GuesCheckoutService,
    private snack: MatSnackBar
  ) {}

  ngOnInit(): void {
    this.reload();
  }

  reload(){
    this.loading = true;
    this.carritoService.get().subscribe({
      next: c => {this.carrito = c; this.loading = false;},
      error: _ => this.loading = false
    })
  }

    updateCantidad(idItem: number, cantidad: number){
    if(cantidad < 0) return;
    this.carritoService.updateItem(idItem, cantidad).subscribe({
      next: c => {this.carrito =  c; this.snack.open('Cantidad actualizada', 'Ok', {duration: 1200})},
      error: err => Swal.fire('Error', err?.error.message || 'NO se pudo actualizar', 'error')
    });
  }

  remove(idItem: number){
    Swal.fire({
      title: 'Quitar item', 
      text: '¿Seguro que desear quitar este item?', 
      icon: 'warning', 
      showCancelButton: true, 
      confirmButtonText: 'Si quitar'
       }).then(res => {
        if(res.isConfirmed){
          this.carritoService.removeItem(idItem).subscribe({
            next: _ => this.reload()
          });
        }
       });
  }

  clear(){
    Swal.fire({
      title: 'Vaciar carrito', 
      text: 'Se eliminaran todos los items del carrito', 
      icon: 'warning', 
      showCancelButton: true, 
      confirmButtonText: 'Vaciar'
    }).then(r =>{ if(r.isConfirmed) this.carritoService.clear().subscribe({
      next: _ => this.reload()});});
  }

  // con esto se imprime num factura y precio
  
    checkout() {
  Swal.fire({ title: 'Procesando ...', didOpen: () => Swal.showLoading(), allowOutsideClick: false });
  this.checkoutService.checkout().subscribe({
    next: (fact: FacturaVenta) => {
      console.log(fact['numFactura']);  // Acceso con brackets
      console.log(fact['total']);
      Swal.close();
      Swal.fire('¡Compra realizada!', 
        `Factura: ${fact['numFactura']}\nTotal: $${fact['total']}`, 'success');
      this.reload();
    },
    error: (err: any) => {
      Swal.close();
      Swal.fire('Error', err?.error?.message || 'No se pudo procesar el checkout', 'error');
    }
  });
}

}
