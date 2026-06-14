package ra.hwss1501.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.hwss1501.model.dto.request.ProductDTO;
import ra.hwss1501.model.dto.response.ApiResponse;
import ra.hwss1501.model.entity.Product;
import ra.hwss1501.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    @GetMapping
    public ResponseEntity<ApiResponse<List<Product>>> getAllProducts() {
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Lấy danh sách sản phẩm thành công!",
                productService.getAllProducts(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> getProductById(@Valid @PathVariable Long id) {
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Lấy thông tin sản phẩm thành công!",
                productService.getProductById(id),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<ApiResponse<Product>> createProduct(@Valid @RequestBody ProductDTO productDTO) {
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Thêm thành công sản phẩm mới",
                productService.createProduct(productDTO),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> updateProduct(@Valid @PathVariable Long id, @Valid @RequestBody ProductDTO productDTO) {
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Cập nhật thành công sản phẩm!",
                productService.updateProduct(id, productDTO),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> deleteProduct(@Valid @PathVariable Long id) {
        productService.deleteProduct(id);
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Xóa sản phẩm thành công!",
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
