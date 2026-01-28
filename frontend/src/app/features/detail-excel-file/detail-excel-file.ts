import { Component, inject } from '@angular/core';
import { PassengerForm } from './components/PassengerForm';
import { PassengerTable } from './components/PassengerTable';
import { Passenger } from './model/Passenger';
import { Router } from '@angular/router';
import { DownloadService } from './services/downloadService';
@Component({
  selector: 'app-detail-excel-file',
  imports: [PassengerForm, PassengerTable],
  templateUrl: './detail-excel-file.html',
  styleUrl: './detail-excel-file.css',
})
export class DetailExcelFile {
    downloadService = inject(DownloadService);
    passengers: Passenger[] = [];
    selectedPassenger: Passenger | null = null;
    router = inject(Router);
    filename: string = '';
    ngOnInit() {
      const state = history.state;
      if (state && state.passengers) {
        this.passengers = state.passengers;
        this.passengers.forEach((p,index) => {
          p.no = index + 1;

        });
        this.filename = state.filename;
      } else {
        console.warn('No passengers found in state. User might have refreshed the page.');
      }
    }
    editRow(passenger: Passenger) {
      this.selectedPassenger = { ...passenger };
    }
    onSave(passenger: Passenger  ) {
      this.selectedPassenger = null;
      this.passengers[passenger.no!-1] = passenger;
    }
    onDownload(){
      this.downloadService.downloadExcelFile(this.passengers);
    }
}
