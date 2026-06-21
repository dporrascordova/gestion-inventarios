import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { Producto } from '../../models/producto.model';
import { ProductoService } from '../../services/producto.service';

@Component({
    selector: 'app-lista-productos',
    standalone: true,
    imports: [CommonModule, RouterLink],
    template: `
        <div class="card fade-in">
            <div class="card-header d-flex justify-content-between align-items-center">
                <h4 class="mb-0">
                    <i class="bi bi-list-ul"></i> Listado de Productos
                </h4>
                <a routerLink="/productos/nuevo" class="btn btn-primary">
                    <i class="bi bi-plus-circle"></i> Nuevo Producto
                </a>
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

                <!-- Estado de carga -->
                @if (cargando) {
                    <div class="text-center py-5">
                        <div class="spinner-border text-primary" role="status">
                            <span class="visually-hidden">Cargando...</span>
                        </div>
                        <p class="mt-2 text-muted">Cargando productos...</p>
                    </div>
                }

                <!-- Estado vacío -->
                @if (!cargando && productos.length === 0) {
                    <div class="empty-state">
                        <i class="bi bi-box"></i>
                        <h5>No hay productos registrados</h5>
                        <p class="text-muted">Comienza agregando tu primer producto al inventario.</p>
                        <a routerLink="/productos/nuevo" class="btn btn-primary">
                            <i class="bi bi-plus-circle"></i> Agregar Producto
                        </a>
                    </div>
                }

                <!-- Tabla de productos -->
                @if (!cargando && productos.length > 0) {
                    <div class="table-responsive">
                        <table class="table table-hover align-middle">
                            <thead class="table-light">
                                <tr>
                                    <th>ID</th>
                                    <th>Nombre</th>
                                    <th>Descripción</th>
                                    <th class="text-end">Precio</th>
                                    <th class="text-center">Stock</th>
                                    <th>Fecha Creación</th>
                                    <th class="text-center">Acciones</th>
                                </tr>
                            </thead>
                            <tbody>
                                @for (producto of productos; track producto.id) {
                                    <tr>
                                        <td>{{ producto.id }}</td>
                                        <td>
                                            <strong>{{ producto.nombre }}</strong>
                                        </td>
                                        <td>
                                            <span class="text-muted">{{ producto.descripcion || '-' }}</span>
                                        </td>
                                        <td class="text-end">
                                            <span class="badge bg-success">{{ producto.precio | currency:'EUR':'symbol':'1.2-2' }}</span>
                                        </td>
                                        <td class="text-center">
                                            <span [class]="producto.stock > 0 ? 'badge bg-info' : 'badge bg-danger'">
                                                {{ producto.stock }}
                                            </span>
                                        </td>
                                        <td>{{ producto.fechaCreacion | date:'dd/MM/yyyy HH:mm' }}</td>
                                        <td class="text-center">
                                            <div class="btn-group" role="group">
                                                <a [routerLink]="['/productos/editar', producto.id]"
                                                   class="btn btn-outline-primary btn-sm btn-action"
                                                   title="Editar">
                                                    <i class="bi bi-pencil"></i>
                                                </a>
                                                <button (click)="confirmarEliminar(producto)"
                                                        class="btn btn-outline-danger btn-sm btn-action"
                                                        title="Eliminar">
                                                    <i class="bi bi-trash"></i>
                                                </button>
                                            </div>
                                        </td>
                                    </tr>
                                }
                            </tbody>
                        </table>
                    </div>
                }

                <!-- Contador de registros -->
                @if (!cargando && productos.length > 0) {
                    <div class="mt-3 text-muted">
                        <small>Total: {{ productos.length }} producto(s)</small>
                    </div>
                }
            </div>
        </div>

        <!-- Modal de confirmación -->
        @if (productoAEliminar) {
            <div class="modal fade show d-block" tabindex="-1" style="background-color: rgba(0,0,0,0.5);">
                <div class="modal-dialog modal-dialog-centered">
                    <div class="modal-content">
                        <div class="modal-header">
                            <h5 class="modal-title">
                                <i class="bi bi-exclamation-triangle text-danger"></i> Confirmar Eliminación
                            </h5>
                        </div>
                        <div class="modal-body">
                            <p>¿Está seguro de que desea eliminar el producto <strong>{{ productoAEliminar.nombre }}</strong>?</p>
                            <p class="text-muted">Esta acción no se puede deshacer.</p>
                        </div>
                        <div class="modal-footer">
                            <button type="button" class="btn btn-secondary" (click)="productoAEliminar = null">
                                Cancelar
                            </button>
                            <button type="button" class="btn btn-danger" (click)="eliminarProducto()">
                                <i class="bi bi-trash"></i> Eliminar
                            </button>
                        </div>
                    </div>
                </div>
            </div>
        }
    `
})
export class ListaProductosComponent implements OnInit {
    productos: Producto[] = [];
    cargando = true;
    mensajeExito = '';
    mensajeError = '';
    productoAEliminar: Producto | null = null;

    constructor(private productoService: ProductoService) {}

    ngOnInit(): void {
        this.cargarProductos();
    }

    cargarProductos(): void {
        this.cargando = true;
        this.mensajeExito = '';
        this.mensajeError = '';

        this.productoService.listar().subscribe({
            next: (productos) => {
                this.productos = productos;
                this.cargando = false;
            },
            error: (error) => {
                this.mensajeError = error.message;
                this.cargando = false;
            }
        });
    }

    confirmarEliminar(producto: Producto): void {
        this.productoAEliminar = producto;
    }

    eliminarProducto(): void {
        if (!this.productoAEliminar) return;

        const id = this.productoAEliminar.id;
        this.productoAEliminar = null;

        this.productoService.eliminar(id).subscribe({
            next: () => {
                this.mensajeExito = 'Producto eliminado exitosamente.';
                this.cargarProductos();
            },
            error: (error) => {
                this.mensajeError = error.message;
            }
        });
    }
}
