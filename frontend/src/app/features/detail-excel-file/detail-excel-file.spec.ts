import { ComponentFixture, TestBed } from '@angular/core/testing';

import { DetailExcelFile } from './detail-excel-file';

describe('DetailExcelFile', () => {
  let component: DetailExcelFile;
  let fixture: ComponentFixture<DetailExcelFile>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DetailExcelFile]
    })
    .compileComponents();

    fixture = TestBed.createComponent(DetailExcelFile);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
