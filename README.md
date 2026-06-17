# SmartBudgetSA2

SmartBudget is an Android budgeting application developed as part of an academic assignment.  
The app allows users to track their expenses, manage categories, set budget goals, and analyse spending patterns using a simple and user-friendly interface.

---

## 🚀 Features

### 🔐 User Authentication
- Users can sign up and log in using a username and password
- Data is stored locally (offline support)

### 📂 Category Management
- Create and manage expense categories (e.g., Food, Transport, Bills)
- Preloaded default categories for quick setup

### 💸 Expense Tracking
- Add expenses with:
  - Date
  - Start and End Time
  - Description
  - Category
  - Amount
  - Optional photo (receipt support 📷)

### 📊 View Expenses
- Filter expenses using a selected date range
- View detailed expense list with category and amount
- View attached photos for each expense

### 📈 Category Totals
- View total spending per category within a selected period
- Visual representation using progress indicators

### 🎯 Budget Goals
- Set minimum and maximum monthly spending goals
- Helps users manage spending habits

### 📷 Photo Viewer
- View uploaded expense images in full screen

### 📱 Offline Functionality
- Works completely offline
- Uses Room Database (SQLite) for local data storage

---

## 🛠️ Technologies Used

- **Kotlin** (Android Development)
- **Android Studio**
- **Room Database (SQLite)**
- **RecyclerView**
- **Material Design Components**
- **Coroutines (for background tasks)**

---

## Unique Feature: Intelligent Expenditure Indicator
-- Feature Overview
- The Intelligent Expenditure Indicator is a tailored budgeting tool designed exclusively for SmartBudget SA. It offers users an immediate visual depiction of their spending patterns by juxtaposing their current expenditures with their monthly budget objectives.

- This feature autonomously computes the proportion of the user's budget that has been utilized and presents the outcome through a progress bar along with expenditure status indicators. As users log their expenses, the Intelligent Expenditure Indicator refreshes in real-time to mirror their financial standing.


## Operational Capabilities

## The Intelligent Expenditure Indicator executes the following functions:
- Fetches the user's monthly budget target from the database.
- Computes the total expenses logged for the ongoing month.
- Assesses the percentage of the budget that has been consumed.
-	Illustrates a progress bar indicating budget utilization.
- Offers visual feedback via expenditure status notifications.
## Expenditure Status Categories

| Budget Utilization | Status                |
| ------------------ | --------------------- |
| 0% – 50%          | 🟢 Excellent Spending |
| 51% – 80%         | 🟡 Moderate Spending  |
| 81% – 100%        | 🟠 High Spending      |
| Exceeding 100%     | 🔴 Budget Exceeded    |

## Justification
- This feature was developed to assist users in making well-informed financial choices prior to surpassing their budgetary constraints. In contrast to conventional expense tracking, the Intelligent Expenditure Indicator delivers prompt feedback on spending patterns, fostering proactive financial management and encouraging healthier budgeting practices.

- The feature serves as a financial alert system by notifying users when they near or surpass their spending thresholds, aiding them in adhering to their monthly budget targets.

## Advantages
- Enhances financial consciousness.
- Promotes prudent spending behaviors.
- Facilitates real-time budget oversight.
- Provides users with distinct visual feedback.
- Aids in averting overspending.
- Enriches the overall budgeting experience.

## The Smart Spend Indicator was developed utilizing:
- Room Database for the preservation of expenses and budget objectives.
- Kotlin Coroutines for executing calculations in the background.
- ProgressBar components to visually represent budget tracking.
- TextView components for conveying messages regarding spending status.
- Dynamic calculations that consider the current monthly spending and the maximum budget goals.
This feature distinguishes SmartBudget SA by enhancing the fundamental capabilities of the budgeting application, surpassing the basic project specifications. 

## Unique Feature: Offline Data Storage and Export
- SmartBudget SA incorporates an Offline Data Storage and Export feature that allows users to handle their financial data without the necessity of internet connectivity. The application utilizes the Room Database library to securely store expenses, categories, and budget objectives directly on the user's device.

- Moreover, users have the capability to export their financial records into a CSV file for purposes of backup or external analysis. The generated file is stored locally on the device and can be shared or transferred as required.

- This feature draws inspiration from the Money Manager application and was developed to mitigate privacy issues while enhancing usability in regions with limited or unstable internet access. By ensuring that all essential functionalities remain operational offline, SmartBudget SA delivers a dependable and user-friendly budgeting solution.
