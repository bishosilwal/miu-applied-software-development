package edu.miu.cs.cs489appsd.lab1a.productmgmtapp;

import edu.miu.cs.cs489appsd.lab1.productmgmtapp.model.Product;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ProductMgmtApp {
    public static void main(String[] args) {
        Product[] products = new Product[] {
                new Product(new BigInteger("31288741190182539912"), "Banana", LocalDate.parse("2025-01-24"), 124, new BigDecimal("0.55")),
                new Product(new BigInteger("29274582650152771644"), "Apple", LocalDate.parse("2024-12-09"), 18, new BigDecimal("1.09")),
                new Product(new BigInteger("91899274600128155167"), "Carrot", LocalDate.parse("2025-03-31"), 89, new BigDecimal("2.99")),
                new Product(new BigInteger("31288741190182539913"), "Banana", LocalDate.parse("2025-02-13"), 240, new BigDecimal("0.65"))
        };

        printProducts(products);
    }

    public static void printProducts(Product[] products) {
        List<Product> sorted = java.util.Arrays.stream(products)
                .sorted(Comparator.comparing(Product::getName)
                        .thenComparing(Product::getUnitPrice, Comparator.reverseOrder()))
                .collect(Collectors.toList());

        printAsJson(sorted);
        printAsXml(sorted);
        printAsCsv(sorted);
    }

    private static void printAsJson(List<Product> products) {
        System.out.println("Printed in JSON Format");
        String json = products.stream().map(p ->
                String.format("{\"productId\":%s,\"name\":\"%s\",\"dateSupplied\":\"%s\",\"quantityInStock\":%d,\"unitPrice\":%s}",
                        p.getProductId().toString(),
                        escapeJson(p.getName()),
                        p.getDateSupplied(),
                        p.getQuantityInStock(),
                        p.getUnitPrice().toPlainString()))
                .collect(Collectors.joining(",", "[", "]"));
        System.out.println(json);
    }

    private static void printAsXml(List<Product> products) {
        System.out.println("Printed in XML Format");
        StringBuilder sb = new StringBuilder();
        sb.append("<products>");
        for (Product p : products) {
            sb.append("<product>")
                    .append("<productId>").append(p.getProductId().toString()).append("</productId>")
                    .append("<name>").append(escapeXml(p.getName())).append("</name>")
                    .append("<dateSupplied>").append(p.getDateSupplied()).append("</dateSupplied>")
                    .append("<quantityInStock>").append(p.getQuantityInStock()).append("</quantityInStock>")
                    .append("<unitPrice>").append(p.getUnitPrice().toPlainString()).append("</unitPrice>")
                    .append("</product>");
        }
        sb.append("</products>");
        System.out.println(sb);
    }

    private static void printAsCsv(List<Product> products) {
        System.out.println("Printed in CSV Format");
        String header = "Product Id,Name,Date Supplied,Quantity In Stock,Unit Price";
        System.out.println(header);
        for (Product p : products) {
            System.out.printf("%d,%s,%s,%d,%s%n",
                    p.getProductId(),
                    csvEscape(p.getName()),
                    p.getDateSupplied(),
                    p.getQuantityInStock(),
                    p.getUnitPrice().toPlainString());
        }
    }

    private static String escapeJson(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private static String escapeXml(String s) {
        return s
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }

    private static String csvEscape(String s) {
        if (s.contains(",") || s.contains("\"")) {
            return "\"" + s.replace("\"", "\"\"") + "\"";
        }
        return s;
    }
}


