# Employee CRUD — Jenkins practice
Java 21, Spring Boot, MySQL, Maven and Docker. Local learning only; sample passwords are not production secrets.

## Run with Docker Desktop
Open PowerShell in this folder and run `docker compose up -d --build`.
API: http://localhost:8081/api/employees
Use `docker compose logs -f app` to inspect startup. Stop with `docker compose down` (data persists).
If port 3306 is occupied, change the host port in compose.yaml or remove the MySQL ports mapping when running both containers.

## Run from IntelliJ instead
Run `docker compose up -d mysql`, open pom.xml as a Maven project, select JDK 21 and run EmployeeApplication. API is then on port 8080. Maven test: `mvn test` (no database required).

## API
POST /api/employees — create
GET /api/employees — list
GET /api/employees/1 — read
PUT /api/employees/1 — update
DELETE /api/employees/1 — delete
POST and PUT JSON: {"name":"Keshav","email":"keshav@example.com","department":"IT"}

## Jenkins on Windows
1. Start Docker Desktop. Ensure the Windows account running Jenkins can run `docker version` and `docker compose version`. If running Jenkins as a service, Docker Desktop access may require configuring the service account or using a Windows agent with Docker access.
2. Push this folder to a Git repository.
3. Create a Pipeline job in Jenkins, select Pipeline script from SCM, choose Git, enter repository URL and branch, and set script path to Jenkinsfile.
4. Click Build Now. Jenkins checks out code automatically, compiles and tests in the Maven Docker build stage, builds the runtime image, then deploys via Compose.
5. Open http://localhost:8081/api/employees on the Docker host once startup completes.
The Jenkinsfile uses Windows bat commands. For Linux agents replace bat with sh. No Docker Hub credentials are required for this local deployment. The project has not been executed in the author's environment.
