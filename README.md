# 🛒 eBay Automation Framework

## 📌 Overview
This project is a scalable test automation framework developed to validate eBay search functionality using modern automation best practices.

The framework covers:
- Search functionality
- Result validation
- Filtering logic
- Reporting using Allure

---

## 🧰 Tech Stack
- Java
- Selenium WebDriver
- TestNG
- Maven
- WebDriverManager
- Allure Reports

---

## 🏗️ Architecture & Design
The framework follows the **Page Object Model (POM)** design pattern to ensure:
- Code reusability
- Maintainability
- Separation of concerns

### Structure:

src/
├── main/java/
│ ├── pages/ → Page classes
│ ├── utils/ → Driver & helpers
│
└── test/
├── java/tests/ → Test classes
└── resources/ → Test data (JSON)


---

## 📁 Test Data Management
All test data is externalized in JSON format:


src/test/resources/testdata.json


This ensures:
- No hardcoded values
- Easy scalability for multiple test scenarios

---

## ▶️ How to Run Tests

### 1. Prerequisites
Make sure the following are installed:
- Java (JDK 11+)
- Maven
- Chrome browser

---

### 2. Execute Tests
```bash
mvn clean test
📊 Reporting (Allure)
Generate & Open Report:
allure serve target/allure-results
Report includes:
Test execution status
Step-by-step logs
Execution time
Failure details
✅ Automated Test Scenario
Navigate to eBay homepage
Validate landing page
Search for product (e.g., "mazda mx-5")
Validate search results
Extract number of results
Apply filter: Transmission → Manual
⚠️ Known Limitations
eBay applies anti-bot protection which may intermittently affect test execution
This is handled using waits and retry strategies
In real-world scenarios, testing would be performed on a staging environment
🎥 Demo

(Attach your video recording link here)

🚀 Future Improvements
Add cross-browser support
Integrate CI/CD (GitHub Actions / Jenkins)
Add parallel execution
Enhance reporting with screenshots on failure
👨‍💻 Author

Ahmed Osama


---

# 💡 Why this is strong

This version shows:

✔ You understand architecture  
✔ You follow best practices  
✔ You handle real-world issues  
✔ You think beyond the task (CI/CD, scalability)  

👉 That’s **senior mindset**, not just execution

---

# 🚀 Final step

After replacing README:

```bash
git add README.md
git commit -m "Enhance README to professional level"
git push