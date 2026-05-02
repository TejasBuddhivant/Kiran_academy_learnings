package com.Controller;

import com.Dao.ProductDAO;
import com.Entity.Product;
import com.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping("create")
    public String createProduct(@RequestBody Product product) {
        return productService.CreateProduct(product);
    }

    @GetMapping("product-list")
    public ArrayList<Product> ProductList(){
        return productService.GetAllProduct();
    }

    @GetMapping("product-list/product-id/{p_jd}")
    public Product GetProductByID(@PathVariable int p_id){
        return productService.GetProductByID(p_id);
    }

    @PutMapping("update-product/{p_id}/")
    public String UpdateProduct(@PathVariable int p_id,@RequestBody Product product){
        return productService.UpdateProductByID(p_id,product);
    }

    @DeleteMapping("delete-product/{p_id}")
    public String DeleteProduct(@PathVariable int p_id){
        return productService.DeleteProductByID(p_id);
    }

    @GetMapping("product-list/category/{category}")
    public ArrayList<Product> ProductListByCategory(@PathVariable("category") String Category){
        return productService.GetAllProductByCategory(Category);
    }

    @GetMapping("products/product-count")
    public String productCount(){
        return productService.ProductCount();
    }
    @GetMapping("products/total_value")
    public String TotalInventoryCount(){
        return productService.TotalInventoryCount();
    }

    @PostMapping("prosducts/bulk/")
    public String InsertBulkProducts(@RequestBody ArrayList<Product> list){
        return productService.InsertIntoBulk(list);
    }

    @GetMapping("product/delete-all-product")
public String DeleteAllProduct(){
        return productService.DeleteAllProduct();
    }

    @GetMapping("product/first")
    public Product GetFirstProduct(){
        return productService.GetFirstProduct();
    }

    @GetMapping("product/last")
    public Product GetLastProduct(){
        return productService.GetLastProduct();
    }


}
