// guest-carrito.service.ts

import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable, BehaviorSubject } from 'rxjs';
import { Carrito } from '../model/carrito.model';
import { CarritoItem } from '../model/carrito-item.model';
import { Producto } from '../model/producto.model';
import { enviroment } from '../enviroments/enviroments';
import { getCartToken } from '../core/cart-token';
import { tap ,  switchMap} from 'rxjs/operators'; 


@Injectable({
  providedIn: 'root',
})
export class GuestCarritoService {
  private base = `${enviroment.baseURL}/guest/cart`;
  private carritoSubject = new BehaviorSubject<Carrito | null>(null);
  carrito$ = this.carritoSubject.asObservable();

  constructor(private http: HttpClient) {}

  private paramsWithToken(): { params: HttpParams } {
    const token = getCartToken();
    console.log('Token enviado al backend:', getCartToken());
    return { params: new HttpParams().set('token', token) };
  }

  // Crear o recuperar el carrito
  createOrGet(): Observable<Carrito> {
    return this.http.post<Carrito>(this.base, {}, this.paramsWithToken());
  }

  // Obtener carrito
  get(): Observable<Carrito> {
    return this.http.get<Carrito>(this.base, this.paramsWithToken()).pipe(
      tap((carrito: Carrito) => this.carritoSubject.next(carrito)) 
    );
  }

  // Agregar producto al carrito
  addItem(productoId: number, cantidad: number): Observable<Carrito> {
    const body = { productoId, cantidad };
    return this.http.post<Carrito>(`${this.base}/items`, body, this.paramsWithToken()).pipe(
      tap((carrito: Carrito) => this.carritoSubject.next(carrito))  // Asegurarse de que carrito tenga el tipo correcto
    );
  }

  // Actualizar un item en el carrito
  updateItem(carritoItemId: number, cantidad: number): Observable<Carrito> {
    const body = { cantidad };
    return this.http.put<Carrito>(`${this.base}/items/${carritoItemId}`, body, this.paramsWithToken()).pipe(
      tap((carrito: Carrito) => this.carritoSubject.next(carrito))  // Asegurarse de que carrito tenga el tipo correcto
    );
  }

  // Eliminar item del carrito
  removeItem(carritoItemId: number): Observable<Carrito> {
  return this.http.delete<void>(`${this.base}/items/${carritoItemId}`, this.paramsWithToken()).pipe(
    switchMap(() => this.get()) // obtener el carrito actualizado
  );
}


  
 clear(): Observable<Carrito> {
  return this.http.delete<void>(`${this.base}/clear`, this.paramsWithToken()).pipe(
    switchMap(() => this.get()) // obtener el carrito actualizado
  );
}
}
