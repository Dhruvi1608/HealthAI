# Health AI - Offline Medical Diagnosis Assistant

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-green.svg" alt="Platform">
  <img src="https://img.shields.io/badge/Language-Kotlin-blue.svg" alt="Language">
  <img src="https://img.shields.io/badge/UI-Jetpack%20Compose-brightgreen.svg" alt="UI">
  <img src="https://img.shields.io/badge/Status-Complete-success.svg" alt="Status">
</p>

## 🎨 App Logo

The Health AI logo combines medical symbolism with AI technology:

- **Heart Symbol**: Represents health and medical care
- **Pulse Line**: ECG-style heartbeat for vitality monitoring
- **AI Circuit Nodes**: Connected nodes representing artificial intelligence
- **Medical Cross**: Traditional healthcare symbol
- **Blue Gradient Background**: Trust and professionalism

> 📄 For detailed logo specifications, see [LOGO_DESIGN.md](LOGO_DESIGN.md)

## 📱 Overview

**Health AI** is a comprehensive offline Android health assistant application that helps users
understand their symptoms and provides detailed information about various medical conditions. Built
entirely with Jetpack Compose and Kotlin, the app features a sophisticated diagnosis engine that
matches symptoms to possible conditions and offers relevant health recommendations.

### ✨ Key Features

- **🔍 Symptom Checker**: Select from 40+ symptoms to get possible diagnoses
- **📚 Disease Library**: Browse 15+ diseases with comprehensive information
- **💊 Treatment Guidance**: Self-care tips, home remedies, and medication information
- **⚕️ Doctor Recommendations**: Clear guidance on when to seek medical help
- **🏥 Emergency Alerts**: Identify symptoms requiring immediate medical attention
- **📴 Fully Offline**: All features work without internet connection
- **🎨 Modern UI**: Beautiful Material Design 3 interface
- **🔒 Privacy-First**: No data collection, no ads, no registration
- **🔬 Injury Scanner**: Real-time camera analysis for injury detection
- **💬 AI Chatbot**: Context-aware conversations for health questions

## 🏗️ Architecture

The app follows modern Android development best practices:

- **UI Layer**: Jetpack Compose with Material Design 3
- **State Management**: ViewModel with Compose State
- **Navigation**: Navigation Compose
- **Architecture**: MVVM (Model-View-ViewModel)
- **Language**: 100% Kotlin

### Project Structure

```
app/src/main/java/com/healthguard/heathai/
├── data/
│   ├── Disease.kt              # Data models
│   └── MedicalDatabase.kt      # Offline medical database
├── engine/
│   └── DiagnosisEngine.kt      # Symptom matching algorithm
├── viewmodel/
│   └── HealthViewModel.kt      # App state management
├── navigation/
│   └── Screen.kt               # Navigation routes
├── ui/
│   ├── screens/
│   │   ├── HomeScreen.kt
│   │   ├── SymptomCheckerScreen.kt
│   │   ├── DiagnosisResultScreen.kt
│   │   ├── DiseaseDetailScreen.kt
│   │   ├── DiseaseLibraryScreen.kt
│   │   ├── InjuryScannerScreen.kt
│   │   ├── ChatbotScreen.kt
│   │   └── AboutScreen.kt
│   └── theme/
│       └── Theme.kt
└── MainActivity.kt
```

## 📊 Medical Database

The app includes a comprehensive offline medical database:

### Diseases Covered (15+)

**Respiratory**

- Common Cold
- Influenza (Flu)
- Bronchitis
- Allergic Rhinitis (Hay Fever)

**Digestive**

- Gastroenteritis (Stomach Flu)
- Acid Reflux (GERD)

**Cardiovascular**

- Hypertension (High Blood Pressure)

**Infectious**

- COVID-19
- Urinary Tract Infection (UTI)

**Skin**

- Eczema (Atopic Dermatitis)

**Mental Health**

- Anxiety Disorder
- Depression

**Musculoskeletal**

- Lower Back Pain

**Endocrine**

- Type 2 Diabetes

**Neurological**

- Migraine

### Information Provided for Each Disease

- ✅ Detailed description
- ✅ Common symptoms
- ✅ Possible causes
- ✅ Self-care tips
- ✅ Home remedies
- ✅ Possible medications
- ✅ When to see a doctor
- ✅ When to seek immediate help
- ✅ Prevention tips
- ✅ Lifestyle recommendations

## 🎯 Features in Detail

### Symptom Checker

- Search from 40+ symptoms
- Multi-select symptoms
- Real-time search filtering
- Category-based organization
- Visual feedback for selections

### Diagnosis Engine

- Intelligent matching algorithm
- Percentage-based similarity scoring
- Multiple disease suggestions
- Severity indicators
- Matched symptoms display

### Disease Detail View

- Comprehensive information sections
- Color-coded severity levels
- Emergency warnings highlighted
- Organized by category
- Easy-to-read format

### Disease Library

- Searchable disease database
- Category badges
- Severity indicators
- Quick overview cards
- Direct navigation to details

### Injury Scanner

- Real-time camera analysis
- ML-powered detection
- Instant first aid instructions
- Emergency guidance

### AI Chatbot

- Context-aware conversations
- Injury-specific advice
- Natural language processing
- Emergency protocols
- Pain management strategies
- Infection detection warnings

## 🛠️ Technologies Used

- **Kotlin**: 100% Kotlin codebase
- **Jetpack Compose**: Modern declarative UI
- **Material Design 3**: Latest Material Design guidelines
- **Navigation Compose**: Type-safe navigation
- **ViewModel**: Lifecycle-aware state management
- **Kotlin Coroutines**: Asynchronous programming
- **Compose State**: Reactive state management
- **CameraX**: Modern camera API
- **ML Kit Image Labeling**: On-device ML

## 📋 Requirements

- **Minimum SDK**: Android 7.0 (API 24)
- **Target SDK**: Android 14 (API 36)
- **Compile SDK**: Android 14 (API 36)
- **Language**: Kotlin 2.0.21
- **Build System**: Gradle with Kotlin DSL

## 🚀 Getting Started

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or newer
- JDK 11 or higher
- Android SDK 36

### Building the Project

1. Clone the repository

```bash
git clone https://github.com/yourusername/HealthAI.git
cd HealthAI
```

2. Open the project in Android Studio

3. Sync Gradle files

```
File -> Sync Project with Gradle Files
```

4. Run the app

```
Run -> Run 'app'
```

Or use Gradle:

```bash
./gradlew assembleDebug
```

### Installation

The app can be installed on any Android device running API 24+:

1. Build the APK
2. Transfer to device
3. Enable "Install from Unknown Sources" if needed
4. Install and enjoy!

## 📖 How to Use

### Checking Symptoms

1. Launch the app and tap **"Symptom Checker"**
2. Search or browse through available symptoms
3. Select all symptoms you're experiencing
4. Tap the **"Diagnose"** button
5. Review matched diseases and their match percentages
6. Tap any disease to view detailed information

### Browsing Disease Library

1. From the home screen, tap **"Disease Library"**
2. Browse all available diseases
3. Use the search bar to find specific conditions
4. Tap any disease to view full details

### Scanning Injuries

1. Launch the app and tap **"Injury Scanner"**
2. Grant camera permission
3. Capture an image of the injury
4. Review the AI-powered analysis and first aid instructions

### Chatting with the AI

1. Launch the app and tap **"Chatbot"**
2. Ask a health-related question
3. Review the AI-powered response
4. Continue the conversation as needed

## ⚠️ Medical Disclaimer

**IMPORTANT**: This application is designed for **informational and educational purposes only**. It
is **NOT** a substitute for professional medical advice, diagnosis, or treatment.

- Always seek the advice of your physician or qualified health provider
- Never disregard professional medical advice
- Never delay seeking medical care because of app information
- Call emergency services immediately if you have a medical emergency

## 🔒 Privacy & Security

Health AI is built with privacy as a core principle:

- ✅ **100% Offline**: No internet connection required
- ✅ **No Data Collection**: We don't collect any user data
- ✅ **No Registration**: No accounts or personal information needed
- ✅ **No Analytics**: We don't track your usage
- ✅ **No Ads**: Completely ad-free experience
- ✅ **Local Processing**: All diagnoses performed on your device

## 🤝 Contributing

Contributions are welcome! If you'd like to add more diseases, improve the diagnosis engine, or
enhance the UI, please feel free to:

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Submit a pull request

### Areas for Contribution

- 🏥 Additional diseases and symptoms
- 🌍 Internationalization (i18n)
- ♿ Accessibility improvements
- 🎨 UI/UX enhancements
- 📝 Documentation improvements
- 🧪 Unit tests
- 🐛 Bug fixes

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👨‍💻 Developer

Built with ❤️ by the Health AI Team

## 🙏 Acknowledgments

- Medical information compiled from reliable health organizations
- Icons from Material Design Icons
- UI inspiration from Material Design 3 guidelines

## 📮 Contact & Support

For questions, feedback, or support:

- 📧 Email: healthai@support.com
- 🐛 Issues: GitHub Issues
- 💬 Discussions: GitHub Discussions

---

**Remember**: This app is a health information tool, not a replacement for professional medical
care. When in doubt, always consult a healthcare professional.

Made with ❤️ for better health awareness
