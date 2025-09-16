import { Component,ElementRef,OnInit,TemplateRef,ViewChild,viewChild } from '@angular/core';
import { Producto } from '../../model/producto.model';
import { MatTableDataSource } from '@angular/material/table';
import { ProductoService } from '../../services/producto';
import { MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { ViewportRuler } from '@angular/cdk/scrolling';
import Swal from 'sweetalert2';
import { NgForm } from '@angular/forms';
import { MatDialog } from '@angular/material/dialog';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-producto',
  standalone: false,
  templateUrl: './producto.html',
  styleUrl: './producto.css'
})
export class ProductoComponent implements OnInit {
  productos: Producto[] = [];
  producto: Producto = {} as Producto;
  editar: boolean = false;
  idEditar: number | null = null;
  dataSource!: MatTableDataSource<Producto>;
  selectedFile!: File;
  imagenPreview: string = "";
  productoSeleccionado: Producto | null = null;



  mostrarColumnas: String[] = ['detalles','idProducto', 'nombre', 'descripcion', 'unidadMedida','categoria','preciobase','stock','acciones'];

  @ViewChild('formularioProducto') formularioProducto!: ElementRef;
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;
  @ViewChild('modalProducto') modalProducto!: TemplateRef<any>;
  @ViewChild('modalDetalles') modalDetalles!: TemplateRef<any>;

  constructor(
    private productoService: ProductoService,
    private dialog: MatDialog,
    private http: HttpClient,  
  ){}

  ngOnInit(): void {
    this.findAll();
  }

  findAll(): void {
    this.productoService.findAll().subscribe(data => {
      this.dataSource = new MatTableDataSource(data);
      this.dataSource.paginator = this.paginator;
      this.dataSource.sort = this.sort;
    });
  }

  save(): void {
    this.productoService.save(this.producto).subscribe(() => {
      this.producto = {} as Producto;
      this.findAll();
    });
  }

  update(): void {
    if (this.idEditar !== null) {
      this.productoService.update(this.idEditar, this.producto).subscribe(() => {
        this.producto = {} as Producto;
        this.editar = false;
        this.idEditar = null;
        this.findAll();
      });
    }
  }

  delete(): void {
    Swal.fire({
    title: 'Desea eliminar el dato?',
    text: 'esta opcion no se puede deshacer',
    icon: 'warning',
    showCancelButton: true,
    confirmButtonText:'Si, eliminar',
    cancelButtonText: 'Cancelar',
    confirmButtonColor: '#d33',
    cancelButtonColor: '#3085d6'

    }).then((result) => {
      if(result.isConfirmed){
        this.productoService.delete(this.producto.idProducto).subscribe(() => {
          this.findAll();
          Swal.fire('Eliminado!', 'El producto ha sido eliminado.', 'success');
        });
      }else{
      this.producto = {} as Producto;
     }
    });
  }

  editarProducto(producto: Producto): void {
    this.producto = { ...producto };
    this.editar = true;
    this.idEditar = producto.idProducto;

    setTimeout(() => {
      this.formularioProducto.nativeElement.scrollIntoView({ behavior: 'smooth', block: 'start'});
    }, 100);
  }

  editarProductoCancelar(form: NgForm): void {
    this.editar = false;
    this.idEditar = null;
    this.producto = {} as Producto;
    form.resetForm();
  }

  guardarProductos(): void {
    if (this.editar && this.idEditar !== null) {
      this.update();
    }else{
      this.save();
    }
    this.dialog.closeAll();

  }

  buscarProductos(event: Event){
    const filtro = (event.target as HTMLInputElement).value;
    this.dataSource.filter = filtro.trim().toLowerCase();
  }


  abrirModal(producto?: Producto): void{
    if(producto){
      this.producto = {...producto};
      this.editar = true;
      this.idEditar = producto.idProducto;
  }else{
    this.producto = {} as Producto;
    this.editar = false;
    this.idEditar= null;
  }
  this.dialog.open(this.modalProducto, {
    width: '800px',
    disableClose: true
  });
}

onFileSelected(event: any){
  this.selectedFile = event.target.files[0];
}

subirImagen(): void{
  const formData = new FormData
  formData.append("file", this.selectedFile);

  if(this.producto.imagen){
    formData.append("oldImage", this.producto.imagen);
  }

  this.http.post<{ruta: string}>('http://localhost:8080/api/upload-portada', formData)
    .subscribe(res => {
      this.producto.imagen = res.ruta;
      this.imagenPreview = res.ruta;
    });
}

abrirModalDetalles(producto: Producto): void {
  this.productoSeleccionado= producto;
  this.dialog.open(this.modalDetalles, {
    width: '500px'
  });
}

cerrarModal(): void{
  this.dialog.closeAll();
  this.productoSeleccionado = null;
}
}