//package com.example.demo.service;
//
//import java.util.List;
//import java.util.Optional;
//import java.util.stream.Collectors;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.example.demo.DTO.ProductDTO;
//import com.example.demo.model.Customer;
//import com.example.demo.model.Products;
//import com.example.demo.repository.CustomerRepository;
//import com.example.demo.repository.ProductsRepository;
//
//@Service
//public class ProductsService {
//
//    @Autowired
//    private ProductsRepository productsRepository;
//    
//    @Autowired
//    private StoreAddressService storeAddressService;
//    
//    @Autowired
//    private CustomerRepository customerRepository;
//
//    // 🔹 Create or Update Product from DTO
//    public Products saveProduct(ProductDTO dto) {
//        Products product = convertDtoToEntity(dto);
//        return productsRepository.save(product);
//    }
//
//    // 🔹 Get a single product by ID (entity)
//    public Optional<Products> getProductById(Long id) {
//        return productsRepository.findById(id);
//    }
//
//    // 🔹 Get all products as DTOs (for frontend)
//    public List<ProductDTO> getAllProducts() {
//        return productsRepository.findAll()
//                .stream()
//                .map(this::convertEntityToDto)
//                .collect(Collectors.toList());
//    }
//
//    // 🔹 Delete product
//    public boolean deleteProduct(Long id) {
//        if (productsRepository.existsById(id)) {
//            productsRepository.deleteById(id);
//            return true;
//        }
//        return false;
//    }
//
//    // 🔹 Update product by ID using DTO
//    public Optional<Products> updateProduct(Long id, ProductDTO dto) {
//        return productsRepository.findById(id).map(existing -> {
//            Products updated = convertDtoToEntity(dto);
//            updated.setId(id);
//            return productsRepository.save(updated);
//        });
//    }
//
//
//    // 🔁 Convert DTO → Entity
//    public Products convertDtoToEntity(ProductDTO dto) {
//        Products product = new Products();
//        product.setId(dto.getId());
//        product.setName(dto.getProduct());
//        product.setCategory(dto.getCategory());
//        product.setManufacturer(dto.getManufacturer());
//        product.setHsnCode(dto.getHsn_code());
//        product.setUnit(dto.getUnit());
//
//        product.setPricePerUnit(dto.getPrice_per_unit());
//        product.setMrp(dto.getMrp());
//        product.setPurchasePrice(dto.getPurchase_price());
//
//        product.setIsTaxInclusive(dto.getIsTaxInclusive());
//
//        product.setGstPercentage(dto.getGst_percentage());
//        product.setCgstPercent(dto.getCgst_percentage());
//        product.setSgstPercent(dto.getSgst_percentage());
//        product.setIgstPercent(dto.getIgst_percentage());
//
//        product.setDiscountPercent(dto.getDiscount_percentage());
//        product.setDiscountAmount(dto.getDiscount_amount());
//
//        product.setBatchNo(dto.getBatch_no());
//        product.setMfgDate(dto.getMfg_date());
//        product.setExpDate(dto.getExp_date());
//        product.setFreeQuantity(dto.getFree_quantity());
//
//        return product;
//    }
//
//    // 🔁 Convert Entity → DTO
//    public ProductDTO convertEntityToDto(Products p) {
//        ProductDTO dto = new ProductDTO();
//        dto.setId(p.getId());
//        dto.setProduct(p.getName());
//        dto.setCategory(p.getCategory());
//        dto.setManufacturer(p.getManufacturer());
//        dto.setHsn_code(p.getHsnCode());
//        dto.setUnit(p.getUnit());
//
//        dto.setPrice_per_unit(p.getPricePerUnit());
//        dto.setMrp(p.getMrp());
//        dto.setPurchase_price(p.getPurchasePrice());
//
//        dto.setIsTaxInclusive(p.getIsTaxInclusive());
//
//        dto.setGst_percentage(p.getGstPercentage());
//        dto.setCgst_percentage(p.getCgstPercent());
//        dto.setSgst_percentage(p.getSgstPercent());
//        dto.setIgst_percentage(p.getIgstPercent());
//
//        dto.setDiscount_percentage(p.getDiscountPercent());
//        dto.setDiscount_amount(p.getDiscountAmount());
//
//        dto.setBatch_no(p.getBatchNo());
//        dto.setMfg_date(p.getMfgDate());
//        dto.setExp_date(p.getExpDate());
//        dto.setFree_quantity(p.getFreeQuantity());
//
//        return dto;
//    }
//    
//    public List<ProductDTO> searchByName(String keyword) {
//        return productsRepository.searchByName(keyword)
//                .stream()
//                .map(this::convertEntityToDto)  // ✅ This keeps `product` field
//                .collect(Collectors.toList());
//    }
//    public List<ProductDTO> searchByNameWithTax(String keyword, Long customerId) {
//        // Get customer state
//        String customerState = customerRepository.findById(customerId)
//                .map(Customer::getState)
//                .orElse("")
//                .trim();
//
//        // Get store state safely
//        String storeState = "";
//        if (storeAddressService.getStoreAddress() != null &&
//            storeAddressService.getStoreAddress().getState() != null) {
//            storeState = storeAddressService.getStoreAddress().getState().trim();
//        }
//
//        // Print debug info
//        System.out.println("Customer State: " + customerState);
//        System.out.println("Store State: " + storeState);
//
//        boolean isSameState = !storeState.isEmpty() && !customerState.isEmpty() &&
//                              storeState.equalsIgnoreCase(customerState);
//
//        System.out.println("Is Same State? " + isSameState);
//
//        // Return adjusted tax fields in DTO
//        return productsRepository.searchByName(keyword)
//                .stream()
//                .map(product -> {
//                    ProductDTO dto = convertEntityToDto(product);
//
//                    if (isSameState) {
//                        dto.setCgst_percentage(product.getCgstPercent());
//                        dto.setSgst_percentage(product.getSgstPercent());
//                        dto.setIgst_percentage(0.0); // ✅ Remove IGST if same state
//                    } else {
//                        dto.setCgst_percentage(0.0);
//                        dto.setSgst_percentage(0.0);
//                        dto.setIgst_percentage(product.getIgstPercent()); // ✅ Apply IGST only
//                    }
//
//                    return dto;
//                })
//                .collect(Collectors.toList());
//    }
//
//
//}
//
//package com.example.demo.service;
//
//import java.util.List;
//import java.util.Optional;
//import java.util.stream.Collectors;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.example.demo.DTO.ProductDTO;
//import com.example.demo.model.Customer;
//import com.example.demo.model.Products;
//import com.example.demo.repository.CustomerRepository;
//import com.example.demo.repository.ProductsRepository;
//
//@Service
//public class ProductsService {
//
//    @Autowired
//    private ProductsRepository productsRepository;
//
//    @Autowired
//    private StoreAddressService storeAddressService;
//
//    @Autowired
//    private CustomerRepository customerRepository;
//
//    public Products saveProduct(ProductDTO dto) {
//        Products product = convertDtoToEntity(dto);
//        return productsRepository.save(product);
//    }
//
//    public Optional<Products> getProductById(Long id) {
//        return productsRepository.findById(id);
//    }
//
//    public List<ProductDTO> getAllProducts() {
//        return productsRepository.findAll()
//                .stream()
//                .map(this::convertEntityToDto)
//                .collect(Collectors.toList());
//    }
//
//    public boolean deleteProduct(Long id) {
//        if (productsRepository.existsById(id)) {
//            productsRepository.deleteById(id);
//            return true;
//        }
//        return false;
//    }
//
//    public Optional<Products> updateProduct(Long id, ProductDTO dto) {
//        return productsRepository.findById(id).map(existing -> {
//            Products updated = convertDtoToEntity(dto);
//            updated.setId(id);
//            return productsRepository.save(updated);
//        });
//    }
//
//    public Products convertDtoToEntity(ProductDTO dto) {
//        Products product = new Products();
//        product.setId(dto.getId());
//        product.setName(dto.getProduct());
//        product.setCategory(dto.getCategory());
//        product.setManufacturer(dto.getManufacturer());
//        product.setHsnCode(dto.getHsn_code());
//        product.setUnit(dto.getUnit());
//        product.setPricePerUnit(dto.getPrice_per_unit());
//        product.setMrp(dto.getMrp());
//        product.setPurchasePrice(dto.getPurchase_price());
//        product.setIsTaxInclusive(dto.getIsTaxInclusive());
//        product.setGstPercentage(dto.getGst_percentage());
//        product.setCgstPercent(dto.getCgst_percentage());
//        product.setSgstPercent(dto.getSgst_percentage());
//        product.setIgstPercent(dto.getIgst_percentage());
//        product.setDiscountPercent(dto.getDiscount_percentage());
//        product.setDiscountAmount(dto.getDiscount_amount());
//        product.setBatchNo(dto.getBatch_no());
//        product.setMfgDate(dto.getMfg_date());
//        product.setExpDate(dto.getExp_date());
//        product.setFreeQuantity(dto.getFree_quantity());
//        return product;
//    }
//
//    public ProductDTO convertEntityToDto(Products p) {
//        ProductDTO dto = new ProductDTO();
//        dto.setId(p.getId());
//        dto.setProduct(p.getName());
//        dto.setCategory(p.getCategory());
//        dto.setManufacturer(p.getManufacturer());
//        dto.setHsn_code(p.getHsnCode());
//        dto.setUnit(p.getUnit());
//        dto.setPrice_per_unit(p.getPricePerUnit());
//        dto.setMrp(p.getMrp());
//        dto.setPurchase_price(p.getPurchasePrice());
//        dto.setIsTaxInclusive(p.getIsTaxInclusive());
//        dto.setGst_percentage(p.getGstPercentage());
//        dto.setCgst_percentage(p.getCgstPercent());
//        dto.setSgst_percentage(p.getSgstPercent());
//        dto.setIgst_percentage(p.getIgstPercent());
//        dto.setDiscount_percentage(p.getDiscountPercent());
//        dto.setDiscount_amount(p.getDiscountAmount());
//        dto.setBatch_no(p.getBatchNo());
//        dto.setMfg_date(p.getMfgDate());
//        dto.setExp_date(p.getExpDate());
//        dto.setFree_quantity(p.getFreeQuantity());
//        return dto;
//    }
//
//    public List<ProductDTO> searchByName(String keyword) {
//        return productsRepository.searchByName(keyword)
//                .stream()
//                .map(this::convertEntityToDto)
//                .collect(Collectors.toList());
//    }
//
//    public List<ProductDTO> searchByNameWithTax(String keyword, Long customerId) {
//        String customerState = customerRepository.findById(customerId)
//                .map(Customer::getState)
//                .orElse("")
//                .trim();
//
//        String storeState = Optional.ofNullable(storeAddressService.getStoreAddress())
//                .map(store -> store.getState())
//                .orElse("")
//                .trim();
//
//        boolean isSameState = !storeState.isEmpty() && !customerState.isEmpty()
//                && storeState.equalsIgnoreCase(customerState);
//
//        return productsRepository.searchByName(keyword)
//                .stream()
//                .map(product -> {
//                    ProductDTO dto = new ProductDTO();
//                    dto.setId(product.getId());
//                    dto.setProduct(product.getName());
//                    dto.setCategory(product.getCategory());
//                    dto.setManufacturer(product.getManufacturer());
//                    dto.setHsn_code(product.getHsnCode());
//                    dto.setUnit(product.getUnit());
//                    dto.setPrice_per_unit(product.getPricePerUnit());
//                    dto.setMrp(product.getMrp());
//                    dto.setPurchase_price(product.getPurchasePrice());
//                    dto.setIsTaxInclusive(product.getIsTaxInclusive());
//                    dto.setGst_percentage(product.getGstPercentage());
//                    
//                    // ✅ Only apply tax fields based on state
//                    if (isSameState) {
//                        dto.setCgst_percentage(product.getCgstPercent());
//                        dto.setSgst_percentage(product.getSgstPercent());
//                        dto.setIgst_percentage(0.0);
//                    } else {
//                        dto.setCgst_percentage(0.0);
//                        dto.setSgst_percentage(0.0);
//                        dto.setIgst_percentage(product.getIgstPercent());
//                    }
//
//                    dto.setDiscount_percentage(product.getDiscountPercent());
//                    dto.setDiscount_amount(product.getDiscountAmount());
//                    dto.setBatch_no(product.getBatchNo());
//                    dto.setMfg_date(product.getMfgDate());
//                    dto.setExp_date(product.getExpDate());
//                    dto.setFree_quantity(product.getFreeQuantity());
//
//                    return dto;
//                })
//}

package com.example.demo.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.ProductDTO;
import com.example.demo.model.Customer;
import com.example.demo.model.Products;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.ProductsRepository;

@Service
public class ProductsService {

    @Autowired
    private ProductsRepository productsRepository;

    @Autowired
    private StoreAddressService storeAddressService;

    @Autowired
    private CustomerRepository customerRepository;

    public Products saveProduct(ProductDTO dto) {
        Products product = convertDtoToEntity(dto);
        return productsRepository.save(product);
    }

    public Optional<Products> getProductById(Long id) {
        return productsRepository.findById(id);
    }

    public List<ProductDTO> getAllProducts() {
        return productsRepository.findAll()
                .stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    public boolean deleteProduct(Long id) {
        if (productsRepository.existsById(id)) {
            productsRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Products> updateProduct(Long id, ProductDTO dto) {
        return productsRepository.findById(id).map(existing -> {
            Products updated = convertDtoToEntity(dto);
            updated.setId(id);
            return productsRepository.save(updated);
        });
    }

    public Products convertDtoToEntity(ProductDTO dto) {
        Products product = new Products();
        product.setId(dto.getId());
        product.setName(dto.getProduct());
        product.setCategory(dto.getCategory());
        product.setManufacturer(dto.getManufacturer());
        product.setHsnCode(dto.getHsn_code());
        product.setUnit(dto.getUnit());
        product.setPricePerUnit(dto.getPrice_per_unit());
        product.setMrp(dto.getMrp());
        product.setPurchasePrice(dto.getPurchase_price());
        product.setIsTaxInclusive(dto.getIsTaxInclusive());
        product.setGstPercentage(dto.getGst_percentage());
        product.setCgstPercent(dto.getCgst_percentage());
        product.setSgstPercent(dto.getSgst_percentage());
        product.setIgstPercent(dto.getIgst_percentage());
        product.setDiscountPercent(dto.getDiscount_percentage());
        product.setDiscountAmount(dto.getDiscount_amount());
        product.setBatchNo(dto.getBatch_no());
        product.setMfgDate(dto.getMfg_date());
        product.setExpDate(dto.getExp_date());
        product.setFreeQuantity(dto.getFree_quantity());
        return product;
    }

    public ProductDTO convertEntityToDto(Products p) {
        ProductDTO dto = new ProductDTO();
        dto.setId(p.getId());
        dto.setProduct(p.getName());
        dto.setCategory(p.getCategory());
        dto.setManufacturer(p.getManufacturer());
        dto.setHsn_code(p.getHsnCode());
        dto.setUnit(p.getUnit());
        dto.setPrice_per_unit(p.getPricePerUnit());
        dto.setMrp(p.getMrp());
        dto.setPurchase_price(p.getPurchasePrice());
        dto.setIsTaxInclusive(p.getIsTaxInclusive());
        dto.setGst_percentage(p.getGstPercentage());
        dto.setCgst_percentage(p.getCgstPercent());
        dto.setSgst_percentage(p.getSgstPercent());
        dto.setIgst_percentage(p.getIgstPercent());
        dto.setDiscount_percentage(p.getDiscountPercent());
        dto.setDiscount_amount(p.getDiscountAmount());
        dto.setBatch_no(p.getBatchNo());
        dto.setMfg_date(p.getMfgDate());
        dto.setExp_date(p.getExpDate());
        dto.setFree_quantity(p.getFreeQuantity());
        return dto;
    }

    public List<ProductDTO> searchByName(String keyword) {
        return productsRepository.searchByName(keyword)
                .stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    public List<ProductDTO> searchByNameWithTax(String keyword, Long customerId) {
        String customerState = customerRepository.findById(customerId)
                .map(Customer::getState)
                .orElse("")
                .trim();

        String storeState = Optional.ofNullable(storeAddressService.getStoreAddress())
                .map(store -> store.getState())
                .orElse("")
                .trim();

        boolean isSameState = !storeState.isEmpty() && !customerState.isEmpty()
                && storeState.equalsIgnoreCase(customerState);

        return productsRepository.searchByName(keyword)
                .stream()
                .map(product -> {
                    ProductDTO dto = new ProductDTO();
                    dto.setId(product.getId());
                    dto.setProduct(product.getName());
                    dto.setCategory(product.getCategory());
                    dto.setManufacturer(product.getManufacturer());
                    dto.setHsn_code(product.getHsnCode());
                    dto.setUnit(product.getUnit());
                    dto.setPrice_per_unit(product.getPricePerUnit());
                    dto.setMrp(product.getMrp());
                    dto.setPurchase_price(product.getPurchasePrice());
                    dto.setIsTaxInclusive(product.getIsTaxInclusive());
                    dto.setGst_percentage(product.getGstPercentage());

                    if (isSameState) {
                        dto.setCgst_percentage(product.getCgstPercent());
                        dto.setSgst_percentage(product.getSgstPercent());
                        dto.setIgst_percentage(0.0);
                    } else {
                        dto.setCgst_percentage(0.0);
                        dto.setSgst_percentage(0.0);
                        dto.setIgst_percentage(product.getIgstPercent());
                    }

                    dto.setDiscount_percentage(product.getDiscountPercent());
                    dto.setDiscount_amount(product.getDiscountAmount());
                    dto.setBatch_no(product.getBatchNo());
                    dto.setMfg_date(product.getMfgDate());
                    dto.setExp_date(product.getExpDate());
                    dto.setFree_quantity(product.getFreeQuantity());

                    return dto;
                })
                .collect(Collectors.toList());
    }
    

     
    public Map<String, Long> expiringproducts() {
        LocalDate today = LocalDate.now();
        LocalDate oneMonthLater = today.plusMonths(1);
        LocalDate within2months = today.plusMonths(2);

        Long expired = productsRepository.ExpiredProducts(today);
        Long expired1 = productsRepository.ExpiringInOneMonth(today, oneMonthLater);
        Long expired2 = productsRepository.ExpiringInTwoMonths(today, within2months);

        Map<String, Long> result = new HashMap<>();
        result.put("expiredProducts", expired);
        result.put("expiringwithin1month", expired1);
        result.put("expiringwithin2months", expired2);
        

        return result;
    }



}


