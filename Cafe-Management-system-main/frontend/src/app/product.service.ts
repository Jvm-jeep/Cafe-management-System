import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class ProductService {
  private readonly apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  getProducts(): Observable<any> {
    return this.http.get(`${this.apiUrl}/product`);
  }

  addProduct(addproduct: Object): Observable<Object> {
    return this.http.post(`${this.apiUrl}/addproduct`, addproduct);
  }

  updateProduct(updateproduct: Object): Observable<Object> {
    return this.http.put(`${this.apiUrl}/updateproduct`, updateproduct);
  }

  deleteProduct(id: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/deleteproduct/${id}`);
  }
}
