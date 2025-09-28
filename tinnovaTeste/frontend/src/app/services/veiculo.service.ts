import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Veiculo } from '../model/veiculo.model';
import { BrandCount } from '../model/brandCount.model';




@Injectable({
  providedIn: 'root'
})
export class VeiculoService {

  private baseUrl = 'http://localhost:8080/veiculos';

  constructor(private http: HttpClient) { }

  getAll(): Observable<Veiculo[]> {
    return this.http.get<Veiculo[]>(this.baseUrl);
  }

  getById(id: number): Observable<Veiculo> {
    return this.http.get<Veiculo>(`${this.baseUrl}/${id}`);
  }

  getByAtributes(marca: string, ano: number, cor: string): Observable<Veiculo[]> {
    return this.http.get<Veiculo[]>(`${this.baseUrl}/${marca}/${ano}/${cor}`);
  }

  getLastWeek(): Observable<Veiculo[]> {
    return this.http.get<Veiculo[]>(`${this.baseUrl}/last-week`);
  }

  countByVendidoFalse(): Observable<number> {
    return this.http.get<number>(`${this.baseUrl}/disponiveis`);
  }

  countByBrand(marca: string): Observable<BrandCount> {
    return this.http.get<BrandCount>(`${this.baseUrl}/count/${marca}`);
  }

  save(veiculo: Veiculo): Observable<Veiculo> {
    return this.http.post<Veiculo>(this.baseUrl, veiculo);
  }

  update(id: number, veiculo: Veiculo): Observable<Veiculo> {
    return this.http.put<Veiculo>(`${this.baseUrl}/${id}`, veiculo);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }

  updatePatch(id: number, campos: Partial<Veiculo>): Observable<Veiculo> {
    return this.http.patch<Veiculo>(`${this.baseUrl}/${id}`, campos);
  }
}
