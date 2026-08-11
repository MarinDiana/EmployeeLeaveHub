import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Department {
  deptId?: number;
  departmentName: string;
  manager?: string;
  maxAbsentEmployees?: number;
}

@Injectable({
  providedIn: 'root'
})
export class DepartmentService {
  private apiUrl = 'http://localhost:8081/api/departments';
  constructor(
    private http: HttpClient
  ) {}
  getDepartments(): Observable<Department[]> {
    return this.http.get<Department[]>(this.apiUrl);
  }
  createDepartment(department: Department): Observable<Department> {
    return this.http.post<Department>(
      this.apiUrl,
      department
    );
  }
  updateDepartment(
    id: number,
    department: Department
  ): Observable<Department> {
    return this.http.put<Department>(
      `${this.apiUrl}/${id}`,
      department
    );
  }
  deleteDepartment(id: number): Observable<void> {
    return this.http.delete<void>(
      `${this.apiUrl}/${id}`
    );
  }
}
