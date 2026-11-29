<div align="center" style="background: radial-gradient(circle at top, #172554 0%, #090d16 55%, #030712 100%); border: 1px solid #1e293b; border-radius: 16px; padding: 28px 20px; margin-bottom: 22px; box-shadow: 0 0 28px rgba(56, 189, 248, 0.16);">

  <!-- Animated SVG Header Banner -->
  <svg width="100%" height="110" viewBox="0 0 820 110" xmlns="http://www.w3.org/2000/svg" style="max-width: 820px; margin-bottom: 10px;">
    <defs>
      <linearGradient id="neonGrad" x1="0%" y1="0%" x2="100%" y2="0%">
        <stop offset="0%" stop-color="#38bdf8">
          <animate attributeName="stop-color" values="#38bdf8;#a855f7;#22c55e;#38bdf8" dur="5s" repeatCount="indefinite" />
        </stop>
        <stop offset="50%" stop-color="#a855f7">
          <animate attributeName="stop-color" values="#a855f7;#22c55e;#facc15;#a855f7" dur="5s" repeatCount="indefinite" />
        </stop>
        <stop offset="100%" stop-color="#22c55e">
          <animate attributeName="stop-color" values="#22c55e;#38bdf8;#a855f7;#22c55e" dur="5s" repeatCount="indefinite" />
        </stop>
      </linearGradient>
    </defs>

    <!-- Pulsing Token Badge Circle -->
    <circle cx="95" cy="55" r="34" fill="#0f172a" stroke="url(#neonGrad)" stroke-width="3">
      <animate attributeName="r" values="32;36;32" dur="2.4s" repeatCount="indefinite" />
    </circle>
    <text x="95" y="61" text-anchor="middle" fill="#facc15" font-family="Consolas, monospace" font-size="18" font-weight="bold">
      FCFS
    </text>

    <!-- Animated Title Text -->
    <text x="155" y="50" fill="url(#neonGrad)" font-family="Segoe UI, Arial, sans-serif" font-size="30" font-weight="bold">
      CUSTOMER SERVICE TOKEN SYSTEM
    </text>
    <text x="155" y="78" fill="#94a3b8" font-family="Segoe UI, Arial, sans-serif" font-size="14">
      Java Swing • NetBeans IDE • Dark Queue Display • Live Log &amp; TXT Export
    </text>

    <!-- Animated Scanning Underline -->
    <line x1="155" y1="92" x2="760" y2="92" stroke="#1e293b" stroke-width="3" stroke-linecap="round" />
    <line x1="155" y1="92" x2="335" y2="92" stroke="url(#neonGrad)" stroke-width="3" stroke-linecap="round">
      <animateTransform attributeName="transform" type="translate" values="0 0; 425 0; 0 0" dur="4s" repeatCount="indefinite" />
    </line>
  </svg>

  <!-- Glowing Status Pills -->
  <div style="margin: 8px 0 16px 0;">
    <span style="display: inline-block; background: rgba(56, 189, 248, 0.12); color: #38bdf8; border: 1px solid #38bdf8; border-radius: 999px; padding: 4px 12px; font-size: 12px; font-weight: 700; margin: 3px; transition: transform 0.2s;">
      ⚡ First-Come, First-Served
    </span>
    <span style="display: inline-block; background: rgba(168, 85, 247, 0.12); color: #c084fc; border: 1px solid #a855f7; border-radius: 999px; padding: 4px 12px; font-size: 12px; font-weight: 700; margin: 3px;">
      🌑 Pure Dark Swing UI
    </span>
    <span style="display: inline-block; background: rgba(34, 197, 94, 0.12); color: #4ade80; border: 1px solid #22c55e; border-radius: 999px; padding: 4px 12px; font-size: 12px; font-weight: 700; margin: 3px;">
      📄 TXT Log Exporter
    </span>
  </div>

  <!-- Author Box -->
  <div style="display: inline-block; background: rgba(15, 23, 42, 0.9); border: 1px solid #334155; border-radius: 10px; padding: 9px 18px; color: #f1f5f9; font-size: 13px;">
    <span style="color: #facc15; font-weight: 700;">Developer:</span> Geeth Gaurawa Prabhath Subhasinghe
    <span style="color: #475569; margin: 0 10px;">|</span>
    <span style="color: #38bdf8; font-weight: 700;">Reg No:</span> REG/202X/XXXX
  </div>
</div>

<h2 style="color: #38bdf8; border-bottom: 2px solid #1e293b; padding-bottom: 8px;">✨ Features &amp; Controls</h2>

<table style="width: 100%; border-collapse: separate; border-spacing: 12px; margin: 12px 0 24px 0;">
  <tr>
    <td style="width: 50%; vertical-align: top; background: linear-gradient(145deg, #0b1324, #090d16); border: 1px solid #0284c7; border-radius: 12px; padding: 16px; box-shadow: 0 0 14px rgba(2, 132, 199, 0.18);">
      <div style="color: #38bdf8; font-weight: 700; font-size: 15px; margin-bottom: 6px;">🎫 Add Customer &amp; Issue Token</div>
      <div style="color: #cbd5e1; font-size: 13px; line-height: 1.6;">
        Enter a customer name and choose a service category (<code style="color: #38bdf8;">General Inquiry</code>, <code style="color: #38bdf8;">Billing &amp; Payments</code>, <code style="color: #38bdf8;">Account Opening</code>, <code style="color: #38bdf8;">Technical Support</code>) to enqueue <code style="color: #facc15;">T-001</code>, <code style="color: #facc15;">T-002</code>, and beyond.
      </div>
    </td>
    <td style="width: 50%; vertical-align: top; background: linear-gradient(145deg, #091d17, #090d16); border: 1px solid #059669; border-radius: 12px; padding: 16px; box-shadow: 0 0 14px rgba(5, 150, 105, 0.18);">
      <div style="color: #34d399; font-weight: 700; font-size: 15px; margin-bottom: 6px;">🚦 FCFS Counter Operations</div>
      <div style="color: #cbd5e1; font-size: 13px; line-height: 1.6;">
        Call the earliest waiting customer with <strong>Serve Next</strong>, or manage specific rows using <strong>Serve Selected</strong>, <strong>Skip Current</strong>, <strong>Remove Selected</strong>, and <strong>Reset Queue</strong>.
      </div>
    </td>
  </tr>
  <tr>
    <td style="width: 50%; vertical-align: top; background: linear-gradient(145deg, #1b1507, #090d16); border: 1px solid #eab308; border-radius: 12px; padding: 16px; box-shadow: 0 0 14px rgba(234, 179, 8, 0.16);">
      <div style="color: #facc15; font-weight: 700; font-size: 15px; margin-bottom: 6px;">📊 Live Queue &amp; Metrics</div>
      <div style="color: #cbd5e1; font-size: 13px; line-height: 1.6;">
        Displays the <strong>Currently Serving Token</strong> banner, live FCFS waiting table, and instant counters for <strong>Waiting</strong>, <strong>Served</strong>, and <strong>Total Added</strong>.
      </div>
    </td>
    <td style="width: 50%; vertical-align: top; background: linear-gradient(145deg, #160c28, #090d16); border: 1px solid #a855f7; border-radius: 12px; padding: 16px; box-shadow: 0 0 14px rgba(168, 85, 247, 0.18);">
      <div style="color: #c084fc; font-weight: 700; font-size: 15px; margin-bottom: 6px;">📝 Activity Log &amp; TXT Export</div>
      <div style="color: #cbd5e1; font-size: 13px; line-height: 1.6;">
        Logs every add, serve, skip, remove, and reset action with timestamps, and saves the complete log to a <code style="color: #facc15;">.txt</code> file via <strong>Export Log</strong>.
      </div>
    </td>
  </tr>
</table>

<h2 style="color: #c084fc; border-bottom: 2px solid #1e293b; padding-bottom: 8px;">🗂️ Source Files (<code style="color: #facc15;">Source Packages/tokensystem/</code>)</h2>

<div style="background: #090d16; border: 1px solid #1e293b; border-radius: 12px; padding: 16px; margin: 12px 0 24px 0;">
  <ul style="color: #e2e8f0; font-size: 14px; line-height: 1.9; margin: 0;">
    <li><strong style="color: #facc15;">Token.java</strong> — Stores token number, code (<code style="color: #38bdf8;">T-001</code>), customer name, service type, arrival time, and status.</li>
    <li><strong style="color: #38bdf8;">TokenQueueManager.java</strong> — Handles FCFS queue operations using <code style="color: #4ade80;">Queue&lt;Token&gt;</code> (<code style="color: #4ade80;">LinkedList</code>) and history tracking via <code style="color: #4ade80;">List&lt;Token&gt;</code>.</li>
    <li><strong style="color: #34d399;">TokenSystemFrame.java</strong> — Builds the dark Swing UI, styled dropdown/table/buttons, activity log, and file exporter.</li>
    <li><strong style="color: #c084fc;">Main.java</strong> — Starts the application safely on the Swing Event Dispatch Thread.</li>
  </ul>
</div>

<h2 style="color: #34d399; border-bottom: 2px solid #1e293b; padding-bottom: 8px;">🚀 Run in NetBeans IDE</h2>

<div style="background: #090d16; border: 1px solid #1e293b; border-radius: 12px; padding: 16px; margin-top: 12px;">
  <ol style="color: #e2e8f0; font-size: 14px; line-height: 1.9; margin: 0; padding-left: 20px;">
    <li>Open the project in <strong>NetBeans IDE</strong> and confirm all 4 files are under <code style="color: #38bdf8;">tokensystem</code>.</li>
    <li>Update <code style="color: #facc15;">STUDENT_NAME</code> and <code style="color: #facc15;">REG_NUMBER</code> in <code style="color: #facc15;">TokenSystemFrame.java</code>.</li>
    <li>Press <kbd style="background: #1e293b; color: #facc15; border: 1px solid #38bdf8; border-radius: 5px; padding: 2px 8px; font-weight: bold;">F6</kbd> to build and run.</li>
  </ol>
</div>
