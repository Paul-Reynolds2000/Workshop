package se.lexicon.workshop.DTOs;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


public record CustomerResponse(@NotBlank Long customerId, @NotBlank String fullName, @Email String email, AddressResponse address) {
}
