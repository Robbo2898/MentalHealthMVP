# MentalHealthMVP - Privacy-Focused Mental Health Companion

**MentalHealthMVP** is a calm, secure, and compassionate mobile application designed to help users track their moods, reflect on their daily experiences, and receive AI-driven support. Built as a dissertation project, it focuses on **Privacy by Design**, **Responsible AI**, and **Modern UX/UI**.

## 🌟 Key Features

### 🛡️ Privacy & Security
- **Local-Only Storage**: Utilizes a local Room Database. Sensitive personal reflections never leave the user's device.
- **Biometric Unlock**: Integrated hardware-level security (Fingerprint/Face ID) via the Android Biometric API.
- **PIN Protection**: Secondary 4-digit PIN for device-level security.

### 🧠 Intelligent Support (AI Support Coach)
- **Context-Aware Feedback**: Analyzes user notes using keyword heuristics to provide specific grounding exercises and wellness advice.
- **Memory Logic**: The AI remembers "Past Wins" (positive reflections) and reminds users of them during low-mood entries to encourage resilience.
- **Crisis Intervention**: High-priority detection of high-risk phrases, providing immediate redirection to professional resources.

### 📊 Insights & Reflection
- **Mood Tracking**: Simple, tactile slider-based mood check-ins.
- **Daily Reflection**: Dedicated space for "Little Wins" ✨ and "Cloudy Moments" ☁️.
- **Visual Analytics**: Custom-built, animated cubic Bézier line charts visualizing weekly mood trends.

### 🎨 Calm UI/UX
- **Glassmorphism Aesthetic**: Semi-transparent "frosted glass" cards over high-quality, soothing backgrounds.
- **Fluid Animations**: Custom screen transitions and tactile button feedback (`bounceClick`).

## 🛠️ Technical Stack
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose (100% Declarative UI)
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room Persistence Library
- **Hardware Integration**: Android Biometric API
- **Navigation**: Compose Navigation with Custom Transitions

## ⚖️ Ethical Considerations
- **AI Disclaimer**: Transparent labeling of AI-generated content.
- **Responsible Redirection**: Immediate links to emergency services (Samaritans, NHS, etc.) upon detection of crisis language.
- **Data Sovereignty**: Complete user control over personal data stored locally.

## 🚀 How to Run
1. Clone this repository.
2. Open the project in **Android Studio (Ladybug or newer)**.
3. Ensure you have a device or emulator with a **PIN and Fingerprint** enrolled for the best experience.
4. Build and run the `:app` module.

---
*Created as part of a University Dissertation Project.*
