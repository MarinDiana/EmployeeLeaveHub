import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class PdfService {
  private apiUrl = 'http://localhost:8081/api/pdf';
  constructor(private http: HttpClient) {}
  generatePdf(leaveRequestId: number): Observable<Blob> {
    return this.http.get(
      `${this.apiUrl}/${leaveRequestId}`,
      {
        responseType: 'blob'
      }
    );
  }
}
