import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

interface Alert { severity: string; event: string; guidance: string; }
interface ChecklistItem { id: number; item: string; done: boolean; }

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  styles: [`
    .app-shell { background: #0f172a; color: #f8fafc; min-height: 100vh; font-family: sans-serif; padding: 20px; }
    .header { border-bottom: 1px solid #334155; padding-bottom: 15px; margin-bottom: 20px; }
    .grid { display: grid; grid-template-columns: 1fr; gap: 20px; }
    @media(min-width: 768px) { .grid { grid-template-columns: 1fr 2fr; } }
    .card { background: #1e293b; border: 1px solid #334155; padding: 20px; border-radius: 12px; }
    .alert-box { background: rgba(239, 68, 68, 0.1); border: 1px solid #ef4444; padding: 12px; border-radius: 8px; margin-top: 10px; }
    .btn { background: #2563eb; color: white; border: none; padding: 10px 15px; border-radius: 6px; cursor: pointer; width: 100%; font-weight: bold; margin-top: 10px; }
    .list-item { background: #0f172a; padding: 12px; border-radius: 8px; margin-bottom: 8px; cursor: pointer; border: 1px solid #1e293b; }
    .done { text-decoration: line-through; color: #64748b; }
    select, input { width: 100%; padding: 10px; background: #0f172a; border: 1px solid #334155; color: white; border-radius: 6px; box-sizing: border-box; margin-bottom: 10px; }
  `],
  template: `
    <div class="app-shell">
      <header class="header">
        <h1 style="margin:0; font-size:24px;">⛈️ JalAide Core</h1>
        <p style="margin:5px 0 0 0; color:#94a3b8; font-size:12px;">AI Monsoon Citizen Assistance Platform</p>
      </header>

      <div class="grid">
        <!-- Left Side: Profile & Weather Alerts -->
        <div style="display:flex; flex-direction:column; gap:20px;">
          <div class="card">
            <h3 style="margin-top:0;">🏠 Citizen Profile</h3>
            <label style="font-size:11px; color:#94a3b8; display:block; margin-bottom:5px;">HOUSING TYPE</label>
            <select [(ngModel)]="structureType" (change)="generatePlan()">
              <option>Low-lying Independent House</option>
              <option>High-rise Apartment</option>
            </select>
            <button class="btn" (click)="generatePlan()">Recalculate Plan</button>
          </div>

          <div class="card">
            <h3 style="margin-top:0; color:#f87171;">⚠️ Live Emergency Feed</h3>
            <div *ngFor="let alert of activeAlerts" class="alert-box">
              <strong style="font-size:14px; display:block;">{{alert.event}}</strong>
              <p style="margin:5px 0 0 0; font-size:12px; color:#cbd5e1;">{{alert.guidance}}</p>
            </div>
          </div>
        </div>

        <!-- Right Side: Personalised AI Plan & Chat -->
        <div style="display:flex; flex-direction:column; gap:20px;">
          <div class="card">
            <h3 style="margin-top:0; color:#34d399;">🛡️ AI Preparedness Plan</h3>
            <p style="font-size:12px; color:#94a3b8; margin-bottom:15px;">Tailored for: {{structureType}}</p>

            <div *ngFor="let item of aiChecklist" (click)="toggleItem(item.id)" class="list-item">
              <span [class.done]="item.done" style="font-size:13px;">
                {{item.done ? '✅' : '⬜'}} {{item.item}}
              </span>
            </div>
          </div>

          <div class="card" style="display:flex; flex-direction:column; height:250px;">
            <h3 style="margin-top:0; color:#60a5fa;">💬 Ground Response AI Chat</h3>
            <div style="flex:1; background:#0f172a; border:1px solid #334155; padding:10px; overflow-y:auto; border-radius:8px; font-size:12px; margin-bottom:10px;">
              <div *ngFor="let msg of chatHistory" [style.text-align]="msg.role === 'user' ? 'right' : 'left'" style="margin-bottom:8px;">
                <span [style.background]="msg.role === 'user' ? '#2563eb' : '#334155'" style="padding:6px 10px; border-radius:12px; display:inline-block; max-width:80%;">
                  {{msg.text}}
                </span>
              </div>
            </div>
            <div style="display:flex; gap:8px;">
              <input type="text" placeholder="Ask AI..." [(ngModel)]="chatInput" (keyup.enter)="sendChat()" style="margin:0;" />
              <button class="btn" (click)="sendChat()" style="margin:0; width:auto; padding:0 20px;">Send</button>
            </div>
          </div>
        </div>
      </div>
    </div>
  `
})
export class AppComponent implements OnInit {
  structureType = 'Low-lying Independent House';
  activeAlerts: Alert[] = [];
  aiChecklist: ChecklistItem[] = [];
  chatInput = '';
  chatHistory: { role: string; text: string }[] = [];

  ngOnInit() {
    this.activeAlerts = [
      { severity: 'High', event: 'Flash Flood Warning', guidance: 'GenAI Action: Relocate vehicles to structural level 2 immediately.' },
      { severity: 'Critical', event: 'High Tide Risk', guidance: 'GenAI Action: Avoid ground floors or structural basements.' }
    ];
    this.generatePlan();
  }

  generatePlan() {
    this.aiChecklist = [
      { id: 1, item: `Stock 72-hour dry meals based on layout limits for ${this.structureType}.`, done: false },
      { id: 2, item: 'Seal vital medical files in waterproof utility bags.', done: true },
      { id: 3, item: 'Identify localized higher ground evacuation coordinates.', done: false }
    ];
  }

  toggleItem(id: number) {
    this.aiChecklist = this.aiChecklist.map(item => item.id === id ? { ...item, done: !item.done } : item);
  }

  sendChat() {
    if (!this.chatInput.trim()) return;
    this.chatHistory.push({ role: 'user', text: this.chatInput });
    const query = this.chatInput;
    this.chatInput = '';

    setTimeout(() => {
      this.chatHistory.push({ role: 'assistant', text: `[AI response]: Tracking local storm nodes. Stay clear of deep road puddles.` });
    }, 400);
  }
}
