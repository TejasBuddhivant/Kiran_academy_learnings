package com.Dao;

import com.Entity.Product;

import java.util.ArrayList;

public interface ProductDAO {
    public String CreateProduct(Product product);
    public ArrayList<Product> GetAllProduct();
    public Product GetProductByID(int productID);
    public String UpdateProductByID(int productID,Product product);
    public String DeleteProductByID(int productID);
    //Business Logic function
    public ArrayList<Product> GetAllProductByCategory(String Category);
    public String ProductCount();
    public String TotalInventoryCount();
    public String InsertIntoBulk(ArrayList<Product> list);
    public String DeleteAllProduct();
    public Product GetFirstProduct();
    public Product GetLastProduct();
}
