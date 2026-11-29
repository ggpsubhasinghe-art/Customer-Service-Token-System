<div align="center" style="background: linear-gradient(135deg, #090d16 0%, #111827 60%, #0f172a 100%); border: 1px solid #1f2937; border-radius: 14px; padding: 28px 20px; margin-bottom: 20px;">
  <span style="display: inline-block; background: rgba(56, 189, 248, 0.14); color: #38bdf8; border: 1px solid rgba(56, 189, 248, 0.4); border-radius: 999px; padding: 4px 14px; font-size: 12px; font-weight: 700; letter-spacing: 1px; text-transform: uppercase;">
    Java Swing • NetBeans IDE • FCFS Queue
  </span>
  <h1 style="color: #f9fafb; font-size: 32px; margin: 14px 0 8px 0; font-family: 'Segoe UI', Arial, sans-serif;">
    Customer Service Token System
  </h1>
  <p style="color: #9ca3af; font-size: 15px; max-width: 680px; margin: 0 auto 18px auto; line-height: 1.6;">
    A modern dark-themed desktop queue and token management application built with <strong>Java Swing</strong>, featuring First-Come, First-Served (FCFS) token serving, a live waiting list, real-time activity logging, and one-click <code style="color: #facc15; background: #1f2937; padding: 2px 6px; border-radius: 4px;">.txt</code> log export.
  </p>
  <div style="display: inline-block; background: #111827; border: 1px solid #374151; border-radius: 8px; padding: 8px 16px; color: #e5e7eb; font-size: 13px;">
    <strong style="color: #facc15;">Author:</strong> Geeth Gaurawa Prabhath Subhasinghe &nbsp;|&nbsp;
    <strong style="color: #38bdf8;">Reg No:</strong> REG/202X/XXXX
  </div>
</div>

<h2 style="color: #38bdf8; border-bottom: 1px solid #1f2937; padding-bottom: 8px;">Key Features</h2>

<table style="width: 100%; border-collapse: separate; border-spacing: 12px; margin: 10px 0 24px 0;">
  <tr>
    <td style="width: 50%; vertical-align: top; background: #0d1322; border: 1px solid #1f2937; border-left: 4px solid #0284c7; border-radius: 10px; padding: 16px;">
      <div style="color: #38bdf8; font-weight: 700; font-size: 15px; margin-bottom: 6px;">Add Customer &amp; Issue Tokens</div>
      <div style="color: #cbd5e1; font-size: 13px; line-height: 1.55;">
        Add walk-in customers with optional names and select a service category (<em>General Inquiry</em>, <em>Billing &amp; Payments</em>, <em>Account Opening</em>, <em>Technical Support</em>) to automatically generate sequential tokens (<code style="color: #facc15;">T-001</code>, <code style="color: #facc15;">T-002</code>, ...).
      </div>
    </td>
    <td style="width: 50%; vertical-align: top; background: #0d1322; border: 1px solid #1f2937; border-left: 4px solid #059669; border-radius: 10px; padding: 16px;">
      <div style="color: #34d399; font-weight: 700; font-size: 15px; margin-bottom: 6px;">FCFS Service Counter</div>
      <div style="color: #cbd5e1; font-size: 13px; line-height: 1.55;">
        Serve waiting customers strictly in <strong>First-Come, First-Served</strong> order with <strong>Serve Next</strong>, or use <strong>Serve Selected</strong>, <strong>Skip Current</strong>, <strong>Remove Selected</strong>, and <strong>Reset Queue</strong> for full counter control.
      </div>
    </td>
  </tr>
  <tr>
    <td style="width: 50%; vertical-align: top; background: #0d1322; border: 1px solid #1f2937; border-left: 4px solid #eab308; border-radius: 10px; padding: 16px;">
      <div style="color: #facc15; font-weight: 700; font-size: 15px; margin-bottom: 6px;">Live Waiting List &amp; Stats</div>
      <div style="color: #cbd5e1; font-size: 13px; line-height: 1.55;">
        Real-time table displaying queue position, token code, customer name, service category, and arrival time alongside live counters for <strong>Waiting</strong>, <strong>Served</strong>, and <strong>Total Added</strong>.
      </div>
    </td>
    <td style="width: 50%; vertical-align: top; background: #0d1322; border: 1px solid #1f2937; border-left: 4px solid #0d9488; border-radius: 10px; padding: 16px;">
      <div style="color: #2dd4bf; font-weight: 700; font-size: 15px; margin-bottom: 6px;">Activity Log &amp; TXT Export</div>
      <div style="color: #cbd5e1; font-size: 13px; line-height: 1.55;">
        Every queue event is timestamped in the <strong>Live Activity Log</strong> and can be exported anytime into a clean <code style="color: #facc15;">.txt</code> report using the <strong>Export Log</strong> button.
      </div>
    </td>
  </tr>
</table>

<h2 style="color: #38bdf8; border-bottom: 1px solid #1f2937; padding-bottom: 8px;">Project Architecture</h2>

<div style="background: #0d1322; border: 1px solid #1f2937; border-radius: 10px; padding: 16px; margin: 12px 0 24px 0;">
  <p style="color: #9ca3af; font-size: 13px; margin-top: 0;">
    Source files located under <code style="color: #38bdf8;">Source Packages/tokensystem/</code> in NetBeans IDE:
  </p>
  <ul style="color: #e5e7eb; font-size: 14px; line-height: 1.8; margin-bottom: 0;">
    <li><code style="color: #facc15;">Token.java</code> — Represents each customer token (code, customer name, service type, arrival time, and status).</li>
    <li><code style="color: #facc15;">TokenQueueManager.java</code> — Implements FCFS queue operations using <code style="color: #38bdf8;">Queue</code> (<code style="color: #38bdf8;">LinkedList</code>) and <code style="color: #38bdf8;">List</code> (<code style="color: #38bdf8;">ArrayList</code>).</li>
    <li><code style="color: #facc15;">TokenSystemFrame.java</code> — Dark-themed Java Swing GUI, table/dropdown styling, event handlers, and TXT log exporter.</li>
    <li><code style="color: #facc15;">Main.java</code> — Application entry point launching the GUI safely on the Swing Event Dispatch Thread.</li>
  </ul>
</div>

<h2 style="color: #38bdf8; border-bottom: 1px solid #1f2937; padding-bottom: 8px;">How to Run in NetBeans</h2>

<div style="background: #0d1322; border: 1px solid #1f2937; border-radius: 10px; padding: 16px; margin-top: 12px;">
  <ol style="color: #e5e7eb; font-size: 14px; line-height: 1.8; margin: 0; padding-left: 20px;">
    <li>Open the project in <strong>NetBeans IDE</strong> and verify all 4 classes exist inside the <code style="color: #38bdf8;">tokensystem</code> package.</li>
    <li>Update <code style="color: #facc15;">STUDENT_NAME</code> and <code style="color: #facc15;">REG_NUMBER</code> in <code style="color: #facc15;">TokenSystemFrame.java</code> if needed.</li>
    <li>Press <kbd style="background: #1f2937; color: #f9fafb; border: 1px solid #4b5563; border-radius: 4px; padding: 2px 7px;">F6</kbd> (or right-click <code style="color: #38bdf8;">Main.java</code> &rarr; <strong>Run File</strong>) to launch the application.</li>
  </ol>
</div>
