# Health AI Logo Design

## Overview

The Health AI app logo is a modern, professional design that combines medical and artificial
intelligence themes to represent the app's purpose as an offline medical diagnosis assistant.

## Design Elements

### 🎨 Color Palette

| Color | Hex Code | Usage |
|-------|----------|-------|
| **Primary Blue** | `#4A90E2` | Background gradient (start) |
| **Medium Blue** | `#2C7FB8` | Background gradient (middle) |
| **Dark Blue** | `#1E6BA3` | Background gradient (end) |
| **Accent Green** | `#4ADE80` | Pulse line & AI circuit nodes |
| **White** | `#FFFFFF` | Heart shape & medical cross |

### 🖼️ Visual Components

#### 1. **Heart Symbol** (White)

- Represents health, care, and the medical focus of the app
- Filled white heart with subtle stroke for definition
- Centered as the main focal point

#### 2. **Pulse/Heartbeat Line** (Green)

- Dynamic ECG-style pulse line running through the heart
- Bright green color (`#4ADE80`) for vitality and health monitoring
- Creates movement and energy in the design

#### 3. **AI Circuit Nodes** (Green)

- Four circular nodes positioned around the heart
- Connected to the heart with circuit-style lines
- Represents artificial intelligence and digital technology
- Symbolizes the "smart" diagnosis engine

#### 4. **Medical Cross** (White)

- Plus symbol positioned above the heart
- Traditional medical symbol
- Reinforces the healthcare context

#### 5. **Gradient Background** (Blue)

- Professional medical blue gradient
- Diagonal gradient from top-left to bottom-right
- Creates depth and modern aesthetic
- Blue colors inspire trust and reliability

## Symbolism

The logo design conveys multiple meanings:

- **❤️ Heart + Circuit Nodes**: Combines healthcare with AI technology
- **💚 Green Pulse Line**: Active monitoring and health vitality
- **➕ Medical Cross**: Professional medical assistance
- **🔵 Blue Background**: Trust, reliability, and professionalism
- **⚡ Circuit Connection**: Smart, AI-powered diagnosis

## Technical Specifications

- **Format**: Android Vector Drawable (XML)
- **Size**: 108dp × 108dp (adaptive icon format)
- **Foreground**: Heart, pulse, circuits, medical cross
- **Background**: Blue gradient
- **Safe Area**: Icon elements within safe zone for various device shapes

## File Locations

```
app/src/main/res/
├── drawable/
│   ├── ic_launcher_foreground.xml    # Logo foreground layer
│   └── ic_launcher_background.xml    # Logo background layer
├── mipmap-anydpi-v26/
│   ├── ic_launcher.xml               # Adaptive icon configuration
│   └── ic_launcher_round.xml         # Round variant configuration
└── values/
    └── colors.xml                     # Brand color definitions
```

## Brand Colors Reference

These colors are defined in `colors.xml` and can be used throughout the app:

```xml
<color name="health_ai_blue">#FF4A90E2</color>
<color name="health_ai_blue_dark">#FF2C7FB8</color>
<color name="health_ai_blue_darker">#FF1E6BA3</color>
<color name="health_ai_green">#FF4ADE80</color>
<color name="health_ai_green_light">#FF6EE7A3</color>
```

## Usage Guidelines

### ✅ Do's

- Use the logo consistently across all app touchpoints
- Maintain the color scheme for brand recognition
- Keep adequate spacing around the logo
- Use on appropriate backgrounds (the gradient provides the background)

### ❌ Don'ts

- Don't alter the colors or proportions
- Don't add additional elements to the logo
- Don't use the logo on busy backgrounds
- Don't separate the heart from the pulse line

## Adaptive Icon Behavior

The logo is designed as an adaptive icon, which means:

- **On Android 8.0+**: The foreground and background layers will be separated, allowing for
  animations and visual effects
- **Different Shapes**: The icon automatically adapts to circular, rounded square, or squircle
  shapes based on device manufacturer
- **Safe Zone**: All critical elements (heart, pulse) are within the safe zone that won't be clipped

## Design Philosophy

The Health AI logo embodies:

1. **Medical Professionalism**: Traditional healthcare symbols
2. **Modern Technology**: AI and digital elements
3. **Approachability**: Friendly colors and smooth shapes
4. **Trust**: Professional blue color palette
5. **Innovation**: Fusion of healthcare and artificial intelligence

---

**Created for**: Health AI - Offline Medical Diagnosis Assistant  
**Last Updated**: 2024  
**Version**: 1.0
