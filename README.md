import os, zipfile, textwrap

base = "/mnt/data/customer_service_token_system"
os.makedirs(base, exist_ok=True)

files = {
"index.html": r'''<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Customer Service Token System</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700;800&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="style.css" />
  <script src="https://unpkg.com/lucide@latest"></script>
</head>
<body>
  <div class="app-shell">
    <aside class="sidebar">
      <div class="brand">
        <div class="brand-mark"><i data-lucide="ticket-check"></i></div>
        <div><strong>QueueFlow</strong><span>Customer Service</span></div>
      </div>
      <div class="side-label">WORKSPACE</div>
      <a class="nav-link active" href="#dashboard"><i data-lucide="layout-dashboard"></i> Dashboard</a>
      <a class="nav-link" href="#queue-panel"><i data-lucide="list-ordered"></i> Waiting Queue</a>
      <a class="nav-link" href="#activity-panel"><i data-lucide="history"></i> Activity Log</a>
      <div class="sidebar-bottom">
        <div class="status-card"><span class="status-dot"></span><div><b>System Online</b><small>Queue is running normally</small></div></div>
        <div class="profile"><div class="avatar">GG</div><div><b>Geeth Gaurawa</b><small>Administrator</small></div><i data-lucide="chevron-down"></i></div>
      </div>
    </aside>

    <main class="main-content" id="dashboard">
      <header class="topbar">
        <div><p class="eyebrow">OVERVIEW</p><h1>Customer Service Dashboard</h1><p class="subheading">Manage customer tokens and keep your service moving.</p></div>
        <div class="top-actions"><div class="live-pill"><span class="pulse"></span> LIVE SYSTEM</div><div class="date-chip"><i data-lucide="calendar-days"></i><span id="todayLabel"></span></div></div>
      </header>

      <section class="stats-grid">
        <article class="stat-card"><div class="stat-top"><span>Total Tokens</span><span class="stat-icon violet"><i data-lucide="tickets"></i></span></div><strong id="totalCount">0</strong><small>All tokens generated</small></article>
        <article class="stat-card"><div class="stat-top"><span>Waiting</span><span class="stat-icon amber"><i data-lucide="users"></i></span></div><strong id="waitingCount">0</strong><small>Customers in queue</small></article>
        <article class="stat-card"><div class="stat-top"><span>Completed</span><span class="stat-icon green"><i data-lucide="check-check"></i></span></div><strong id="completedCount">0</strong><small>Successfully served</small></article>
        <article class="stat-card"><div class="stat-top"><span>Skipped</span><span class="stat-icon rose"><i data-lucide="skip-forward"></i></span></div><strong id="skippedCount">0</strong><small>Skipped tokens</small></article>
      </section>

      <section class="feature-grid">
        <article class="panel serving-panel">
          <div class="panel-heading"><div><p class="eyebrow">NOW SERVING</p><h2>Current Token</h2></div><span class="live-tag"><span class="pulse"></span> LIVE</span></div>
          <div class="serving-display">
            <div class="serving-label">PLEASE PROCEED TO COUNTER</div>
            <div class="current-token" id="currentToken">---</div>
            <div class="current-name" id="currentName">No customer is being served</div>
            <div class="current-service" id="currentService">Waiting for the next customer</div>
          </div>
          <div class="serving-footer"><div><small>Queue position</small><b id="currentPosition">—</b></div><button class="btn btn-primary" id="serveNextBtn"><i data-lucide="play"></i> Serve Next</button></div>
        </article>

        <article class="panel add-panel">
          <div class="panel-heading"><div><p class="eyebrow">NEW ARRIVAL</p><h2>Add Customer</h2></div><span class="round-icon"><i data-lucide="user-plus"></i></span></div>
          <form id="addForm">
            <label for="customerName">Customer name <span class="optional">(optional)</span></label>
            <div class="input-wrap"><i data-lucide="user-round"></i><input id="customerName" type="text" maxlength="50" placeholder="Enter customer name" /></div>
            <label for="serviceType">Service category</label>
            <div class="input-wrap"><i data-lucide="briefcase-business"></i><select id="serviceType" required><option value="General Inquiry">General Inquiry</option><option value="Billing & Payments">Billing & Payments</option><option value="Account Opening">Account Opening</option><option value="Technical Support">Technical Support</option></select><i data-lucide="chevron-down" class="select-chevron"></i></div>
            <button class="btn btn-primary add-btn" type="submit"><i data-lucide="plus"></i> Generate Token</button>
          </form>
          <div class="next-token-note"><i data-lucide="info"></i><span>Next token number: <b id="nextTokenPreview">T-001</b></span></div>
        </article>
      </section>

      <section class="content-grid">
        <article class="panel queue-panel" id="queue-panel">
          <div class="panel-heading queue-heading"><div><p class="eyebrow">CUSTOMER MANAGEMENT</p><h2>Waiting Queue <span class="count-badge" id="queueBadge">0</span></h2></div><div class="queue-actions"><button class="btn btn-outline btn-sm" id="removeSelectedBtn"><i data-lucide="user-minus"></i> Remove</button><button class="btn btn-outline btn-sm" id="serveSelectedBtn"><i data-lucide="hand"></i> Serve Selected</button></div></div>
          <div class="table-wrap"><table><thead><tr><th class="check-col"></th><th>TOKEN</th><th>CUSTOMER</th><th>SERVICE</th><th>ARRIVAL TIME</th><th>STATUS</th></tr></thead><tbody id="queueBody"><tr class="empty-row"><td colspan="6"><i data-lucide="inbox"></i><b>Your queue is empty</b><span>Add a customer to generate the first token.</span></td></tr></tbody></table></div>
          <div class="queue-footer"><span id="queueSummary">Showing 0 waiting customers</span><button class="text-btn" id="resetQueueBtn"><i data-lucide="refresh-ccw"></i> Reset queue</button></div>
        </article>

        <article class="panel activity-panel" id="activity-panel">
          <div class="panel-heading"><div><p class="eyebrow">RECENT UPDATES</p><h2>Activity Log</h2></div><button class="icon-btn" id="exportBtn" title="Export log"><i data-lucide="download"></i></button></div>
          <div class="activity-list" id="activityList"><div class="activity-empty"><i data-lucide="notebook-text"></i><span>No activity yet</span></div></div>
          <div class="activity-footer"><span><span class="status-dot"></span> Auto-updating</span><button class="text-btn" id="clearLogBtn">Clear log</button></div>
        </article>
      </section>
      <footer class="footer"><span>© 2026 QueueFlow · Customer Service Token System</span><span>FCFS queue management <i data-lucide="heart-handshake"></i></span></footer>
    </main>
  </div>
  <div class="toast-container" id="toastContainer" aria-live="polite"></div>
  <div class="modal-backdrop" id="confirmModal"><div class="modal"><div class="modal-icon"><i data-lucide="alert-triangle"></i></div><h3 id="modalTitle">Reset queue?</h3><p id="modalMessage">This action cannot be undone.</p><div class="modal-actions"><button class="btn btn-outline" id="cancelModal">Cancel</button><button class="btn btn-danger" id="confirmModalBtn">Confirm</button></div></div></div>
  <script src="script.js"></script>
</body>
</html>
''',
"style.css": r'''*{box-sizing:border-box} :root{--bg:#0b1020;--panel:#121a2d;--panel2:#151f35;--line:#25314a;--text:#edf2ff;--muted:#8d9ab5;--purple:#8067f5;--purple2:#9a86ff;--green:#35c98b;--amber:#f4b84b;--rose:#f0788a} body{margin:0;background:var(--bg);color:var(--text);font-family:Inter,system-ui,sans-serif;font-size:14px}button,input,select{font:inherit}.app-shell{min-height:100vh;display:flex}.sidebar{width:250px;position:fixed;inset:0 auto 0 0;background:#0e1527;border-right:1px solid #202b42;padding:27px 18px;display:flex;flex-direction:column;z-index:3}.brand{display:flex;align-items:center;gap:12px;padding:0 8px 42px}.brand-mark{width:42px;height:42px;border-radius:13px;background:linear-gradient(135deg,#8e72ff,#6249d9);display:grid;place-items:center;box-shadow:0 8px 24px #7358e955}.brand-mark svg{width:22px}.brand strong{display:block;font-size:16px;letter-spacing:.2px}.brand span{display:block;color:var(--muted);font-size:11px;margin-top:4px}.side-label,.eyebrow{font-size:10px;letter-spacing:1.5px;color:#7785a4;font-weight:800}.side-label{padding:0 11px 13px}.nav-link{height:46px;display:flex;align-items:center;gap:13px;padding:0 12px;margin:3px 0;border-radius:10px;color:#9ba8c2;text-decoration:none;font-weight:600;transition:.2s}.nav-link svg{width:18px}.nav-link:hover,.nav-link.active{background:#252344;color:#c4b8ff}.nav-link.active{box-shadow:inset 3px 0 #9078ff}.sidebar-bottom{margin-top:auto}.status-card{background:#141f33;border:1px solid #25344d;border-radius:12px;padding:13px;display:flex;gap:10px;align-items:center;margin-bottom:20px}.status-card b,.profile b{display:block;font-size:11px}.status-card small,.profile small{display:block;color:var(--muted);font-size:10px;margin-top:4px}.status-dot,.pulse{width:7px;height:7px;border-radius:50%;background:var(--green);display:inline-block;box-shadow:0 0 0 4px #35c98b1c}.profile{border-top:1px solid #25314a;padding:18px 4px 0;display:flex;align-items:center;gap:10px}.avatar{width:34px;height:34px;border-radius:50%;background:#51458c;color:#e5dfff;display:grid;place-items:center;font-weight:800;font-size:11px}.profile>svg{margin-left:auto;width:15px;color:var(--muted)}.main-content{margin-left:250px;width:calc(100% - 250px);padding:36px 42px 22px;max-width:1700px}.topbar{display:flex;justify-content:space-between;align-items:flex-start;margin-bottom:27px}.topbar .eyebrow{margin:0 0 9px}.topbar h1{font-size:27px;letter-spacing:-.8px;margin:0}.subheading{color:var(--muted);margin:8px 0 0;font-size:12px}.top-actions{display:flex;align-items:center;gap:12px}.live-pill,.date-chip{border:1px solid var(--line);background:#111a2c;border-radius:9px;padding:10px 12px;font-size:10px;font-weight:800;letter-spacing:.6px;display:flex;align-items:center;gap:9px}.live-pill{color:#6fe0ad}.pulse{width:6px;height:6px}.date-chip{color:#aab5ca;font-weight:600;letter-spacing:0}.date-chip svg{width:15px;color:#9d8aff}.stats-grid{display:grid;grid-template-columns:repeat(4,1fr);gap:15px;margin-bottom:18px}.stat-card,.panel{background:var(--panel);border:1px solid var(--line);border-radius:15px;box-shadow:0 10px 35px #00000012}.stat-card{padding:17px 19px;transition:transform .2s,border-color .2s}.stat-card:hover{transform:translateY(-3px);border-color:#4a477b}.stat-top{display:flex;align-items:center;justify-content:space-between;color:#9eabc4;font-size:11px;font-weight:600}.stat-icon,.round-icon{width:34px;height:34px;border-radius:10px;display:grid;place-items:center}.stat-icon svg,.round-icon svg{width:17px}.violet{background:#8067f526;color:#a794ff}.amber{background:#f4b84b1b;color:var(--amber)}.green{background:#35c98b1b;color:var(--green)}.rose{background:#f0788a1b;color:var(--rose)}.stat-card>strong{display:block;font-size:28px;margin:9px 0 3px;letter-spacing:-1px}.stat-card>small{color:#7785a0;font-size:10px}.feature-grid{display:grid;grid-template-columns:1.15fr .85fr;gap:16px;margin-bottom:17px}.panel{padding:20px}.panel-heading{display:flex;align-items:center;justify-content:space-between;margin-bottom:17px}.panel-heading .eyebrow{margin:0 0 6px}.panel h2{font-size:16px;margin:0;letter-spacing:-.3px}.live-tag{color:#65dba5;font-size:9px;font-weight:800;letter-spacing:1px;display:flex;gap:8px;align-items:center}.serving-display{border:1px solid #393265;background:radial-gradient(ellipse at 50% 0%,#493b8066,transparent 70%),#171a35;border-radius:13px;text-align:center;padding:19px 15px 17px;position:relative;overflow:hidden}.serving-display:after{content:"";position:absolute;width:180px;height:180px;border:1px solid #ffffff09;border-radius:50%;left:50%;top:50%;transform:translate(-50%,-35%)}.serving-label{font-size:9px;color:#a99bff;font-weight:800;letter-spacing:1.4px}.current-token{font-size:48px;font-weight:800;letter-spacing:1px;margin:7px 0 1px;color:#fff;text-shadow:0 0 30px #927aff55}.current-name{font-size:12px;font-weight:700}.current-service{font-size:10px;color:#9b9ab8;margin-top:6px}.serving-footer{display:flex;align-items:center;justify-content:space-between;margin-top:15px}.serving-footer small{display:block;color:var(--muted);font-size:10px;margin-bottom:4px}.serving-footer b{font-size:12px}.btn{border:0;border-radius:9px;padding:11px 15px;display:inline-flex;align-items:center;justify-content:center;gap:8px;font-size:11px;font-weight:800;cursor:pointer;transition:transform .15s,filter .15s,background .2s}.btn:hover{filter:brightness(1.12);transform:translateY(-1px)}.btn:active{transform:scale(.97)}.btn svg{width:15px;height:15px}.btn-primary{background:linear-gradient(135deg,#8d75ff,#6e55e6);color:#fff;box-shadow:0 7px 20px #765ce533}.btn-outline{background:#18233a;border:1px solid #34425f;color:#bdc8dc}.btn-danger{background:#c94e66;color:#fff}.btn-sm{padding:8px 10px;font-size:10px}.round-icon{background:#8067f522;color:#a995ff}.add-panel form label{display:block;color:#aab5ca;font-size:10px;font-weight:700;margin:12px 0 7px}.optional{color:#71809c;font-weight:400}.input-wrap{height:40px;display:flex;align-items:center;gap:10px;border:1px solid #2b3954;background:#0e1729;border-radius:9px;padding:0 11px;color:#7888a7;position:relative}.input-wrap:focus-within{border-color:#8570f8;box-shadow:0 0 0 3px #8067f51b}.input-wrap svg{width:15px;flex-shrink:0}.input-wrap input,.input-wrap select{width:100%;background:transparent;border:0;outline:0;color:#eaf0ff;font-size:11px}.input-wrap input::placeholder{color:#62718d}.input-wrap select{appearance:none;cursor:pointer}.input-wrap select option{background:#151f35}.select-chevron{pointer-events:none}.add-btn{width:100%;margin-top:15px;height:40px}.next-token-note{margin-top:13px;display:flex;align-items:center;gap:8px;color:#7e8ba7;font-size:10px}.next-token-note svg{width:14px;color:#9c88ff}.next-token-note b{color:#c3b8ff}.content-grid{display:grid;grid-template-columns:1.55fr .85fr;gap:16px}.queue-panel{min-width:0}.queue-heading{margin-bottom:15px}.queue-heading h2{display:flex;align-items:center;gap:9px}.count-badge{font-size:9px;background:#8067f526;color:#b6a8ff;border-radius:20px;padding:4px 7px}.queue-actions{display:flex;gap:7px}.table-wrap{overflow-x:auto}table{width:100%;border-collapse:collapse;white-space:nowrap}th{text-align:left;font-size:8px;letter-spacing:.9px;color:#71809d;padding:11px 9px;border-bottom:1px solid #293650}td{padding:12px 9px;border-bottom:1px solid #202c43;font-size:10px;color:#bdc8dc}tbody tr{transition:background .2s}tbody tr:not(.empty-row):hover{background:#ffffff06}.check-col{width:27px}input[type=checkbox]{accent-color:#8a73ff;width:13px;height:13px;cursor:pointer}.token-cell{font-weight:800;color:#c2b4ff}.customer-cell{font-weight:700;color:#e1e8f7}.service-chip{display:inline-block;padding:5px 7px;border-radius:6px;background:#26304a;color:#aebbd3;font-size:9px}.status-chip{font-size:9px;color:#e9bd66;background:#eab64a17;padding:5px 8px;border-radius:20px}.empty-row td{text-align:center;padding:28px 10px;color:#74819b}.empty-row svg{display:block;width:23px;height:23px;margin:0 auto 9px;color:#687895}.empty-row b,.empty-row span{display:block}.empty-row b{font-size:11px;color:#aebbd1}.empty-row span{font-size:9px;margin-top:5px}.queue-footer,.activity-footer{display:flex;justify-content:space-between;align-items:center;margin-top:13px;color:#7785a0;font-size:9px}.text-btn{border:0;background:none;color:#9f8aff;font-size:10px;font-weight:700;cursor:pointer;display:flex;gap:6px;align-items:center}.text-btn svg{width:13px}.activity-panel{min-width:0}.icon-btn{width:31px;height:31px;border:1px solid #34425f;background:#19243a;border-radius:8px;color:#a99aff;display:grid;place-items:center;cursor:pointer}.icon-btn svg{width:15px}.activity-list{height:253px;overflow:auto;padding-right:4px}.activity-item{display:flex;gap:10px;padding:10px 0;border-bottom:1px solid #202c43;animation:slideIn .3s ease}.activity-symbol{width:27px;height:27px;flex-shrink:0;border-radius:8px;background:#8067f522;color:#a995ff;display:grid;place-items:center}.activity-symbol svg{width:13px}.activity-copy{min-width:0;flex:1}.activity-copy b{display:block;color:#cbd5e7;font-size:10px;font-weight:600;line-height:1.5}.activity-copy small{display:block;color:#73819d;font-size:9px;margin-top:4px}.activity-empty{text-align:center;color:#75839e;padding:68px 0;font-size:10px}.activity-empty svg{display:block;margin:0 auto 9px;width:22px}.activity-footer{border-top:1px solid #202c43;padding-top:12px}.activity-footer>span{display:flex;align-items:center;gap:8px}.activity-footer .status-dot{width:5px;height:5px}.footer{display:flex;justify-content:space-between;color:#5e6d89;font-size:9px;padding:22px 3px 0}.footer span:last-child{display:flex;align-items:center;gap:6px}.footer svg{width:12px;color:#907aff}.toast-container{position:fixed;right:25px;top:22px;z-index:20;display:grid;gap:9px}.toast{background:#1b2940;border:1px solid #3b4d6d;border-left:3px solid var(--green);color:#eaf1ff;padding:12px 15px;border-radius:9px;box-shadow:0 12px 35px #0008;font-size:11px;min-width:220px;animation:toastIn .25s ease}.toast.error{border-left-color:var(--rose)}.modal-backdrop{position:fixed;inset:0;background:#050914bb;display:none;place-items:center;z-index:30;backdrop-filter:blur(5px)}.modal-backdrop.show{display:grid}.modal{width:min(390px,calc(100% - 30px));background:#151f33;border:1px solid #34425f;border-radius:16px;padding:25px;text-align:center;box-shadow:0 25px 80px #0009;animation:pop .2s ease}.modal-icon{width:43px;height:43px;margin:0 auto 13px;border-radius:12px;background:#f4b84b1c;color:var(--amber);display:grid;place-items:center}.modal h3{margin:0 0 8px;font-size:16px}.modal p{margin:0;color:#8e9cb7;font-size:11px;line-height:1.6}.modal-actions{display:flex;justify-content:center;gap:9px;margin-top:21px}@keyframes slideIn{from{opacity:0;transform:translateY(7px)}to{opacity:1;transform:translateY(0)}}@keyframes toastIn{from{opacity:0;transform:translateX(15px)}to{opacity:1;transform:translateX(0)}}@keyframes pop{from{opacity:0;transform:scale(.96)}to{opacity:1;transform:scale(1)}}@media(max-width:1100px){.main-content{padding:28px 24px}.content-grid{grid-template-columns:1fr}.activity-list{height:210px}}@media(max-width:800px){.sidebar{width:70px;padding:22px 10px}.brand{padding:0 4px 35px}.brand>div:last-child,.side-label,.nav-link:not(.active){display:none}.brand-mark{width:42px}.nav-link{justify-content:center;padding:0}.nav-link.active{font-size:0}.nav-link.active svg{width:19px}.status-card{justify-content:center;padding:10px 0}.status-card div,.profile>div:not(.avatar),.profile>svg{display:none}.profile{justify-content:center;padding-top:15px}.main-content{margin-left:70px;width:calc(100% - 70px);padding:25px 17px}.feature-grid{grid-template-columns:1fr}.stats-grid{grid-template-columns:repeat(2,1fr)}.topbar{gap:15px}.topbar h1{font-size:21px}.top-actions{flex-direction:column;align-items:flex-end}.date-chip{display:none}}@media(max-width:520px){.main-content{padding:22px 12px}.topbar{display:block}.top-actions{display:flex;flex-direction:row;align-items:center;margin-top:15px}.stats-grid{gap:9px}.stat-card{padding:13px}.stat-card>strong{font-size:24px}.queue-actions{flex-direction:column}.queue-heading{align-items:flex-start}.panel{padding:15px}.footer{gap:10px;flex-direction:column}.serving-footer{gap:10px}.serving-footer .btn{padding:10px}.topbar h1{font-size:19px}}
''',
"script.js": r'''const state = { tokens: [], activities: [], nextNumber: 1, currentId: null };
const $ = (id) => document.getElementById(id);
const nowTime = () => new Date().toLocaleTimeString([], {hour:'2-digit', minute:'2-digit', second:'2-digit'});
const tokenCode = n => `T-${String(n).padStart(3,'0')}`;
const escapeHTML = value => String(value).replace(/[&<>"']/g, c => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));

$('todayLabel').textContent = new Date().toLocaleDateString(undefined,{weekday:'short',month:'short',day:'numeric',year:'numeric'});

function log(message, icon='activity') {
  state.activities.unshift({message, time:nowTime(), icon});
  renderActivity();
}
function toast(message, type='success') {
  const el = document.createElement('div');
  el.className = `toast ${type === 'error' ? 'error' : ''}`;
  el.textContent = message;
  $('toastContainer').appendChild(el);
  setTimeout(()=>el.remove(), 3000);
}
function waiting() { return state.tokens.filter(t=>t.status==='WAITING'); }
function selectedId() { const checked=document.querySelector('input[name="tokenSelect"]:checked'); return checked ? Number(checked.value) : null; }

function render() {
  const wait = waiting();
  $('totalCount').textContent = state.tokens.length;
  $('waitingCount').textContent = wait.length;
  $('completedCount').textContent = state.tokens.filter(t=>t.status==='COMPLETED').length;
  $('skippedCount').textContent = state.tokens.filter(t=>t.status==='SKIPPED').length;
  $('queueBadge').textContent = wait.length;
  $('queueSummary').textContent = `Showing ${wait.length} waiting customer${wait.length===1?'':'s'}`;
  $('nextTokenPreview').textContent = tokenCode(state.nextNumber);
  const current = state.tokens.find(t=>t.id===state.currentId && t.status==='SERVING');
  $('currentToken').textContent = current ? current.code : '---';
  $('currentName').textContent = current ? current.name : 'No customer is being served';
  $('currentService').textContent = current ? current.service : 'Waiting for the next customer';
  $('currentPosition').textContent = current ? 'At counter' : '—';
  $('serveNextBtn').disabled = wait.length===0;
  $('serveNextBtn').style.opacity = wait.length===0 ? '.55' : '1';

  const body=$('queueBody');
  if(!wait.length){
    body.innerHTML='<tr class="empty-row"><td colspan="6"><i data-lucide="inbox"></i><b>Your queue is empty</b><span>Add a customer to generate the first token.</span></td></tr>';
  } else {
    body.innerHTML=wait.map(t=>`<tr>
      <td><input type="checkbox" name="tokenSelect" value="${t.id}" aria-label="Select ${t.code}"></td>
      <td class="token-cell">${t.code}</td><td class="customer-cell">${escapeHTML(t.name)}</td>
      <td><span class="service-chip">${escapeHTML(t.service)}</span></td><td>${t.arrival}</td><td><span class="status-chip">● Waiting</span></td>
    </tr>`).join('');
  }
  if(window.lucide) lucide.createIcons();
}
function renderActivity(){
  const list=$('activityList');
  if(!state.activities.length){list.innerHTML='<div class="activity-empty"><i data-lucide="notebook-text"></i><span>No activity yet</span></div>';}
  else list.innerHTML=state.activities.slice(0,60).map(a=>`<div class="activity-item"><div class="activity-symbol"><i data-lucide="${a.icon}"></i></div><div class="activity-copy"><b>${escapeHTML(a.message)}</b><small>${a.time}</small></div></div>`).join('');
  if(window.lucide) lucide.createIcons();
}
function addCustomer(event){
  event.preventDefault();
  const name=$('customerName').value.trim() || 'Guest Customer';
  const service=$('serviceType').value;
  const number=state.nextNumber++;
  const token={id:number, number, code:tokenCode(number), name, service, arrival:nowTime(), status:'WAITING'};
  state.tokens.push(token);
  $('customerName').value='';
  log(`${token.code} generated for ${name} · ${service}`,'user-plus');
  render(); toast(`Token ${token.code} generated successfully`);
}
function completeCurrent(status='COMPLETED'){
  const current=state.tokens.find(t=>t.id===state.currentId && t.status==='SERVING');
  if(current){current.status=status;log(`${current.code} ${status.toLowerCase()}` ,status==='COMPLETED'?'check-circle-2':'skip-forward');}
  state.currentId=null;
}
function serveToken(token){
  const previous=state.tokens.find(t=>t.id===state.currentId && t.status==='SERVING');
  if(previous){previous.status='COMPLETED';log(`${previous.code} completed`,'check-circle-2');}
  token.status='SERVING';state.currentId=token.id;
  log(`${token.code} is now being served`,'bell-ring');
  render();toast(`Now serving ${token.code}`);
}
function serveNext(){
  const next=waiting()[0];
  if(!next){toast('There are no customers waiting','error');return;}
  serveToken(next);
}
function serveSelected(){
  const id=selectedId();
  if(!id){toast('Select a customer from the queue first','error');return;}
  const token=state.tokens.find(t=>t.id===id && t.status==='WAITING');
  if(token) serveToken(token);
}
function removeSelected(){
  const id=selectedId();
  if(!id){toast('Select a customer to remove','error');return;}
  const token=state.tokens.find(t=>t.id===id && t.status==='WAITING');
  if(!token)return;
  token.status='SKIPPED';log(`${token.code} removed from the waiting queue`,'user-minus');render();toast(`${token.code} removed`);
}
function skipCurrent(){
  const current=state.tokens.find(t=>t.id===state.currentId && t.status==='SERVING');
  if(!current){toast('There is no current token to skip','error');return;}
  current.status='SKIPPED';state.currentId=null;log(`${current.code} skipped`,'skip-forward');render();toast(`${current.code} skipped`);
}
function confirmAction(title,message,action){
  $('modalTitle').textContent=title;$('modalMessage').textContent=message;
  $('confirmModal').classList.add('show');
  $('confirmModalBtn').onclick=()=>{action();$('confirmModal').classList.remove('show');};
}
function resetQueue(){
  state.tokens=[];state.currentId=null;state.nextNumber=1;
  log('Queue has been reset','refresh-ccw');render();toast('Queue reset successfully');
}
function exportLog(){
  if(!state.activities.length){toast('There is no activity to export','error');return;}
  const content=['CUSTOMER SERVICE TOKEN SYSTEM - ACTIVITY LOG','Generated: '+new Date().toLocaleString(),'='.repeat(58),'',...state.activities.slice().reverse().map(a=>`[${a.time}] ${a.message}`)].join('\n');
  const blob=new Blob([content],{type:'text/plain;charset=utf-8'});
  const url=URL.createObjectURL(blob);const a=document.createElement('a');a.href=url;a.download=`token-system-log-${new Date().toISOString().slice(0,10)}.txt`;a.click();URL.revokeObjectURL(url);toast('Activity log exported');
}

$('addForm').addEventListener('submit',addCustomer);
$('serveNextBtn').addEventListener('click',serveNext);
$('serveSelectedBtn').addEventListener('click',serveSelected);
$('removeSelectedBtn').addEventListener('click',removeSelected);
$('resetQueueBtn').addEventListener('click',()=>confirmAction('Reset the queue?','This will clear all tokens and restart numbering from T-001.',resetQueue));
$('clearLogBtn').addEventListener('click',()=>confirmAction('Clear activity log?','All current activity entries will be removed.',()=>{state.activities=[];renderActivity();toast('Activity log cleared');}));
$('exportBtn').addEventListener('click',exportLog);
$('cancelModal').addEventListener('click',()=>$('confirmModal').classList.remove('show'));
$('confirmModal').addEventListener('click',e=>{if(e.target===$('confirmModal'))$('confirmModal').classList.remove('show');});
render();renderActivity();if(window.lucide)lucide.createIcons();
'''
,
"README.txt": r'''CUSTOMER SERVICE TOKEN SYSTEM
HTML + CSS + JavaScript | Dark Dashboard | FCFS Queue

HOW TO RUN
1. Extract customer_service_token_system.zip.
2. Open the extracted folder.
3. Double-click index.html, or open it with Visual Studio Code and use Live Server.
4. Internet is needed to load the Lucide icon library and Google Font. The application logic itself runs in your browser.

FEATURES
- Generate customer tokens automatically (T-001, T-002, ...)
- Optional customer name and four service categories
- First-Come, First-Served queue
- Serve Next and Serve Selected
- Remove Selected from the waiting queue
- Live currently-serving display
- Dashboard statistics
- Activity log with timestamps
- Export activity log as a TXT file
- Reset queue and clear log with confirmation dialogs
- Responsive dark dashboard with icons, hover effects, animations and toast notifications

NOTES
- This starter version stores data in browser memory only. Refreshing the page clears the queue and activity log.
- The current serving token is marked completed automatically when another token is served.
- "Remove Selected" marks the token as SKIPPED so the token history remains available in the session.
'''
}

for name, content in files.items():
    with open(os.path.join(base, name), "w", encoding="utf-8") as f:
        f.write(content)

zip_path = "/mnt/data/customer_service_token_system.zip"
with zipfile.ZipFile(zip_path, "w", zipfile.ZIP_DEFLATED) as z:
    for name in files:
        z.write(os.path.join(base, name), arcname=f"customer_service_token_system/{name}")

print("Created:", zip_path)
print("Files:", ", ".join(files.keys()))
