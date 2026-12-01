# Layered Architecture – UML Class Diagram (Tutorial 7)

The service depends on the `ProductRepository` **interface**, never on `InMemoryProductRepository`.
The only arrow touching the implementation is the dashed realisation arrow coming up from it.

```mermaid
classDiagram
    class ProductController {
        -ProductService productService
        +ProductController(ProductService productService)
        +getAllProducts() List~Product~
        +getProductById(Long id) Product
        +addProduct(DigitalProduct product) Product
        +deleteProduct(Long id) void
    }
    class ProductService {
        -ProductRepository repository
        +ProductService(ProductRepository repository)
        +findAll() List~Product~
        +findById(Long id) Product
        +addProduct(Product product) Product
        +deleteProduct(Long id) void
    }
    class ProductRepository {
        <<interface>>
        +findAll() List~Product~
        +findById(Long id) Optional~Product~
        +save(Product product) Product
        +delete(Long id) void
    }
    class InMemoryProductRepository {
        -Map~Long, Product~ store
        -Long nextId
        +save(Product product) Product
    }

    ProductRepository <|.. InMemoryProductRepository : implements
    ProductController ..> ProductService : uses
    ProductService ..> ProductRepository : uses
```
