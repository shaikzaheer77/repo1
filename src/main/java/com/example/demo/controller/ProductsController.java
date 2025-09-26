//package com.example.demo.controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.example.demo.DTO.ProductDTO;
//import com.example.demo.model.Products;
//import com.example.demo.service.ProductsService;
//
//@CrossOrigin(origins = "http://localhost:3000")
//@RestController
//@RequestMapping("/products")
//public class ProductsController {
//
//    @Autowired
//    private ProductsService productsService;
//
//    // CREATE PRODUCT - accept DTO, convert to entity internally
//    @PostMapping("/post")
//    public ProductDTO createProduct(@RequestBody ProductDTO productDTO) {
//        Products savedProduct = productsService.saveProduct(productDTO);
//        return productsService.convertEntityToDto(savedProduct);
//    }
//
//    // GET PRODUCT BY ID - return DTO
//    @GetMapping("/getproductsbyId/{id}")
//    public ProductDTO getProductById(@PathVariable Long id) {
//        Products product = productsService.getProductById(id)
//            .orElseThrow(() -> new RuntimeException("Product not found with id " + id));
//        return productsService.convertEntityToDto(product);
//    }
//
//    // GET ALL PRODUCTS - return list of DTOs
//    @GetMapping("/getallproducts")
//    public List<ProductDTO> getAllProducts() {
//        return productsService.getAllProducts();  // already returns List<ProductDTO>
//    }
//
//    @DeleteMapping("/deletebyId/{id}")
//    public void deleteProductById(@PathVariable("id") Long id) {
//        boolean deleted = productsService.deleteProduct(id);
//        if (!deleted) {
//            throw new RuntimeException("Product not found with id " + id);
//        }
//    }
//
//    // 🔸 UPDATE PRODUCT BY ID
//    @PutMapping("/updateproduct/{id}")
//    public ProductDTO updateProduct(@RequestBody ProductDTO productDTO, @PathVariable("id") Long id) {
//        Products updatedProduct = productsService.updateProduct(id, productDTO)
//                .orElseThrow(() -> new RuntimeException("Product not found with id " + id));
//        return productsService.convertEntityToDto(updatedProduct);
//    }
//
//    // 🔸 SEARCH PRODUCTS BY NAME
//    @GetMapping("/searchbyname")
//    public List<ProductDTO> searchProductsByName(
//            @RequestParam("keyword") String keyword,
//            @RequestParam(value = "customerId", required = false) Long customerId) {
//
//        if (customerId != null) {
//            return productsService.searchByNameWithTax(keyword, customerId); // ✅ dynamic tax logic
//        } else {
//            return productsService.searchByName(keyword); // ✅ fallback if no customer ID
//        }
//    }
//}
//
//


package com.example.demo.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.ExpiringProductsDTO;
import com.example.demo.DTO.ProductDTO;
import com.example.demo.model.Products;
import com.example.demo.service.ProductsService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/products")
public class ProductsController {

    @Autowired
    private ProductsService productsService;

    @PostMapping("/post")
    public ProductDTO createProduct(@RequestBody ProductDTO productDTO) {
        Products savedProduct = productsService.saveProduct(productDTO);
        return productsService.convertEntityToDto(savedProduct);
    }

    @GetMapping("/getproductsbyId/{id}")
    public ProductDTO getProductById(@PathVariable("id") Long id) {
        Products product = productsService.getProductById(id)
            .orElseThrow(() -> new RuntimeException("Product not found with id " + id));
        return productsService.convertEntityToDto(product);
    }

    @GetMapping("/getallproducts")
    public List<ProductDTO> getAllProducts() {
        return productsService.getAllProducts();
    }

    @DeleteMapping("/deletebyId/{id}")
    public void deleteProductById(@PathVariable("id") Long id) {
        boolean deleted = productsService.deleteProduct(id);
        if (!deleted) {
            throw new RuntimeException("Product not found with id " + id);
        }
    }

    @PutMapping("/updateproduct/{id}")
    public ProductDTO updateProduct(@RequestBody ProductDTO productDTO, @PathVariable("id") Long id) {
        Products updatedProduct = productsService.updateProduct(id, productDTO)
                .orElseThrow(() -> new RuntimeException("Product not found with id " + id));
        return productsService.convertEntityToDto(updatedProduct);
    }

    @GetMapping("/searchbyname")
    public List<ProductDTO> searchProductsByName(
            @RequestParam("keyword") String keyword,
            @RequestParam(value = "customerId", required = false) Long customerId) {

        // ✅ If customerId is not passed, use default customer (id = 1)
        if (customerId == null) {
            customerId = 1L;  // You can change this to a customer from your state
        }

        return productsService.searchByNameWithTax(keyword, customerId);
    }
    
    
    @GetMapping("/expiringproducts")
    public Map<String, Long>  getexpiringproducts(){
    	return productsService.expiringproducts();
    }
    
   
}

