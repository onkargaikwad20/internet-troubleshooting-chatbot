# Troubleshooting Chatbot

## Project Overview
This project is a rule-based chatbot designed to assist users in troubleshooting common internet connectivity issues.  
The chatbot interacts with users step-by-step and provides solutions based on their responses.

---

## Objective
- Guide users through a structured troubleshooting process  
- Provide quick solutions for internet-related problems  
- Handle unexpected or incorrect user inputs effectively  

---

## Scenario Selected
**Guiding a customer through a simple technical troubleshooting process**

The chatbot helps users identify and resolve issues related to:
- Wi-Fi connectivity  
- Router status  
- Network problems  
- ISP-related issues  

---

## Conversation Flow (Decision Tree)
            Start
              ↓
            Wi-Fi Connected?
              ↓
            Router ON?
              ↓
            Restart Router
              ↓
            Internet Working?
              ↓
            Advanced Steps (Cables / Devices / ISP)
              ↓
            Resolved / Escalated


---

## Technical Implementation

### Technologies Used
- Java  
- Scanner (Command-Line Interface)  
- Conditional Statements (if-else)  
- Loops (for continuous interaction)  

### Key Implementation Details
- Modular methods for each troubleshooting step  
- Loop-based chatbot for continuous interaction  
- Input validation using reusable methods  

---

## Features
- Step-by-step troubleshooting guidance  
- Decision-based conversation flow  
- Multiple paths for different issues  
- Strong error handling  
- User-friendly interaction  

---

## Error Handling

The chatbot handles unexpected inputs using validation and re-prompts.

### 🔹 Example 1: Invalid Input

User: maybe
Bot: ❌ Invalid input. Please type 'yes' or 'no'.


### 🔹 Example 2: Incorrect Command

User: ok
Bot: ❌ Invalid input. Type 'done' or 'skip'.


---

## Sample Conversations

### Case 1: Issue Resolved

Bot: Are you connected to Wi-Fi?
User: yes
Bot: Is router ON?
User: yes
Bot: Restart router
User: done
Bot: Internet working?
User: yes
Bot:  Issue resolved successfully!


---

### Case 2: Issue Not Resolved

Bot: Internet working?
User: no
Bot: Have you checked cables?
User: yes
Bot: Are other devices working?
User: no
Bot: Issue might be with ISP
Bot: Connecting to support...


---

## Challenges Faced
- Designing a logical and simple conversation flow  
- Handling unexpected user inputs  
- Ensuring smooth user interaction  

---

##  Future Improvements
- GUI-based chatbot (Java Swing / Web UI)  
- Natural Language Processing (NLP)  
- Integration with real-time APIs  
- Voice-based chatbot  

---

## ▶How to Run

### Using Command Line:
```bash
javac TroubleshootingChatbot.java
java TroubleshootingChatbot
Using IDE:
Open project in  Eclipse
Run TroubleshootingChatbot.java

## Screenshots

###  Successful Execution
![Success](screenshots/successful_flow.png)

###  Wi-Fi Not Connected
![WiFi Issue](screenshots/wifi_not_connected.png)

### Invalid Input Handling
![Invalid Input](screenshots/invalid_input.png)

###  Wrong Command Handling
![Wrong Command](screenshots/wrong_command.png)