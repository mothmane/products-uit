package com.othmane.products;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
@Slf4j
public class ProductsController {

    private final ProductsService productService;
    private final ProductsMapper productsMapper;

    @PostMapping
    public void add(@RequestBody ProductDTO productDTO){
        log.info("product to be created {}", productDTO);
        this.productService.add(this.productsMapper.toDomain(productDTO));
    }

    @GetMapping
    public List<ProductDTO> finAll(){
        return this.productsMapper.toDomain(this.productService.findAll());
    }
}
