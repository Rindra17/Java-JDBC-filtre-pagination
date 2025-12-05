package com.school.hei;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main() {
        DataRetriever dataRetriever = new DataRetriever();
        Category category = new Category();
        Product product = new Product();
        List<Product> productList;
        List<Category> allCategories;

        productList = dataRetriever.getProductList(1, 10);
        allCategories = dataRetriever.getAllCategories();
        System.out.println(productList);
    }
}
