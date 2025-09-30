package com.example.demoTESTproject.model;


import jakarta.persistence.*;
import lombok.*;
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity // DataBase 개체임을 설정
public class Goods {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto_increment 번호 자동 생성 순번
    private int id ;//INT PRIMARY KEY AUTO_INCREMENT,

    @Column(nullable = false)
    private String name;// VARCHAR(100) NOT NULL,

    @Column(nullable = false)
    private int price;// INT NOT NULL,

    @Column(nullable = false)
    private int stock;// INT DEFAULT 0

}
