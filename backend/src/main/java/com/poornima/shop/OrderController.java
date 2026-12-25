package com.poornima.shop;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.*;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins="http://localhost:5174")
public class OrderController {
    private final OrderRepository orders; private final ProductRepository products;
    public OrderController(OrderRepository o,ProductRepository p){orders=o;products=p;}

    public record ItemRequest(@NotNull Long productId,@NotNull @Min(1) @Max(20) Integer quantity){}
    public record OrderRequest(@NotBlank @Size(max=100) String customerName,
        @NotBlank @Email @Size(max=180) String email,
        @NotBlank @Size(max=500) String address,
        @NotEmpty @Size(max=30) List<@Valid ItemRequest> items){}

    @PostMapping @ResponseStatus(HttpStatus.CREATED) @Transactional
    public CustomerOrder create(@Valid @RequestBody OrderRequest request){
        CustomerOrder order=new CustomerOrder(); order.setCustomerName(request.customerName());
        order.setEmail(request.email()); order.setAddress(request.address());
        BigDecimal total=BigDecimal.ZERO;
        for(ItemRequest item:request.items()){
            Product p=products.findById(item.productId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Product not found: "+item.productId()));
            if(p.getStock()<item.quantity()) throw new ResponseStatusException(HttpStatus.CONFLICT,"Insufficient stock for "+p.getName());
            p.setStock(p.getStock()-item.quantity());
            OrderLine line=new OrderLine(); line.setProductId(p.getId()); line.setProductName(p.getName());
            line.setQuantity(item.quantity()); line.setUnitPrice(p.getPrice()); line.setOrder(order); order.getItems().add(line);
            total=total.add(p.getPrice().multiply(BigDecimal.valueOf(item.quantity())));
        }
        order.setTotal(total); return orders.save(order);
    }
    @GetMapping public List<CustomerOrder> byEmail(@RequestParam @Email String email){
        return orders.findByEmailIgnoreCaseOrderByCreatedAtDesc(email);
    }
}
