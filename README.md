# HRMS 员工管理系统（Sprint 1）

Spring Boot 4 + MyBatis + MySQL 的 HRMS 人力资源管理系统，本章完成自动化测试与持续集成。

## 功能
- 员工信息增删改查：`/emp/list`、`/emp/{id}`、`/emp/add`、`/emp/update`、`/emp/{id}`

## 测试
- 单元测试：`EmployeeServiceUnitTest`（JUnit 5 + Mockito，6 个用例，EmployeeService 覆盖率 100%）
- 集成测试：`EmployeeControllerTest`（@SpringBootTest + H2 + MockMvc，5 个用例）

## 运行测试
```
mvn test
```
覆盖率报告：`target/site/jacoco/index.html`
测试报告：`target/surefire-reports`

## CI
`.github/workflows/ci.yml`：推送代码或手动触发后，自动编译并运行全部测试，失败则构建红叉。
