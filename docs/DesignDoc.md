---
geometry: margin=1in
---
# PROJECT Design Documentation

## Team Information

* Team name: TEAMNAME
* Team members
  * Benson Zhou
  * Anthony Jayson
  * Boya Li
  * Jimmy Li

## Executive Summary

> Our team has decided to create an application to help animals in need, where the name is U-Fund Animal Shelter. Users are referred to as helpers and they have the option to help our cause by choosing to purchase various needs. To make it as user-friendly as possible, there are search options to search for a specific need and a Q&A Dashboard that will allow users to post questions that can be answered by our knowledgeable staff. Moreover, since this application is pertains to ecommerce, there will be a basket feature that saves even upon
> logout that allows users to add needs to and checkout whenever they are ready. There is also a leaderboard feature that allows users to see the current top contributors, who are users who have contributed the most amount of money towards the cause. This acts as an incentive for users to compete with other users, while contributing towards a good cause.

### Purpose

Sprint 2 & 4: Our project will be focused on helping animals at an Animal Shelter, where needs required by the shelter are displayed for helpers so that they can hopefully be purchased. The most important user groups are the admin and helpers. Goals for the admin would be to create, add, delete, update, and view the needs in the cupboard. Along with that, they would answer any questions on the Q&A forum posted by any helpers. Goals for the helpers would be the ability to view and search for needs, posts questions on the Q&A forum, add/remove needs from their basket, and ultimately checkout the needs from their basket.

### Glossary and Acronyms

| Term | Definition  |
| ---- | ----------- |
| SPA  | Single Page |
| Q&A  | Questions and Answers |

## Requirements

> This section describes the features of the application.

### Definition of MVP

Our Minimum Viable Product for Sprint 2 is basically the foundation of system. It implements the essentials features we need to start the program which includes basic user interactions and functions. To start off, we build a login page that allows users to login with their credentials. From this, the system determines if the account is linked to a helper or admin role. Based on the role, the user will have permission to different functions and responsibilities. In addition, we created a basket feature that allows helpers to add or remove needs for efficient access to important needs. Lastly, the angular part of the program allows us to create a user web interface, providing a smooth experience for users. The website will include all the features and overall will make the application easier to use.

Sprint 4: Our Minimum Viable Product generally revolves around two key "groups" with a login and persistence to keep everything updated. Our first "group" (which is only one account) is the admin, who's job is to manage the cupboard, update its inventory, and respond to messages on the Q&A forum. The second "group" consists of helpers, whose goal is to shop for needs that our shelter has and fund them by checking their basket out. The helpers can also ask questions of the admin in the forum. All of this functionality is underneath our webpage and UI, which allows the user to easily perform all of these functions in an easy-to-understand way.

### MVP Features

* General MVP Features:

  * System Login: As a user (either helper or admin), I want to be able to log into my account given I have the right username and password. If the username does not exist, a new helper account should be created.
  * Data Persistence: Our program properly saves and loads all the data needed for our website. This includes our user baskets, cupboard, users, and questions for our Q&A.
* Admin MVP Features:

  * Manage Cupboard: As an admin, I want to be able to perform various actions with the cupboard to adjust the data stored.
    * Create a New Need: As an admin, I want to submit a request to create a new need (name, cost, quantity) so that it is added to the cupboard.
    * Update a Need: As an admin, I want to submit a request to update a current need so that the need's attributes are different (permitting the need exists in the cupboard).
    * Delete a Need: As an admin, I want to submit a request to delete an existing need so that it is no longer in the cupboard.
    * Get Entire Cupboard: As an admin, I want to submit a request to get all the needs in the cupboard so that I can view and/or edit them.
* Helper MVP Features:

  * Manage Basket: As a helper, I want to be able to perform various actions with my basket.
    * Add a Need to Basket: As a helper, I want to submit a request to add a specified quantity of a single need to the basket so that I can check out with it later.
    * Remove a Need from Basket: As a helper, I want to submit a request to remove the full quantity of a single need from the basket so that the need is no longer in my basket.
    * View All Available Needs: As a helper, I want to submit a request to get all the needs in the cupboard so that I can view them and/or add them to my basket.
    * View Basket: As a helper, I want to submit a request to view my basket so that I can confirm the items in it before checkout.
    * Checkout Needs: As a helper, I want to submit a request to checkout the needs in the basket so that they are fully purchased and removed from my basket.

### Enhancements

Top Contributor Leaderboard: Our first 10% feature is a leaderboard tab on our website. This leaderboard displays the account usernames and contribution amounts of the helper accounts that have donated the most to the organization. This feature is designed to help promote donating to the organization, as then your username will go up on the leaderboard for all other users to see.

Questions and Answers Forum: Our second 10% feature is a Q&A tab on our website. This Q&A is a form of communication between the admin and the helper accounts to answer any questions. The helper accounts are allowed to post a new question, delete a question that they wrote previously, and view a list of all other questions. As an admin, you can view a list of the questions, answer a question and post that response, or delete an answer to a question they had previously answered.

## Application Domain

> This section describes the application domain.

![Domain Model](image/DesignDoc/domain-model.png)

Sprint 2 Domain Analysis: The application includes admin, helper, login, cupboard, need, and basket as part of the domain. The program initially starts at the login stage where users enter in credentials and are given the role as admin or helper. Admin have more control over the system and manages the cupboard by adding or removing any items they see fit. Helpers are the ones that directly interact with the needs. They can view all the needs or search for a specific one while also being able to add or remove needs in the basket. The cupboard is the inventory of all the needs while basket only stores a few temperory needs that more currently being prioritized over others.

Sprint 4 Domain Analysis: The final application includes admin, helpers, login, cupboard, needs, baskets, checkout, persistence, leaderboard, and Q&A in its domain. The program initally starts at the login stage where users enter their account information to access their account. Admin have control over the cupboard, which stores all of the needs. They can add, update, and remove needs as they see fit. Helpers are able to view needs, add/remove them from their basket, and checkout. The checkout process updates the quantity of each need in the cupboard, updates the total contributions of the user (for the leaderboard), and then empties their cart. All users are able to view the leaderboard and the Q&A forum. Admin are able to answer questions from the forum, and helpers are able to post new questions for the admin. Finally, the persistence makes sure that the cupboard, baskets, user data, and Q&A forum are all saved properly.

## Architecture and Design

> This section describes the application architecture.

### Summary

The following Tiers/Layers model shows a high-level view of the webapp's architecture.
**NOTE**: detailed diagrams are required in later sections of this document.

![The Tiers & Layers of the Architecture](architecture-tiers-and-layers.png)

The web application, is built using the Model–View–ViewModel (MVVM) architecture pattern.

The Model stores the application data objects including any functionality to provide persistance.

The View is the client-side SPA built with Angular utilizing HTML, CSS and TypeScript. The ViewModel provides RESTful APIs to the client (View) as well as any logic required to manipulate the data objects from the Model.

Both the ViewModel and Model are built using Java and Spring Framework. Details of the components within these tiers are supplied below.

### Overview of User Interface

> This section describes the web interface flow; this is how the user views and interacts with the web application.

> Sprint 2: As soon as the application's UI is opened, the user is presented to a login page where they are prompted to enter their username. After they are authenticated, they are given the role helper or admin and are redirected to a dashboard based on their role. The login page's mockups will include a text box for username as well as a login button to submit their info. When a admin logins, they will have two tabs on their navigation bar. One tab is the dashboard with a list of all the needs in the cupboard. The second tab is where the admin can access the cupboard, allowing needs to be added, removed, or edited. When a helper logins, they will also have two tabs on their navigation bar. The first tab is also a dashboard with a list of all the needs but they are able to search for a specific need. The second tab is for editing the basket by adding or removing any need. For each dashboard, each need will be in a clickable box that when clicked, will redirect the user to another page containing the info of that specific need. Searching the need will involve a search box and results will be displayed in a list below. Adding a need will have text boxes for the information and an add button to display the new item.

Sprint 4 Architecture: The website starts at the login page for the website, which will allow you to either log in as an admin, helper, or additionally make a new helper account if that username does not exist currently.

![U-Fund Login Page](image/DesignDoc/u-fund-login-page.png)

From the admin homepage, they have the ability to see a list of all the needs in the cupboard and search for a need using the search bar.

![Admin Dashboard Page](image/DesignDoc/admin-dashboard-page.png)

The admin can also directly access the cupboard from a tab on the navigation bar, which allows them to add a new need, remove a current need, or select a need to update it's attributes.

![Admin Update Need Page](image/DesignDoc/admin-update-need-page.png)

Upon loging in as a helper, the user will be presented with a similar dashboard as the admin, but this dashboard also allows the user to add a quantity of that need to their basket.

![Helper Dashboard Page](image/DesignDoc/helper-dashboard-page.png)

The helper can select a need as well to view its details similar to how the admin can, except without the ability to edit attributes.

![Helper Need Details Page](image/DesignDoc/helper-need-detail-page.png)

The helper can also view their basket using the basket tab, which further allows them to remove a need from their basket and proceed to the checkout page.

![Helper Basket Page](image/DesignDoc/helper-basket-page.png)

After clicking the proceed to checkout button, the helper will see a final dashboard of their basket, the total cost of the contributions, and a button to checkout. The checkout funtion updates the quantity of each need in the cupboard, adds the total contribution to that helpers running total for the leaderboard, and clears the user's basket.

![Helper Checkout Page](image/DesignDoc/helper-checkout-page.png)

Finally, upon logging out, the user is taken back to the login page.

### View Tier

> _**[Sprint 4]** Provide a summary of the View Tier UI of your architecture.
> Describe the types of components in the tier and describe their
> responsibilities.  This should be a narrative description, i.e. it has
> a flow or "story line" that the reader can follow._

The View Tier UI of our project is the angular portion in the frontend. With a combination of typescript, HTML, and CSS, we were able to portray the design of our website and call necessary information from our backend through HTTP requests. We have various components showing different parts/features of our application with the necessary security to ensure that helpers only have access to helper related pages, and admin only has access to admin related pages. Some components we have are the leaderboard, dashboard, and login component. These components are specific to a feature and allows for eeasy readability and organization.

> _**[Sprint 4]** You must  provide at least **2 sequence diagrams** as is relevant to a particular aspects
> of the design that you are describing.  (**For example**, in a shopping experience application you might create a
> sequence diagram of a customer searching for an item and adding to their cart.)
> As these can span multiple tiers, be sure to include an relevant HTTP requests from the client-side to the server-side
> to help illustrate the end-to-end flow._
>
> ![1745199438486](image/DesignDoc/1745199438486.png)
>
> ![1745199319622](image/DesignDoc/1745199319622.png)

> _**[Sprint 4]** To adequately show your system, you will need to present the **class diagrams** where relevant in your design. Some additional tips:_
>
> * _Class diagrams only apply to the **ViewModel** and **Model** Tier_
> * _A single class diagram of the entire system will not be effective. You may start with one, but will be need to break it down into smaller sections to account for requirements of each of the Tier static models below._
> * _Correct labeling of relationships with proper notation for the relationship type, multiplicities, and navigation information will be important._
> * _Include other details such as attributes and method signatures that you think are needed to support the level of detail in your discussion._

### ViewModel Tier

The class supporting this tier is CupboardController.java and its job is to utilize the implemented methods in CupboardFileDAO and send an appropriate HTTP response. It essentially is the connection to the view tier with the model tier.
While the view tier is not implemented yet, the class is also mainly responsible for returning HTTPstatus codes and checking whether user request's are valid, or have conflict, or have errors.

> _**[Sprint 4]** Provide a summary of this tier of your architecture. This
> section will follow the same instructions that are given for the View
> Tier above._

This tier acts as the middleground between our View tier and model tier. There are several controller classes that allow the frontend to access methods and backend logic from the multitude of DAO files. To do this, the controller classes receive HTTP calls that the frontend calls, handles them by calling the backend, and provides an according response back to the frontend. 

> _At appropriate places as part of this narrative provide **one** or more updated and **properly labeled**
> static models (UML class diagrams) with some details such as associations (connections) between classes, and critical attributes and methods. (**Be sure** to revisit the Static **UML Review Sheet** to ensure your class diagrams are using correct format and syntax.)_

![Replace with your ViewModel Tier class diagram 1, etc.](image\DesignDoc\ViewModel-diagram.png)

### Model Tier

The Model Tier consists of classes that define the program's core data structures and logic. They act as the foundation of the application's data handling. The Need class represents an essential item that is required with attributes: id, name, quantity, and cost.
They provide getter and setter methods for modifying and retrieving need-related data. The cupboard class represents a storage unit that holds various Need items. Additionally, the CupboardDao and CupboardFileDAO classes facilitate the abstraction and implementation of the methods for the basic functions required for Sprint 1.

> As of sprint 2, the main classes included in the program are BasketController, CupboardController, UserController, Need, User, BasketDAO, BasketFileDAO, CupboardDAO, CupboardFileDAO, UserDAO, and UserFileDAO. The BasketController is responsibile for managing the Basket functionality within the application. It processes requests related to adding, removing, and viewing items in the basket, enabling Helpers to manage needs effectively. The CupboardController handles operations related to the Cupboard class. It manages user requests to interact with the cupboard, such as viewing, adding, or removing needs. The UserController is responsible for managing user authentication and role assignment. It handles requests related to logging in users and assigning roles to users based on their credentials. The Need class represents items that need to be managed within the system. It includes attributes such as id, name, quantity, and cost and provides getter and setter methods for accessing and modifying these attributes. The User class represents a user of the application, with attributes like username and role. The DAO classes are responsible for storing, retrieving, updating, and deleting of their corresponding data. The FileDAO classes are responsible for the persistence part of the application using a file system.

> As for sprint 3, the main classes added into the program are LeaderboardController, LeaderboardDAO, LeaderboardFileDAO, Question, QnADAO, QnAFileDAO, and QnAController. The LeaderboardController is responsible for managing the Leaderboard functionality within the application. It processes the request to obtain the top contributors, which are the helpers that purchase the most Needs, allowing the top contributors to be displayed in the frontend Leaderboard page. The QnAController handles operations related to the Question class. It manages Helper requests to post questions to the Q&A page, and manages Admin requests to answer questions posted by helpers along with deleting them. The Question class represents questions that are asked by the Helper along with answers from Admins to them, which is represented by attributes called question and answer. The QnADAO and QnAFileDAO classes are responsible for the persistence aspect of the application system related to questions and answers, where all the methods required to post and answer questions are implemented. The LeaderboardDAO and LeaderboardFileDAO classes are responsible for the persistence aspect of the application system related to the leaderboard, where all the methods for obtaining the top contributors are implemented.

> _At appropriate places as part of this narrative provide **one** or more updated and **properly labeled**
> static models (UML class diagrams) with some details such as associations (connections) between classes, and critical attributes and methods. (**Be sure** to revisit the Static **UML Review Sheet** to ensure your class diagrams are using correct format and syntax.)_

![Replace with your Model Tier class diagram 1, etc.](image\DesignDoc\Model-diagram.png)

## OO Design Principles

> **[Sprint 2, 3 & 4]** Will eventually address upto **4 key OO Principles** in your final design. Follow guidance in augmenting those completed in previous Sprints as indicated to you by instructor. Be sure to include any diagrams (or clearly refer to ones elsewhere in your Tier sections above) to support your claims.

The 4 key OO principles that we have applied are Encapsulation, Single Responsibility, Controller, and Dependency Inversion. The explaination for our claims was similar for the following question, so the response to the next question essentially answers both this and the next question.

> _**[Sprint 3 & 4]** OO Design Principles should span across **all tiers.**_

The OO Design Principles have been applied across all tiers.

Encapsulation: This was achieved as demonstrated in our model classes, such as Need, UserLogin, and Question. These classes encapsulate their respective attributes, such as id, name, quantity, and cost for Need and provides getter and setter methods to access and modify these attributes. This prevents direct access to the attributes and ensures that the data is modified in a controlled manner. As a result, this allows for secure data and methods.

Single Responsibility: Throughout our Sprints, all the classes we created have a single responsibility, which allowed things to be easily understood and maintained. Our various features had their own Controller, DAO, and if needed, model classes. For instance, instead of having one massive class for Cupboard to handle all the user requests and managing all the Needs, such as adding, deleting, and search for Needs, we had four seperate files. They were CupboardController, Need, CupboardDAO, and CupboardFileDAO. The CupboardController handles all the user requests for the front-end, the Need represents a need entity with all of its attributes, CupboardDAO is the interface for CupboardFileDAO, and CupboardFileDAO implements all the features to create, add, delete, update, and search Needs, and more for the back-end. Our other features also follow this principle.

Controller: Since we want a class to have the responsibility to receive and coordinate a system operation, we had various Controller classes corresponding to their respective features. For instance, we had BasketController for the basket feature, CupboardController for the cupboard feature, UserController for the user login feature, and QnAController for the Q&A feature. The Controller classes are responsible for handling user requests and invoking the respective methods to either fulfill the request or display the error that results.

Dependency Inversion: Our group met this principle by utilizing various interfaces, which are the DAO files, such as CupboardDAO.java, BasketDAO.java, and UserDAO.java. These files hold all the methods to be implemented in their respective FileDAO.java classes, leading all the other files to depend on the abstraction instead of concrete implementations. This allows for flexibility and scalability because by decoupling modules, changes to one module do not require changes to other modules.

## Static Code Analysis/Future Design Improvements

> _**[Sprint 4]** With the results from the Static Code Analysis exercise,
> **Identify 3-4** areas within your code that have been flagged by the Static Code
> Analysis Tool (SonarQube) and provide your analysis and recommendations.
> Include any relevant screenshot(s) with each area._

Three areas that have been flagged by the Static Code Analysis Tool was the: mockito tests, unnecessary imports, variable renaming, and redundant code conditions.
Mockito tests and unnecessary imports were already fixed by this point, so there are only photos for variable renaming and redundant code conditions. 
Based on the static code analysis tool, I realized our program had a lot of unnecessary lines of code that needed to be cleaned through and a lot of open visibility. To combat this, I removed many public access modifiers to ensure our tests were in "package-private."

![Variable Renaming](image\DesignDoc\variable-renaming.png)
![Redundant Code Conditions](image\DesignDoc\redundant-code.png)


> _**[Sprint 4]** Discuss **future** refactoring and other design improvements your team would explore if the team had additional time._

If we had additional time, we would look to add more pictures and refreshing UI to make our website more appealing. Plus, we would clear out more issues that SonarQube has brought up to ensure our program's code quality is high and secure.

## Testing

> _This section will provide information about the testing performed
> and the results of the testing._

### Acceptance Testing

As of sprint 2, there are currently 3 user stories. One for user, one for helper, and one for admin. User has 2 acceptance criteria tests. Both helper and admin have 6 acceptance criteria tests. All the acceptance criterias have been tested and passed with no issues.

Sprint 4: All user stories have passed all acceptance criteria tests, except there is an issue with the leaderboard testing. However, leaderboard does work as intended in the build.

### Unit Testing and Code Coverage

> _**[Sprint 4]** Discuss your unit testing strategy. Report on the code coverage
> achieved from unit testing of the code base. Discuss the team's
> coverage targets, why you selected those values, and how well your
> code coverage met your targets._

We test method by method and ensure that we test every condition that a method has. We aimed to achieve at least 85% coverage for every architecture tier since it ensures that MAJORITY of our code is tested and works as planned. Our code coverage reached well above 85% and most reaching past 90%.

> _**[Sprint 2, 3 & 4]** **Include images of your code coverage report.** If there are any anomalies, discuss
> those._

Sprint 2:
![Sprint 2 Unit Testing](image/DesignDoc/sprint-2-unit-testing.png)

Sprint 3:
![Sprint 3 Unit Testing Pg. 1](image/DesignDoc/sprint-3-test-results-pg1.png)
![Sprint 3 Unit Testing Pg. 2](image/DesignDoc/sprint-3-test-results-pg2.png)

![Sprint 4 Unit Testing](image\DesignDoc\Sprint-4-Code-Coverage.png)

## Ongoing Rationale

- (2025/02/13): Sprint 1 Created the Cupboard branch, where we created the controller, mode, and persistence files for Cupboard
- (2025/02/14): Sprint 1 Created the Need.java file and implemented its methods
- (2025/02/17): Sprint 1 Finished implementing the various methods and connecting the files with each other
- (2025/02/18): Sprint 1 Debugged the demo file for recording the demo video
- (2025/02/19): Sprint 1 Filmed the demo video and ensured everything works as expected
- (2025/02/26): Sprint 2 Finished implementing the test cases for NeedTest
- (2025/03/02): Sprint 2 Finished implementing the test cases for CupboardControllerTest
- (2025/03/03): Sprint 2 Finished implementing the test cases for CupboardFileDAOTest
- (2025/03/17): Sprint 2 Created the Basket branch
- (2025/03/17): Sprint 2 Created the Login branch, where we we created the controller, mode, and persistence files for Login
- (2025/03/17): Sprint 2 Created and implemented the basics of the angular ui branch, which would be used for the front end part of our project
- (2025/03/18): Sprint 2 Login and Log out features function properly
- (2025/03/18): Sprint 2 Helper and Admin roles were initialized and split
- (2025/03/19): Sprint 2 Finalized files for basket branch and login_feature branches
- (2025/03/19): Sprint 2 Finished the initial Test files for the login_feature branch
- (2025/03/19): Sprint 2 Finialized both front and back-end for the features required for Sprint 2
- (2025/03/19): Sprint 2 Demo for Sprint 2 was recorded
- (2025/03/20): Sprint 2 Finished implementing the Test files for basket
- (2025/04/03): Sprint 3 Checkout feature on the checkout branch is fully implemented
- (2025/04/04): Sprint 3 Leaderboard branch created and initial files implemented for backend
- (2025/04/06): Sprint 3 User persistence completed
- (2025/04/06): Sprint 3 QNA branch created
- (2025/04/06): Sprint 3 Leaderboard frontend fully implemented
- (2025/04/07): Sprint 3 QNA branch fully implemented both frontend and backend
- (2025/04/07): Sprint 3 Checkout feature fully implemented and works
- (2025/04/07): Sprint 3 QNA test files fully implemented
- (2025/04/07): Sprint 3 Various bugs fixed
- (2025/04/07): Sprint 3 Leaderboard test files fully implemented
- (2025/04/07): Sprint 3 QNA Branch
- (2025/04/07): Sprint 3 Demo video recorded
  (2025/04/18): Sprint 4 More UI added to the pages for updating needs
  (2025/04/19): Sprint 4 Presentation started
  (2025/04/21): Sprint 4 Presentation Complete
