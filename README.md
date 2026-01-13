## AI-Powered Research & Summarization Assistant

AI-driven productivity tool consisting of a **Java Spring Boot** backend and a **Chrome Extension** frontend. It leverages Google’s Gemini AI to transform how users digest complex web content, specifically optimized for research-heavy tasks like property analysis.

This project demonstrates a full-stack implementation of elegant, practical code and a cloud-ready mindset, aligning with modern software engineering standards.

---

### 🚀 Key Features

- **Intelligent Summarization:** Automatically distills long-form articles into high-impact bullet points.
- **Contextual Side Panel:** Utilizes the Chrome Side Panel API for a persistent research experience that follows the user across tabs.
- **Secure Backend Orchestration:** A Spring Boot service that manages LLM prompts, handles API rate limiting, and processes data securely.
- **Persistent Knowledge Base:** An integrated note-taking system that saves user insights locally for later review.
- **AWS-Ready Architecture:** Designed with scalability in mind, with potential deployment via AWS App Runner.

---

### 🛠️ Tech Stack

#### Backend
- **Java 21** & **Spring Boot 3.x**
- **Spring AI / Google Gemini API:** For LLM integration and prompt engineering.
- **RESTful APIs:** Clean, modular endpoints for frontend-backend communication.
- **Maven:** Build automation and dependency management.

#### Frontend (Browser Extension)
- **JavaScript:** Core logic for DOM manipulation and API fetching.
- **Chrome Manifest V3:** Utilizing the latest security and performance standards for extensions.
- **HTML5/CSS3:** Modern UI designed for a "beautifully simple" user experience.

---

### 🏗️ Architecture Highlight

- **The "Service-Controller" Pattern:** The Spring Boot backend uses a clean separation of concerns. The Controller handles incoming REST requests, while the Service layer manages the logic for communicating with the Gemini AI.
- **Asynchronous Communication:** The extension uses asynchronous Fetch calls to ensure the browser UI remains responsive while the AI processes the summary.

---

### 🏁 Installation & Setup

#### 1. Backend Setup
1. Clone this repository.
2. Create an `application.properties` file in `src/main/resources`.
3. Add your Gemini API Key: `google.gemini.api.key=YOUR_API_KEY_HERE`
4. Run the application: `./mvnw spring-boot:run`

#### 2. Extension Setup
1. Open Chrome and go to `chrome://extensions/`.
2. Turn on **Developer Mode** (top right).
3. Click **Load Unpacked** and select the `extension` folder from this repo.

---

### 🎥 Live Demo
https://drive.google.com/file/d/167tWsy-D9_HmxbOL_Y-_g2_qA_yJ8xFE/view?usp=sharing


