package br.com.fipetable.Model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record BrandData(@JsonAlias("codigo") Integer code,
                        @JsonAlias("nome") String branding){

}
