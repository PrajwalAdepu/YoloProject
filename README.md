# YOLO Object Detection System

## Overview
A web-based **Java JSP Servlet** application for real-time object detection using YOLO and machine learning. This system allows users to upload images and get instant object detection results with confidence scores.

## Features
- 📸 Image upload and processing
- 🤖 Real-time object detection using YOLO
- 📊 Detection result history and tracking
- 💾 MySQL database integration
- 🎨 Responsive web interface
- ✅ Result management (view, delete)

## Technology Stack

### Backend
- **Java** (JDK 11+)
- **JSP (JavaServer Pages)**
- **Servlet API 4.0**
- **JSTL (JSP Standard Tag Library)**
- **Apache Tomcat** (7.0+)
- **Maven** (Build & Dependency Management)

### Database
- **MySQL** (8.0+)
- **JDBC Driver**

### Frontend
- **HTML5**
- **CSS3** (with Responsive Design)
- **JavaScript** (Vanilla JS)

### Libraries & Dependencies
- **commons-fileupload** - File upload handling
- **commons-io** - I/O operations
- **gson** - JSON processing
- **slf4j** - Logging framework
- **JUnit** - Testing framework

## Project Structure

```
YoloProject/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/objectdetection/
│   │   │       ├── servlet/
│   │   │       │   ├── DetectionServlet.java
│   │   │       │   ├── HomeServlet.java
│   │   │       │   └── ResultServlet.java
│   │   │       ├── dao/
│   │   │       │   └── DetectionResultDAO.java
│   │   │       ├── model/
│   │   │       │   └── DetectionResult.java
│   │   │       └── util/
│   │   │           └── DatabaseConnection.java
│   │   ├── webapp/
│   │   │   ├── index.jsp
│   │   │   ├── WEB-INF/
│   │   │   │   └── web.xml
│   │   │   ├── jsp/
│   │   │   │   ├── home.jsp
│   │   │   │   ├── detection.jsp
│   │   │   │   ├── result-detail.jsp
│   │   │   │   └── error.jsp
│   │   │   ├── css/
│   │   │   │   └── style.css
│   │   │   ├── js/
│   │   │   │   └── utils.js
│   │   │   ├── images/
│   │   │   └── uploads/
│   │   └── resources/
│   │       └── database-setup.sql
│   └── test/
│       └── java/
│           └── com/objectdetection/
└── pom.xml
```

## Installation & Setup

### Prerequisites
- Java JDK 11 or higher
- Apache Tomcat 7.0 or higher
- MySQL Server 8.0 or higher
- Maven 3.6+

### Step 1: Database Setup

1. Open MySQL command line or workbench
2. Execute the SQL script:
```bash
mysql -u root -p < src/main/resources/database-setup.sql
```

Or run the queries in the `database-setup.sql` file manually:

```sql
CREATE DATABASE IF NOT EXISTS objectdetection;
USE objectdetection;

CREATE TABLE IF NOT EXISTS detection_results (
    id INT AUTO_INCREMENT PRIMARY KEY,
    image_path VARCHAR(255) NOT NULL,
    result_path VARCHAR(255),
    objects_detected LONGTEXT,
    detection_count INT DEFAULT 0,
    confidence DECIMAL(5, 4) DEFAULT 0.0,
    status VARCHAR(50) DEFAULT 'PENDING',
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    modified_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_status (status),
    INDEX idx_created_date (created_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

### Step 2: Update Database Configuration

Edit `src/main/java/com/objectdetection/util/DatabaseConnection.java`:
```java
private static final String URL = "jdbc:mysql://localhost:3306/objectdetection";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

Also update `src/main/webapp/WEB-INF/web.xml`:
```xml
<context-param>
    <param-name>db.password</param-name>
    <param-value>your_password</param-value>
</context-param>
```

### Step 3: Build the Project

```bash
mvn clean install
```

### Step 4: Deploy to Tomcat

#### Option 1: Using Maven Tomcat Plugin
```bash
mvn tomcat7:run
```

#### Option 2: Manual Deployment
1. Build WAR file: `mvn package`
2. Copy `target/objectdetection.war` to `$CATALINA_HOME/webapps/`
3. Restart Tomcat

### Step 5: Access the Application

Open your browser and navigate to:
```
http://localhost:8080/objectdetection/
```

## API Endpoints

### Servlets & URLs

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/` | GET | Landing page |
| `/home` | GET | View all detection results |
| `/detect` | GET/POST | Upload image for detection |
| `/results` | GET | View specific result details |

## Usage

1. **Home Page**: View the application overview and navigate to detection or results
2. **Upload Image**: 
   - Go to `/detect`
   - Select an image file (JPG, PNG, GIF)
   - Click "Upload and Detect"
3. **View Results**:
   - Go to `/home` to see all detection results
   - Click on "Details" to view specific result information
4. **Delete Results**: Use the "Delete" button in the results table

## Configuration

### web.xml Configuration
```xml
<context-param>
    <param-name>db.driver</param-name>
    <param-value>com.mysql.cj.jdbc.Driver</param-value>
</context-param>
```

### pom.xml Tomcat Plugin
```xml
<plugin>
    <groupId>org.apache.tomcat.maven</groupId>
    <artifactId>tomcat7-maven-plugin</artifactId>
    <configuration>
        <port>8080</port>
        <path>/objectdetection</path>
    </configuration>
</plugin>
```

## File Upload Configuration
- **Max File Size**: 50MB
- **Supported Formats**: JPG, PNG, GIF
- **Upload Directory**: `uploads/`

## Development

### Building
```bash
mvn clean build
```

### Running Tests
```bash
mvn test
```

### Compiling
```bash
mvn compile
```

## Future Enhancements
- [ ] Integrate actual YOLO Python backend
- [ ] User authentication & authorization
- [ ] Batch image processing
- [ ] Advanced analytics & reporting
- [ ] REST API endpoints
- [ ] WebSocket for real-time updates
- [ ] Image processing optimization
- [ ] Mobile app integration

## Troubleshooting

### Connection Refused Error
- Verify MySQL is running: `mysql -u root -p`
- Check database credentials in DatabaseConnection.java

### File Upload Error
- Ensure `uploads/` directory exists in Tomcat
- Check file permissions on the uploads directory
- Verify max file size setting in web.xml

### JSP Not Found Error
- Verify JSP files are in `src/main/webapp/jsp/`
- Check web.xml servlet mappings

### Maven Build Fails
- Clear Maven cache: `mvn clean`
- Verify Java version: `java -version`
- Check Maven settings: `mvn -version`

## Performance Optimization
- Use connection pooling for database
- Enable caching for static resources
- Optimize image upload with compression
- Use CDN for static files

## Security Considerations
- Validate all file uploads
- Sanitize user input
- Use prepared statements for SQL
- Implement authentication
- Use HTTPS in production
- Set HttpOnly cookies

## License
This project is provided as-is for educational and development purposes.

## Support
For issues or questions, please check the troubleshooting section or refer to:
- Apache Tomcat Documentation
- MySQL Documentation
- Java Servlet API Documentation

## Contributors
- Project Development Team
- YOLO Community

---
**Last Updated**: 2024
