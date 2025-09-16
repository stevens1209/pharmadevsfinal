import { Injectable } from '@angular/core';

import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { getCartToken } from '../core/cart-token';

import { enviroment } from '../enviroments/enviroments';
import { FacturaVenta } from './factura-venta';

@Injectable({
  providedIn: 'root',
})
export class GuesCheckoutService {
  private base = `${enviroment.baseURL}/guest/checkout`;
  constructor(private http: HttpClient) {}

  checkout(): Observable<FacturaVenta>{
    const params =  new HttpParams().set('token', getCartToken());
    return this.http.post<FacturaVenta>(this.base, { }, {params});
  }


}
