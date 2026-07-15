# AI-Powered Student Performance Analysis System

An AI-Powered Student Performance Analysis System that uses OCR (Optical Character Recognition) to extract, analyze, and manage student performance data from images or documents.

## Features
- **OCR Integration**: Utilizes Tesseract OCR (Tess4J) and OpenCV for extracting student data from uploaded images.
- **Excel Management**: Supports importing and exporting student records via Apache POI.
- **Secure Access**: Implements Spring Security and JWT-based authentication for secure access.
- **Web Frontend**: A vanilla HTML/CSS/JS responsive dashboard for capturing, processing, and viewing reports.
- **Database**: Uses MySQL for persistent storage of student records and analysis data.

## Project Structure
- `backend/`: Java Spring Boot application (Maven) providing RESTful APIs.
- `frontend/`: Vanilla HTML/CSS/JS web application for the user interface.
- `excel/`: Storage directory for generated or uploaded Excel files.
- `uploads/`: Directory for uploaded images for OCR processing.

## Prerequisites
- **Java**: JDK 21
- **Maven**: 3.6+
- **MySQL**: 8.0+
- **Tesseract OCR**: Needs to be installed on the host machine.
- **OpenCV**: System libraries for computer vision processing.

## Getting Started

### Backend Setup
1. Create a MySQL database (check `backend/src/main/resources/application.properties` for the exact DB name, user, and password).
2. Navigate to the `backend` directory:
   ```bash
   cd backend
   ```
3. Install dependencies and run the Spring Boot application using Maven:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

### Frontend Setup
1. Open the `frontend` directory.
2. The frontend is built with vanilla web technologies. You can serve it using a simple static web server (e.g., Live Server in VSCode, or Python's `python -m http.server`), or simply open `login.html` directly in your web browser.
