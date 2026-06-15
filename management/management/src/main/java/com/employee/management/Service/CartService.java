package com.employee.management.Service;

import com.employee.management.Model.CartItem;
import com.employee.management.Model.Product;
import com.employee.management.Model.Student;
import com.employee.management.Repository.CartItemRepository;
import com.employee.management.Repository.ProductRepository;
import com.employee.management.Repository.StudentRepository;
import com.employee.management.dto.CartItemRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    private final ProductRepository productRepository;
    private final StudentRepository studentRepository;
    private final CartItemRepository cartItemRepository;

    public Boolean addToCart(String studentId, CartItemRequest request) {

        Optional<Product> productOpt =
                productRepository.findById(request.getProductId());

        if (productOpt.isEmpty()) {
            return false;
        }

        Product product = productOpt.get();

        if (product.getStockQuantity() < request.getQuantity()) {
            return false;
        }

        Optional<Student> studentOpt =
                studentRepository.findById(Long.valueOf(studentId));

        if (studentOpt.isEmpty()) {
            return false;
        }

        Student student = studentOpt.get();

        CartItem existingCartItem =
                cartItemRepository.findByStudentAndProduct(student, product);

        if (existingCartItem != null) {

            // Update existing cart item
            existingCartItem.setQuantity(
                    existingCartItem.getQuantity()
                            + request.getQuantity());

            existingCartItem.setPrice(
                    product.getPrice().multiply(
                            BigDecimal.valueOf(existingCartItem.getQuantity())
                    ));

            cartItemRepository.save(existingCartItem);

        } else {

            // Create new cart item
            CartItem cartItem = new CartItem();

            cartItem.setStudent(student);
            cartItem.setProduct(product);
            cartItem.setQuantity(request.getQuantity());

            cartItem.setPrice(
                    product.getPrice().multiply(
                            BigDecimal.valueOf(request.getQuantity())
                    ));

            cartItemRepository.save(cartItem);
        }

        return true;
    }
    @Transactional
    public boolean deleteItemFromCart(String studentId, Long productId) {

        Optional<Product> productOpt =
                productRepository.findById(productId);

        Optional<Student> studentOpt =
                studentRepository.findById(Long.valueOf(studentId));

        if(productOpt.isEmpty() || studentOpt.isEmpty()) {
            return false;
        }

        CartItem cartItem =
                cartItemRepository.findByStudentAndProduct(
                        studentOpt.get(),
                        productOpt.get());

        if(cartItem == null) {
            return false;
        }

        if(cartItem.getQuantity() > 1) {

            cartItem.setQuantity(cartItem.getQuantity() - 1);

            cartItem.setPrice(
                    productOpt.get().getPrice().multiply(
                            BigDecimal.valueOf(cartItem.getQuantity())
                    )
            );

            cartItemRepository.save(cartItem);

        } else {

            cartItemRepository.delete(cartItem);
        }

        return true;
    }

}
