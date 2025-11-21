import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ReviewService {

  private baseUrl = '/api/reviews';

  constructor(private http: HttpClient) { }

  createReview(review: any): Observable<any> {
    return this.http.post(`${this.baseUrl}`, review);
  }

  updateReview(id: number, review: any): Observable<any> {
    return this.http.put(`${this.baseUrl}/${id}`, review);
  }

  deleteReview(id: number): Observable<any> {
    return this.http.delete(`${this.baseUrl}/${id}`);
  }

  getReviewsByProductId(productId: number, page: number, size: number): Observable<any> {
    return this.http.get(`${this.baseUrl}/product/${productId}?page=${page}&size=${size}`);
  }

  getReviewsByUserId(userId: number, page: number, size: number): Observable<any> {
    return this.http.get(`${this.baseUrl}/user/${userId}?page=${page}&size=${size}`);
  }

  getReviewById(id: number): Observable<any> {
    return this.http.get(`${this.baseUrl}/${id}`);
  }

  getProductRatingSummary(productId: number): Observable<any> {
    return this.http.get(`${this.baseUrl}/product/${productId}/rating-summary`);
  }

  addReply(reviewId: number, reply: any): Observable<any> {
    return this.http.post(`${this.baseUrl}/${reviewId}/replies`, reply);
  }

  updateReply(reviewId: number, replyId: number, reply: any): Observable<any> {
    return this.http.put(`${this.baseUrl}/${reviewId}/replies/${replyId}`, reply);
  }

  deleteReply(reviewId: number, replyId: number): Observable<any> {
    return this.http.delete(`${this.baseUrl}/${reviewId}/replies/${replyId}`);
  }

  getRepliesByReviewId(reviewId: number, page: number, size: number): Observable<any> {
    return this.http.get(`${this.baseUrl}/${reviewId}/replies?page=${page}&size=${size}`);
  }
}
