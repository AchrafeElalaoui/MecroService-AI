import { Routes } from '@angular/router';
import {CompaniesComponent} from './companies/companies.component';
import { StocksComponent} from './stockes/stocks.component';

export const routes: Routes = [
  {path :"companies",component: CompaniesComponent},
  {path :"stocks",component: StocksComponent}
];
