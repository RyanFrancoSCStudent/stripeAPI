import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class PaymentService {

  private apiUrl =
    'http://localhost:50000/api/v1/payments';

  constructor(private http: HttpClient) { }

  createCheckout(productId: number):
    Observable<{ url: string }> {

    return this.http.post<{ url: string }>(
      this.apiUrl + '/checkout/' + productId, {}
    );
  }

  verifyPayment(sessionId: string):
    Observable<{ status: string }> {

    return this.http.post<{ status: string }>(
      this.apiUrl + '/verify/' + encodeURIComponent(sessionId), {}
    );
  }
}