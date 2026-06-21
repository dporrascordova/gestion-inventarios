import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, catchError, throwError } from 'rxjs';
import { environment } from '../environments/environment';
import { Producto, ProductoCrear, ProductoEditar, RespuestaError } from '../models/producto.model';

@Injectable({
    providedIn: 'root'
})
export class ProductoService {
    private readonly apiUrl = environment.apiUrl;

    constructor(private http: HttpClient) {}

    /**
     * Lista todos los productos disponibles.
     * @returns Observable con lista de productos
     */
    listar(): Observable<Producto[]> {
        return this.http.get<Producto[]>(this.apiUrl).pipe(
            catchError(this.manejarError)
        );
    }

    /**
     * Obtiene un producto por su identificador.
     * @param id Identificador del producto
     * @returns Observable con el producto
     */
    obtenerPorId(id: number): Observable<Producto> {
        return this.http.get<Producto>(`${this.apiUrl}/${id}`).pipe(
            catchError(this.manejarError)
        );
    }

    /**
     * Crea un nuevo producto.
     * @param producto Datos del producto a crear
     * @returns Observable con el producto creado
     */
    crear(producto: ProductoCrear): Observable<Producto> {
        return this.http.post<Producto>(this.apiUrl, producto).pipe(
            catchError(this.manejarError)
        );
    }

    /**
     * Actualiza un producto existente.
     * @param id Identificador del producto
     * @param producto Nuevos datos del producto
     * @returns Observable con el producto actualizado
     */
    actualizar(id: number, producto: ProductoEditar): Observable<Producto> {
        return this.http.put<Producto>(`${this.apiUrl}/${id}`, producto).pipe(
            catchError(this.manejarError)
        );
    }

    /**
     * Elimina un producto por su identificador.
     * @param id Identificador del producto a eliminar
     * @returns Observable vacío en caso de éxito
     */
    eliminar(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`).pipe(
            catchError(this.manejarError)
        );
    }

    /**
     * Maneja los errores de las peticiones HTTP.
     * @param error Respuesta de error HTTP
     * @returns Observable que falla con el error procesado
     */
    private manejarError(error: HttpErrorResponse): Observable<never> {
        let mensajeError: string;

        if (error.error instanceof ErrorEvent) {
            mensajeError = `Error de red: ${error.error.message}`;
        } else {
            const respuestaError = error.error as RespuestaError;
            mensajeError = respuestaError.mensaje || `Error del servidor: ${error.status}`;
        }

        console.error('Error en ProductoService:', mensajeError);
        return throwError(() => new Error(mensajeError));
    }
}
