package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    // The interface, never the implementation
    private final ProductRepository repository;

    // Constructor injection: Spring passes in the repository bean - no @Autowired needed
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product addProduct(Product product) {
        product.setId(null);   // POST always creates a new product, so the repository assigns the id
        return repository.save(product);
    }

    public void deleteProduct(Long id) {
        findById(id);            // throws 404 if it is not there
        repository.delete(id);
    }

    // Business logic stays in the service: each subclass answers with its own getSummary()
    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();
        for (Product p : repository.findAll()) {
            summaries.add(p.getSummary());
        }
        return summaries;
    }

    public List<Product> findByName(String name) {
        return repository.findAll().stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }
}
