import { Injectable, inject, signal } from '@angular/core';
import { Router } from '@angular/router';
import { ApiService } from '../../../api/apiService';

@Injectable({
  providedIn: 'root',
})
export class UploadExcelService {
  apiService = inject(ApiService);
  errorMessages = signal<string[]>([]);
  constructor(private router: Router) { }
  uploadExcelFile(flightno: string, file: File) {
    //cal api
    this.apiService.uploadExcelFile(flightno, file).subscribe({
      next: (res) => {
      if (res.data.hasError) {
        this.errorMessages.set(res.data.errorMessages);
      }
      else {
        this.router.navigate(['/detail'], { state: { passengers: res.data.data , filename: file.name} });
      }
        // this.router.navigate(['/detail']);
      },
      error: (err) => {
        console.log(err);
      }
    });
  }
}
