package cl.duoc.orquestador.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor

public class OrquestadorDTO {


    @NotNull(message = "El ID no puede ser nulo")
    @Positive(message = "El ID debe ser un numero positivo")
    @JsonProperty("id")
    private Long id;
    @NotBlank(message = "El Nombre no puede estar en Blanco")
    @JsonProperty("nombre")
    private String nombre;
    @NotBlank(message = "El Nombre no puede estar en Blanco")
    @JsonProperty("sku")
    private String sku;
    @NotBlank(message = "El precio no puede estar en Blanco")
    @Positive (message = "El precio debe ser mayor que 0")
    @JsonProperty("precio")
    private Integer precio;



   }
