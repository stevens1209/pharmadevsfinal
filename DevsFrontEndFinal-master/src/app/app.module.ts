import { NgModule, provideBrowserGlobalErrorListeners } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { AppRoutingModule } from './app-routing.module';
import { App } from './app';
import { ClienteComponent } from './components/cliente/cliente';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import {
  HttpClientModule,
  provideHttpClient,
  withFetch,
} from '@angular/common/http';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { MatTableModule } from '@angular/material/table';
import { MatPaginatorModule } from '@angular/material/paginator';
import { MatSortModule } from '@angular/material/sort';
import { MatInputModule } from '@angular/material/input';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatSelectModule } from '@angular/material/select';
import { MatOptionModule, MatNativeDateModule } from '@angular/material/core';
import { MatDialogModule } from '@angular/material/dialog';
import { MatDatepickerModule } from '@angular/material/datepicker';
import {MatToolbarModule}from '@angular/material/toolbar';
import {MatCardModule} from '@angular/material/card';
import {MatSnackBarModule} from '@angular/material/snack-bar';
import {MatProgressSpinnerModule} from '@angular/material/progress-spinner';
import { CarritoComponent } from './components/carrito/carrito';
import { MatMenuModule } from '@angular/material/menu'
import { ProductoComponent } from './components/producto/producto';
import { ProveedorComponent } from './components/proveedor/proveedor';
import { ProduccionComponent } from './components/produccion/produccion';
import { AlmacenComponent } from './components/almacen/almacen';
import { ProductosListComponent } from './components/productos-list/productos-list';
import { BodegaComponent } from './components/bodega/bodega';

@NgModule({
  declarations: [
    App,
    ClienteComponent,
    ProductoComponent,
    ProveedorComponent,
    ProduccionComponent,
    AlmacenComponent,
    CarritoComponent,
    BodegaComponent,
    ProductosListComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    FormsModule,
    HttpClientModule,
    BrowserAnimationsModule,
    MatTableModule,
    MatPaginatorModule,
    MatSortModule,
    MatInputModule,
    MatFormFieldModule,
    MatIconModule,
    MatButtonModule,
    MatSelectModule,
    MatOptionModule,
    MatDialogModule,
    MatDatepickerModule,
    MatNativeDateModule,
    ReactiveFormsModule,
    MatToolbarModule,
    MatCardModule,
    MatSnackBarModule,
    MatProgressSpinnerModule,
    MatMenuModule
  ],
  providers: [
    provideBrowserGlobalErrorListeners(),
    MatDatepickerModule,
    provideHttpClient(withFetch()),
  ],
  bootstrap: [App],
})
export class AppModule {}
