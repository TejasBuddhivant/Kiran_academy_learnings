package com.Service;

import com.Dao.ProductDAO;
import com.Entity.Product;
import com.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
@Repository
@Service
public class ProductService implements ProductDAO {
    @Autowired
    private  ProductRepository repository;

    //public ProductService(ProductRepository repository) {
  //      this.repository = repository;
  //  }

    @Override
    public String CreateProduct(Product product) {
        repository.save(product);
        return "Product Created Successfully";
    }

    @Override
    public ArrayList<Product> GetAllProduct() {
        return (ArrayList<Product>)repository.findAll();
    }

    @Override
    public Product GetProductByID(int productID) {
//        for (Product product:GetAllProduct()){
//            if (product.getP_id()==productID)
//            {
//                return product;
//            }
//        }
//        return null;

        Optional<Product> product = repository.findById(productID);

        return product.orElse(null);
    }

    @Override
    public String UpdateProductByID(int productID , Product product) {
        return repository.findById(productID)
                .map(existingProduct -> {

                    existingProduct.setP_name(product.getP_name());
                    existingProduct.setP_price(product.getP_price());
                    existingProduct.setP_quantity(product.getP_quantity());
                    existingProduct.setP_category(product.getP_category());

                    repository.save(existingProduct);

                    return "Product Updated Successfully";
                })
                .orElse("Product Not Found");
    }

    @Override
    public String DeleteProductByID(int productID) {
        return repository.findById(productID).map(product -> {
            repository.deleteById(productID);
            return "Product Has Been Deleted";
        })
                .orElse("Product Not Found");
    }

    @Override
    public ArrayList<Product> GetAllProductByCategory(String p_category) {
        List<Product> list=new ArrayList<>();
        for (Product product:GetAllProduct()){
            if (product.getP_category().equals(p_category)){
                list.add(product);
            }
        }
        return (ArrayList<Product>) list;
    }

    @Override
    public String ProductCount() {
Product product =new Product();
       long ProductCount= repository.count();
        return "Total Product Count Is :"+ProductCount;
    }

    @Override
    public String TotalInventoryCount() {
        Long totalInventoryCount = repository.getTotalInventoryQuantity();
        System.err.println(totalInventoryCount);
        if (totalInventoryCount == null) {
            totalInventoryCount = 0L;
        }

        return "Total Inventory Count : " + totalInventoryCount;
    }

    @Override
    public String InsertIntoBulk(ArrayList<Product> list) {
        if (list!=null) {
            repository.saveAll(list);
            return "Saved Successfully";
        }
        return "Not Inserted";
    }

    @Override
    public String DeleteAllProduct() {
        repository.deleteAll();
        return "All products are deleted";
    }

    @Override
    public Product GetFirstProduct() {
        return repository.findAll(PageRequest.of(0,1))
                .getContent()
                .stream()
                .findFirst()
                .orElse(null);
    }

@Override
    public Product GetLastProduct(){
        return repository.findAll(PageRequest.of(0,1, Sort.by(Sort.Order.desc("p_id"))
                .descending()))
                .getContent()
                .stream()
                .findFirst()
                .orElse(null);
}
}
