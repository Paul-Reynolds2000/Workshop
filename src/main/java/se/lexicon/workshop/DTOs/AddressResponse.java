package se.lexicon.workshop.DTOs;


import jakarta.validation.constraints.NotBlank;


public record AddressResponse(
    long id;
    @NotBlank String street;
    @NotBlank String city;
    @NotBlank String zipcode) {


}

