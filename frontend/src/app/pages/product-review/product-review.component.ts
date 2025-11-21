import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ReviewService } from '../../services/review.service';
import { AuthGuard } from '../../_guards/auth.guard';
import { UserService } from '../../services/user.service';

@Component({
  selector: 'app-product-review',
  templateUrl: './product-review.component.html',
  styleUrls: ['./product-review.component.css']
})
export class ProductReviewComponent implements OnInit {

  productId: number;
  reviews: any[] = [];
  currentUser: any;
  newReview: any = {
    rating: 5,
    comment: '',
    images: []
  };
  currentPage = 0;
  totalPages = 0;
  totalReviews = 0;
  ratingSummary: any = {
    averageRating: 0,
    totalReviews: 0,
    ratingCounts: [0, 0, 0, 0, 0]
  };
  isLoggedIn: boolean = false;
  isAdmin: boolean = false;

  constructor(
    private route: ActivatedRoute,
    private reviewService: ReviewService,
    private authGuard: AuthGuard,
    private userService: UserService,
    private router: Router
  ) { }

  ngOnInit() {
    this.productId = +this.route.snapshot.paramMap.get('id');
    this.isLoggedIn = this.authGuard.isLoggedIn();
    this.currentUser = this.userService.getCurrentUser();
    this.isAdmin = this.currentUser && (this.currentUser.role === 'ROLE_ADMIN' || this.currentUser.role === 'ROLE_MANAGER');
    this.loadReviews();
    this.loadRatingSummary();
  }

  loadReviews(page: number = 0) {
    this.reviewService.getReviewsByProductId(this.productId, page, 10).subscribe(
      (response) => {
        this.reviews = response.content;
        this.currentPage = response.number;
        this.totalPages = response.totalPages;
        this.totalReviews = response.totalElements;
      },
      (error) => {
        console.error('Failed to load reviews:', error);
      }
    );
  }

  loadRatingSummary() {
    this.reviewService.getProductRatingSummary(this.productId).subscribe(
      (response) => {
        this.ratingSummary = response;
      },
      (error) => {
        console.error('Failed to load rating summary:', error);
      }
    );
  }

  submitReview() {
    if (!this.isLoggedIn) {
      this.router.navigate(['/login']);
      return;
    }

    const reviewData = {
      productId: this.productId,
      userId: this.currentUser.id,
      rating: this.newReview.rating,
      comment: this.newReview.comment,
      images: this.newReview.images
    };

    this.reviewService.createReview(reviewData).subscribe(
      (response) => {
        console.log('Review submitted successfully:', response);
        this.newReview = {
          rating: 5,
          comment: '',
          images: []
        };
        this.loadReviews();
        this.loadRatingSummary();
      },
      (error) => {
        console.error('Failed to submit review:', error);
      }
    );
  }

  deleteReview(reviewId: number) {
    if (confirm('Are you sure you want to delete this review?')) {
      this.reviewService.deleteReview(reviewId).subscribe(
        () => {
          console.log('Review deleted successfully');
          this.loadReviews();
          this.loadRatingSummary();
        },
        (error) => {
          console.error('Failed to delete review:', error);
        }
      );
    }
  }

  onPageChange(page: number) {
    this.loadReviews(page);
  }

  getStarRating(rating: number) {
    return Array(rating).fill(0);
  }

  getEmptyStarRating(rating: number) {
    return Array(5 - rating).fill(0);
  }

  getRatingPercentage(rating: number) {
    return (this.ratingSummary.ratingCounts[rating - 1] / this.ratingSummary.totalReviews) * 100;
  }
}
