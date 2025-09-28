package com.kotlin.tinnova.model

import com.kotlin.tinnova.model.enums.Brands
import jakarta.persistence.*
import org.jetbrains.annotations.NotNull
import java.time.LocalDateTime

@Entity
@Table(name = "veiculos")
data class Veiculo(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @NotNull
    val veiculo: String,

    @NotNull
    val cor: String,

    @NotNull
    val ano: Int,

    @Enumerated(EnumType.STRING)
    @NotNull
    val marca: Brands,

    val descricao: String = "",
    val vendido: Boolean = false,
    var created: LocalDateTime? = null,
    var updated: LocalDateTime? = null
) {
    constructor() : this(
        id = null,
        veiculo = "",
        cor = "",
        ano = 0,
        marca = Brands.HONDA
    )

    @PrePersist
    fun onCreate() {
        created = LocalDateTime.now()
        updated = LocalDateTime.now()
    }

    @PreUpdate
    fun onUpdate() {
        updated = LocalDateTime.now()
    }
}
