# Online shop order exercise

Open this folder in Cursor and follow the shop-order-student-guide.md handout.
Use Java 21, Maven and Git. Run `mvn test` to check the five baseline tests.

The app accepts `POST /orders` with a JSON body such as
`{"productId":2,"quantity":10}`. Product 1 has 5 units in stock and product 2
has 15. Stock is fixed for this exercise. The repository stores orders in memory.

The starter checks stock. The student adds the pack-size rule for product 2 in the service.
