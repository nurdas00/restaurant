package com.example.restaurant.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phone;
    private Integer guests;
    private LocalDate date;
    private String time;
    private int tableNumber;

    public Reservation() {}

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public Integer getGuests() { return guests; }
    public LocalDate getDate() { return date; }
    public String getTime() { return time; }
    public int getTableNumber() { return tableNumber; }

    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setGuests(Integer guests) { this.guests = guests; }
    public void setDate(LocalDate date) { this.date = date; }
    public void setTime(String time) { this.time = time; }
    public void setTableNumber(int tableNumber) { this.tableNumber = tableNumber; }
}
