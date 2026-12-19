package com.therealhuman.dev.trowhere.entity;

import java.math.BigDecimal;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "rooms")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "room_name", columnDefinition = "", nullable = true)
    private String roomName;

    @Column(name = "room_foor", columnDefinition = "", nullable = true)
    private Integer roomFloor;

    @Column(name = "room_type", columnDefinition = "", nullable = false)
    private String roomType;

    @Column(name = "room_price")
    private BigDecimal roomPrice;

    @OneToMany()
    private Object user;
}

