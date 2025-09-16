import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { ProductosListComponent } from './components/productos-list/productos-list';
import { CarritoComponent } from './components/carrito/carrito';
import { ClienteComponent } from './components/cliente/cliente';
import { AlmacenComponent } from './components/almacen/almacen';
import { BodegaComponent } from './components/bodega/bodega';
import { ProductoComponent } from './components/producto/producto';
import { ProveedorComponent } from './components/proveedor/proveedor';
import { ProduccionComponent } from './components/produccion/produccion';

const routes: Routes = [
  {path: '', redirectTo: 'productoslist', pathMatch: 'full'},
  {path: 'productoslist', component: ProductosListComponent},
  {path: 'productos', component: ProductoComponent},
  {path: 'carrito', component:CarritoComponent},
  {path: 'clientes', component: ClienteComponent},
  {path: 'almacen', component: AlmacenComponent},
  {path: 'bodega', component: BodegaComponent},
  {path: 'proveedor',component: ProveedorComponent},
  {path: 'produccion', component: ProduccionComponent}
 

];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
