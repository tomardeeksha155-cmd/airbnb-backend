package com.AirBnb.airbnbApp.entity;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.Data;

@Embeddable
@Data

public class ContactInfo {

    private String completeAddress;

    private String location;

    private String email;

    private String phoneNumber;

}
