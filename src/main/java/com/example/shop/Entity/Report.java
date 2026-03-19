package com.example.shop.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.xml.crypto.Data;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@ToString
@Entity
@Table(name = "reports")
public class Report {
    @Id
    private Long reportId;
    private String title;
    private Date date;

    @OneToMany
    @JoinColumn(name = "product_id")
    private List<Product> product;

}
