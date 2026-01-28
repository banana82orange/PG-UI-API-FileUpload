package com.example.demo;


import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import com.example.demo.services.excelService;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.nio.file.Files;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
@SpringBootTest
@AutoConfigureMockMvc
class DemoApplicationTests {



	@Autowired
	private MockMvc mockMvc;

	@Test
	@DisplayName("E2E-01: ส่งข้อมูล Passenger และต้องได้รับไฟล์ Excel กลับมา")
		void shouldExportExcelSuccessfully() throws Exception {
			// 1. เตรียมข้อมูลจำลอง
			String passengersJson = """
				[
					{
						"firstName": "Somsak",
						"lastName": "Prom",
						"gender": "Male",
						"dob": "1990-05-20",
						"nationality": "THA"
					}
				]
			""";

			mockMvc.perform(post("/api/download")
					.contentType(MediaType.APPLICATION_JSON)
					.content(passengersJson))
					.andExpect(status().isOk())
					.andExpect(header().string(HttpHeaders.CONTENT_TYPE, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
					.andExpect(header().string(HttpHeaders.CONTENT_DISPOSITION, containsString("attachment; filename=")))
					.andExpect(result -> {
						byte[] content = result.getResponse().getContentAsByteArray();
						assertTrue(content.length > 0);
					});
				}


}
