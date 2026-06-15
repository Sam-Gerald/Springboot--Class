package com.example.management.dto;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonPropertyOrder({"id","street","city","state","nation","zipcode"})
public class AddressDTO {
    private Long id;
    private String street;
    private String city;
    private String state;
    private String nation;
    private String zipcode;

}
