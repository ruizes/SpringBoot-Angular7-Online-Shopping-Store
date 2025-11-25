import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ReviewService {

  private baseUrl = 'http://localhost:8080/api/reviews';

  constructor(private http: HttpClient) { }

  /**
   * Submit a product review
   * @param review Review data
   * @returns Observable with saved review
   */
  submitReview(review: any): Observable<any> {
    return this.http.post(`${this.baseUrl}`, review);
  }

  /**
   * Upload review images
   * @param images List of review images
   * @returns Observable with saved images
   */
  uploadReviewImages(images: any[]): Observable<any[]> {
    return this.http.post<any[]>(`${this.baseUrl}/images`, images);
  }

  /**
   * Add a review reply
   * @param reply Reply data
   * @returns Observable with saved reply
   */
  addReviewReply(reply: any): Observable<any> {
    return this.http.post(`${this.baseUrl}/replies`, reply);
  }

  /**
   * Get reviews by product ID
   * @param productId Product ID
   * @param status Review status (optional)
   * @returns Observable with list of reviews
   */
  getReviewsByProductId(productId: string, status?: string): Observable<any[]> {
    const params = status ? { status } : {};
    return this.http.get<any[]>(`${this.baseUrl}/product/${productId}`, { params });
  }

  /**
   * Get reviews by user ID
   * @param userId User ID
   * @returns Observable with list of reviews
   */
  getReviewsByUserId(userId: number): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/user/${userId}`);
  }

  /**
   * Get review by ID
   * @param reviewId Review ID
   * @returns Observable with review data
   */
  getReviewById(reviewId: number): Observable<any> {
    return this.http.get(`${this.baseUrl}/${reviewId}`);
  }

  /**
   * Update review status
   * @param reviewId Review ID
   * @param status New status
   * @returns Observable with updated review
   */
  updateReviewStatus(reviewId: number, status: string): Observable<any> {
    return this.http.put(`${this.baseUrl}/${reviewId}/status`, {}, { params: { status } });
  }

  /**
   * Delete review by ID
   * @param reviewId Review ID
   * @returns Observable with response
   */
  deleteReviewById(reviewId: number): Observable<any> {
    return this.http.delete(`${this.baseUrl}/${reviewId}`);
  }

  /**
   * Calculate average rating for a product
   * @param productId Product ID
   * @returns Observable with average rating
   */
  calculateAverageRating(productId: string): Observable<any> {
    return this.http.get(`${this.baseUrl}/product/${productId}/average-rating`);
  }
}
