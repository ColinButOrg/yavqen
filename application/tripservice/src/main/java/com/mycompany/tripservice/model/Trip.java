package com.mycompany.tripservice.model;

import lombok.Data;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
public class Trip {
    private String id;
    private String name;
    private String description;
    private String destination;
    private String startDate;
    private String endDate;
}