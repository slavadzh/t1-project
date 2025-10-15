package org.example.clientprocessing.controller;

import org.example.clientprocessing.dto.ClientDTO;
import org.example.clientprocessing.security.TestSecurityConfig;
import org.example.clientprocessing.service.ClientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = ClientController.class)
@Import(TestSecurityConfig.class)
class ClientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ClientService clientService;

    @Test
    @WithMockUser(roles = {"CURRENT_CLIENT"})
    void getClient_allowedForNonBlockedRole() throws Exception {
        ClientDTO dto = new ClientDTO();
        when(clientService.findById(1L)).thenReturn(dto);
        mockMvc.perform(get("/clients/1"))
                .andExpect(status().isOk());
    }
}