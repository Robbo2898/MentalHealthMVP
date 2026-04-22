# MentalHealthMVP - Privacy-Focused Mental Health Companion

**MentalHealthMVP** is a calm, secure, and supportive mobile application designed to help users track their moods, reflect on daily experiences, and receive AI-driven guidance. Developed as part of a university dissertation project, the application focuses on **Privacy by Design**, **Responsible AI**, and **Modern UX/UI principles**.

---

## 🌟 Key Features

### 🛡️ Privacy & Security
- **Local-Only Storage**: Utilises a Room database to ensure sensitive personal reflections remain on the user’s device.
- **Biometric Authentication**: Hardware-level security using fingerprint or facial recognition via the Android Biometric API.
- **PIN Protection**: Secondary 4-digit PIN for secure access.

---

### 🧠 Intelligent Support (AI Support Coach)
- **Context-Aware Feedback**: Analyses user input using keyword-based heuristics to provide targeted wellness suggestions.
- **Memory Logic**: Recalls previous positive reflections (“Past Wins”) to support users during low-mood periods.
- **Crisis Intervention**: Detects high-risk language and prioritises immediate access to professional support resources.

---

### 📊 Insights & Reflection
- **Mood Tracking**: Simple and intuitive mood input using a slider-based system.
- **Daily Reflection**: Dedicated inputs for “Little Wins” ✨ and “Cloudy Moments” ☁️.
- **Visual Analytics**: Custom animated line charts using cubic Bézier curves to display weekly mood trends.

---

### 🎨 Calm UI/UX
- **Glassmorphism Design**: Semi-transparent interface elements layered over calming background imagery.
- **Smooth Animations**: Subtle transitions and tactile feedback (e.g., `bounceClick`) to enhance user interaction.

---

## 🛠️ Technical Stack
- **Language**: Kotlin  
- **UI Framework**: Jetpack Compose (Declarative UI)  
- **Architecture**: MVVM (Model-View-ViewModel)  
- **Database**: Room Persistence Library  
- **Hardware Integration**: Android Biometric API  
- **State Management**: Coroutines & StateFlow  

---

## ⚖️ Ethical Considerations
- **AI Transparency**: Clear indication that responses are AI-generated.  
- **Crisis Support Integration**: Direct links to trusted services (e.g., Samaritans, NHS).  
- **Data Privacy**: All user data is stored locally, ensuring full user control.

---

## 🚀 How to Run
1. Clone this repository  
2. Open the project in **Android Studio (Ladybug or newer)**  
3. Use a device/emulator with **PIN and biometric authentication enabled**  
4. Build and run the `: app` module  

---

*Developed as part of a university dissertation project.*
