import { Component, EventEmitter, Input, Output, signal } from "@angular/core";
import { FormControl, FormGroup, Validators, ReactiveFormsModule, AbstractControl , ValidationErrors} from "@angular/forms";
import { Passenger } from "../model/Passenger";
import { validateDate, validateGender } from './validator/validator';
@Component({
  selector: 'app-passenger-form',
  imports: [ReactiveFormsModule],
  templateUrl: './PassengerForm.html',
  styleUrl: './PassengerForm.css',
})
export class PassengerForm {
  isEdit = signal(false);
  isSubmitted = false;
  @Input() set selectedData(val: Passenger | null) {
   if (val) {
      const formattedData = { ...val };
      if (val.dob && val.dob.includes('/')) {
        formattedData.dob = val.dob.split('/').reverse().join('-');
      }
      this.fg.patchValue(formattedData);
      this.isEdit.set(true);
    }
  }
  @Output() onSave = new EventEmitter<Passenger>();

  fg = new FormGroup({
    no: new FormControl(0),
    firstName: new FormControl('', [Validators.required, Validators.pattern('^[A-Z][a-z]+$') , Validators.maxLength(20)]),
    lastName: new FormControl('', [Validators.required, Validators.pattern('^[A-Z][a-z]+$') , Validators.maxLength(20)]),
    gender: new FormControl('', [Validators.required, validateGender]),
    dob: new FormControl('', [Validators.required, validateDate]),
    nationality: new FormControl('', [Validators.required , Validators.pattern('^[A-Z]{3}') ]),
  });




  save() {
    this.isSubmitted = true;
    if (this.fg.valid) {
      const formValue = { ...this.fg.value } as Passenger;
      if (formValue.dob && formValue.dob.includes('-')) {
        formValue.dob = formValue.dob.split('-').reverse().join('/');
      }
      this.onSave.emit(formValue);
      this.isEdit.set(false);
      this.fg.reset();
      this.isSubmitted = false;
    }

  }
  clear(){
    this.fg.reset();
    this.isSubmitted = false;
    this.isEdit.set(false);
  }



}