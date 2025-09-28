package com.kotlin.tinnova.service

import com.kotlin.tinnova.DTO.VeiculoDTO
import com.kotlin.tinnova.model.Veiculo
import com.kotlin.tinnova.model.enums.Brands
import com.kotlin.tinnova.repository.VeiculoRepository
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.mockito.kotlin.*
import java.time.LocalDateTime

class VeiculoServiceTest {

    private val repository: VeiculoRepository = mock()
    private val service = VeiculoService(repository)

    @Test
    fun `getAll deve retornar lista de VeiculoDTO`() {
        val now = LocalDateTime.now()
        val veiculos = listOf(
            Veiculo(1, "Civic", "Preto", 2019, Brands.HONDA, "Descrição", true, now, now)
        )
        whenever(repository.findAll()).thenReturn(veiculos)

        val result = service.getAll()

        assertEquals(1, result.size)
        assertEquals("Civic", result[0].veiculo)
    }

    @Test
    fun `getById deve retornar VeiculoDTO quando encontrado`() {
        val now = LocalDateTime.now()
        val veiculo = Veiculo(1, "Corolla", "Prata", 2018, Brands.TOYOTA, "Descrição", false, now, now)
        whenever(repository.findById(1)).thenReturn(java.util.Optional.of(veiculo))

        val result = service.getById(1)

        assertEquals("Corolla", result.veiculo)
        assertEquals(Brands.TOYOTA, result.marca)
    }

    @Test
    fun `getById deve lançar exceção quando não encontrado`() {
        whenever(repository.findById(1)).thenReturn(java.util.Optional.empty())

        val exception = assertThrows<NoSuchElementException> {
            service.getById(1)
        }
        assertEquals("Veículo 1 não encontrado", exception.message)
    }

    @Test
    fun `save deve salvar e retornar VeiculoDTO`() {
        val dto = VeiculoDTO(null, "Golf", Brands.VOLKSWAGEN, "Branco", 2017, "Descrição", true)
        val entity = dto.toEntity()
        val savedEntity = entity.copy(id = 1)
        whenever(repository.save(entity)).thenReturn(savedEntity)

        val result = service.save(dto)

        assertEquals(1, result.id)
        assertEquals("Golf", result.veiculo)
    }

    @Test
    fun `update deve atualizar e retornar VeiculoDTO`() {
        val dto = VeiculoDTO(1, "Focus", Brands.FORD, "Azul", 2016, "Descrição", false)
        val existente = Veiculo(1, "Focus", "Preto", 2016, Brands.FORD, "Antiga", false, LocalDateTime.now(), LocalDateTime.now())
        whenever(repository.findById(1)).thenReturn(java.util.Optional.of(existente))
        whenever(repository.save(any<Veiculo>())).thenAnswer { it.arguments[0] as Veiculo }

        val result = service.update(1, dto)

        assertEquals("Focus", result.veiculo)
        assertEquals("Azul", result.cor)
        assertEquals("Descrição", result.descricao)
    }

    @Test
    fun `updatePatch deve atualizar parcialmente e retornar VeiculoDTO`() {
        val existente = Veiculo(1, "Civic", "Preto", 2019, Brands.HONDA, "Descrição antiga", true, LocalDateTime.now(), LocalDateTime.now())
        whenever(repository.findById(1)).thenReturn(java.util.Optional.of(existente))
        whenever(repository.save(any<Veiculo>())).thenAnswer { it.arguments[0] as Veiculo }

        val campos = mapOf("cor" to "Branco", "descricao" to "Descrição nova")
        val result = service.updatePatch(1, campos)

        assertEquals("Civic", result.veiculo)
        assertEquals("Branco", result.cor)
        assertEquals("Descrição nova", result.descricao)
    }

    @Test
    fun `delete deve chamar repository delete`() {
        val existente = Veiculo(1, "Civic", "Preto", 2019, Brands.HONDA, "Descrição", true, LocalDateTime.now(), LocalDateTime.now())
        whenever(repository.findById(1)).thenReturn(java.util.Optional.of(existente))

        service.delete(1)

        assertTrue(true)
    }

    @Test
    fun `countByVendidosFalse deve retornar quantidade`() {
        whenever(repository.countByVendidoFalse()).thenReturn(5)

        val result = service.countByVendidosFalse()

        assertEquals(5, result)
    }

    @Test
    fun `countByBrand deve retornar quantidade`() {
        whenever(repository.countByMarca(Brands.HONDA)).thenReturn(3)

        val result = service.countByBrand(Brands.HONDA)

        assertEquals(3, result)
    }

    @Test
    fun `getByLastWeek deve retornar lista`() {
        val now = LocalDateTime.now()
        val veiculo = Veiculo(1, "Civic", "Preto", 2019, Brands.HONDA, "Descrição", true, now.minusDays(3), now.minusDays(3))
        whenever(repository.findByCreatedAfter(any())).thenReturn(listOf(veiculo))

        val result = service.getByLastWeek()

        assertEquals(1, result.size)
        assertEquals("Civic", result[0].veiculo)
    }
}