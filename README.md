# Note-Taking Application

## Project Overview
An Android note-taking application built with Jetpack Compose and Firebase Realtime Database. Users can create, read, update, and delete notes with color customization and Google authentication.

## Features Implemented

### 1. User Interface Components
- **Floating Action Button (FAB):** Located at the bottom-right of the home screen for creating new notes
- **Grid View:** Displays notes in a 2-column grid layout on the home screen
- **Detail Screen:** Shows the complete note content with title and description
- **Create/Edit Screen:** Unified interface for adding and updating notes
- **Bottom Sheet Dialog:** Appears on long-press of a note item with Edit, Delete, and Cancel options
- **Alert Dialog:** Confirmation dialog before deleting notes (appears on both home screen and update screen)

### 2. CRUD Operations with Firebase
- **Create:** Users can add new notes with title, description, and color selection
- **Read:** Notes are fetched from Firebase Realtime Database and displayed in real-time
- **Update:** Users can edit existing note title, description, and color
- **Delete:** Notes can be removed with confirmation dialog
- All operations use Firebase Realtime Database with real-time listeners

### 3. Color Assignment
- 6 predefined colors available: White, Red, Orange, Yellow, Green, Blue
- Users select color during note creation/editing
- Selected color is displayed with a border indicator
- Note cards and detail screen background reflect the selected color

### 4. Field Validation
- Title field: Cannot be empty, displays "Title cannot be empty" via Snackbar
- Description field: Cannot be empty, displays "Description cannot be empty" via Snackbar
- Validation occurs when user attempts to save a note

### 5. Text Length Limitations
- **Title:** Maximum 20 characters (enforced in input field)
- **Description:** Maximum 120 characters (enforced in input field)
- Grid view displays truncated text with ellipsis for overflow

### 6. OAuth2 Google Authentication
- Users must sign in with Google to access the application
- Firebase Authentication handles the OAuth2 flow
- User profile information (name, email, photo) is displayed on the profile screen
- Sign-out functionality available

## Technical Implementation

### Architecture
- **Pattern:** MVVM (Model-View-ViewModel)
- **Dependency Injection:** Hilt
- **UI Framework:** Jetpack Compose
- **Navigation:** Compose Navigation with type-safe arguments
- **State Management:** StateFlow and Compose State

### Project Structure
```
app/src/main/java/com/team/noteappcompose/
├── data/
│   ├── model/
│   │   ├── Note.kt          # Note data class
│   │   └── User.kt          # User data class
│   └── repo/
│       ├── NoteRepo.kt      # Repository interface
│       └── NoteRepoRealImpl.kt  # Firebase implementation
├── di/
│   └── AppModule.kt         # Hilt dependency injection module
├── service/
│   └── AuthService.kt       # Google authentication service
├── ui/
│   ├── home/
│   │   ├── HomeScreen.kt    # Grid view with notes
│   │   └── HomeViewModel.kt
│   ├── detail/
│   │   ├── DetailScreen.kt  # Note detail view
│   │   └── DetailViewModel.kt
│   ├── manageNote/
│   │   ├── AddNoteScreen.kt
│   │   ├── AddNoteViewModel.kt
│   │   ├── UpdateNoteScreen.kt
│   │   ├── UpdateNoteViewModel.kt
│   │   ├── BaseManageNote.kt  # Shared UI for add/edit
│   │   └── BaseManageNoteViewModel.kt
│   ├── profile/
│   │   ├── ProfileScreen.kt
│   │   └── ProfileViewModel.kt
│   ├── login/
│   │   ├── LoginScreen.kt
│   │   └── LoginViewModel.kt
│   ├── splash/
│   │   ├── SplashScreen.kt
│   │   └── SplashViewModel.kt
│   ├── navigation/
│   │   ├── AppNav.kt        # Navigation setup
│   │   └── Screen.kt        # Route definitions
│   ├── theme/               # Material Design theme
│   └── utils/
│       └── Utils.kt         # Helper functions
└── MainActivity.kt
```

### Key Files and Functions

#### NoteRepoRealImpl.kt
- `getAllNotesFlow()`: Returns Flow of notes with real-time updates from Firebase
- `getNoteById()`: Fetches a single note by ID
- `addNote()`: Creates a new note in Firebase
- `update()`: Updates existing note fields
- `delete()`: Removes note from Firebase

#### AuthService.kt
- `signIn()`: Handles Google OAuth2 flow using Credential Manager
- `signOut()`: Signs out current user
- `getCurrentUser()`: Returns current authenticated user

#### HomeViewModel.kt
- `getNotes()`: Collects real-time note updates from repository
- `deleteNote()`: Deletes note with error handling

#### BaseManageNote.kt
- Shared composable for add/edit screens
- Handles text input with character limits
- Displays color picker with selection state
- Supports custom button layouts (for update screen with delete button)

#### Utils.kt
- `setRefresh()`: Signals screen to refresh data
- `refreshlistener()`: Listens for refresh signals
- `LoadingManager`: Global loading state manager
- `SnackbarController`: Centralized snackbar event handling
- `FullScreenLoader`: Full-screen loading overlay dialog

### Navigation Flow
1. **Splash Screen** → Checks authentication → Login or Home
2. **Login Screen** → Google sign-in → Home
3. **Home Screen** → Grid of notes with FAB
   - Tap note → Detail Screen
   - Long-press note → Bottom Sheet (Edit/Delete/Cancel)
   - FAB → Add Note Screen
4. **Detail Screen** → Shows note content
   - Edit button → Update Screen
5. **Add Note Screen** → Create new note → Back to Home
6. **Update Screen** → Edit note → Back to Detail → Back to Home
   - Delete button → Confirmation → Back to Home

### Empty State Handling
- Home screen displays "No notes yet" message when no notes exist
- Detail screen shows loading indicator while fetching note data
- If note is deleted while on detail screen, user is automatically redirected to home

### Data Flow
1. User performs action (add/edit/delete)
2. ViewModel validates input
3. Repository communicates with Firebase
4. Firebase returns success/error
5. ViewModel updates UI state or shows error via Snackbar
6. Navigation occurs on success

### Firebase Configuration
- **Database:** Firebase Realtime Database
- **Path:** `/notes/{noteId}`
- **Authentication:** Firebase Authentication with Google provider
- Configuration file: `google-services.json`

## Dependencies
- Jetpack Compose: UI framework
- Hilt: Dependency injection
- Firebase Realtime Database: Data storage
- Firebase Authentication: User authentication
- Credential Manager: Google sign-in
- Compose Navigation: Screen navigation
- Kotlin Serialization: Type-safe navigation arguments
- Coil: Image loading (for user profile pictures)

## Build and Run
1. Open project in Android Studio
2. Ensure `google-services.json` is present in the `app/` directory
3. Sync Gradle files
4. Run on emulator or physical device (API 28+)


## Notes
- The application requires an active internet connection for Firebase operations
- Google sign-in requires proper OAuth2 configuration in Firebase Console
- The drawer navigation provides access to Home and Profile screens
- Loading states are managed globally to prevent UI blocking
- The app uses Material Design 3 components for consistent UI
