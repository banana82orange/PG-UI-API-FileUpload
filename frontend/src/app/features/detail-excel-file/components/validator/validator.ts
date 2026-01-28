import { AbstractControl, ValidationErrors } from '@angular/forms';


export function validateDate(control: AbstractControl): ValidationErrors | null {
  if (!control.value) return null;
    const selectedDate = new Date(control.value);
    const today = new Date();
    selectedDate.setHours(0, 0, 0, 0);
    today.setHours(0, 0, 0, 0);

    if (isNaN(selectedDate.getTime())) {
      return { invalidDate: true };
    }
    if (selectedDate > today) {
      return { futureDate: true };
    }

    return null;
  }
   export function validateGender(control: AbstractControl): ValidationErrors | null {
    const validOptions = ['Male', 'Female', 'Unknown'];
    if (!control.value) {
      return null;
    }
    const isValid = validOptions.includes(control.value);
    return isValid ? null : { invalidGender: true };
  }