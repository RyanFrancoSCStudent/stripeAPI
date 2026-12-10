import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Product, ProductService } from './services/product.service';
import { PaymentService } from './services/payment.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App implements OnInit {

  products: Product[] = [];
  errorMessage = '';
  loading = true;
  paymentMessage = '';

  constructor(
    private productService: ProductService,
    private paymentService: PaymentService,
    private cdr: ChangeDetectorRef
  ) { }

  ngOnInit(): void {
    const params = new URLSearchParams(window.location.search);
    const sessionId = params.get('session_id');
    if (sessionId) {
      this.paymentService.verifyPayment(sessionId).subscribe({
        next: (data) => {
          if (data.status === 'PAID') {
            this.paymentMessage = 'Payment successful!';
          } else {
            this.paymentMessage = 'Payment unsuccessful.';
          }
          this.cdr.detectChanges();
        },
        error: (error) => {
          this.errorMessage = "Unable to verify payment.";
          this.cdr.detectChanges();
        }
      });
    } else if (params.get('cancelled') === 'true') {
      this.paymentMessage = 'Checkout cancelled.';  
    }
    this.productService.getProducts().subscribe({
      next: (data) => {
        console.log('Products received:', data);
        this.products = data;
        this.loading = false;
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error('Error loading products:', error);
        this.errorMessage = 'Unable to load products. Please try again.';
        this.loading = false;
        this.cdr.detectChanges();
      }
    });
  }

  buyNow(product: Product): void {

  this.paymentService.createCheckout(product.id).subscribe({
    next: (data) => {
      window.location.href = data.url;
    },
    error: (error) => {
        console.error('Error creating checkout:', error);
        this.errorMessage = 'Unable to open Stripe Checkout.';
        this.cdr.detectChanges();
      }
    });
  }
}