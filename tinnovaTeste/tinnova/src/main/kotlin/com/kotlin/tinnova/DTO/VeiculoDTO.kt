package com.kotlin.tinnova.DTO
import com.kotlin.tinnova.model.Veiculo
import com.kotlin.tinnova.model.enums.Brands

data class VeiculoDTO(
    val id: Long? = null,
    val veiculo: String,
    val marca: Brands,
    val cor: String,
    val ano: Int,
    val descricao: String,
    val vendido: Boolean
) {
    fun toEntity(): Veiculo = Veiculo(
        id = this.id,
        veiculo = this.veiculo,
        marca = this.marca,
        cor = this.cor,
        ano = this.ano,
        descricao = this.descricao,
        vendido = this.vendido
    )
}

