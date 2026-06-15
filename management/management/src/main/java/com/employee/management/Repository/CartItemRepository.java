package com.employee.management.Repository;

import com.employee.management.Model.CartItem;
import com.employee.management.Model.Product;
import com.employee.management.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem,Long> {
    CartItem findByStudentAndProduct(Student student, Product product);

    void deleteByStudentAndProduct(Student student, Product product);
}
