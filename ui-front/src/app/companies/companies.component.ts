import { Component, OnInit} from '@angular/core';
import {HttpClient, HttpClientModule} from '@angular/common/http';
import {NgForOf, NgIf} from '@angular/common';
import {FormsModule, ReactiveFormsModule} from '@angular/forms';

@Component({
  selector: 'app-companies',
  imports: [
    NgForOf,
    HttpClientModule,
    FormsModule,
    ReactiveFormsModule,
    NgIf
  ],
  templateUrl: './companies.component.html',
  styleUrl: './companies.component.css'
})
export class CompaniesComponent implements OnInit{
  public companies:any;
  private url:string="http://localhost:8081/api/companies";

  showUpdateForm = false;
  selectedCompany: any = null;
  updatedPrice: number = 0;
  openUpdatePriceForm(company: any) {
    this.selectedCompany = company;
    this.updatedPrice = company.currentPrice;
    this.showUpdateForm = true;
  }
  closeUpdateForm() {
    this.showUpdateForm = false;
  }
  updateCompanyPrice(companyId: number) {
    const body = { currentPrice: this.updatedPrice };

    this.http.put(this.url+`/${companyId}`, body)
      .subscribe({
        next: (updatedCompany: any) => {
          alert("Price updated successfully!");

          // Update UI table
          const index = this.companies.findIndex((c: { id: number; }) => c.id === companyId);
          if (index !== -1) {
            this.companies[index].currentPrice = updatedCompany.currentPrice;
          }

          this.closeUpdateForm();
        },
        error: err => {
          console.error(err);
          alert("Failed to update price");
        }
      });
  }



  newCompany: any = {
    ipoDate: '',
    domain: null,
    name: null,
    currentPrice: null,
  };


  constructor(private http: HttpClient) { }
  ngOnInit(): void {
    this.http.get(this.url).subscribe({
      next: data =>{
        this.companies = data
        console.log(this.companies);
      },
      error :err => {
        console.log("Error occurred");
      }
    });
  }


  addCompany() {
    const body = {
      ...this.newCompany,
      ipoDate: new Date(this.newCompany.ipoDate).toISOString()
    };

    this.http.post(this.url, body)
      .subscribe({
        next: (created: any) => {
          alert('Company added successfully');
          this.companies.push(created);           // update table
          this.newCompany = { ipoDate: '', domain: null, name: null, currentPrice: null};
        },
        error: err => {
          console.error(err);
          alert('Company to add cotation');
        }
      });
  }


  deleteCompany(id: number) {
    if (!confirm('Are you sure you want to delete this Company?')) {
      return;
    }
    this.http.delete(this.url+`/${id}`)
      .subscribe({
        next: () => {
          // Remove from the table without refreshing everything
          this.companies = this.companies.filter((item: { id: number; }) => item.id !== id);
          alert('Company deleted successfully!');
        },
        error: err => {
          console.error(err);
          alert('Failed to delete this Company');
        }
      })
  }
}
