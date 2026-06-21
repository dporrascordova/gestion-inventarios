import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';

@Component({
    selector: 'app-root',
    standalone: true,
    imports: [RouterOutlet],
    template: `
        <div class="container py-4">
            <header class="mb-4">
                <h1 class="text-primary">
                    <i class="bi bi-box-seam"></i> Gestión de Inventarios
                </h1>
                <p class="text-muted">Sistema de registro de productos</p>
            </header>
            <main>
                <router-outlet></router-outlet>
            </main>
        </div>
    `
})
export class AppComponent {}
