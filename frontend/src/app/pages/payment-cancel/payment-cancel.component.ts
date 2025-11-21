import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { PaypalService } from '../../services/paypal.service';

@Component({
  selector: 'app-payment-cancel',
  templateUrl: './payment-cancel.component.html',
  styleUrls: ['./payment-cancel.component.css']
})
export class PaymentCancelComponent implements OnInit {

  constructor(
    private paypalService: PaypalService,
    private router: Router
  ) { }

  ngOnInit() {
    this.paypalService.paymentCancel().subscribe(
      (response) => {
        console.log('Payment canceled:', response);
      },
      (error) => {
        console.error('Payment cancel processing failed:', error);
      }
    );
  }

  continueShopping() {
    this.router.navigate(['/product']);
  }

  goToCart() {
    this.router.navigate(['/cart']);
  }
}
