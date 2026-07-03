erDiagram
USERS {
Long id PK
String username UK
String password
String full_name
}
ROLES {
Long id PK
String name UK
}
USER_ROLES {
Long user_id FK
Long role_id FK
}
PRODUCTS {
Long id PK
String name
Double price
String description
}
ORDERS {
Long id PK
Long user_id FK
Double total_price
DateTime created_at
}
ORDER_ITEMS {
Long id PK
Long order_id FK
Long product_id FK
Integer quantity
Double price
}

    USERS ||--o{ USER_ROLES : has
    ROLES ||--o{ USER_ROLES : assigned
    USERS ||--o{ ORDERS : places
    ORDERS ||--|{ ORDER_ITEMS : contains
    PRODUCTS ||--o{ ORDER_ITEMS : included_in