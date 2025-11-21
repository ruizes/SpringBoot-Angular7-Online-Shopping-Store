import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class PaypalService {

  private baseUrl = '/api/paypal';

  constructor(private http: HttpClient) { }

  createPayment(orderId: number): Observable<any> {
    return this.http.post(`${this.baseUrl}/create/${orderId}`, {});
  }

  capturePayment(orderId: string): Observable<any> {
    return this.http.post(`${this.baseUrl}/capture/${orderId}`, {});
  }

  getOrderDetails(orderId: string): Observable<any> {
    return this.http.get(`${this.baseUrl}/order/${orderId}`);
  }

  paymentSuccess(token: string): Observable<any> {
    return this.http.get(`${this.baseUrl}/success?token=${token}`);
  }

  paymentCancel(): Observable<any> {
    return this.http.get(`${this.baseUrl}/cancel`);
  }
}
