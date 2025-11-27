# Food Delivery Backend

A comprehensive Spring Boot backend application for a food delivery service with JWT authentication, order management, and admin panel support.

## Features

- **User Authentication & Authorization**
  - JWT-based authentication
  - Role-based access control (USER, ADMIN, DELIVERY_PERSON)
  - User registration and login
  - Profile management

- **Food Management**
  - Category management
  - Food item CRUD operations
  - Search and filtering
  - Price management
  - Availability toggle

- **Order Management**
  - Order creation and tracking
  - Order status updates
  - Payment status management
  - Order history
  - Analytics and reporting

- **Admin Panel**
  - User management
  - Order management
  - Food catalog management
  - Analytics dashboard
  - System settings

## Technology Stack

- **Framework**: Spring Boot 3.2.0
- **Database**: MySQL 8.0
- **Security**: Spring Security with JWT
- **ORM**: Spring Data JPA with Hibernate
- **Build Tool**: Maven
- **Java Version**: 17

## Prerequisites

- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

## Installation & Setup

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd backend
   ```

2. **Database Setup**
   - Create a MySQL database named `food_delivery_db`
   - Update database credentials in `application.properties`

3. **Configure Application Properties**
   ```properties
   # Update these values in src/main/resources/application.properties
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   jwt.secret=your_jwt_secret_key
   ```

4. **Build and Run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

## API Endpoints

### Authentication
- `POST /api/auth/login` - User login
- `POST /api/auth/register` - User registration
- `GET /api/auth/me` - Get current user info

### Categories
- `GET /api/categories` - Get all active categories
- `GET /api/categories/{id}` - Get category by ID
- `POST /api/categories` - Create new category (Admin)
- `PUT /api/categories/{id}` - Update category (Admin)
- `DELETE /api/categories/{id}` - Delete category (Admin)

### Foods
- `GET /api/foods` - Get all available foods
- `GET /api/foods/{id}` - Get food by ID
- `GET /api/foods/category/{categoryName}` - Get foods by category
- `GET /api/foods/search?name={name}` - Search foods by name
- `POST /api/foods` - Create new food (Admin)
- `PUT /api/foods/{id}` - Update food (Admin)
- `DELETE /api/foods/{id}` - Delete food (Admin)

### Orders
- `POST /api/orders` - Create new order (Authenticated)
- `GET /api/orders/my-orders` - Get user's orders (Authenticated)
- `GET /api/orders/{id}` - Get order by ID
- `GET /api/orders/admin/all` - Get all orders (Admin)
- `PATCH /api/orders/{id}/status` - Update order status (Admin)

### Users
- `GET /api/users/profile` - Get user profile (Authenticated)
- `PUT /api/users/profile` - Update user profile (Authenticated)
- `GET /api/users/admin/all` - Get all users (Admin)
- `GET /api/users/admin/{id}` - Get user by ID (Admin)

## Database Schema

### Users Table
- `id` (Primary Key)
- `name`
- `email` (Unique)
- `password` (Encrypted)
- `phone_number`
- `address`
- `role` (USER, ADMIN, DELIVERY_PERSON)
- `is_active`
- `created_at`
- `updated_at`

### Categories Table
- `id` (Primary Key)
- `name` (Unique)
- `description`
- `image_url`
- `is_active`
- `created_at`
- `updated_at`

### Foods Table
- `id` (Primary Key)
- `name`
- `description`
- `price`
- `image_url`
- `category_id` (Foreign Key)
- `is_available`
- `preparation_time`
- `rating`
- `review_count`
- `created_at`
- `updated_at`

### Orders Table
- `id` (Primary Key)
- `order_number` (Unique)
- `user_id` (Foreign Key)
- `subtotal`
- `delivery_fee`
- `discount_amount`
- `total_amount`
- `status` (PENDING, CONFIRMED, PREPARING, etc.)
- `payment_status` (PENDING, PAID, FAILED, REFUNDED)
- `payment_method`
- `delivery_address`
- `delivery_phone`
- `special_instructions`
- `estimated_delivery_time`
- `delivered_at`
- `created_at`
- `updated_at`

### Order Items Table
- `id` (Primary Key)
- `order_id` (Foreign Key)
- `food_id` (Foreign Key)
- `quantity`
- `unit_price`
- `total_price`
- `special_instructions`
- `created_at`
- `updated_at`

## Default Admin Credentials

- **Email**: admin@fooddelivery.com
- **Password**: admin123

## Configuration

### JWT Configuration
```properties
jwt.secret=mySecretKey123456789012345678901234567890
jwt.expiration=86400000
```

### CORS Configuration
```properties
cors.allowed-origins=http://localhost:5173,http://localhost:3000
cors.allowed-methods=GET,POST,PUT,DELETE,OPTIONS
cors.allowed-headers=*
cors.allow-credentials=true
```

### Delivery Configuration
```properties
delivery.base-fee=2.0
delivery.free-delivery-threshold=50.0
delivery.estimated-time-minutes=30
```

## Security Features

- JWT token-based authentication
- Password encryption using BCrypt
- Role-based authorization
- CORS configuration for frontend integration
- Input validation and sanitization
- Global exception handling

## Development

### Running Tests
```bash
mvn test
```

### Building for Production
```bash
mvn clean package -Pprod
```

### Database Migration
The application uses Hibernate's `ddl-auto=update` for automatic schema updates. For production, consider using Flyway or Liquibase for proper database migrations.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## License

This project is licensed under the MIT License.
