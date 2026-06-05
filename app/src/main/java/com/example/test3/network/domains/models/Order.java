package com.example.test3.network.domains.models;

import com.example.network.domains.models.ProductBasket;

import java.util.ArrayList;

public class Order {
    public int id; // код заказа
    public int idUser; // код пользователя
    public int status; // статус заказа
    public ArrayList<ProductBasket> products; // список продуктов
}