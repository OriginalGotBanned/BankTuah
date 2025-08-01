# BankTuah - Spring Boot Banking Application

A comprehensive banking application built with Spring Boot backend and React frontend, featuring JWT authentication, fixed deposit calculator, and modern UI.

## 🚀 Features

- **User Authentication**: JWT-based authentication with BCrypt password hashing
- **Fixed Deposit Calculator**: Compound interest calculator with multiple compounding frequencies
- **Modern UI**: React frontend with Tailwind CSS and responsive design
- **Security**: Spring Security with role-based access control
- **Database**: H2 in-memory database for development
- **Custom Routing**: Hash-based routing system for reliable SPA navigation

## 🛠️ Technology Stack

### Backend
- **Spring Boot 3.x** - Main framework
- **Java 17+** - Programming language
- **Spring Security** - Authentication and authorization
- **Spring Data JPA** - Database operations
- **H2 Database** - In-memory database
- **JWT** - Token-based authentication
- **Maven** - Dependency management

### Frontend
- **React 18** - UI library
- **Tailwind CSS** - Styling framework
- **Axios** - HTTP client
- **Custom Hash Router** - Client-side routing
- **Babel** - JSX transformation

## 📦 Installation & Setup

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- Git

### Running the Application

1. **Clone the repository**
   ```bash
   git clone https://github.com/hawktuahs/BankTuah.git
   cd BankTuah
   ```

2. **Run the Spring Boot application**
   ```bash
   mvn spring-boot:run
   ```

3. **Access the application**
   - Open your browser and navigate to `http://localhost:8080`
   - The application will serve both backend API and frontend

## 🏗️ Project Structure

```
src/
├── main/
│   ├── java/com/example/banking/
│   │   ├── config/          # Security and JWT configuration
│   │   ├── controller/      # REST controllers
│   │   ├── dto/            # Data Transfer Objects
│   │   ├── entity/         # JPA entities
│   │   ├── exception/      # Custom exceptions
│   │   ├── repository/     # Data repositories
│   │   ├── service/        # Business logic
│   │   └── util/           # Utility classes
│   └── resources/
│       ├── static/         # Frontend files (index.html)
│       └── application.properties
```

## 🔐 API Endpoints

### Authentication
- `POST /login` - User login
- `POST /signup` - User registration
- `POST /logout` - User logout

### Banking Features
- `GET /calculator` - Fixed deposit calculator page
- `POST /api/calculate-fd` - Calculate fixed deposit returns
- `GET /test` - Protected test endpoint

## 💰 Fixed Deposit Calculator

The application includes a sophisticated fixed deposit calculator that:
- Calculates compound interest with multiple frequencies (monthly, quarterly, half-yearly, yearly)
- Provides detailed breakdown of investment growth
- Shows maturity amount and total interest earned
- Includes investment tips and recommendations

## 🔒 Security Features

- **JWT Authentication**: Stateless authentication using JSON Web Tokens
- **Password Encryption**: BCrypt hashing for secure password storage
- **Role-based Access**: ROLE_USER access control
- **CORS Configuration**: Proper cross-origin resource sharing setup
- **Input Validation**: Frontend and backend validation

## 🎨 UI/UX Features

- **Responsive Design**: Works on desktop and mobile devices
- **Modern Styling**: Gradient backgrounds, shadows, and animations
- **Error Handling**: Comprehensive error boundaries and user feedback
- **Loading States**: Visual feedback during API calls
- **Form Validation**: Real-time validation with error messages

## 🚀 Development

### Database
- H2 console available at `/h2-console`
- Database URL: `jdbc:h2:mem:banking_db`
- Username: `sa` (no password)

### Configuration
Key configuration in `application.properties`:
- Server port: 8080
- JWT secret and expiration
- Database settings
- CORS origins

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📝 License

This project is open source and available under the [MIT License](LICENSE).

## 🐛 Known Issues

- Uses CDN for React dependencies (not recommended for production)
- In-browser Babel transformation (should be pre-compiled for production)
- H2 in-memory database (data resets on restart)

## 🚀 Production Deployment

For production deployment:
1. Replace H2 with a persistent database (PostgreSQL, MySQL)
2. Pre-compile React components instead of using Babel in-browser
3. Use proper build tools (Webpack, Vite) for frontend
4. Configure HTTPS and security headers
5. Set up proper logging and monitoring

## 📞 Support

For support and questions, please open an issue in the GitHub repository.
