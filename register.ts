import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { HttpClientModule, HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, HttpClientModule],
  templateUrl: './register.html',
  styleUrls: ['./register.scss']
})
export class RegisterComponent implements OnInit {
  registerForm!: FormGroup;
  loading = false;
  error: string = '';
  success = false;
  passwordVisible = false;
  confirmPasswordVisible = false;
  
  private readonly API_URL = '/api/auth/register';

  constructor(
    private fb: FormBuilder,
    private http: HttpClient,
    private router: Router
  ) {}

  ngOnInit() {
    this.registerForm = this.fb.group({
      fullName: ['', [Validators.required, Validators.minLength(3)]],
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required, Validators.minLength(8)]],
      confirmPassword: ['', [Validators.required]]
    });
  }

  onSubmit(): void {
    this.registerForm.markAllAsTouched();
    if (this.registerForm.invalid) return;

    this.loading = true;
    this.error = '';
    this.success = false;

    const registerData = {
      fullName: this.registerForm.value.fullName,
      email: this.registerForm.value.email,
      password: this.registerForm.value.password
    };

    this.http.post(this.API_URL, registerData).subscribe({
      next: () => {
        this.loading = false;
        this.success = true;
        this.registerForm.reset();
        setTimeout(() => this.router.navigate(['/login']), 3000);
      },
      error: (error) => {
        this.loading = false;
        if (error.status === 409) this.error = 'Cet email est déjà utilisé.';
        else if (error.status === 400) this.error = 'Données invalides.';
        else this.error = 'Une erreur est survenue.';
      }
    });
  }

  togglePasswordVisibility(field: string): void {
    if (field === 'password') this.passwordVisible = !this.passwordVisible;
    else this.confirmPasswordVisible = !this.confirmPasswordVisible;
  }
}