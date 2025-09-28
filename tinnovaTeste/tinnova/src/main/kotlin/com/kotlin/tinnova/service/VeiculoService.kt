package com.kotlin.tinnova.service

import com.kotlin.tinnova.DTO.VeiculoDTO
import com.kotlin.tinnova.model.enums.Brands
import com.kotlin.tinnova.model.Veiculo
import com.kotlin.tinnova.repository.VeiculoRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class VeiculoService(private val repository: VeiculoRepository) {

    fun getAll(): List<VeiculoDTO> =
        repository.findAll().map { it.toDTO() }

    fun getById(id: Long): VeiculoDTO =
        repository.findById(id)
            .orElseThrow { NoSuchElementException("Veículo $id não encontrado") }
            .toDTO()

    fun getByAtributes(brand: Brands, year: Int, color: String): List<VeiculoDTO> {
        val veiculos = repository.findByMarcaAndAnoAndCor(brand, year, color)
        if (veiculos.isEmpty()) {
            throw NoSuchElementException("Nenhum veículo encontrado")
        }
        return veiculos.map { it.toDTO() }
    }

    fun save(dto: VeiculoDTO): VeiculoDTO =
        repository.save(dto.toEntity()).toDTO()

    fun update(id: Long, dto: VeiculoDTO): VeiculoDTO {
        val existente = repository.findById(id)
            .orElseThrow { NoSuchElementException("Veículo $id não encontrado") }

        val atualizado = existente.copy(
            veiculo   = dto.veiculo,
            marca     = dto.marca,
            ano       = dto.ano,
            cor       = dto.cor,
            descricao = dto.descricao,
            vendido   = dto.vendido
        )
        return repository.save(atualizado).toDTO()
    }

    fun updatePatch(id: Long, campos: Map<String, Any>): VeiculoDTO {
        val existente = repository.findById(id)
            .orElseThrow { NoSuchElementException("Veículo $id não encontrado") }

        val atualizado = existente.copy(
            veiculo   = campos["veiculo"]   as? String ?: existente.veiculo,
            marca     = campos["marca"]     as? Brands ?: existente.marca,
            cor       = campos["cor"]       as? String ?: existente.cor,
            ano       = campos["ano"]       as? Int ?: existente.ano,
            descricao = campos["descricao"] as? String ?: existente.descricao,
            vendido   = campos["vendido"]   as? Boolean ?: existente.vendido
        )
        return repository.save(atualizado).toDTO()
    }

    fun delete(id: Long) {
        val existente = repository.findById(id)
            .orElseThrow { NoSuchElementException("Veículo $id não encontrado") }
        repository.delete(existente)
    }

    fun countByVendidosFalse(): Long {
        return repository.countByVendidoFalse()
    }

    fun countByBrand(brand: Brands): Long {
        return repository.countByMarca(brand)
    }

    fun getByLastWeek(): List<VeiculoDTO> {
        val lastWeek = LocalDateTime.now().minusWeeks(1)
        val veiculosList = repository.findByCreatedAfter(lastWeek)
        return veiculosList.map { it.toDTO() }
    }

    fun Veiculo.toDTO(): VeiculoDTO = VeiculoDTO(
        id = this.id,
        veiculo = this.veiculo,
        marca = this.marca,
        cor = this.cor,
        ano = this.ano,
        descricao = this.descricao,
        vendido = this.vendido
    )
}