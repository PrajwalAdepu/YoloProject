# Setup Instructions for YOLO Object Detection System

## Quick Start Guide

This document provides step-by-step instructions to set up and run the YOLO Object Detection System.

### Prerequisites

Ensure you have the following installed:
- **Java JDK 11 or higher** - [Download](https://www.oracle.com/java/technologies/javase-jdk11-downloads.html)
- **Apache Maven 3.6+** - [Download](https://maven.apache.org/download.cgi)
- **MySQL Server 8.0+** - [Download](https://www.mysql.com/downloads/mysql/)
- **Apache Tomcat 7.0+** - [Download](https://tomcat.apache.org/download-70.cgi)
- **Git** - [Download](https://git-scm.com/downloads)

### Step 1: Verify Installations

```bash
# Check Java
java -version

# Check Maven
mvn --version

# Check MySQL
mysql --version
```

### Step 2: Clone or Download Project

```bash
# If using git
git clone <repository-url> YoloProject
cd YoloProject

# Or extract the downloaded ZIP file
```

### Step 3: Database Setup

#### 3a. Create Database and Tables

```bash
# Start MySQL
mysql -u root -p

# In MySQL prompt, execute:
SOURCE src/main/resources/database-setup.sql;
```

#### 3b. Verify Database Creation

```sql
USE objectdetection;
SHOW TABLES;
SELECT * FROM detection_results;
```

### Step 4: Configure Database Connection

#### Option A: Modify Java Source (Recommended for Development)

Edit `src/main/java/com/objectdetection/util/DatabaseConnection.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3306/objectdetection";
private static final String USER = "root";
private static final String PASSWORD = "your_mysql_password";
```

#### Option B: Modify web.xml

Edit `src/main/webapp/WEB-INF/web.xml`:

```xml
<context-param>
    <param-name>db.url</param-name>
    <param-value>jdbc:mysql://localhost:3306/objectdetection</param-value>
</context-param>
<context-param>
    <param-name>db.user</param-name>
    <param-value>root</param-value>
</context-param>
<context-param>
    <param-name>db.password</param-name>
    <param-value>your_mysql_password</param-value>
</context-param>
```

### Step 5: Build Project with Maven

```bash
# Navigate to project root
cd YoloProject

# Clean and build
mvn clean install

# This will download all dependencies and compile the project
```

### Step 6: Run Application

#### Option A: Using Maven Tomcat Plugin (Easiest)

```bash
mvn tomcat7:run
```

The application will be available at: `http://localhost:8080/objectdetection/`

#### Option B: Manual Tomcat Deployment

1. **Build WAR file**:
```bash
mvn package
```

2. **Copy WAR to Tomcat**:
```bash
# Windows
copy target\objectdetection.war %CATALINA_HOME%\webapps\

# Linux/Mac
cp target/objectdetection.war $CATALINA_HOME/webapps/
```

3. **Start Tomcat**:
```bash
# Windows
%CATALINA_HOME%\bin\startup.bat

# Linux/Mac
$CATALINA_HOME/bin/startup.sh
```

4. **Access Application**:
Navigate to: `http://localhost:8080/objectdetection/`

### Step 7: Verify Installation

1. Open browser to `http://localhost:8080/objectdetection/`
2. You should see the landing page
3. Click "Start Detection" to upload an image
4. Click "View Results" to see detection history

### Step 8: Test File Upload

1. Go to `/detect` page
2. Select a JPG, PNG, or GIF image (under 50MB)
3. Click "Upload and Detect"
4. Check results in `/home`

## Troubleshooting

### Issue: "MySQL Connection Failed"

**Solution**:
1. Verify MySQL is running:
```bash
# Windows
net start MySQL80

# Linux
sudo service mysql start
```

2. Check credentials in DatabaseConnection.java
3. Verify database was created:
```bash
mysql -u root -p -e "USE objectdetection; SHOW TABLES;"
```

### Issue: "Port 8080 Already in Use"

**Solution**: Change port in pom.xml:
```xml
<configuration>
    <port>8888</port>
</configuration>
```

Then access: `http://localhost:8888/objectdetection/`

### Issue: "BUILD SUCCESS but Page Not Loading"

**Solution**:
1. Check Tomcat logs:
```bash
# Windows
%CATALINA_HOME%\logs\catalina.log

# Linux/Mac
$CATALINA_HOME/logs/catalina.log
```

2. Verify web.xml is valid XML
3. Check for deployment errors in logs

### Issue: "File Upload Not Working"

**Solution**:
1. Create `uploads` directory:
```bash
mkdir -p %TOMCAT%\webapps\objectdetection\uploads
```

2. Verify directory permissions
3. Check Tomcat logs for permission errors

## Project Structure Reference

```
YoloProject/
├── pom.xml                    # Maven configuration
├── README.md                  # Project documentation
├── SETUP.md                   # This file
├── .gitignore                # Git ignore rules
├── src/
│   ├── main/
│   │   ├── java/             # Java source code
│   │   ├── webapp/           # Web resources (JSP, CSS, JS)
│   │   └── resources/        # Configuration files
│   └── test/
│       └── java/             # Unit tests
└── target/                   # Build output (generated)
```

## Build and Deployment Details

### Maven Lifecycle Phases

```bash
mvn clean        # Clean previous build
mvn compile      # Compile source code
mvn test         # Run unit tests
mvn package      # Create WAR file
mvn install      # Install to local repository
mvn deploy       # Deploy to remote server
```

### Common Maven Commands

```bash
# Full build
mvn clean install

# Skip tests
mvn clean install -DskipTests

# Compile only
mvn compile

# View dependency tree
mvn dependency:tree

# Check for dependency updates
mvn versions:display-dependency-updates
```

## Configuration Files

### Key Configuration Locations

1. **Database**: `src/main/java/com/objectdetection/util/DatabaseConnection.java`
2. **Web Config**: `src/main/webapp/WEB-INF/web.xml`
3. **Properties**: `src/main/resources/application.properties`
4. **Maven**: `pom.xml`

## Database Backup

```bash
# Create backup
mysqldump -u root -p objectdetection > backup.sql

# Restore backup
mysql -u root -p objectdetection < backup.sql
```

## Useful Links

- [Apache Tomcat Documentation](https://tomcat.apache.org/tomcat-7.0-doc/)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [Maven Documentation](https://maven.apache.org/guides/)
- [Java Servlet Documentation](https://docs.oracle.com/javaee/7/tutorial/servlets.html)
- [JSP Documentation](https://docs.oracle.com/javaee/7/tutorial/jsps.html)

## Next Steps

1. Customize YOLO integration (currently uses mock detection)
2. Implement user authentication
3. Add advanced image processing features
4. Deploy to production server

---

For additional help, refer to README.md or check Tomcat logs in `$CATALINA_HOME/logs/`
