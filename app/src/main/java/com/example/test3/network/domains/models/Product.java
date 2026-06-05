package com.example.test3.network.domains.models;

public class Product {
    public int id; // код
    public String name; // наименование
    public String description; // описание
    public Integer gender; // для кого товар (женское, мужское)
    public String expenditure; // дополнительный параметр
    public int price; // цена
    public String img; // изображение
    public int idUser;
    public Product(String name, String description, Integer gender, String expenditure, Integer price)
    {
        this.name = name;
        this.description = description;
        this.gender = gender;
        this.expenditure = expenditure;
        this.price = price;
    }
}
