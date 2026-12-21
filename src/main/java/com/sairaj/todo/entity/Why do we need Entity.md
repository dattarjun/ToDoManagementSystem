## Why Do We Create an `entity` Package?

We create an `entity` (or `model`) package to store Java classes that map directly to tables in our relational database. Using **Spring Data JPA / Hibernate**, each class represents a database table, and each field inside the class represents a column.

### Key Responsibilities
* **Database Mapping:** Uses annotations like `@Entity`, `@Table`, `@Id`, and `@Column` to define how Java objects persist in the database.
* **Table Relationships:** Defines relationships between tables using `@OneToMany`, `@ManyToOne`, and `@JoinColumn` (e.g., one `Category` having multiple `Task` items).
* **Separation of Concerns:** Keeps database structure separate from API payloads (`dto`) and business logic (`service`).

### Examples in This Project
* **`Category.java`** — Represents the `categories` table to group or organize tasks.

![img.png](img.png)

![img_1.png](img_1.png)
* **`Task.java`** — Represents the `tasks` table containing fields like `id`, `title`, `description`, `completed`, and `dueDate`.
* **`User.java`** *(Future)* — Will represent the `users` table for authentication and assigning tasks to specific users.
