Setup & Execution

-Clone the Repository

-Open Project:

Run Katalon Studio

Click Open Project and select the folder where you cloned this repo.

-Run via Test Suite:

Go to Test Explorer > Test Suites folder.

Open regression_login_page

Ensure Execution information is from Test Cases/TC_Regression_Login_Page

Click the Run button and select Chrome

--------------------------------------------------------------------------------

To ensure the reviewer understands the architecture:

Test Case: The core logic resides in Test Cases/TC_Regression_Login_Page.

Test Data: It pulls scenarios (Positive, Negative, and Edge Cases) directly from the Data File located at Data Files/SauceDemo/Test Data

Execution: Running the Test Suite will automatically iterate through all 16+ scenarios defined in the Data File.
