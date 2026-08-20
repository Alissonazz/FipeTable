package br.com.fipetable.Model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record VehicleData (@JsonAlias("codigo") String code,
                                @JsonAlias("nome") String description,
                                @JsonAlias("Valor") String price,
                                @JsonAlias("Marca") String brand,
                                @JsonAlias("Modelo") String model,
                                @JsonAlias("AnoModelo") String year)
{
}
