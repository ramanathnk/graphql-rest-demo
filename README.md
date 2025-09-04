# GraphQL + REST Spring Boot demo

This project demonstrates a minimal Spring Boot application that:
- exposes a GraphQL endpoint at /graphql
- exposes REST endpoints under /api/*
- uses DataLoader to batch GraphQL field resolutions (avoids N+1)
- uses an in-memory data repository for easy testing

Quick start
1. Build and run:
   mvn spring-boot:run

2. REST examples:
   - List users:
     curl http://localhost:8080/api/users
   - Create user:
     curl -X POST -H "Content-Type: application/json" -d '{"name":"Dave"}' http://localhost:8080/api/users

3. GraphQL:
   - Open GraphiQL (if available) at http://localhost:8080/graphiql
   - Example query:
     {
       users {
         id
         name
         posts {
           id
           title
         }
       }
     }

What the project shows
- schema.graphqls defines the GraphQL schema
- GraphQLController contains Query mappings and a SchemaMapping for User.posts that uses a DataLoader
- DataLoaderConfig registers a "postsLoader" which batches requests for posts by author id
- RestApiController provides equivalent REST endpoints so clients can choose either style
- DataRepository is in-memory; replace with JPA or any storage in real apps — make sure to implement batch queries when using DataLoader

Next steps you can try
- Replace DataRepository with JPA/Hibernate and implement a single SQL query in PostService.findPostsByAuthorIds (WHERE author_id IN (...))
- Add pagination (cursor/Relay style) to GraphQL for posts
- Add authentication and field-level authorization checks in resolvers
- Add query complexity limits and persisted queries for production safety
