package es.merlinsoftware;

import static org.junit.Assert.assertTrue;

import es.merlinsoftware.pojo.ProductSales;
import es.merlinsoftware.pojo.ProductStock;
import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SortingScoresTest {
    @Test
    public void testHappyPath() {
        List<ProductSales> productSales = new ArrayList<>();
        productSales.add(new ProductSales(1L, 10000.0));
        productSales.add(new ProductSales(2L, 50000.0));
        productSales.add(new ProductSales(3L, 100000.0));
        productSales.add(new ProductSales(4L, 75000.0));


        List<ProductStock> productStock = new ArrayList<>();
        productStock.add(new ProductStock(1L, 100000L));
        productStock.add(new ProductStock(2L, 400000L));
        productStock.add(new ProductStock(3L, 200000L));
        productStock.add(new ProductStock(4L, 300000L));


        Long[] expectedResult = {2L, 4L, 3L, 1L};

        Assert.assertArrayEquals(Solution.sortProductsByScores(50, 50, productStock, productSales).toArray(),
                expectedResult);
    }

    @Test
    public void testUnorderedLists() {
        List<ProductSales> productSales = new ArrayList<>();
        productSales.add(new ProductSales(3L, 100000.0));
        productSales.add(new ProductSales(1L, 10000.0));
        productSales.add(new ProductSales(4L, 75000.0));
        productSales.add(new ProductSales(2L, 50000.0));

        List<ProductStock> productStock = new ArrayList<>();
        productStock.add(new ProductStock(4L, 300000L));
        productStock.add(new ProductStock(2L, 400000L));
        productStock.add(new ProductStock(1L, 100000L));
        productStock.add(new ProductStock(3L, 200000L));

        Long[] expectedResult = {2L, 4L, 3L, 1L};

        Assert.assertArrayEquals(
                expectedResult,
                Solution.sortProductsByScores(50, 50, productStock, productSales).toArray()
        );
    }


    @Test
    public void testEmptySalesList() {
        List<ProductSales> productSales = new ArrayList<>();

        List<ProductStock> productStock = new ArrayList<>();
        productStock.add(new ProductStock(1L, 10000L));
        productStock.add(new ProductStock(2L, 20000L));

        Long[] expectedResult = {2L, 1L};

        Assert.assertArrayEquals(
                expectedResult,
                Solution.sortProductsByScores(50, 50, productStock, productSales).toArray()
        );
    }

    @Test
    public void testEmptyStockAndSalesLists() {
        List<ProductSales> productSales = new ArrayList<>();
        List<ProductStock> productStock = new ArrayList<>();

        Long[] expectedResult = {};

        Assert.assertArrayEquals(
                expectedResult,
                Solution.sortProductsByScores(50, 50, productStock, productSales).toArray()
        );
    }



    @Test
    public void testWeightsFavorSales() {
        List<ProductSales> productSales = new ArrayList<>();
        productSales.add(new ProductSales(1L, 10000.0));
        productSales.add(new ProductSales(2L, 50000.0));
        productSales.add(new ProductSales(3L, 100000.0));
        productSales.add(new ProductSales(4L, 75000.0));

        List<ProductStock> productStock = new ArrayList<>();
        productStock.add(new ProductStock(1L, 100000L));
        productStock.add(new ProductStock(2L, 400000L));
        productStock.add(new ProductStock(3L, 200000L));
        productStock.add(new ProductStock(4L, 300000L));

        Long[] expectedResult = {3L, 4L, 2L, 1L};

        Assert.assertArrayEquals(
                expectedResult,
                Solution.sortProductsByScores(10, 90, productStock, productSales).toArray()
        );
    }

    @Test
    public void testWeightsFavorStock() {
        List<ProductSales> productSales = new ArrayList<>();
        productSales.add(new ProductSales(1L, 10000.0));
        productSales.add(new ProductSales(2L, 50000.0));
        productSales.add(new ProductSales(3L, 100000.0));
        productSales.add(new ProductSales(4L, 75000.0));

        List<ProductStock> productStock = new ArrayList<>();
        productStock.add(new ProductStock(1L, 100000L));
        productStock.add(new ProductStock(2L, 400000L));
        productStock.add(new ProductStock(3L, 200000L));
        productStock.add(new ProductStock(4L, 300000L));

        Long[] expectedResult = {2L, 4L, 3L, 1L};

        Assert.assertArrayEquals(
                expectedResult,
                Solution.sortProductsByScores(90, 10, productStock, productSales).toArray()
        );
    }

    @Test
    public void testOnlyStockMatters() {
        List<ProductSales> productSales = new ArrayList<>();
        productSales.add(new ProductSales(1L, 10000.0));
        productSales.add(new ProductSales(2L, 50000.0));
        productSales.add(new ProductSales(3L, 100000.0));
        productSales.add(new ProductSales(4L, 75000.0));

        List<ProductStock> productStock = new ArrayList<>();
        productStock.add(new ProductStock(1L, 100000L));
        productStock.add(new ProductStock(2L, 400000L));
        productStock.add(new ProductStock(3L, 200000L));
        productStock.add(new ProductStock(4L, 300000L));

        Long[] expectedResult = {2L, 4L, 3L, 1L};

        Assert.assertArrayEquals(
                expectedResult,
                Solution.sortProductsByScores(50, 0, productStock, productSales).toArray()
        );
    }


}
