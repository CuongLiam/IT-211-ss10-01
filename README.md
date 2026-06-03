# BT1 Cart API

## 1. Tạo database

```sql
CREATE DATABASE bt1_cart;
```

## 2. Thêm sản phẩm vào giỏ

```txt
POST http://localhost:8080/api/cart/add
```

Body:

```json
{
  "userId": "U01",
  "productId": "P123",
  "quantity": 2
}
```

Nếu gọi lại cùng `userId` và `productId`, hệ thống sẽ cộng dồn số lượng.

## 3. Lấy giỏ hàng theo userId

```txt
GET http://localhost:8080/api/cart/U01
```

## 4. CRUD CartItem

```txt
GET http://localhost:8080/api/cart/items/1
PUT http://localhost:8080/api/cart/items/1
DELETE http://localhost:8080/api/cart/items/1
```

## 5. Test bẫy dữ liệu

### productId rỗng

```json
{
  "userId": "U01",
  "productId": "",
  "quantity": 2
}
```

### quantity = 0

```json
{
  "userId": "U01",
  "productId": "P123",
  "quantity": 0
}
```

### quantity âm

```json
{
  "userId": "U01",
  "productId": "P123",
  "quantity": -5
}
```

Các trường hợp trên đều trả về `400 Bad Request`.

## 6. Logging

Dự án dùng `@Slf4j` và parameterized logging `{}`.

Đúng:

```java
log.info("Received add to cart request: userId={}, productId={}, quantity={}", userId, productId, quantity);
```

Sai:

```java
System.out.println("User: " + userId);
```
