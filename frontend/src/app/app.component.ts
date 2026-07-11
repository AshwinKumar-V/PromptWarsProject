import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient, HttpClientModule } from '@angular/common/http';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule, HttpClientModule],
  styles: [`
    :host {
      --bg-main: #0f172a;
      --bg-card: #1e293b;
      --bg-input: #0f172a;
      --border-color: #334155;
      --text-main: #f8fafc;
      --text-muted: #94a3b8;
      --primary: #2563eb;
      --primary-hover: #1d4ed8;
      --success: #10b981;
      --warning: #f59e0b;
      --error: #ef4444;

      display: block;
      background: var(--bg-main);
      color: var(--text-main);
      min-height: 100vh;
      font-family: system-ui, -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
    }

    .container {
      max-width: 600px;
      margin: 0 auto;
      padding: 40px 20px;
    }

    header {
      margin-bottom: 32px;
      text-align: center;
    }

    header h1 {
      margin: 0 0 8px 0;
      font-size: 28px;
      font-weight: 800;
      letter-spacing: -0.025em;
    }

    header p {
      margin: 0;
      color: var(--text-muted);
      font-size: 14px;
    }

    .error-banner {
      background: rgba(239, 68, 68, 0.1);
      border: 1px solid var(--error);
      color: #fca5a5;
      padding: 14px 16px;
      border-radius: 8px;
      margin-bottom: 24px;
      font-size: 14px;
      line-height: 1.5;
      display: flex;
      align-items: flex-start;
      gap: 10px;
    }

    .card {
      background: var(--bg-card);
      border: 1px solid var(--border-color);
      padding: 24px;
      border-radius: 12px;
      margin-bottom: 20px;
      box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1), 0 2px 4px -1px rgba(0, 0, 0, 0.06);
      transition: transform 0.2s ease, box-shadow 0.2s ease;
    }

    .card:hover {
      box-shadow: 0 10px 15px -3px rgba(0, 0, 0, 0.3);
    }

    .card.disabled {
      opacity: 0.4;
      pointer-events: none;
    }

    .card h3 {
      margin: 0 0 16px 0;
      font-size: 18px;
      font-weight: 700;
      display: flex;
      align-items: center;
      gap: 8px;
    }

    .form-group {
      margin-bottom: 16px;
    }

    .form-group:last-of-type {
      margin-bottom: 20px;
    }

    label {
      display: block;
      font-size: 12px;
      font-weight: 600;
      color: var(--text-muted);
      margin-bottom: 6px;
      text-transform: uppercase;
      letter-spacing: 0.05em;
    }

    input[type="text"] {
      width: 100%;
      padding: 12px 14px;
      background: var(--bg-input);
      border: 1px solid var(--border-color);
      color: var(--text-main);
      border-radius: 8px;
      font-size: 14px;
      box-sizing: border-box;
      transition: border-color 0.15s ease;
    }

    input[type="text"]:focus {
      outline: none;
      border-color: var(--primary);
      box-shadow: 0 0 0 3px rgba(37, 99, 219, 0.15);
    }

    .checkbox-group {
      display: flex;
      gap: 20px;
      margin-bottom: 16px;
    }

    .checkbox-label {
      display: flex;
      align-items: center;
      gap: 8px;
      font-size: 14px;
      color: var(--text-main);
      cursor: pointer;
      text-transform: none;
    }

    .checkbox-label input {
      cursor: pointer;
    }

    .btn {
      width: 100%;
      padding: 12px 16px;
      background: var(--primary);
      color: white;
      border: none;
      border-radius: 8px;
      font-size: 14px;
      font-weight: 600;
      cursor: pointer;
      transition: background 0.15s ease, transform 0.1s ease;
    }

    .btn:hover {
      background: var(--primary-hover);
    }

    .btn:active {
      transform: scale(0.98);
    }

    .btn-success { background: var(--success); }
    .btn-success:hover { background: #059669; }

    .btn-warning { background: var(--warning); }
    .btn-warning:hover { background: #d97706; }

    .status-badge {
      display: inline-flex;
      align-items: center;
      gap: 6px;
      margin-top: 16px;
      font-size: 13px;
      font-weight: 600;
      color: var(--success);
      background: rgba(16, 185, 129, 0.1);
      padding: 6px 12px;
      border-radius: 20px;
    }

    pre {
      background: #0f172a;
      border: 1px solid var(--border-color);
      padding: 16px;
      border-radius: 8px;
      overflow-x: auto;
      font-family: 'Fira Code', 'Courier New', Courier, monospace;
      font-size: 12px;
      line-height: 1.6;
      color: #cbd5e1;
      margin-top: 16px;
    }
  `],
  template: `
    <div class="container">
      <header>
        <h1>⛈️ Monsoon AI Assistance</h1>
        <p>Unified Ground Command Node & Diagnostic Interface</p>
      </header>

      <div *ngIf="error" class="error-banner">
        <span>⚠️</span>
        <div><strong>Execution Error:</strong> {{ error }}</div>
      </div>

      <!-- STEP 1: INITIALIZE -->
      <div class="card">
        <h3><span>⚡</span> 1. Initialize Configuration Node</h3>

        <div class="form-group">
          <label>Target Location Context</label>
          <input type="text" placeholder="e.g. Bangalore" [(ngModel)]="loc" />
        </div>

        <div class="form-group">
          <label>Interface Resolution Language</label>
          <input type="text" placeholder="e.g. English" [(ngModel)]="lang" />
        </div>

        <button class="btn" (click)="init()">Connect Session Matrix</button>

        <div *ngIf="context" class="status-badge">
          ✨ Session Active Context Pipeline Established
        </div>
      </div>

      <!-- STEP 2: CHECKLIST -->
      <div class="card" [class.disabled]="!context">
        <h3><span>📋</span> 2. Compile Mitigation Checklist</h3>

        <div class="checkbox-group">
          <label class="checkbox-label">
            <input type="checkbox" [(ngModel)]="hasInfants" /> Contains Infants
          </label>
          <label class="checkbox-label">
            <input type="checkbox" [(ngModel)]="hasPets" /> Contains Domestic Pets
          </label>
        </div>

        <button class="btn btn-success" (click)="getChecklist()">Fetch Structural Checklist</button>
        <pre *ngIf="checklist">{{ checklist | json }}</pre>
      </div>

      <!-- STEP 3: TRAVEL -->
      <div class="card" [class.disabled]="!context">
        <h3><span>🗺️</span> 3. Route Evaluation Diagnosis</h3>

        <div class="form-group">
          <label>Starting Node Origin</label>
          <input type="text" placeholder="e.g. Koramangala" [(ngModel)]="originNode" />
        </div>

        <div class="form-group">
          <label>Destination Node Boundary</label>
          <input type="text" placeholder="e.g. Whitefield" [(ngModel)]="destNode" />
        </div>

        <button class="btn btn-warning" (click)="getTravel()">Analyze Infrastructure Safety</button>
        <pre *ngIf="travel">{{ travel | json }}</pre>
      </div>
    </div>
  `
})
export class AppComponent {
  private url = 'http://localhost:8000/api/v1/citizen/session';

  // Step 1 parameters
  loc = 'Bangalore';
  lang = 'English';

  // Step 2 configurations
  hasInfants = false;
  hasPets = true;

  // Step 3 parameters
  originNode = 'Koramangala';
  destNode = 'Whitefield';

  // Stored state context models
  context: any = null;
  checklist: any = null;
  travel: any = null;
  error = '';

  constructor(private http: HttpClient) {}

  init() {
    this.error = '';
    // Maps to InitSessionRequest matching request.getLocation() & request.getPreferredLanguage()
    const body = {
      location: this.loc,
      preferredLanguage: this.lang
    };

    this.http.post<any>(`${this.url}/init`, body)
      .subscribe({
        next: (res) => this.context = res.sessionContext,
        error: (err) => this.error = `Init Failed: ${err.error?.message || err.message}`
      });
  }

  getChecklist() {
    this.error = '';
    // Maps to ModuleChecklistRequest matching sessionContext, isHasInfants(), isHasPets()
    const body = {
      sessionContext: this.context,
      hasInfants: this.hasInfants,
      hasPets: this.hasPets
    };

    this.http.post<any>(`${this.url}/checklist`, body)
      .subscribe({
        next: (res) => this.checklist = res,
        error: (err) => this.error = `Checklist Failed: ${err.error?.message || err.message}`
      });
  }

  getTravel() {
    this.error = '';
    // Maps exactly to ModuleTravelRequest matching request.getRouteOrigin() & request.getRouteDestination()
    const body = {
      sessionContext: this.context,
      routeOrigin: this.originNode,
      routeDestination: this.destNode
    };

    this.http.post<any>(`${this.url}/travel-advisory`, body)
      .subscribe({
        next: (res) => this.travel = res,
        error: (err) => this.error = `Travel Failed: ${err.error?.message || err.message}`
      });
  }
}
