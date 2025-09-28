import { Component, OnInit } from '@angular/core';
import { VeiculoService } from './services/veiculo.service';
import { Veiculo } from './model/veiculo.model';
import { BrandCount } from './model/brandCount.model';
import { Brands } from './model/brands.model';
import { Colors } from './model/enumColor.model';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent implements OnInit {
  veiculos: Veiculo[] = [];
  brandCount: BrandCount | null = null;
  marcas!: Brands[];
  filterError: string | null = null;
  cores!: Colors[];
  currentVeiculo!: Veiculo;
  formMessage: string | null = null;

  constructor(private veiculoService: VeiculoService) {}

  ngOnInit(): void {
    this.marcas = Object.values(Brands) as Brands[];
    this.cores = Object.values(Colors) as Colors[];

    this.currentVeiculo = this.getEmptyVeiculo();

    this.veiculoService.getAll().subscribe({
      next: 
        (data) => this.veiculos = data,
      error: 
        (err) => console.error(err)
    });

    
  }

  getEmptyVeiculo(): Veiculo {
    return {
      veiculo: '',
      marca: this.marcas[0],
      cor: this.cores[0],
      ano: new Date().getFullYear(),
      descricao: '',
      vendido: false
    };
  }
  
  onSubmit() {
    if (this.currentVeiculo.id) {
      this.veiculoService.update(this.currentVeiculo.id, this.currentVeiculo)
        .subscribe({
          next: v => {
            this.formMessage = 'Veículo atualizado com sucesso!';
            this.loadAll();
            this.resetForm();
          },
          error: err => this.formMessage = 'Erro ao atualizar veículo.'
        });
    } else {
      this.veiculoService.save(this.currentVeiculo)
        .subscribe({
          next: v => {
            this.formMessage = 'Veículo cadastrado com sucesso!';
            this.loadAll();
            this.resetForm();
          },
          error: err => this.formMessage = 'Erro ao cadastrar veículo.'
        });
    }
  }
  
  editVeiculo(veiculo: Veiculo) {
    this.currentVeiculo = { ...veiculo };
  }

  patchVendido(id: number, vendido: boolean) {
    this.veiculoService.updatePatch(id, { vendido })
      .subscribe({
        next: () => {
          this.formMessage = 'Status atualizado com sucesso!';
          this.loadAll();
        },
        error: () => {
          this.formMessage = 'Erro ao atualizar status.';
        }
      });
  }

  deleteVeiculo(id: number) {
    if (confirm('Tem certeza que deseja excluir este veículo?')) {
      this.veiculoService.delete(id).subscribe({
        next: () => {
          this.formMessage = 'Veículo excluído com sucesso!';
          this.loadAll();
        },
        error: () => {
          this.formMessage = 'Erro ao excluir veículo.';
        }
      });
    }
  }
  
  resetForm() {
    this.currentVeiculo = this.getEmptyVeiculo();
    this.formMessage = null;
  }

  loadLastWeek() {
    this.veiculoService.getLastWeek().subscribe(data => this.veiculos = data);
  }
  
filterByAttributes(marcaStr: string, anoStr: string, cor: string) {
  const marcaEnum: Brands = Brands[marcaStr as keyof typeof Brands];
  const ano = Number(anoStr);

  this.veiculoService.getByAtributes(marcaEnum, ano, cor)
    .subscribe({
      next: data => {
        this.veiculos = data;
        this.filterError = null; 
      },
      error: err => {
        this.veiculos = [];
        this.filterError = "Nenhum veículo encontrado.";
      }
    });
}

  loadAll() {
    this.veiculoService.getAll().subscribe(data => this.veiculos = data);
  }

  loadByBrand(marcaStr: string) {
    const marcaEnum: Brands = Brands[marcaStr as keyof typeof Brands];
    this.veiculoService.countByBrand(marcaEnum).subscribe(data => this.brandCount = data);
  }

  loadAvailable() {
    this.veiculoService.countByVendidoFalse()
      .subscribe(count => alert('Veículos disponíveis: ' + count));
  }
}
