import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Passenger } from "../features/detail-excel-file/model/Passenger";
@Injectable({
    providedIn: 'root'
})
export class ApiService {
    constructor(private http: HttpClient) {}

    uploadExcelFile(flightno: string, file: File) {
        const formData = new FormData();
        formData.append('flightno', flightno);
        formData.append('file', file);
        return this.http.post<ApiResponse>('http://localhost:8080/api/upload', formData);
    }
    downloadExcelFile(passengers: Passenger[]) {
        console.log(Array.isArray(passengers));
        return this.http.post('http://localhost:8080/api/download', passengers, { observe: 'response', responseType: 'blob' });
    }

}