
<!DOCTYPE html>
<html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Customer Service Token System</title>
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700;800&display=swap" rel="stylesheet">
<link rel="stylesheet" href="style.css">
</head>
<body>

<div class="background">
    <div class="blob blob1"></div>
    <div class="blob blob2"></div>
    <div class="blob blob3"></div>
</div>

<div class="app">
    <aside class="sidebar">
        <div class="logo">
            <div class="logo-icon">T</div>
            <div>
                <h2>TokenFlow</h2>
                <small>Management System</small>
            </div>
        </div>
        <p class="menu-title">MAIN MENU</p>
        <a class="nav active" href="#">▦ Dashboard</a>
        <a class="nav" href="#">♙ Customers</a>
        <a class="nav" href="#">☷ Queue Management</a>
        <a class="nav" href="#">◷ Activity Log</a>
        <div class="sidebar-bottom">
            <div class="developer">
                <div class="avatar">G</div>
                <div>
                    <strong>Geeth Gaurawa</strong>
                    <small>System Developer</small>
                </div>
            </div>
        </div>
    </aside>
    <main class="main">
        <header class="topbar">
            <div>
                <h1>Dashboard <span class="wave">✦</span></h1>
                <p>Welcome back! Here's your service overview.</p>
            </div>
            <div class="top-right">
                <span class="live"><i></i> SYSTEM LIVE</span>
                <div class="profile">G</div>
            </div>
        </header>
        <section class="stats">
            <div class="stat-card purple">
                <div class="stat-icon">♙</div>
                <p>Total Customers</p>
                <h2 id="total">0</h2>
                <small>All generated tokens</small>
            </div>
            <div class="stat-card blue">
                <div class="stat-icon">◷</div>
                <p>Waiting Customers</p>
                <h2 id="waiting">0</h2>
                <small>Customers in queue</small>
            </div>
            <div class="stat-card green">
                <div class="stat-icon">✓</div>
                <p>Completed</p>
                <h2 id="completed">0</h2>
                <small>Successfully served</small>
            </div>
            <div class="stat-card orange">
                <div class="stat-icon">⚡</div>
                <p>Skipped</p>
                <h2 id="skipped">0</h2>
                <small>Skipped tokens</small>
            </div>
        </section>
        <section class="serving-card">
            <div>
                <span class="serving-label"><i></i> NOW SERVING</span>
                <h2 id="currentToken">T-000</h2>
                <p id="currentName">Waiting for next customer...</p>
            </div>
            <div class="serving-right">
                <div class="pulse-circle">▣</div>
                <span>FCFS QUEUE SYSTEM</span>
            </div>
        </section>
        <section class="content-grid">
            <div class="panel add-panel">
                <div class="panel-heading">
                    <div>
                        <h3>Add New Customer</h3>
                        <p>Generate a new service token</p>
                    </div>
                    <span class="heading-icon">＋</span>
                </div>
                <label>Customer Name</label>
                <input type="text" id="customerName"
                       placeholder="Enter customer name">
                <label>Service Category</label>
                <select id="service">
                    <option>General Inquiry</option>
                    <option>Billing & Payments</option>
                    <option>Account Opening</option>
                    <option>Technical Support</option>
                </select>
                <button class="add-btn" onclick="addCustomer()">
                    ＋ Generate Token
                </button>
                <div class="hint">✦ Tokens are generated automatically</div>
            </div>
            <div class="panel queue-panel">
                <div class="panel-heading">
                    <div>
                        <h3>Waiting Queue</h3>
                        <p>First-Come, First-Served</p>
                    </div>
                    <span class="queue-count" id="queueCount">0 Waiting</span>
                </div>
                <div class="table-wrap">
                    <table>
                        <thead>
                            <tr>
                                <th>TOKEN</th>
                                <th>CUSTOMER</th>
                                <th>SERVICE</th>
                                <th>STATUS</th>
                            </tr>
                        </thead>
                        <tbody id="queueBody">
                            <tr>
                                <td colspan="4" class="empty">
                                    No customers waiting
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>
                <button class="serve-btn" onclick="serveNext()">
                    ▶ Serve Next Customer
                </button>
            </div>
        </section>
        <section class="panel activity-panel">
            <div class="panel-heading">
                <div>
                    <h3>Recent Activity</h3>
                    <p>Live system activity monitoring</p>
                </div>
                <button class="export-btn" onclick="exportLog()">
                    ↓ Export Log
                </button>
            </div>
            <div id="activityLog" class="activity-list">
                <div class="empty">No activities yet</div>
            </div>
        </section>
        <footer>
            <span>© 2026 TokenFlow Management System</span>
            <span>Developed by <b>Geeth Gaurawa</b></span>
        </footer>
    </main>
</div>
<script src="script.js"></script>
</body>
</html>
