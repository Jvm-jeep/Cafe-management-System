import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class CustomerserviceService {
  private readonly apiUrl = environment.apiUrl;

  constructor(private http: HttpClient) {}

  getCustomerDetails(username: string, password: string): Observable<boolean> {
    return this.http.post<boolean>(`${this.apiUrl}/customers/login`, { username, password });
  }

  addCustomer(addcustomer: Object): Observable<Object> {
    return this.http.post(`${this.apiUrl}/addcustomer`, addcustomer);
  }

  updateCustomer(updatecustomer: Object): Observable<Object> {
    return this.http.put(`${this.apiUrl}/updatecustomer`, updatecustomer);
  }
}
