import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { ProductoService } from '../../services/producto.service';
import { Producto } from '../../models/producto.model';

@Component({
    selector: 'app-formulario-producto',
    standalone: true,
    imports: [CommonModule, ReactiveFormsModule, RouterLink],
    template: `
        <div class="card fade-in">
            <div class="card-header">
                <h4 class="mb-0">
                    <i class="bi {{ esModoEdicion ? 'bi-pencil' : 'bi-plus-circle' }}"></i>
                    {{ esModoEdicion ? 'Editar Producto' : 'Nuevo Producto' }}
                </h4>
            </div>
            <div class="card-body">
                <!-- Alerta de éxito -->
                @if (mensajeExito) {
                    <div class="alert alert-success alert-dismissible fade show" role="alert">
                        <i class="bi bi-check-circle"></i> {{ mensajeExito }}
                        <button type="button" class="btn-close" (click)="mensajeExito = ''"></button>
                    </div>
                }

                <!-- Alerta de error -->
                @if (mensajeError) {
                    <div class="alert alert-danger alert-dismissible fade show" role="alert">
                        <i class="bi bi-exclamation-triangle"></i> {{ mensajeError }}
                        <button type="button" class="btn-close" (click)="mensajeError = ''"></button>
                    </div>
                }

                <form [formGroup]="productoForm" (ngSubmit)="onSubmit()">
                    <!-- Campo: Nombre -->
                    <div class="mb-3">
                        <label for="nombre" class="form-label">Nombre *</label>
                        <input type="text"
                               id="nombre"
                               class="form-control"
                               [class.is-invalid]="nombreInvalid"
                               formControlName="nombre"
                               placeholder="Ingrese el nombre del producto">
                        @if (nombreInvalid) {
                            <div class="invalid-feedback">
                                El nombre es obligatorio.
                            </div>
                        }
                    </div>

                    <!-- Campo: Descripción -->
                    <div class="mb-3">
                        <label for="descripcion" class="form-label">Descripción</label>
                        <textarea id="descripcion"
                                  class="form-control"
                                  formControlName="descripcion"
                                  rows="3"
                                  placeholder="Ingrese una descripción del producto (opcional)"></textarea>
                    </div>

                    <!-- Campos: Precio y Stock -->
                    <div class="row">
                        <div class="col-md-6 mb-3">
                            <label for="precio" class="form-label">Precio *</label>
                            <div class="input-group">
                                <span class="input-group-text">€</span>
                                <input type="number"
                                       id="precio"
                                       class="form-control"
                                       [class.is-invalid]="precioInvalid"
                                       formControlName="precio"
                                       step="0.01"
                                       min="0.01"
                                       placeholder="0.00">
                                @if (precioInvalid) {
                                    <div class="invalid-feedback">
                                        El precio debe ser mayor a 0.
                                    </div>
                                }
                            </div>
                        </div>

                        <div class="col-md-6 mb-3">
                            <label for="stock" class="form-label">Stock *</label>
                            <input type="number"
                                   id="stock"
                                   class="form-control"
                                   [class.is-invalid]="stockInvalid"
                                   formControlName="stock"
                                   min="0"
                                   placeholder="0">
                            @if (stockInvalid) {
                                <div class="invalid-feedback">
                                    El stock no puede ser negativo.
                                </div>
                            }
                        </div>
                    </div>

                    <!-- Campo: Usuario de creación (solo visible, no editable) -->
                    @if (!esModoEdicion) {
                        <div class="mb-3">
                            <label for="usuarioCreacion" class="form-label">Usuario *</label>
                            <input type="text"
                                   id="usuarioCreacion"
                                   class="form-control"
                                   [class.is-invalid]="usuarioCreacionInvalid"
                                   formControlName="usuarioCreacion"
                                   placeholder="Ingrese su nombre de usuario">
                            @if (usuarioCreacionInvalid) {
                                <div class="invalid-feedback">
                                    El usuario es obligatorio.
                                </div>
                            }
                        </div>
                    }

                    <!-- Botones de acción -->
                    <div class="d-flex gap-2 justify-content-end">
                        <a routerLink="/productos" class="btn btn-secondary">
                            <i class="bi bi-x-circle"></i> Cancelar
                        </a>
                        <button type="submit"
                                class="btn btn-primary"
                                [disabled]="productoForm.invalid || guardando">
                            @if (guardando) {
                                <span class="spinner-border spinner-border-sm me-1"></span>
                            }
                            <i class="bi bi-check-circle"></i>
                            {{ esModoEdicion ? 'Actualizar' : 'Guardar' }}
                        </button>
                    </div>
                </form>
            </div>
        </div>
    `
})
export class FormularioProductoComponent implements OnInit {
    productoForm!: FormGroup;
    esModoEdicion = false;
    productoId: number | null = null;
    guardando = false;
    mensajeExito = '';
    mensajeError = '';

    constructor(
        private fb: FormBuilder,
        private route: ActivatedRoute,
        private router: Router,
        private productoService: ProductoService
    ) {}

    ngOnInit(): void {
        this.inicializarFormulario();
        this.verificarModoEdicion();
    }

    /**
     * Inicializa el formulario reactivo con validaciones.
     */
    inicializarFormulario(): void {
        this.productoForm = this.fb.group({
            nombre: ['', [Validators.required, Validators.minLength(1)]],
            descripcion: [''],
            precio: [null, [Validators.required, Validators.min(0.01)]],
            stock: [null, [Validators.required, Validators.min(0)]],
            usuarioCreacion: ['SYSTEM_USER']
        });
    }

    /**
     * Verifica si está en modo edición consultando el parámetro de ruta.
     */
    verificarModoEdicion(): void {
        const idParam = this.route.snapshot.paramMap.get('id');
        if (idParam) {
            this.productoId = +idParam;
            this.esModoEdicion = true;
            this.cargarProducto();
        }
    }

    /**
     * Carga los datos del producto a editar.
     */
    cargarProducto(): void {
        if (this.productoId === null) return;

        this.productoService.obtenerPorId(this.productoId).subscribe({
            next: (producto: Producto) => {
                this.productoForm.patchValue({
                    nombre: producto.nombre,
                    descripcion: producto.descripcion,
                    precio: producto.precio,
                    stock: producto.stock
                });
            },
            error: (error) => {
                this.mensajeError = error.message;
            }
        });
    }

    /**
     * Obtiene el valor del campo nombre.
     */
    get nombreInvalid(): boolean {
        const campo = this.productoForm.get('nombre');
        return campo ? campo.invalid && campo.touched : false;
    }

    /**
     * Obtiene el valor del campo precio.
     */
    get precioInvalid(): boolean {
        const campo = this.productoForm.get('precio');
        return campo ? campo.invalid && campo.touched : false;
    }

    /**
     * Obtiene el valor del campo stock.
     */
    get stockInvalid(): boolean {
        const campo = this.productoForm.get('stock');
        return campo ? campo.invalid && campo.touched : false;
    }

    /**
     * Obtiene el valor del campo usuarioCreacion.
     */
    get usuarioCreacionInvalid(): boolean {
        const campo = this.productoForm.get('usuarioCreacion');
        return campo ? campo.invalid && campo.touched : false;
    }

    /**
     * Maneja el envío del formulario.
     */
    onSubmit(): void {
        if (this.productoForm.invalid) {
            this.productoForm.markAllAsTouched();
            return;
        }

        this.guardando = true;
        this.mensajeExito = '';
        this.mensajeError = '';

        const datosProducto = this.productoForm.value;

        if (this.esModoEdicion && this.productoId !== null) {
            this.productoService.actualizar(this.productoId, datosProducto).subscribe({
                next: () => {
                    this.mensajeExito = 'Producto actualizado exitosamente.';
                    this.guardando = false;
                    setTimeout(() => this.router.navigate(['/productos']), 1500);
                },
                error: (error) => {
                    this.mensajeError = error.message;
                    this.guardando = false;
                }
            });
        } else {
            this.productoService.crear(datosProducto).subscribe({
                next: () => {
                    this.mensajeExito = 'Producto creado exitosamente.';
                    this.guardando = false;
                    setTimeout(() => this.router.navigate(['/productos']), 1500);
                },
                error: (error) => {
                    this.mensajeError = error.message;
                    this.guardando = false;
                }
            });
        }
    }
}
