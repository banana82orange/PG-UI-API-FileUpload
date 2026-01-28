import { Injectable, inject } from "@angular/core";
import { ApiService } from "../../../api/apiService";
import { Passenger } from "../model/Passenger";
@Injectable({
  providedIn: 'root',
})
export class DownloadService {
  apiService = inject(ApiService);
  downloadExcelFile(passengers: Passenger[]) {
    this.apiService.downloadExcelFile(passengers).subscribe({
      next: (response: any) => {

            // ตอนนี้จะเรียก response.headers ได้แล้วไม่แดง
            const contentDisposition = response.headers.get('content-disposition');
            let fileName = 'template.xlsx';

            if (contentDisposition) {
                const fileNameMatch = contentDisposition.match(/filename=(.+)/);
                if (fileNameMatch.length > 1) {
                    fileName = fileNameMatch[1].replace(/['"]/g, '');
                }
            }

            // ข้อมูลไฟล์จริงๆ จะย้ายไปอยู่ใน .body แทน
            const blob = response.body;
            if (blob) {
                const url = window.URL.createObjectURL(blob);
                const a = document.createElement('a');
                a.href = url;
                a.download = fileName;
                document.body.appendChild(a);
                a.click();
                window.URL.revokeObjectURL(url);
                a.remove();
            }
        },
      error: (err) => {
        console.log(err);
      }
    });
  }
}