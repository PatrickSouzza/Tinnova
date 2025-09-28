package com.kotlin.tinnova.controller

import com.kotlin.tinnova.DTO.VeiculoDTO
import com.kotlin.tinnova.model.enums.Brands
import com.kotlin.tinnova.service.VeiculoService
import com.fasterxml.jackson.databind.ObjectMapper
import org.junit.jupiter.api.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.boot.test.context.TestConfiguration
import org.springframework.context.annotation.Bean
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.*

@WebMvcTest(VeiculoController::class)
class VeiculoControllerTest @Autowired constructor(
    val mockMvc: MockMvc,
    val objectMapper: ObjectMapper
) {

    @TestConfiguration
    class MockConfig {
        @Bean
        fun veiculoService(): VeiculoService = mock()
    }

    @Autowired
    lateinit var service: VeiculoService

    @Test
    fun `save deve criar veiculo`() {
        val dto = VeiculoDTO(null, "Golf", Brands.VOLKSWAGEN, "Branco", 2017, "Descrição", true)
        val saved = dto.copy(id = 1)
        whenever(service.save(any())).thenReturn(saved)

        mockMvc.perform(
            post("/veiculos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto))
        )
            .andExpect(status().isCreated)
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.veiculo").value("Golf"))
    }

    @Test
    fun `update deve atualizar veiculo`() {
        val dto = VeiculoDTO(1, "Golf", Brands.VOLKSWAGEN, "Preto", 2017, "Descrição", true)
        whenever(service.update(any(), any())).thenReturn(dto)

        mockMvc.perform(
            put("/veiculos/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto))
        )
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.cor").value("Preto"))
    }

    @Test
    fun `delete deve retornar noContent`() {
        mockMvc.perform(delete("/veiculos/1"))
            .andExpect(status().isNoContent)
    }

    @Test
    fun `countByVendidoFalse deve retornar total`() {
        whenever(service.countByVendidosFalse()).thenReturn(3)

        mockMvc.perform(get("/veiculos/disponiveis"))
            .andExpect(status().isOk)
            .andExpect(content().string("3"))
    }

    @Test
    fun `countByBrand deve retornar BrandCountDTO`() {
        whenever(service.countByBrand(Brands.HONDA)).thenReturn(5)

        mockMvc.perform(get("/veiculos/count/HONDA"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.marca").value("HONDA"))
            .andExpect(jsonPath("$.total").value(5))
    }

    @Test
    fun `getById deve retornar veiculo`() {
        val dto = VeiculoDTO(1, "Civic", Brands.HONDA, "Preto", 2019, "Descrição", true)
        whenever(service.getById(1)).thenReturn(dto)

        mockMvc.perform(get("/veiculos/1"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.veiculo").value("Civic"))
    }

    @Test
    fun `getByAtributes deve retornar lista de veiculos`() {
        val lista = listOf(VeiculoDTO(1, "Civic", Brands.HONDA, "Preto", 2019, "Descrição", true))
        whenever(service.getByAtributes(Brands.HONDA, 2019, "Preto")).thenReturn(lista)

        mockMvc.perform(get("/veiculos/HONDA/2019/Preto"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$[0].veiculo").value("Civic"))
    }

    @Test
    fun `updatePatch deve atualizar veiculo parcialmente`() {
        val dto = VeiculoDTO(1, "Civic", Brands.HONDA, "Preto", 2019, "Descrição atualizada", true)
        whenever(service.updatePatch(any(), any())).thenReturn(dto)

        mockMvc.perform(
            patch("/veiculos/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""{"descricao":"Descrição atualizada"}""")
        )
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.descricao").value("Descrição atualizada"))
    }

    @Test
    fun `getAll deve retornar lista de veiculos`() {
        val lista = listOf(VeiculoDTO(1, "Civic", Brands.HONDA, "Preto", 2019, "Descrição", true))
        whenever(service.getAll()).thenReturn(lista)

        mockMvc.perform(get("/veiculos"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$[0].veiculo").value("Civic"))
    }

    @Test
    fun `getLastWeekCreated deve retornar lista de veiculos recentes`() {
        val lista = listOf(VeiculoDTO(1, "Civic", Brands.HONDA, "Preto", 2019, "Descrição", true))
        whenever(service.getByLastWeek()).thenReturn(lista)

        mockMvc.perform(get("/veiculos/last-week"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$[0].veiculo").value("Civic"))
    }
}
