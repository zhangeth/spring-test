package com.example.simple.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "notes")
public class Note {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Lob
    private String value;

    public Note(int id, String value) {
        this.id = id;
        this.value = value;
    }

    public Note() {

    }

    public int getId() {return this.id;}
    public String getValue() {return this.value;}
    public void setId(int id) {this.id = id;}
    public void setValue(String value) {this.value = value;}
}
