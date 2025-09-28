package com.kotlin.tinnova.repository

import com.kotlin.tinnova.model.Veiculo
import com.kotlin.tinnova.model.enums.Brands
import org.springframework.data.jpa.repository.JpaRepository
import java.time.LocalDateTime

interface VeiculoRepository : JpaRepository<Veiculo, Long>{

    fun findByMarcaAndAnoAndCor(marca: Brands, ano: Int, cor: String): List<Veiculo>

    fun countByVendidoFalse(): Long

    fun countByMarca(marca: Brands):Long

    fun findByCreatedAfter(date: LocalDateTime): List<Veiculo>

}