# Why is com.sairaj.todo important?
This is the root package of our application.

Spring Boot uses component scanning to discover application components such as:
- @Controller
- @Service
- @Repository
- @Component
  By keeping these packages under com.sairaj.todo, Spring Boot can discover them automatically through its default component scanning configuration.

That is why we should not randomly create application packages outside this root.
