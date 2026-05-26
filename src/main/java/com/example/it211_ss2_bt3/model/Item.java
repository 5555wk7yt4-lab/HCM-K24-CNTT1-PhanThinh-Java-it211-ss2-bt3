package com.example.it211_ss2_bt3.model;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JacksonXmlRootElement(localName = "Item")
public class Item {
    private Long id;
    private String name;
    private Double price;
    private Integer quantity;
}
