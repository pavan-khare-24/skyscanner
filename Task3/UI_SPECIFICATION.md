# Flightscry UI Specification

Visual and technical specifications for the Flightscry flight itinerary interface.

## 📐 Layout Overview

```
┌─────────────────────────────────────────┐
│                                         │
│  ┌───────────────────────────────────┐  │ ← Flight Info Card
│  │ Flight Information                │  │
│  │                                   │  │
│  │ BA 117                            │  │
│  │ British Airways • Economy         │  │
│  └───────────────────────────────────┘  │
│                                         │
│  ┌───────────────────────────────────┐  │ ← Departure Card
│  │ Departure                         │  │
│  │                                   │  │
│  │ LHR              10:30            │  │
│  │ London Heathrow  Feb 14, 2026     │  │
│  │ ─────────────────────────────────  │  │
│  │ Terminal         5                │  │
│  │ Gate             B42              │  │
│  └───────────────────────────────────┘  │
│                                         │
│  ┌───────────────────────────────────┐  │ ← Arrival Card
│  │ Arrival                           │  │
│  │                                   │  │
│  │ JFK              13:15            │  │
│  │ New York JFK     Feb 14, 2026     │  │
│  │ ─────────────────────────────────  │  │
│  │ Duration         7h 45m           │  │
│  │ Terminal         7                │  │
│  └───────────────────────────────────┘  │
│                                         │
└─────────────────────────────────────────┘
```

## 🎨 Design Specifications

### Color Palette

Based on Skyscanner's brand guidelines:

```
Primary Colors:
├── Skyscanner Blue:    #0770E3  (Primary action color)
├── Dark Blue:          #05203C  (Headings, emphasis)
└── Orange:             #FF9400  (Secondary actions)

Neutral Colors:
├── Background:         #F1F2F8  (Page background)
├── Card Background:    #FFFFFF  (Card surface)
├── Border/Divider:     #E0E1E8  (Subtle lines)
├── Text Primary:       #05203C  (Main text)
└── Text Secondary:     #68697F  (Supporting text)

Shadows:
└── Card Elevation:     rgba(0,0,0,0.08)
```

### Typography Scale

Using Backpack's typography system:

```
Heading 1 (bpkTextHeading1):
├── Font Size:     32sp
├── Line Height:   40sp
├── Font Weight:   Bold (700)
└── Usage:         Airport codes (LHR, JFK)

Heading 2 (bpkTextHeading2):
├── Font Size:     24sp
├── Line Height:   32sp
├── Font Weight:   Bold (700)
└── Usage:         Times (10:30, 13:15), Flight number

Heading 3 (bpkTextHeading3):
├── Font Size:     20sp
├── Line Height:   28sp
├── Font Weight:   Bold (700)
└── Usage:         Section headers (Departure, Arrival)

Body Default (bpkTextBodyDefault):
├── Font Size:     16sp
├── Line Height:   24sp
├── Font Weight:   Regular (400)
└── Usage:         Supporting text, labels
```

### Spacing System

Consistent spacing using 4dp base unit:

```
Card Spacing:
├── Margin (sides):        16dp
├── Margin (top/bottom):   16dp (between cards)
├── Padding (internal):    16dp
└── Card Elevation:        4dp

Element Spacing:
├── Section gap:           12dp
├── Text gap (small):      4dp
├── Text gap (medium):     8dp
└── Divider margins:       12dp (top/bottom)

Corner Radius:
└── Large corners:         12dp
```

## 📱 Component Breakdown

### 1. Flight Information Card

**Purpose:** Display flight number and airline information

**Specifications:**
```xml
Width:         match_parent (with 16dp margins)
Height:        wrap_content
Elevation:     4dp
Corner Style:  large (12dp radius)
Padding:       16dp
```

**Contents:**
- Header: "Flight Information" (Heading 3)
- Flight number: "BA 117" (Heading 2, #05203C)
- Airline info: "British Airways • Economy" (Body, #68697F)

**Layout:**
```
┌─────────────────────────────┐
│ [16dp padding]              │
│                             │
│ Flight Information          │ ← Heading 3
│ [8dp gap]                   │
│ BA 117                      │ ← Heading 2
│ [4dp gap]                   │
│ British Airways • Economy   │ ← Body
│                             │
│ [16dp padding]              │
└─────────────────────────────┘
```

### 2. Departure Card

**Purpose:** Show departure airport, time, and gate information

**Specifications:**
```xml
Width:         match_parent (with 16dp margins)
Height:        wrap_content
Elevation:     4dp
Corner Style:  large
Padding:       16dp
```

**Contents:**
- Header: "Departure" (Heading 3)
- Two-column layout:
  - Left: Airport code + city name
  - Right: Time + date
- Divider line (1dp, #E0E1E8)
- Terminal and Gate information

**Layout:**
```
┌─────────────────────────────┐
│ Departure                   │ ← Heading 3
│ [12dp gap]                  │
│                             │
│ LHR          10:30          │ ← Heading 1 | Heading 2
│ London       Feb 14, 2026   │ ← Body | Body
│ Heathrow                    │
│                             │
│ ───────────────────────────  │ ← Divider (1dp)
│ [12dp gap]                  │
│                             │
│ Terminal  ·············  5  │ ← Body | Body
│ [8dp gap]                   │
│ Gate      ·············  B42│
│                             │
└─────────────────────────────┘
```

### 3. Arrival Card

**Purpose:** Show arrival airport, time, and duration

**Specifications:**
```xml
Width:         match_parent (with 16dp margins)
Height:        wrap_content
Elevation:     4dp
Corner Style:  large
Padding:       16dp
```

**Contents:**
- Header: "Arrival" (Heading 3)
- Two-column layout (same as Departure)
- Divider line
- Duration and Terminal information

**Layout:**
```
┌─────────────────────────────┐
│ Arrival                     │ ← Heading 3
│ [12dp gap]                  │
│                             │
│ JFK          13:15          │ ← Heading 1 | Heading 2
│ New York JFK Feb 14, 2026   │ ← Body | Body
│                             │
│ ───────────────────────────  │ ← Divider (1dp)
│ [12dp gap]                  │
│                             │
│ Duration  ··········  7h 45m│ ← Body | Body
│ [8dp gap]                   │
│ Terminal  ·············  7  │
│                             │
└─────────────────────────────┘
```

## 🔧 Implementation Details

### XML Structure

```xml
<ConstraintLayout>                        <!-- Root container -->
  <BpkCardView id="flightInfoCard">      <!-- Card 1 -->
    <LinearLayout vertical>
      <BpkText style="heading3"/>         <!-- Section header -->
      <BpkText style="heading2"/>         <!-- Flight number -->
      <BpkText style="body"/>             <!-- Airline -->
    </LinearLayout>
  </BpkCardView>
  
  <BpkCardView id="departureCard">       <!-- Card 2 -->
    <LinearLayout vertical>
      <BpkText style="heading3"/>         <!-- "Departure" -->
      <LinearLayout horizontal>           <!-- Two columns -->
        <LinearLayout vertical>           <!-- Left column -->
          <BpkText style="heading1"/>     <!-- Airport code -->
          <BpkText style="body"/>         <!-- City name -->
        </LinearLayout>
        <LinearLayout vertical>           <!-- Right column -->
          <BpkText style="heading2"/>     <!-- Time -->
          <BpkText style="body"/>         <!-- Date -->
        </LinearLayout>
      </LinearLayout>
      <View/>                             <!-- Divider line -->
      <LinearLayout horizontal>           <!-- Terminal row -->
        <BpkText style="body"/>           <!-- Label -->
        <BpkText style="body"/>           <!-- Value -->
      </LinearLayout>
      <LinearLayout horizontal>           <!-- Gate row -->
        <BpkText style="body"/>
        <BpkText style="body"/>
      </LinearLayout>
    </LinearLayout>
  </BpkCardView>
  
  <BpkCardView id="arrivalCard">         <!-- Card 3 -->
    <!-- Similar structure to departureCard -->
  </BpkCardView>
</ConstraintLayout>
```

### Constraints Setup

```xml
<!-- Flight Info Card -->
app:layout_constraintTop_toTopOf="parent"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintEnd_toEndOf="parent"
android:layout_marginTop="24dp"

<!-- Departure Card -->
app:layout_constraintTop_toBottomOf="@id/flightInfoCard"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintEnd_toEndOf="parent"
android:layout_marginTop="16dp"

<!-- Arrival Card -->
app:layout_constraintTop_toBottomOf="@id/departureCard"
app:layout_constraintStart_toStartOf="parent"
app:layout_constraintEnd_toEndOf="parent"
android:layout_marginTop="16dp"
```

## 📊 Responsive Behavior

### Screen Sizes

**Phone (Portrait):**
- Cards: Full width with 16dp margins
- Text: All sizes as specified
- Layout: Vertical stack

**Tablet (Portrait/Landscape):**
- Maximum card width: 600dp (centered)
- Same spacing proportions
- Larger touch targets

**Small Screens:**
- Maintain minimum touch target: 48dp
- Text may need to wrap
- Preserve readability

## 🎯 Accessibility

### Text Contrast

All text meets WCAG AA standards:

```
Dark text on white:
├── #05203C on #FFFFFF → 11.87:1 (AAA)
└── #68697F on #FFFFFF → 5.83:1  (AA)

Content must be readable:
├── Minimum font size: 16sp (body text)
├── Minimum touch target: 48dp x 48dp
└── Clear visual hierarchy
```

### Touch Targets

Ensure all interactive elements meet minimum size:
- Minimum: 48dp x 48dp
- Recommended: 56dp x 56dp (Material Design)

### Screen Reader Support

```xml
<!-- Add content descriptions -->
android:contentDescription="Flight BA 117, British Airways Economy"
android:contentDescription="Departure from London Heathrow at 10:30"
android:contentDescription="Arrival at New York JFK at 13:15"
```

## 🌟 Visual Polish

### Shadows and Depth

```
Card Elevation (4dp):
├── Shadow Y offset:  2dp
├── Shadow blur:      4dp
└── Shadow color:     rgba(0,0,0,0.08)
```

### Animations (Future)

Potential animations to add:
- Card entry: Fade in + slide up (300ms)
- Touch feedback: Ripple effect
- State changes: Smooth transitions (200ms)

## 📝 Sample Data

```kotlin
// Flight Information
flightNumber = "BA 117"
airline = "British Airways"
travelClass = "Economy"

// Departure
departureAirport = "LHR"
departureCity = "London Heathrow"
departureTime = "10:30"
departureDate = "Feb 14, 2026"
departureTerminal = "5"
departureGate = "B42"

// Arrival
arrivalAirport = "JFK"
arrivalCity = "New York JFK"
arrivalTime = "13:15"
arrivalDate = "Feb 14, 2026"
arrivalTerminal = "7"
flightDuration = "7h 45m"
```

## ✅ Quality Checklist

Before considering the UI complete:

- [ ] All cards have consistent elevation (4dp)
- [ ] Corner radius is large (12dp) on all cards
- [ ] Margins are 16dp on all sides
- [ ] Padding is 16dp inside all cards
- [ ] Text colors match specification
- [ ] Font sizes match Backpack styles
- [ ] Divider lines are 1dp and correct color
- [ ] Airport codes use Heading 1 style
- [ ] Times use Heading 2 style
- [ ] Section headers use Heading 3 style
- [ ] Supporting text uses Body style
- [ ] Layout works in portrait orientation
- [ ] All constraints are properly set
- [ ] No red squiggles in XML
- [ ] App runs without crashes

---

**This specification ensures consistency with Skyscanner's design language and provides a professional, polished user interface for the Flightscry PoC.**
