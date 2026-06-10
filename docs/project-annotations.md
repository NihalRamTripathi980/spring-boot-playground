# Spring Boot & JPA Annotations Reference

## 1. Entity Mapping Annotations

### @Entity

Marks a Java class as a JPA entity and maps it to a database table.

### @Table

Customizes table-level configurations such as:

* Table name
* Schema name
* Unique constraints

### @Column

Customizes column mapping:

* Column name
* Length
* Nullable
* Unique

### @Id

Marks a field as the Primary Key.

### @GeneratedValue

Generates primary key values automatically.

### @SequenceGenerator

Configures database sequence generation.

### @EmbeddedId

Used for composite primary keys with an embeddable class.

### @IdClass

Used for composite primary keys with a separate key class.

### @Embeddable

Marks a class that can be embedded into an entity.

---

## 2. Relationship Mapping Annotations

### @OneToOne

Defines a one-to-one relationship between two entities.

### @OneToMany

Defines a one-to-many relationship.

### @ManyToOne

Defines a many-to-one relationship.

### @ManyToMany

Defines a many-to-many relationship.

### @JoinColumn

Customizes the foreign key column.

### @JoinColumns

Used when mapping composite foreign keys.

### @JoinTable

Defines an intermediate join table for many-to-many relationships.

---

## 3. Cascade Types

### CascadeType.PERSIST

Saves child entities when parent is saved.

### CascadeType.MERGE

Updates child entities when parent is updated.

### CascadeType.REMOVE

Deletes child entities when parent is deleted.

### CascadeType.REFRESH

Refreshes child entities from the database.

### CascadeType.DETACH

Removes child entities from the persistence context.

### CascadeType.ALL

Includes all cascade operations.

---

## 4. Fetch Types

### FetchType.LAZY

Loads related entities only when accessed.

### FetchType.EAGER

Loads related entities immediately.

---

## 5. Constraint Annotations

### @UniqueConstraint

Creates unique constraints.

Example:

* Single-column unique constraint
* Composite unique constraint

---

## 6. Hibernate Caching

### @Cache

Enables second-level caching for an entity.

### CacheConcurrencyStrategy.READ_ONLY

Read-only cache.

### CacheConcurrencyStrategy.READ_WRITE

Read-write cache.

### CacheConcurrencyStrategy.NONSTRICT_READ_WRITE

Allows eventual consistency.

### CacheConcurrencyStrategy.TRANSACTIONAL

Transactional cache support.

---

## 7. JSON Serialization Annotations

### @JsonIgnore

Excludes a field from JSON serialization.

### @JsonManagedReference

Parent side of a bidirectional relationship.

### @JsonBackReference

Child side of a bidirectional relationship.

### @JsonIdentityInfo

Prevents infinite recursion by using object identity.

Example:

@JsonIdentityInfo(
generator = ObjectIdGenerators.PropertyGenerator.class,
property = "id"
)

Note:
The property value refers to the Java field name, not the database column name.

---

## 8. REST API Annotations

### @RestController

Marks a class as a REST controller.

### @RequestMapping

Defines a base URL mapping.

### @GetMapping

Handles HTTP GET requests.

### @PostMapping

Handles HTTP POST requests.

### @PutMapping

Handles HTTP PUT requests.

### @DeleteMapping

Handles HTTP DELETE requests.

### @PathVariable

Reads values from the URL path.

### @RequestParam

Reads query parameters.

### @RequestBody

Maps request JSON to a Java object.

---

## 9. Exception Handling Annotations

### @ControllerAdvice

Global exception handling across controllers.

### @ExceptionHandler

Handles specific exceptions.

Example:

* CustomException
* RuntimeException

---

## 10. Dependency Injection Annotations

### @Component

Registers a Spring Bean.

### @Service

Marks a service-layer bean.

### @Repository

Marks a repository-layer bean.

### @Autowired

Injects dependencies automatically.

---

## 11. Transaction Management

### @Transactional

Manages database transactions.

Features:

* Commit on success
* Rollback on failure
* Maintains data consistency

---

## Key Concepts Practiced

* Entity Mapping
* One-to-One Relationships
* Composite Keys
* Composite Foreign Keys
* Cascade Operations
* Fetch Strategies
* DTO Mapping
* Bidirectional Relationships
* Infinite Recursion Problems
* JSON Serialization
* Global Exception Handling
* Hibernate Second-Level Cache
* Transaction Management
* REST API Development
