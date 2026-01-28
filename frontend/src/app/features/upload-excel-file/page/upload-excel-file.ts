import { Component, inject, signal } from '@angular/core';
import { FormControl, ReactiveFormsModule, Validators } from '@angular/forms';
import { UploadExcelService } from '../services/upload-excel-service';
@Component({
  selector: 'app-upload-excel-file',
  imports: [ReactiveFormsModule],
  templateUrl: './upload-excel-file.html',
  styleUrl: './upload-excel-file.css',
})
export class UploadExcelFile {
  uploadExcelService = inject(UploadExcelService);
  isFlightNoValid = signal<boolean>(false);
  isFileValid = signal<boolean>(false);
  errorMessage: string | null = null;
  selectedFileName = signal<string>('');
  selectedFile: File | null = null;
  errors = this.uploadExcelService.errorMessages
  flightno = new FormControl('', [
    Validators.required,
    Validators.pattern('^[A-Z]{2}[0-9]{2,4}$')
  ]);


  onFileChange(event: any) {
    const MAX_FILE_SIZE = 1048576;
    const file = event.target.files[0];
    this.errorMessage = null;
    if (!file) {
      return;
    }
    if (file) {
      if (file.size > MAX_FILE_SIZE) {
        this.errorMessage = 'File size must be less than 1 MB';
        event.target.value = '';
        return;
      }
      if (!file.name.endsWith('.xlsx')) {
        this.errorMessage = 'Please select only .xlsx files';
        alert(this.errorMessage);
        event.target.value = '';
        return;
      }
      this.selectedFile = file;
      this.isFileValid.set(false);
    }
    this.selectedFileName.set(file.name);

  }

  onSubmit() {
    if (!this.flightno.valid) {
      this.isFlightNoValid.set(true);
    }
    if (!this.selectedFile) {
      this.isFileValid.set(true);
      return;
    }
    if (this.flightno.valid && this.selectedFile) {
      this.isFlightNoValid.set(false);
      this.isFileValid.set(false);
      this.uploadExcelService.uploadExcelFile(this.flightno.value!, this.selectedFile);
    }

  }
  onCancel() {
    this.flightno.reset();
    this.selectedFile = null;
    this.selectedFileName.set('');
    this.isFlightNoValid.set(false);
    this.isFileValid.set(false);
  }
}
