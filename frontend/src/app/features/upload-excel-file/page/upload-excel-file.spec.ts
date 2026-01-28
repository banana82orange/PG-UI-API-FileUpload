import { ComponentFixture, TestBed } from '@angular/core/testing';

import { UploadExcelFile } from './upload-excel-file';

describe('UploadExcelFile', () => {
  let component: UploadExcelFile;
  let fixture: ComponentFixture<UploadExcelFile>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [UploadExcelFile]
    })
    .compileComponents();

    fixture = TestBed.createComponent(UploadExcelFile);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
