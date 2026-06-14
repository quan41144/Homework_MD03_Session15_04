package ra.hwss1501.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.hwss1501.model.entity.Product;
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
