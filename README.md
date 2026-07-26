# ⬇️ Smart Download Manager

A Java Swing–based desktop application for downloading files over HTTP with real-time progress tracking, speed calculation, and full control over active downloads (pause, resume, cancel).

## ✨ Features

- 🖥️ **Clean GUI** – Simple, intuitive desktop interface built with Java Swing
- ⚡ **Multithreaded Downloads** – Handles network operations on separate threads to keep the UI responsive
- 📊 **Real-Time Progress Tracking** – Live progress bar with download speed calculation
- ⏯️ **Pause / Resume / Cancel** – Full control over active downloads at any time
- 📡 **HTTP Protocol Support** – Reliable file downloading over HTTP

## 🛠️ Tech Stack

**Language:** Java  
**GUI Framework:** Java Swing  
**Concurrency:** Multithreading  
**Networking:** HTTP Protocol, I/O Streams  
**Version Control:** Git

## 📂 Project Structure

```
Smart-Download-Manager-Project-/
└── SmartDownloadManager/
    └── SmartDownloadManager/    # Java source files, GUI classes, download logic
```

## ⚙️ Installation & Setup

```bash
# Clone the repository
git clone https://github.com/Rayyan-Wamiq/Smart-Download-Manager-Project-.git

# Navigate to the project
cd SmartDownloadManager/SmartDownloadManager

# Compile the project
javac *.java

# Run the application
java Main
```

> Note: Update the class name in the run command if your entry point file has a different name.

## 🚀 How It Works

1. User enters a file URL in the GUI
2. A new thread is spawned to handle the HTTP download without freezing the interface
3. Download progress, speed, and status are updated in real time on the UI
4. User can pause, resume, or cancel the download at any point via file state management logic

## 📌 Future Improvements

- Add support for multiple simultaneous downloads (download queue)
- Add HTTPS/SSL support
- Save download history and resume incomplete downloads after app restart

## Contact
   Feel free to reach out for collaboration!

## 👤 Author

**Rayyan Wamiq**  
[GitHub](https://github.com/Rayyan-Wamiq) | [LinkedIn](https://www.linkedin.com/in/rayyan-wamiq-880244415)
