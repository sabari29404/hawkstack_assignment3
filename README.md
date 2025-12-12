# hawkstack_assignment3


---

# **Learning Platform API – Spring Boot Project**

A simple learning platform backend built using **Spring Boot**, where users can:

* Enroll in courses
* View lessons (only after enrolling)
* Mark lessons as completed (idempotent)
* Track course progress
* Rate courses (only once per user)

This project is designed for **Spring Boot beginners** and demonstrates REST API design, entity relationships, and business rules.

---

## **Features**

### **1. Enrollment**

* API: `POST /courses/{courseId}/enroll?userId=1`
* User can enroll **only once** per course.
* Duplicate enroll attempts do nothing.

---

### **2. Lesson Access**

* API: `GET /courses/{courseId}/lessons?userId=1`
* Only enrolled users can access lessons.
* Non-enrolled users get **403 Forbidden**.

---

### **3. Lesson Completion (Idempotent)**

* API: `POST /courses/{courseId}/lessons/{lessonId}/complete?userId=1`
* If the lesson is already completed → no duplicate entry.

---

### **4. Course Progress**

* API:
  `GET /users/{userId}/courses/{courseId}/progress`
* Returns:

  * total lessons
  * completed lessons
  * percentage progress

---

### **5. Course Rating**

* API: `POST /courses/{courseId}/rating?userId=1`
* Only enrolled users can rate courses.
* Only one rating per user per course.

---

## **Project Structure**

```
src/main/java/com/example/learningplatform/
│
├── controller/
│     ├── CourseController.java
│     ├── LessonController.java
│
├── service/
│     ├── CourseService.java
│     ├── LessonService.java
│     ├── EnrollmentService.java
│
├── repository/
│     ├── CourseRepository.java
│     ├── LessonRepository.java
│     ├── UserRepository.java
│     ├── EnrollmentRepository.java
│     ├── LessonCompletionRepository.java
│     ├── RatingRepository.java
│
├── entity/
│     ├── User.java
│     ├── Course.java
│     ├── Lesson.java
│     ├── Enrollment.java
│     ├── LessonCompletion.java
│     ├── Rating.java
│
└── LearningPlatformApplication.java
```

---

## **Database Design**

### **User**

| Field | Type   |
| ----- | ------ |
| id    | PK     |
| name  | String |
| email | String |

### **Course**

| Field       | Type   |
| ----------- | ------ |
| id          | PK     |
| title       | String |
| description | String |

### **Lesson**

| Field        | Type   |
| ------------ | ------ |
| id           | PK     |
| course_id    | FK     |
| title        | String |
| content      | String |
| lesson_order | int    |

### **Enrollment**

| Field                      | Type |
| -------------------------- | ---- |
| id                         | PK   |
| user_id                    | FK   |
| course_id                  | FK   |
| unique(user_id, course_id) |      |

### **LessonCompletion**

| Field                      | Type      |
| -------------------------- | --------- |
| id                         | PK        |
| user_id                    | FK        |
| lesson_id                  | FK        |
| completed_at               | Timestamp |
| unique(user_id, lesson_id) |           |

### **Rating**

| Field                      | Type      |
| -------------------------- | --------- |
| id                         | PK        |
| user_id                    | FK        |
| course_id                  | FK        |
| rating                     | int (1–5) |
| comment                    | String    |
| unique(user_id, course_id) |           |

---

## **API Endpoints**

### **1. Enroll User**

```
POST /courses/{courseId}/enroll?userId=1
Response: 200 OK or "Already Enrolled"
```

---

### **2. Get Lessons**

```
GET /courses/{courseId}/lessons?userId=1
403 Forbidden → if not enrolled
```

---

### **3. Complete Lesson (Idempotent)**

```
POST /courses/{courseId}/lessons/{lessonId}/complete?userId=1
```

---

### **4. Get Course Progress**

```
GET /users/{userId}/courses/{courseId}/progress
```

---

### **5. Rate Course**

```
POST /courses/{courseId}/rating?userId=1
Body:
{
  "rating": 5,
  "comment": "Great course!"
}
```

---

## ▶️ **How to Run**

### **1. Clone**

```
git clone https://github.com/your-repo/learning-platform.git
cd learning-platform
```

### **2. Configure Database (MySQL example)**

`application.properties`

```
spring.datasource.url=jdbc:mysql://localhost:3306/learningdb
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
```

### **3. Run Application**

```
mvn spring-boot:run
```

---

## **Sample Test Flow**

### **Step 1: Enroll User**

```
POST /courses/1/enroll?userId=10
```

### **Step 2: Get Lessons**

```
GET /courses/1/lessons?userId=10
```

### **Step 3: Complete a Lesson**

```
POST /courses/1/lessons/3/complete?userId=10
```

### **Step 4: Get Progress**

```
GET /users/10/courses/1/progress
```

### **Step 5: Rate Course**

```
POST /courses/1/rating?userId=10
{
  "rating": 4
}
```

---

## ⭐ **Technologies Used**

* Java 17
* Spring Boot
* Spring Data JPA
* MySQL
* Hibernate
* REST API Architecture

---

