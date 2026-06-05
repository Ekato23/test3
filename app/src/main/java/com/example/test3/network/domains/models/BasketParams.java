package com.example.test3.network.domains.models;

public class BasketParams {
    public Integer count; // количество товаров в корзине
    public Integer idProduct; // код продукта

    public BasketParams(Integer count, Integer idProduct) {
        this.count = count;
        this.idProduct = idProduct;
    }
}
//