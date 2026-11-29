<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Customer Service Token System</title>
  <style>
    @keyframes gradientShift {
      0% { background-position: 0% 50%; }
      50% { background-position: 100% 50%; }
      100% { background-position: 0% 50%; }
    }

    @keyframes pulseGlow {
      0%, 100% {
        box-shadow: 0 0 14px rgba(56, 189, 248, 0.35), 0 0 28px rgba(168, 85, 247, 0.18);
        transform: translateY(0px);
      }
      50% {
        box-shadow: 0 0 24px rgba(56, 189, 248, 0.65), 0 0 42px rgba(34, 197, 94, 0.32);
        transform: translateY(-2px);
      }
    }

    @keyframes floatBadge {
      0%, 100% { transform: translateY(0px); }
      50% { transform: translateY(-4px); }
    }

    body {
      margin: 0;
      padding: 28px 16px;
      font-family: "Segoe UI", Roboto, Arial, sans-serif;
      background: #050811;
      color: #f1f5f9;
    }

    .readme-wrap {
      max-width: 920px;
      margin: 0 auto;
    }

    .hero-box {
      background: linear-gradient(120deg, #0b132b, #1d1b4b, #06283d, #0f172a);
      background-size: 300% 300%;
      animation: gradientShift 8s ease infinite, pulseGlow 4s ease-in-out infinite;
      border: 1px solid #38bdf8;
      border-radius: 16px;
      padding: 28px 24px;
      text-align: center;
      margin-bottom: 24px;
    }

    .pill-row {
      display: flex;
      flex-wrap: wrap;
      justify-content: center;
      gap: 8px;
      margin-bottom: 14px;
    }

    .pill {
      padding: 5px 14px;
      border-radius: 999px;
      font-size: 12px;
      font-weight: 700;
      letter-spacing: 0.6px;
      animation: floatBadge 3s ease-in-out infinite;
    }

    .pill-cyan {
      background: rgba(56, 189, 248, 0.15);
      color: #7dd3fc;
      border: 1px solid #38bdf8;
    }

    .pill-purple {
      background: rgba(168, 85, 247, 0.15);
      color: #e9d5ff;
      border: 1px solid #a855f7;
      animation-delay: 0.4s;
    }

    .pill-green {
      background: rgba(34, 197, 94, 0.15);
      color: #86efac;
      border: 1px solid #22c55e;
      animation-delay: 0.8s;
    }

    h1.main-title {
      margin: 8px 0 12px 0;
      font-size: 34px;
      background: linear-gradient(90deg, #38bdf8, #facc15, #4ade80, #c084fc, #38bdf8);
      background-size: 250% auto;
      -webkit-background-clip: text;
      background-clip: text;
      color: transparent;
      animation: gradientShift 5s linear infinite;
    }

    .dev-quote {
      background: rgba(15, 23, 42, 0.85);
      border-left: 4px solid #facc15;
      border-top: 1px solid #1e293b;
      border-right: 1px solid #1e293b;
      border-bottom: 1px solid #1e293b;
      border-radius: 8px;
      padding: 12px 16px;
      margin: 14px auto 16px auto;
      max-width: 760px;
      text-align: left;
      font-size: 14px;
      line-height: 1.6;
      color: #e2e8f0;
    }

    .dev-quote strong {
      color: #facc15;
    }

    .dev-quote span.reg {
      color: #38bdf8;
      font-weight: 700;
    }

    .intro-text {
      color: #cbd5e1;
      font-size: 15px;
      line-height: 1.7;
      max-width: 820px;
      margin: 0 auto;
    }

    .section-divider {
      height: 3px;
      border: 0;
      border-radius: 999px;
      margin: 26px 0;
      background: linear-gradient(90deg, #0284c7, #a855f7, #10b981, #f59e0b);
      background-size: 200% 200%;
      animation: gradientShift 6s ease infinite;
    }

    h2.sec-title {
      font-size: 22px;
      margin: 0 0 14px 0;
      color: #38bdf8;
      display: flex;
      align-items: center;
      gap: 8px;
    }

    table.features-table {
      width: 100%;
      border-collapse: separate;
      border-spacing: 0 10px;
    }

    table.features-table th {
      text-align: left;
      padding: 12px 16px;
      background: linear-gradient(90deg, #0f172a, #1e1b4b);
      color: #facc15;
      font-size: 14px;
      border-bottom: 2px solid #38bdf8;
    }

    table.features-table tr.row-card {
      background: #0c1220;
      transition: transform 0.25s ease, box-shadow 0.25s ease, border-color 0.25s ease;
    }

    table.features-table tr.row-card:hover {
      transform: translateX(4px);
      box-shadow: 0 0 16px rgba(56, 189, 248, 0.25);
    }

    table.features-table td {
      padding: 14px 16px;
      border-top: 1px solid #1e293b;
      border-bottom: 1px solid #1e293b;
      font-size: 14px;
      line-height: 1.6;
      color: #e2e8f0;
      vertical-align: top;
    }

    table.features-table td:first-child {
      border-left: 4px solid #38bdf8;
      border-top-left-radius: 8px;
      border-bottom-left-radius: 8px;
      color: #7dd3fc;
      font-weight: 700;
      width: 28%;
    }

    table.features-table tr.row-card:nth-child(2) td:first-child {
      border-left-color: #34d399;
      color: #6ee7b7;
    }

    table.features-table tr.row-card:nth-child(3) td:first-child {
      border-left-color: #facc15;
      color: #fde047;
    }

    table.features-table tr.row-card:nth-child(4) td:first-child {
      border-left-color: #c084fc;
      color: #e9d5ff;
    }

    table.features-table td:last-child {
      border-right: 1px solid #1e293b;
      border-top-right-radius: 8px;
      border-bottom-right-radius: 8px;
    }

    .files-card, .run-card {
      background: #0c1220;
      border: 1px solid #1e293b;
      border-radius: 12px;
      padding: 18px 22px;
      box-shadow: 0 6px 20px rgba(0, 0, 0, 0.35);
    }

    ul.file-list {
      list-style: none;
      padding: 0;
      margin: 0;
    }

    ul.file-list li {
      padding: 10px 14px;
      margin-bottom: 10px;
      border-radius: 8px;
      background: #080d18;
      border-left: 4px solid #a855f7;
      transition: transform 0.2s ease, background 0.2s ease;
    }

    ul.file-list li:hover {
      transform: translateX(5px);
      background: #111b30;
    }

    ul.file-list li:nth-child(1) { border-left-color: #facc15; }
    ul.file-list li:nth-child(2) { border-left-color: #38bdf8; }
    ul.file-list li:nth-child(3) { border-left-color: #34d399; }
    ul.file-list li:nth-child(4) { border-left-color: #c084fc; }

    ol.run-steps {
      margin: 0;
      padding-left: 20px;
    }

    ol.run-steps li {
      margin-bottom: 12px;
      line-height: 1.65;
      color: #e2e8f0;
    }

    code {
      background: #1e293b;
      color: #38bdf8;
      padding: 2px 6px;
      border-radius: 5px;
      font-family: Consolas, monospace;
      font-size: 13px;
    }

    kbd {
      background: linear-gradient(180deg, #1e293b, #0f172a);
      color: #facc15;
      border: 1px solid #38bdf8;
      border-radius: 6px;
      padding: 3px 9px;
      font-family: Consolas, monospace;
      font-weight: 700;
      box-shadow: 0 2px 0 #0284c7;
    }
  </style>
</head>
<body>
  <div class="readme-wrap">

    <!-- Animated Banner -->
    <div class="hero-box">
      <div class="pill-row">
        <span class="pill pill-cyan">Java Swing</span>
        <span class="pill pill-purple">NetBeans IDE</span>
        <span class="pill pill-green">First-Come, First-Served (FCFS) Queue</span>
      </div>

      <h1 class="main-title">Customer Service Token System</h1>

      <svg width="100%" height="28" viewBox="0 0 800 28" xmlns="http://www.w3.org/2000/svg">
        <line x1="40" y1="14" x2="760" y2="14" stroke="#1e293b" stroke-width="3" stroke-linecap="round" />
        <circle cx="40" cy="14" r="6" fill="#38bdf8">
          <animate attributeName="cx" values="40;760;40" dur="4.5s" repeatCount="indefinite" />
          <animate attributeName="fill" values="#38bdf8;#facc15;#34d399;#c084fc;#38bdf8" dur="4.5s" repeatCount="indefinite" />
        </circle>
      </svg>

      <blockquote class="dev-quote">
        <strong>Developer:</strong> Geeth Gaurawa Prabhath Subhasinghe &nbsp;|&nbsp;
        <strong>Reg No:</strong> <span class="reg">REG/202X/XXXX</span>
      </blockquote>

      <p class="intro-text">
        A dark-themed desktop queue and token display system built in <strong>NetBeans IDE</strong> using <strong>Java Swing</strong>.
        Customers are added with <strong>Add Customer</strong> and served in <strong>First-Come, First-Served (FCFS)</strong> order
        with <strong>Serve Next</strong>, while showing the live waiting list, currently serving token, activity log, and
        <code>.txt</code> log export.
      </p>
    </div>

    <hr class="section-divider" />

    <!-- Key Features -->
    <h2 class="sec-title">Key Features</h2>
    <table class="features-table">
      <thead>
        <tr>
          <th>Feature</th>
          <th>Description</th>
        </tr>
      </thead>
      <tbody>
        <tr class="row-card">
          <td>Add Customer</td>
          <td>Enter a customer name (optional) and pick a service category (<strong>General Inquiry</strong>, <strong>Billing &amp; Payments</strong>, <strong>Account Opening</strong>, <strong>Technical Support</strong>) to generate tokens (<code>T-001</code>, <code>T-002</code>, ...).</td>
        </tr>
        <tr class="row-card">
          <td>Serve Next (FCFS)</td>
          <td>Serves the earliest waiting customer in arrival order and marks the previous token as completed.</td>
        </tr>
        <tr class="row-card">
          <td>Queue Controls</td>
          <td>Includes <strong>Serve Selected</strong>, <strong>Remove Selected</strong>, <strong>Skip Current</strong>, and <strong>Reset Queue</strong>.</td>
        </tr>
        <tr class="row-card">
          <td>Live Activity Log &amp; Export</td>
          <td>Records timestamped events and exports the log to a <code>.txt</code> file using <strong>Export Log</strong>.</td>
        </tr>
      </tbody>
    </table>

    <hr class="section-divider" />

    <!-- Project Files -->
    <h2 class="sec-title">Project Files (<code>Source Packages/tokensystem/</code>)</h2>
    <div class="files-card">
      <ul class="file-list">
        <li><strong><code>Token.java</code></strong> — Stores token number, token code (<code>T-001</code>), customer name, service type, arrival time, and status (<code>WAITING</code>, <code>SERVING</code>, <code>COMPLETED</code>, <code>SKIPPED</code>).</li>
        <li><strong><code>TokenQueueManager.java</code></strong> — Implements FCFS queue operations using <code>Queue&lt;Token&gt;</code> (<code>LinkedList</code>) and tracks all tokens with <code>List&lt;Token&gt;</code> (<code>ArrayList</code>).</li>
        <li><strong><code>TokenSystemFrame.java</code></strong> — Dark-themed Java Swing GUI with currently serving banner, add/serve controls, waiting table, activity log, and TXT exporter.</li>
        <li><strong><code>Main.java</code></strong> — Starts the Swing GUI on the Event Dispatch Thread.</li>
      </ul>
    </div>

    <hr class="section-divider" />

    <!-- How to Run -->
    <h2 class="sec-title">How to Run in NetBeans IDE</h2>
    <div class="run-card">
      <ol class="run-steps">
        <li>Open the project in <strong>NetBeans IDE</strong> and confirm all 4 files exist under <code>Source Packages/tokensystem/</code>.</li>
        <li>Update <code>STUDENT_NAME</code> and <code>REG_NUMBER</code> in <code>TokenSystemFrame.java</code>.</li>
        <li>Press <kbd>F6</kbd> (or run <code>Main.java</code>) to start the application.</li>
      </ol>
    </div>

  </div>
</body>
</html>
