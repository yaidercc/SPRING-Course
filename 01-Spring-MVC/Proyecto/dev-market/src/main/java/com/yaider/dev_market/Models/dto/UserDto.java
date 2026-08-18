package com.yaider.dev_market.Models.dto;

public class UserDto {
    private String title;
    private String name;
    private String lastName;

    public UserDto(String title, String name, String lastName) {
        this.title = title;
        this.name = name;
        this.lastName = lastName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}
