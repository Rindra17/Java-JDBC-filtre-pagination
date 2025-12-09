package com.school.hei;

import java.time.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main() {
        DataRetriever dataRetriever = new DataRetriever();
        Category category = new Category();
        Product product = new Product();
        Instant minDate = LocalDateTime.of(2024,2,1,0,0).toInstant(ZoneOffset.UTC);
        Instant maxDate = LocalDateTime.of(2024,3,1,23,59,59).toInstant(ZoneOffset.UTC);
        Instant minDate2 = LocalDateTime.of(2024,1,1,0,0).toInstant(ZoneOffset.UTC);
        Instant maxDate2 = LocalDateTime.of(2024,12,1,23,59,59).toInstant(ZoneOffset.UTC);

        System.out.println("getAllCategories:");
        System.out.println(dataRetriever.getAllCategories());

        System.out.println("\ngetProductList(1, 10)");
        System.out.println(dataRetriever.getProductList(1, 10));

        System.out.println("\ngetProductList(1, 5)");
        System.out.println(dataRetriever.getProductList(1, 5));

        System.out.println("\ngetProductList(1, 3)");
        System.out.println(dataRetriever.getProductList(1, 3));

        System.out.println("\ngetProductList(2, 2)");
        System.out.println(dataRetriever.getProductList(2, 2));

        System.out.println("\ngetProductsByCriteria(dell, null, null, null)");
        System.out.println(dataRetriever.getProductsByCriteria("Dell", null, null, null));

        System.out.println("\ngetProductsByCriteria(null, info, null, null)");
        System.out.println(dataRetriever.getProductsByCriteria(null, "info", null, null));

        System.out.println("\ngetProductsByCriteria(iPhone, mobile, null, null)");
        System.out.println(dataRetriever.getProductsByCriteria("iPhone", "mobile", null, null));

        System.out.println("\ngetProductsByCriteria(null, null, 2024-02-01, 2024-03-01)");
        System.out.println(dataRetriever.getProductsByCriteria(null, null, minDate, maxDate));

        System.out.println("\ngetProductsByCriteria(Samsung, bureau, null, null)");
        System.out.println(dataRetriever.getProductsByCriteria("Samsung", "bureau", null, null));

        System.out.println("\ngetProductsByCriteria(Sony, informatique, null, null)");
        System.out.println(dataRetriever.getProductsByCriteria("Sony", "informatique", null, null));

        System.out.println("\ngetProductsByCriteria(null, audio, 2024-01-01, 2024-12-01");
        System.out.println(dataRetriever.getProductsByCriteria(null, "audio", minDate2, maxDate2));

        System.out.println("\ngetProductsByCriteria(null, null, null, null)");
        System.out.println(dataRetriever.getProductsByCriteria(null, null, null, null));

        System.out.println("\ngetProductsByCriteria(null, null, null, null, 1, 10)");
        System.out.println(dataRetriever.getProductsByCriteria(null, null, null, null, 1,10));

        System.out.println("\ngetProductsByCriteria(Dell, null, null, null, null, 1, 5)");
        System.out.println(dataRetriever.getProductsByCriteria("Dell", null, null, null,1,5));

        System.out.println("\ngetProductsByCriteria(null, informatique, null, null, null, 1, 10)");
        System.out.println(dataRetriever.getProductsByCriteria(null, "informatique", null, null,1,10));
    }
}
