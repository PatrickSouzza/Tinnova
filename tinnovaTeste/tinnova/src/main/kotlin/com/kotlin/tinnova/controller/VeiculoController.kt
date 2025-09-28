package com.kotlin.tinnova.controller
import com.kotlin.tinnova.DTO.VeiculoDTO
import com.kotlin.tinnova.DTO.responses.BrandCountDTO
import com.kotlin.tinnova.model.enums.Brands
import com.kotlin.tinnova.service.VeiculoService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*


@RestController
@RequestMapping("/veiculos")
class VeiculoController(private val service: VeiculoService) {

    // Permitir cadastro de veiculos
    @PostMapping
    fun save( @RequestBody dto: VeiculoDTO): ResponseEntity<VeiculoDTO> =
        ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto))

    // PErmitir atualização de veiculos
    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody dto: VeiculoDTO): ResponseEntity<VeiculoDTO> =
        ResponseEntity.ok(service.update(id, dto))

    // Permitir exclusao
    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        service.delete(id)
        return ResponseEntity.noContent().build()
    }

    // Quantos nao estao vendidos
    @GetMapping("/disponiveis")
    fun countByVendidoFalse(): ResponseEntity<Long>{
        return ResponseEntity.ok(service.countByVendidosFalse())
    }

    @GetMapping("/count/{brand}")
    fun countByBrand(@PathVariable brand: Brands): ResponseEntity<BrandCountDTO> {
        val total = service.countByBrand(brand)
        return ResponseEntity.ok(BrandCountDTO(brand.name, total))
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<VeiculoDTO> =
        ResponseEntity.ok(service.getById(id))

    //trocar brand por enum
    // Buscar por marca ano e cor
    @GetMapping("/{brand}/{year}/{color}")
    fun getByAtributes(@PathVariable brand: Brands, @PathVariable year: Int, @PathVariable color: String): ResponseEntity<List<VeiculoDTO>> =
        ResponseEntity.ok(service.getByAtributes(brand, year, color))

    @PatchMapping("/{id}")
    fun updatePatch(@PathVariable id: Long, @RequestBody campos: Map<String, Any>): ResponseEntity<VeiculoDTO> =
        ResponseEntity.ok(service.updatePatch(id, campos))

    @GetMapping
    fun getAll(): ResponseEntity<List<VeiculoDTO>> =
        ResponseEntity.ok(service.getAll())

    @GetMapping("/last-week")
    fun getLastWeekCreated(): List<VeiculoDTO> = service.getByLastWeek()

}
