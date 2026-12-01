package uk.ac.westminster.products_api;

// Thrown by the service when an id does not exist; the global handler turns it into a 404
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id) {
        super("Product not found with id: " + id);   // super(...) sets getMessage()
    }
}
