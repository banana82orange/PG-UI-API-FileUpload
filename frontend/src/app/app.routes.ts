import { Routes } from '@angular/router';
import { UploadExcelFile } from './features/upload-excel-file/page/upload-excel-file';
import { DetailExcelFile } from './features/detail-excel-file/detail-excel-file';

export const routes: Routes = [

    {
        path: '',
        component: UploadExcelFile
    },
    {
        path: 'detail',
        component: DetailExcelFile
    }
];
