# User

### User created with roles:

![lab4-user-roles.jpg](lab4-user-roles.jpg)

### JWT:

![lab4-user-jwt.jpg](lab4-user-jwt.jpg)

### As "User" to /admin

![lab4-user-admin.jpg](lab4-user-admin.jpg)

### As "User" to /user

![lab4-user-admin.jpg](lab4-user-user.jpg)

---

# Admin

### JWT:

![lab4-user-jwt.jpg](lab4-admin-jwt.jpg)

### As "Admin" to /admin

![lab4-user-admin.jpg](lab4-admin-admin.jpg)

### As "Admin" to /user

![lab4-user-admin.jpg](lab4-admin-user.jpg)

---

# Bonus

Код мав проблему.
Клас `KeycloakJwtAuthenticationConverter` створювався вручну через `new KeycloakJwtAuthenticationConverter()` у [SecurityConfig.java](../src/main/java/edu/pzks/opensource/SecurityConfig.java).
Треба додати анотацію `@Component` щоб він був Spring-біном. Після цього інєкція буде працювати для `@Value`

### Фікс:

У файлі [SecurityConfig.java](../src/main/java/edu/pzks/opensource/SecurityConfig.java):
- Додав поле:
```
  private final KeycloakJwtAuthenticationConverter jwtAuthenticationConverter;
```

- Додав конструктор (для injection):
```
  public SecurityConfig(KeycloakJwtAuthenticationConverter jwtAuthenticationConverter) {
  this.jwtAuthenticationConverter = jwtAuthenticationConverter;
  }
```

- Змінено `jwt.jwtAuthenticationConverter(new KeycloakJwtAuthenticationConverter())`
на `jwt.jwtAuthenticationConverter(jwtAuthenticationConverter)` (замість створення нового бере з поля в яке записується після ін'єкції)