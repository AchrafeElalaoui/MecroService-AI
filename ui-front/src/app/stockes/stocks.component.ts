import {Component, OnInit} from '@angular/core';
import {HttpClient, HttpClientModule} from '@angular/common/http';
import {DatePipe, NgForOf} from '@angular/common';
import {FormsModule} from '@angular/forms';

@Component({
  selector: 'app-stockes',
  imports: [
    HttpClientModule,
    NgForOf,
    DatePipe,
    FormsModule
  ],
  templateUrl: './stocks.component.html',
  styleUrl: './stocks.component.css'
})
export class StocksComponent implements OnInit{
  public stocks : any;
  private url :string="http://localhost:8082/api/stocks";

  newStock: any = {
    stockDate: '',
    companyId: null,
    openValue: null,
    closeValue: null,
    volume: null
  };

  constructor(private http: HttpClient) { }
  ngOnInit(): void {
    this.http.get(this.url).subscribe({
      next: data =>{
        this.stocks = data
        console.log(this.stocks);
      },
      error :err => {
        console.log("Error occurred");
      }
    });
  }
  addCotation() {
    const body = {
      ...this.newStock,
      stockDate: new Date(this.newStock.stockDate).toISOString()
    };

    this.http.post(this.url, body)
      .subscribe({
        next: (created: any) => {
          alert('Cotation added successfully');
          this.stocks.push(created);           // update table
          this.newStock = { stockDate: '', companyId: null, openValue: null, closeValue: null, volume: null };
        },
        error: err => {
          console.error(err);
          alert('Failed to add cotation');
        }
      });
  }

  deleteCotation(id: number) {
    if (!confirm('Are you sure you want to delete this cotation?')) {
      return;
    }

    this.http.delete(this.url+`/${id}`)
      .subscribe({
        next: () => {
          // Remove from the table without refreshing everything
          this.stocks = this.stocks.filter((item: { id: number; }) => item.id !== id);
          alert('Cotation deleted successfully!');
        },
        error: err => {
          console.error(err);
          alert('Failed to delete this cotation');
        }
      });
  }
  updateCompanyPrice(companyId: number){
    this.http.patch(this.url+`/update-company-price/${companyId}`,{}).subscribe({
      next: (updatedCompany) => {
        alert('Company price updated successfully!');
      },
      error: err => {
        console.error(err);
        alert('Failed to update company price');
      }
    });
  }


}
