package com.worch.tests.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.worch.model.entity.Stack;
import com.worch.model.entity.User;
import com.worch.model.enums.UserLanguage;
import com.worch.repository.StackRepository;
import com.worch.repository.UserRepository;
import com.worch.tests.common.AbstractIntegrationTest;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Testcontainers;

@ExtendWith(SpringExtension.class)
@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
public class StackControllerIntegrationTest extends AbstractIntegrationTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private StackRepository stackRepository;
  private UserRepository userRepository;

  @BeforeEach
  void setUp() {
    stackRepository.deleteAll();

      User creator = userRepository.save(User.builder()
              .phone("+31612345678")
              .firstName("Test")
              .lastName("Creator")
              .birthday(LocalDate.of(1990, 1, 1))
              .language(UserLanguage.RU)
              .build());


    for (int i = 1; i <= 3; i++) {
      Stack stack = new Stack();
      stack.setId(UUID.randomUUID());
      stack.setTitle("Stack " + i);
      stack.setDescription("Description " + i);
      stack.setCreator(creator);
      stack.setQuiz(false);
      stack.setPublished(true);
      stack.setCreatedAt(OffsetDateTime.now());

      stackRepository.save(stack);
    }
  }

  @Test
  void getStacks_ShouldReturnPagedList() throws Exception {
    mockMvc.perform(get("/api/v1/stacks")
            .param("page", "0")
            .param("size", "5")
            .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.content.length()").value(3))
        .andExpect(jsonPath("$.content[0].title").value("Stack 1"));
  }
}