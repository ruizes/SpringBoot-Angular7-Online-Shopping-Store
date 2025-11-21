import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { PaypalService } from '../../services/paypal.service';
import { OrderService } from '../../services/order.service';

@Component({
  selector: 'app-payment-success',
  templateUrl: './payment-success.component.html',
  styleUrls: ['./payment-success.component.css']
})
export class PaymentSuccessComponent implements OnInit {

  orderId: number;
  paymentStatus: string = 'Processing';
  orderDetails: any;

  constructor(
    private route: ActivatedRoute,
    private paypalService: PaypalService,
    private orderService: OrderService,
    private router: Router
  ) { }

  ngOnInit() {
    const token = this.route.snapshot.queryParamMap.get('token');
    if (token) {
      this.paypalService.paymentSuccess(token).subscribe(
        (response) => {
          this.orderId = response.orderId;
          this.paymentStatus = 'Success';
          this.loadOrderDetails();
        },
        (error) => {
          console.error('Payment success processing failed:', error);
          this.paymentStatus = 'Failed';
        }
      );
    } else {
      this.paymentStatus = 'Invalid';
    }
  }

  loadOrderDetails() {
    if (this.orderId) {
      this.orderService.getOrder(this.orderId).subscribe(
        (response) => {
          this.orderDetails = response;
        },
        (error) => {
          console.error('Failed to load order details:', error);
        }
      );
    }
  }

  goToOrder() {
    if (this.orderId) {
      this.router.navigate(['/order', this.orderId]);
    }
  }

  continueShopping() {
    this.router.navigate(['/product']);
  }
}
