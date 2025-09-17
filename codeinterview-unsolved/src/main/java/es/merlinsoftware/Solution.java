package es.merlinsoftware;

import es.merlinsoftware.pojo.ProductSales;
import es.merlinsoftware.pojo.ProductStock;

import java.util.*;
import java.util.stream.Collectors;

public class Solution {

    public static List<Long> sortProductsByScores(int stockWeight, int salesWeight,
                                                  List<ProductStock> productsStockInformation,
                                                  List<ProductSales> productsSalesInformation) {

        Map<Long, Double> productSalesMap = productsSalesInformation.stream()
                .collect(Collectors.toMap(ProductSales::getProductId, ProductSales::getSalesAmount));

        Map<Long, Long> productAvailableStockMap = productsStockInformation.stream()
                .collect(Collectors.toMap(ProductStock::getProductId, ProductStock::getAvailableStock));

        List<Map.Entry<Long, Double>> scoredList = productAvailableStockMap.entrySet().stream()
                .map(entry -> {
                    Long productId = entry.getKey();
                    long stockValue = entry.getValue();
                    double salesValue = productSalesMap.getOrDefault(productId, 0.0);
                    double score = stockWeight * stockValue + salesWeight * salesValue;
                    return new AbstractMap.SimpleEntry<>(productId, score);
                })
                .collect(Collectors.toList());

        return scoredList.stream()
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

}
