# GitHub Search Android App

## Overview
This Android app lets users *search GitHub repositories*.  
It uses *MVVM architecture* with *Retrofit* for network calls and *Room Database* for caching search results.  
The app handles *loading, success, and error states* efficiently using LiveData.

---

## Features
- Search GitHub repositories by keyword  
- Display repository name, description, stars, owner name, and avatar  
- Cache results in Room Database for offline use  
- Smooth UI updates using LiveData and coroutines  

---

## Architecture
- *MVVM + Repository Pattern*  
- *ViewModel* → Handles UI logic and data state  
- *Repository* → Single source of truth for API and Database  
- *Room Database* → Stores search results for offline support  
- *Retrofit API* → Fetches repositories from GitHub  

---

## Libraries Used
- Retrofit + Gson → Network & JSON parsing  
- OkHttp Logging → Debug API calls  
- Room → Local database  
- LiveData & ViewModel → MVVM pattern  
- Kotlin Coroutines → Background threads  


1. *Clone the repo*
```bash
git clone <repo-url>
