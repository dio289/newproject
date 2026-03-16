# Intelligent Device O&M and Spare Work Order Platform

Enterprise web management system for small and medium manufacturing companies. The project covers device ledger, fault reporting, repair orders, inspection, preventive maintenance, spare inventory, knowledge base, dashboard analytics, and AI-assisted recommendation.

## 1. Tech Stack

### Frontend
- Vue 3
- TypeScript
- Vite
- Element Plus
- Pinia
- Vue Router
- Axios
- ECharts

### Backend
- Spring Boot 2.7
- Spring Security
- JWT
- MyBatis-Plus
- MySQL 8
- Redis
- Quartz
- Knife4j

### Deployment
- Docker Compose
- Nginx
- Local file storage

## 2. Current Machine Notes

The original design target was `Spring Boot 3 + Java 17`.
To make the project runnable on this machine, the backend was adjusted to:

- Spring Boot `2.7`
- Java `11`

Business modules, database structure, APIs, and frontend pages remain the same.

## 3. Verified Status On This Machine

Verified on `2026-03-16`:

- Backend `mvn compile`: passed
- Frontend `vue-tsc -b`: passed
- Frontend `vite build`: passed
- MySQL mode database import: passed
- MySQL mode backend startup: passed
- MySQL mode frontend startup: passed
- Backend login API verification: passed
- Direct frontend-to-backend CORS verification: passed
- H2 demo mode startup: passed

## 4. Project Structure

```text
Playground/
|- backend/
|  |- pom.xml
|  |- src/main/java/com/manufacture/ops/
|  |- src/main/resources/application.yml
|  |- src/main/resources/application-demo.yml
|  |- src/main/resources/h2/
|- frontend/
|  |- package.json
|  |- src/
|  |- vite.config.ts
|  |- vite.demo.config.ts
|  |- vite.mysql.config.ts
|- deploy/
|  |- docker-compose.yml
|  |- mysql/init/01-schema.sql
|  |- mysql/init/02-demo-data.sql
|  |- nginx/default.conf
|- scripts/
|  |- import-demo-sql.ps1
|  |- start-backend.ps1
|  |- start-frontend.ps1
|  |- start-backend-demo.ps1
|  |- start-frontend-demo.ps1
|- README.md
```

## 5. Core Modules

- JWT login and RBAC authorization
- Users, roles, menus, departments, notices, logs
- Device categories, device ledger, files, status history
- Fault report, repair order, dispatch, processing, acceptance, evaluation
- Inspection routes, points, plans, tasks, records, exception-to-order flow
- PM templates, plans, tasks, records
- Spare categories, spare parts, stock in/out, apply flow, stock warnings
- Knowledge base, tags, fault cases
- Dashboard cards and ECharts analytics
- AI recommendation and summary demo

## 6. Database

Schema file:
- [01-schema.sql](C:/Users/14778/Documents/Playground/deploy/mysql/init/01-schema.sql)

Demo data file:
- [02-demo-data.sql](C:/Users/14778/Documents/Playground/deploy/mysql/init/02-demo-data.sql)

Main tables include:
- `sys_user`, `sys_role`, `sys_menu`, `sys_dept`, `sys_log_login`, `sys_log_operation`
- `asset_device`, `asset_device_category`, `asset_device_file`, `asset_device_status_log`
- `maintain_repair_order`, `maintain_repair_order_flow`, `maintain_fault_type`, `maintain_acceptance`
- `inspect_plan`, `inspect_task`, `inspect_route`, `inspect_point`, `inspect_record`, `inspect_exception`
- `pm_template`, `pm_plan`, `pm_task`, `pm_record`
- `spare_part`, `spare_part_category`, `spare_stock`, `spare_stock_in`, `spare_stock_out`, `spare_apply`
- `kb_article`, `kb_tag`, `kb_fault_case`
- `ai_chat_log`, `ai_recommend_log`

## 7. Demo Accounts

All demo users use the same password:

- `admin / Admin@123`
- `manager / Admin@123`
- `engineer1 / Admin@123`
- `inspector1 / Admin@123`
- `store1 / Admin@123`

## 8. Local MySQL Mode

This is the recommended local runtime mode on this machine.

### MySQL Connection

- Host: `localhost`
- Port: `3306`
- Database: `testdb`
- Username: `testuser`
- Password: `test123`

Notes:
- This local account only has privilege on `testdb.*`
- Local scripts have already been adjusted to use `testdb`
- Local runtime no longer depends on `root`
- Startup scripts use local `tools/` when present, otherwise they fall back to Java, Maven, and Node.js from your system `PATH`

### Step 1. Import Database

```powershell
.\scripts\import-demo-sql.ps1
```

### Step 2. Start Backend

```powershell
.\scripts\start-backend.ps1
```

Backend URL:
- `http://127.0.0.1:18081`

Knife4j:
- `http://127.0.0.1:18081/doc.html`

### Step 3. Start Frontend

```powershell
.\scripts\start-frontend.ps1
```

Frontend URL:
- `http://127.0.0.1:5174`

### Local Runtime Notes

- Frontend local development now calls backend directly at `http://127.0.0.1:18081`
- Backend CORS is enabled for `127.0.0.1` and `localhost`
- This avoids the local `8080` port conflict on this machine

## 9. Local H2 Demo Mode

Use this mode when you want a quick demo without MySQL.

### Start Backend

```powershell
.\scripts\start-backend-demo.ps1
```

### Start Frontend

```powershell
.\scripts\start-frontend-demo.ps1
```

Demo URLs:
- Frontend: `http://127.0.0.1:5173`
- Backend: `http://127.0.0.1:18080`
- H2 console: `http://127.0.0.1:18080/h2-console`

## 10. Manual Commands

### Backend

```powershell
$env:JAVA_HOME='C:\Program Files\JetBrains\PyCharm 2020.1\jbr'
$env:MAVEN_HOME='C:\Users\14778\Documents\Playground\tools\apache-maven-3.9.9'
$env:Path="$env:MAVEN_HOME\bin;$env:JAVA_HOME\bin;$env:Path"
$env:DB_HOST='localhost'
$env:DB_PORT='3306'
$env:DB_NAME='testdb'
$env:DB_USERNAME='testuser'
$env:DB_PASSWORD='test123'
$env:SERVER_PORT='18081'
cd backend
mvn "-Dmaven.repo.local=C:/Users/14778/Documents/Playground/.m2" spring-boot:run
```

### Frontend

```powershell
$nodeHome='C:\Users\14778\Documents\Playground\tools\node-v20.19.0-win-x64'
$workspace='C:\Users\14778\Documents\Playground'
$env:Path="$nodeHome;$env:Path"
$env:HOME="$workspace\.home"
$env:USERPROFILE=$env:HOME
$env:APPDATA="$workspace\.appdata"
$env:LOCALAPPDATA="$workspace\.localappdata"
$env:npm_config_cache="$workspace\.npm-cache"
$env:VITE_API_BASE_URL='http://127.0.0.1:18081'
cd frontend
.\node_modules\.bin\vite.cmd --config vite.mysql.config.ts --host 127.0.0.1 --port 5174
```

## 11. Docker Compose

Deployment files:
- [docker-compose.yml](C:/Users/14778/Documents/Playground/deploy/docker-compose.yml)
- [default.conf](C:/Users/14778/Documents/Playground/deploy/nginx/default.conf)

Start command:

```bash
cd deploy
docker compose up -d --build
```

## 12. Files Worth Opening First

- [pom.xml](C:/Users/14778/Documents/Playground/backend/pom.xml)
- [application.yml](C:/Users/14778/Documents/Playground/backend/src/main/resources/application.yml)
- [application-demo.yml](C:/Users/14778/Documents/Playground/backend/src/main/resources/application-demo.yml)
- [SecurityConfig.java](C:/Users/14778/Documents/Playground/backend/src/main/java/com/manufacture/ops/common/security/SecurityConfig.java)
- [package.json](C:/Users/14778/Documents/Playground/frontend/package.json)
- [request.ts](C:/Users/14778/Documents/Playground/frontend/src/utils/request.ts)
- [vite.mysql.config.ts](C:/Users/14778/Documents/Playground/frontend/vite.mysql.config.ts)
- [import-demo-sql.ps1](C:/Users/14778/Documents/Playground/scripts/import-demo-sql.ps1)
- [start-backend.ps1](C:/Users/14778/Documents/Playground/scripts/start-backend.ps1)
- [start-frontend.ps1](C:/Users/14778/Documents/Playground/scripts/start-frontend.ps1)

## 13. Recommended Demo Path

1. Open `http://127.0.0.1:5174`
2. Log in with `admin / Admin@123`
3. Show the dashboard first
4. Then show device ledger, repair order, inspection, PM, spare, knowledge base, and AI assistant pages
