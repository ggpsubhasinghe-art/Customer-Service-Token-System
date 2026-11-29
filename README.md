# Customer Service Token System

> **Java Swing • NetBeans IDE • First-Come, First-Served (FCFS) Queue**  
> **Developer:** Geeth Gaurawa Prabhath Subhasinghe | **Reg No:** REG/202X/XXXX

![Java](https://img.shields.io/badge/Language-Java%20Swing-0284C7?style=for-the-badge)
![IDE](https://img.shields.io/badge/IDE-NetBeans-059669?style=for-the-badge)
![Queue](https://img.shields.io/badge/Algorithm-FCFS%20Queue-D97706?style=for-the-badge)
![Theme](https://img.shields.io/badge/UI-Dark%20Mode-7E22CE?style=for-the-badge)

A dark-themed desktop queue and token display system built in **NetBeans IDE** using **Java Swing**. Customers are added with **Add Customer** and served in **First-Come, First-Served (FCFS)** order with **Serve Next**, while showing the live waiting list, currently serving token, activity log, and `.txt` log export.

---

## Key Features

| Feature | Description |
| :--- | :--- |
| **Add Customer** | Enter a customer name (optional) and pick a service category (**General Inquiry**, **Billing & Payments**, **Account Opening**, **Technical Support**) to generate tokens (`T-001`, `T-002`, ...). |
| **Serve Next (FCFS)** | Serves the earliest waiting customer in arrival order and marks the previous token as completed. |
| **Queue Controls** | Includes **Serve Selected**, **Remove Selected**, **Skip Current**, and **Reset Queue**. |
| **Live Activity Log & Export** | Records timestamped events and exports the log to a `.txt` file using **Export Log**. |

---

## Project Files (`Source Packages/tokensystem/`)

- **`Token.java`** — Stores token number, token code (`T-001`), customer name, service type, arrival time, and status (`WAITING`, `SERVING`, `COMPLETED`, `SKIPPED`).
- **`TokenQueueManager.java`** — Implements FCFS queue operations using `Queue<Token>` (`LinkedList`) and tracks all tokens with `List<Token>` (`ArrayList`).
- **`TokenSystemFrame.java`** — Dark-themed Java Swing GUI with currently serving banner, add/serve controls, waiting table, activity log, and TXT exporter.
- **`Main.java`** — Starts the Swing GUI on the Event Dispatch Thread.

---

## How to Run in NetBeans IDE

1. Open the project in **NetBeans IDE** and confirm all 4 files exist under `Source Packages/tokensystem/`.
2. Update `STUDENT_NAME` and `REG_NUMBER` in `TokenSystemFrame.java`.
3. Press **`F6`** (or run `Main.java`) to start the application.
