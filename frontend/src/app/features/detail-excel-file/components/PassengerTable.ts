import { CommonModule } from "@angular/common";
import { Component, Input, Output } from "@angular/core";
import { EventEmitter } from "@angular/core";
import { Passenger } from "../model/Passenger";
import { Router } from "@angular/router";
@Component({
  selector: 'app-passenger-table',
  imports: [CommonModule],
  templateUrl: './PassengerTable.html',
  styleUrl: './PassengerTable.css',
})
export class PassengerTable {
  constructor(private router: Router){}
  @Input() passengers: Passenger[] = [];
  @Input() filename: string = '';
  @Output() onEdit = new EventEmitter<Passenger>();
  @Output() downloadFile = new EventEmitter<void>();

  onCancel(){
    //redirect to home page
    this.router.navigate(['/']);
  }

  onDownload(){
    this.downloadFile.emit();
  }
}