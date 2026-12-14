package com.example.hrms.controller;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * 员工接口集成测试
 * 启动完整 Spring 容器（Controller -> Service -> Mapper -> H2 内存库），不启动真实服务器。
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private static final String JSON = "{\"name\":\"张三\",\"gender\":\"男\",\"age\":24,"
            + "\"phone\":\"13800138000\",\"address\":\"深圳市龙岗区\"}";

    @BeforeEach
    void setUp() {
        jdbcTemplate.update("DELETE FROM employee");
    }

    @AfterEach
    void tearDown() {
        jdbcTemplate.update("DELETE FROM employee");
    }

    private Integer insertOne(String name) {
        jdbcTemplate.update("INSERT INTO employee(name,gender,age,phone,address) VALUES(?,?,?,?,?)",
                name, "男", 25, "13900139000", "深圳市南山区");
        return jdbcTemplate.queryForObject("SELECT MAX(id) FROM employee", Integer.class);
    }

    @Test
    @DisplayName("1. 新增员工：POST /emp/add 返回“新增成功”，数据库中确有该记录")
    void testAddEmployee() throws Exception {
        mockMvc.perform(post("/emp/add").contentType(MediaType.APPLICATION_JSON).content(JSON))
                .andExpect(status().isOk())
                .andExpect(content().string("新增成功"));

        Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM employee", Integer.class);
        assertEquals(1, count);
    }

    @Test
    @DisplayName("2. 查询全部：GET /emp/list 返回数组，条数与库一致")
    void testListEmployees() throws Exception {
        insertOne("张三");
        insertOne("李四");

        mockMvc.perform(get("/emp/list").contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("张三"))
                .andExpect(jsonPath("$[1].name").value("李四"));
    }

    @Test
    @DisplayName("3. 按编号查询：GET /emp/{id} 返回对应员工信息")
    void testGetById() throws Exception {
        Integer id = insertOne("王五");

        mockMvc.perform(get("/emp/" + id).contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.name").value("王五"))
                .andExpect(jsonPath("$.phone").value("13900139000"));
    }

    @Test
    @DisplayName("4. 修改员工：PUT /emp/update 返回“修改成功”，库内字段同步更新")
    void testUpdateEmployee() throws Exception {
        Integer id = insertOne("赵六");
        String body = "{\"id\":" + id + ",\"name\":\"赵六六\",\"gender\":\"女\","
                + "\"age\":30,\"phone\":\"13700137000\",\"address\":\"深圳市福田区\"}";

        mockMvc.perform(put("/emp/update").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(content().string("修改成功"));

        Map<String, Object> row = jdbcTemplate.queryForMap(
                "SELECT name, age, address FROM employee WHERE id = ?", id);
        assertEquals("赵六六", row.get("name"));
        assertEquals(30, ((Number) row.get("age")).intValue());
        assertEquals("深圳市福田区", row.get("address"));
    }

    @Test
    @DisplayName("5. 删除员工：DELETE /emp/{id} 返回“删除成功”，库中记录被移除")
    void testDeleteEmployee() throws Exception {
        Integer id = insertOne("孙七");

        mockMvc.perform(delete("/emp/" + id).contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().string("删除成功"));

        Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM employee", Integer.class);
        assertEquals(0, count);
    }
}
