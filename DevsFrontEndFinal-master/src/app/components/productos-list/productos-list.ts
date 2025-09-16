import { Component, OnInit } from '@angular/core';
import { Producto } from '../../model/producto.model';
import { ProductoService } from '../../services/producto';
import { GuestCarritoService } from '../../services/guest-carrito';
import { MatSnackBar } from '@angular/material/snack-bar';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-productos-list',
  standalone: false,
  templateUrl: './productos-list.html',
  styleUrl: './productos-list.css'
})
export class ProductosListComponent implements OnInit {
  
  productos: Producto[] = [];
  loading = false;
  constructor(private productoService: ProductoService,
    private carritoService: GuestCarritoService,
    private snack: MatSnackBar){}

   ngOnInit(): void {
    this.loading = true;
    this.carritoService.createOrGet().subscribe();
    this.productoService.findAll().subscribe({

      next:res => {this.productos = res; this.loading= false;},
      error: _ => this.loading = false
    });
  }

  add(producto: Producto){
    this.carritoService.addItem(producto.idProducto!, 1).subscribe({
      next: _ => this.snack.open('Producto agregado al carrito', 'Cerrar', {duration: 1500}),
      error: err => Swal.fire('Error', err?.error.message || 'No se pudo agregar el producto al carrito', 'error')
    });
  }
  


}
