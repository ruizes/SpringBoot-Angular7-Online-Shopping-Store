import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class PaymentService {

  private baseUrl = 'http://localhost:8080/api/payment';

  constructor(private http: HttpClient) { }

  /**
   * Create a PayPal payment
   * @param orderId Order ID
   * @returns Observable with payment approval URL
   */
  createPayment(orderId: number): Observable<any> {
    return this.http.post(`${this.baseUrl}/create/${orderId}`, {});
  }

  /**
   * Execute a PayPal payment
   * @param paymentId Payment ID
   * @param payerId Payer ID
   * @returns Observable with payment execution result
   */
  executePayment(paymentId: string, payerId: string): Observable<any> {
    return this.http.post(`${this.baseUrl}/execute`, {}, { params: { paymentId, payerId } });
  }

  /**
   * Get payment information by order ID
   * @param orderId Order ID
   * @returns Observable with payment information
   */
  getPaymentByOrderId(orderId: number): Observable<any> {
    return this.http.get(`${this.baseUrl}/order/${orderId}`);
  }
}
