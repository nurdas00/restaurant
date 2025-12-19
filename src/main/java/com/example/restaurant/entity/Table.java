package com.example.restaurant.entity;

import jakarta.persistence.*;

@Entity
public class Table {

    @Id
    private int tableNumber;

    private int seats;

    public Table() {}

    public Table(int tableNumber, int seats) {
        this.tableNumber = tableNumber;
        this.seats = seats;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public int getSeats() {
        return seats;
    }
}
