# TaskDesk – Learning Log

## Week 1: Java Fundamentals and OOP

### Day 1: Setup and First Programs

1. [x] Watch (65 min): Section 1, Introduction. Section 2, all four lectures. Section 3: First Java Program & Main Method; Keywords, Variables & Data Types; Type Conversion & Operators.
2. [x] Read: dev.java Your First Steps in Java, then the variables, primitive types and operators pages in Language Basics.
3. [x] Build: Compile and run a Hello World from the terminal with javac and java , then from IntelliJ. Write TypesPlayground.java : one variable of every primitive type, integer versus decimal division, a cast that loses data, and two strings built at runtime compared with == and with .equals()
4. [x] Log: Start a "JavaScript versus Java" table in LEARNING.md with ten differences you met today.
5. [x] Drill: The first two exercises on the Exercism Java track.
6. [x] Done when: Both programs run from the terminal and the IDE, and your repo is pushed.

#### *Notes*
- The source code is taken as input to the java compiler.
- The java compiler(javac) loads, verifies and executes the javacode into bytecode. 
- The bytecode is executed by the JVM (runtime env.)
- JRE = JVM + libraries, JDK = JRE + development tools.
- Java execution starts from main method.
- Statements end with semicolon.
- Different datatypes are **int, float, double, char, boolean** (primitives).
- Keywords are inbuilt which cannot be used as variable names. Few are **class, public, static, void, return, while, if, else, boolean, for**.
- Arithmetic operators are **+,-,*,/,%.**
- Comparison operators are **<,.>,<=,>=, ==, !=.**
- Logical operators are **&&** (AND), **||**(OR), **!**(NOT).
- Comparisons return boolean values only.
- Casting can lose data.

#### *What I Learned*
- Learnt to run Java program in IntelliJ. 
- Connected GitHub to my VSCode and commited the changes to my Learning.md
- To write better readable code.
- Learnt java basics, jvm,jre,jdk differences, how javac works,primitive datatypes, operators.
- Understand Js vs Java.

#### *Challenges / Mistakes*

- Faced a main exception in intelliJ then later made my folder as Java source root and the files in the folder are then made java executable files.

------------------------------------------------------------------------------------------------------------------------------------------

### Day 2: Control flow, Arrays, Methods, Strings

1. [x] Watch (38 min): Section 3: Commenting & User Input; Conditionals & Loops; Arrays, Methods & Strings. Take the Java Fundamentals quiz.
2. [x] Read: The arrays and control-flow pages in dev.java Language Basics.
3. [x] Build: Port five pure helper functions from one of your Node projects into static methods in a Utils class. Then write a console ticket intake: read a title and a priority with Scanner , validate both, print a summary, and loop until the user types quit .
4. [x] Drill: Course exercises "Grade Calculator" and "Array and String Utilities".
5. [x] Done when: Each ported method prints the same result as its Node original.

#### *Notes*

- Switch case is more readable than if-else.
- Non-primitive datatypes are String, Array[].
- Strings are **immutable** (cannot modify) and is also an object of java.lang class.
- Few in-built methods in string are **.trim**("remove surrounding spaces"), **.toUpperCase**("convert into uppercase"), **.toLowerCase**("convert into lowercase"), **.length**("count the characters"), **.contains**("checks if text contains another text"), **.equals**("compares text content").
- Arrays are a container that stores a collection of values of same datatype.
- Arrays are fixed size, homogeneous, allocated in heap memory. Few default values are **null, false, true, 0;**
- Return sends a value back.

#### *What I Learned*

- Learnt about conditional statements - if, else, else-if, switch case and looping statements - for, while.
- Implemented conditional statement logic in courseAccess.java.
- Implemented strings and arrays in watchList.java.
- Successfully passed 4/4 testcases on grade calculator.
- Successfully passed 5/5 testcases on arrays and string utilities.
- **if("aeiou".indexOf(c) >= 0)** -> this statement basically checks if the given string has vowels. (c is char variable).
- Implemented 5 pure helper functions with different operations like capitalization of string using .toUpperCase(), finding greatest of three numbers using if-else condition, finding the factorial of a number using for loop, days of the week using switch-case and sum of digits of a number using while loop. These methods take input from the user, process the data from the methods using calls and returns the result (Utils.java).
- Built a ticket intake system with title, priority as fields and validated both to check if its empty and made priority to accept only "high","low","medium" as values by ignoring the case.
- Learnt that .**equalsIgnoreCase()** works in if-else statements and not in while statements.


#### *Challenges / Mistakes*

-Did comparison checking for counting vowels but it returns string and not boolean so changed it into if("aeiou".indexOf(c)>=0).

------------------------------------------------------------------------------------------------------------------------------------------

### Day 3: Classes, inheritance, packages

1. [x] Watch (67 min): Section 4: Classes, Objects, Constructors, and this Keyword; Inheritance and Method Overriding; super, this vs super, and final Keyword; Java Packages & Access Modifiers.
2. [x] Read: The classes, objects and inheritance pages in dev.java Object-Oriented Programming.
3. [x] Build: Start TaskDesk v0 in package com.taskdesk.model .Write Ticket , User and Comment with private fields, constructors and getters. Add Agent and Customer as subclasses of User . Override toString. In Main , create three users and five tickets and print them.
4. [x] Drill: Course exercises "Build a Student Profile" and Build an Employee Hierarchy".
5. [x] Done when: No field in the model is public, and Main prints readable tickets.

#### *Notes*

- Class is a blueprint that describes what data an object holds and what it can do.
- Object is the instance of the class (created from blueprint).
- Constructors are special method with same name as class - it has no return type, runs when you call 'new' keyword.
- '.this' keyword basically refers to the current object.
- OOPs -> Inheritance lets one class reuse and specialize another class using **"extends"**.
- Rules of overriding in inheritance:
   - Child method name must match parent's method name.
   - Parameters must match for overriding.
   - Same return type.
   - Public parent method cannot become private in child.
   - Static methods are hidden and not overridden.
   - Final methods cannot override.
   - Method Overriding -> Child changes parent method. Method Overloading -> Same class has same method name with different parameters.
   - Dynamic Method Dispatch -> This is a mechanism by which a call to an overridden method is resolved at runtime rather than compile time. 
   - super() keyword is used inside a subclass to directly access fields, variables or members of its immediate parent class. super.method() is used for method calling.
   - final keyword can be on variable, on method and on class. 
   - Access modifier decides who can access what. Types are public, private, no modifier (package private), protected.

#### *What I Learned* 

- BankingApplication.java -> Implementation of access modifier and packages.
- Implemented a student profile to understand classes, constructors, methods and 'this' keyword. 
- Implemented an Employee Hierarchy system using inheritance, constructors, overriding, 'this' and 'super' keywords.
- Implemented com.taskdesk.model with 6 subclasses including main class. Ticket,User,Comment with private fields, constructors and getters, Extended User with Agent and Customer class. Overridden toString() to read the tickets and successfully created three users and printed five tickets.


#### *Challenges / Mistakes*

- Had some difficulties in commiting files to GitHub because of unresolved files, then used AI assistance to figure out the exact problem I need to solve. 

------------------------------------------------------------------------------------------------------------------------------------------

### Day 4: Encapsulation, static, abstraction, lambdas

1. [x] Watch (49 min): Section 4: Encapsulation & Data Hiding; The static Keyword; Abstraction: abstract classes & interfaces; Functional Interfaces & Lambda Expressions.
2. [x] Read: The interfaces pages in dev.java Object-Oriented Programming, then the first lambda tutorial in Generics, Lambda, and Pattern Matching.
3. [x] Build: Enforce status moves inside Ticket , so an illegal move is refused. Add a static id counter. Write a Notifier interface with ConsoleNotifier and EmailNotifier . Define your own TicketFilter functional interface and call a filter method with lambdas for urgent tickets and for one agent's tickets.
4. [x] Drill: Any three of "Bank Account with Encapsulation", "Shapes with Abstraction and Polymorphism","Track Library Members with Static Members", "Build a Notification System" and "Apply Discounts with Lambda Expressions".
5. [x] Done when: Code outside Ticket cannot put a ticket into an illegal status.

#### *Notes*

- Encapsulation is basically data hiding. The methods in the particular class controls how outside code can interact with it.  Eg. Salary is private so encapsulation helps in hiding the data. 
- Getters and Setters are the methods or behavior used in the encapsulation mechanism. 
- Setters should validate and not blindly assign.
- static fields store data shared across all objects of that class and its methods run without needing an object.
- static final Constants are one value for the whole class and cannot be reassigned. 
- static keyword can be called with className.VariableName and it does not need an object to be called. 
- Abstraction lets developers hide unnecessary internal details and expose what is necessary. It also lets different classes share a common way to interact.
- Abstraction can be implemented using Abstract classes and Interfaces. 
- Interface defines what it can do without telling what it will be doing. 
- Abstract class is an incomplete parent class and it can hold shared fields and methods but cannot be instantiated directly.
- Functional Interface is an interface with exactly one abstract method.
- Lambda expression implements the functional interface. 
- L.E implement the single abstract method.

#### *What I Learned* 

- Drilled "Bank Account with Encapsulation", "Shapes with Abstraction and Polymorphism","Track Library Members with Static Members", "Build a Notification System" and "Apply Discounts with Lambda Expressions" (course exercises). Helped me understand the concepts of encapsulation. inheritance, abstraction, abstract class, polymorphism, overriding, overloading, interfaces, static usage and lambda expressions for functional interfaces. 
- I enforced status moves using boolean if-else condition which sets the newStatus to curStatus if the move is legal and updates the time and returns true/false.
- Implemented a dynamic id counter using static in Ticket.java which generates Id automatically with incrementation ( static id).
- Implemented notification interface with Email and Console notification. 
- Built and defined a TicketFilter interface with lambda expression that retrieves URGENT and Agent tickets.

#### *Challenges / Mistakes*

- Faced some exception error because of gap but fixed it with .trim().

------------------------------------------------------------------------------------------------------------------------------------------

### Day 5: Polymorphism, the Object class, finish v0

1. [x] Watch (20 min): Section 4: Java Memory & Object Class; Polymorphism in Java. Take the Object Oriented Programming quiz.
2. [x] Read: Finish dev.java Object-Oriented Programming. Then find the records tutorial under Getting to Know the Language. The course does not cover records, and you use them for every API payload from Week 3.
3. [x] Build: Implement equals and hashCode on Ticket . Add a console menu: create a ticket, list tickets,assign, change status, add a comment, quit. Keep all data in memory. Write a README that says how to run it. Tag v0 .
4. [x] Drill: None. The checkpoint proof task takes this slot.

#### *Notes*

- Every java class inherits from java.lang.Object -> common methods are toString(),equals(), hashCode() and can be used using @Override.
- toString() helps in reading the data. equals() helps to check if two objects are equal and return boolean value. It will also check null value or if this class belongs to any other class it will return false. hashCode() returns the hashcode of an object. 

#### *What I Learned*
 - Learnt about hashCode, equals how to override them.
 - Implemented polymorphism as a example.
 - Completed the object-oriented programming quiz and got 5/5.

#### *Challenges / Mistakes*

- Faced something difficulties in commiting the files and later used commands and pushed it into github.

------------------------------------------------------------------------------------------------------------------------------------------
### Week 1 checkpoint

### Proof task

Model a library. Write an abstract Item with Book and Dvd subclasses and a Borrowable interface. A Member can borrow at most three items. In main , borrow and return items, then print the overdue ones using a lambda filter. It must compile and run.

I can, without looking anything up:

1. [x] Explain what the JDK, the JRE and the JVM each do.
2. [x] Choose between int , long , double , boolean , char and String , and say why == on strings is a bug.
3. [x] Write a class with private fields, a constructor, getters and toString.
4. [x] Explain the difference between an abstract class and an interface, and choose one for a given case.
5. [x] Override a method and explain what super does. Explain static , with one good use and one bad use.
6. [x] Write a lambda for a functional interface I defined.
7. [x] Explain why equals and hashCode are overridden together.

##### Summary 

- JDK - Development and tools, JRE - Runtime environment, JVM - Execution. Basically the JDK has the necessary tools to develop the application meanwhile JRE has runtime and libraries which helps to run the application in runtime environment and lastly JVM is the machine that compiles the source code and executes the javac bytecode.
- == on strings does not necessarily compares the text in them rather the objects are the one which are compared by using .equals().
- A class with private fields, a constructor within a class and assign the variables and use getters to read the data and return it and toString() to read the input into console.
- Abstract class are used when sharing data comes place and interface are used when there is a need for capability or contract. 
- When overriding a parent method super() keyword can be used to call their fields from the constructor. Static is used throughout the class and its member is shared content. A good use is using it in need of shared content like college name. A bad use can be assigning every field with static might be wrong cause student names are different - assigning it as static is wrong.
- lambda expression can be used for functional interface, it has .filter, .forEach and basically it can be defined as: .filter(item-> item.isBorrowed && item.getDueDate.isBefore(LocalDate.now());
- When equals() is true, its hashCode() would be the same also. So both are overridden together. 

#### Reading questions:

1. What does a record give you that a class with getters does not?
  - record(){} gives us getters,setters and constructors meanwhile a class with getters need constructor definition and setters definition separately and it can also helps in overriding the java object class,toString classes.
2. Why can a Java array not grow, and how did you work around it in TaskDesk?
  - Java array is fixed and cannot modify after defining, so using ArrayList<> in Taskdesk helps in dynamic array insertion, modification and deletion. 
3. Name three differences between a TypeScript interface and a Java interface.
  - Java interface allows you to implement its methods in different java classes.
  - Abstract interface is when only one method is present and can be returned using a lambda expression.
  - A java interface can be implemented by many classes.

## Week 2: Modern Java, Maven, JDBC


### Day 1: Exceptions and collections

1. [x] Watch (41 min): Section 5: Exceptions and Try-Catch; Throw, Throws, and Custom Exceptions; Collections: List, Set, Map; Sorting with Comparator.
2. [x] Read: The exceptions pages in dev.java Annotations and Exceptions, then the List, Set and Map pages in Collections and Streams.
3. [x] Build: Replace every array in TaskDesk with a List or a Map . An illegal status move now throws your own InvalidTransitionException , and a missing ticket throws TicketNotFoundException . Sort tickets by priority, then by created time, with a Comparator .
4. [x] Drill: Course exercises "Inventory with Collections and Custom Exceptions", "Validate an Order with Custom Exceptions" and "Sort Products with Comparator".
5. [x] Done when: No array is left in the model or the menu code.

#### Notes

- Exception basically say something went wrong while the program is running i.e runtime failure. 
- try{} -> Code that might fail (risky code), catch{} -> Runs when a matching exception is thrown and it handles the error and prints the message. finally{} -> Runs after try or catch and it always runs.
- Checked exception -> Declare and handle it.
- Unchecked exception -> Happens during runtime. 
- throw -> creates an exception and stop the execution immediately. 
- throws -> might or may throw in case of exception. Typically a warning. 
- Custom exceptions are used to create own exception class (Logically meaningful).
- Collections package -> List : Store ordered collection and allows duplicate values. Set : No order Unique collection and does not allow duplicate values. 
- Types of order in set are HashSet (No order),LinkedHashSet (Keeps insertion order - either ascending or descending), TreeSet(Sorted order).
- Map -> Store elements in key:value pairs. It is one to one relationship. 
- Comparator defines a custom ordering rule for objects or default order inside a class. (eg. top 10 movies by rating)
- Default ordering of comparator is ascending and to make it descending use .reversed().
- List interface methods are add(index,element),get(index),set(index,element),remove(index), indexOf(element),lastIndexOf(element),subList(start index,end index),subList().clear(), addAll(), getFirst(),addFirst(), getLast(), addLast().
- Set methods are SortedSet, NavigableSet -> headSet(toElement),tailSet(fromElement),subSet(),ceiling(element),floor(element),lower(ele),higher(ele),pollFirst(),pollLast().
- To define a navigable set with treeset -> NavigableSet<String> str=new TreeSet<>(Set.of("a","b","c"));
- To create a Map -? Map<Integer,String> map=Map.of(1,"one",2,"two"); but for multiple entries can use -> Map<Integer, String> map=Map.ofEntries(Map.entry(1,"one"),Map.entry(2,"two"));
- Main basic definition of map -> Map<Integer,String> ages=new HashMap<>(); ages.put();ages,get();ages,containsKey();

#### What I Learned

- Implemented Custom exceptions, List, HashMap.
- Validated conditions and if invalid I threw a custom exception.
- Learnt about the custom order in comparator sorting which can be used in case of static values.
  
#### Challenges/Mistakes

- Custom comparator ordering with return statement was complex, so learnt a new way to perform the action. 

------------------------------------------------------------------------------------------------------------------------------------------

### Day 2: Streams, Optional, dates, money

1. [x] Watch (34 min): Section 5: Date-Time API; Optional and BigDecimal; Stream API Essentials; Method References. Take the Core & Modern Java quiz.
2. [x] Read: The Stream API pages in dev.java Collections and Streams, then Baeldung's Guide to Java Optional.
3. [x] Build: Add four reports written with streams and no loops: open tickets per agent, average age of open tickets in hours, the three oldest unresolved tickets, and tickets resolved in the last seven days. Change findById to return Optional<Ticket> .
4. [x] Log: Take five map , filter or reduce chains from one of your Node projects and write the Java stream version beside each.
5. [x] Drill: Course exercises "Employee Report with Streams, Comparators and Optional", "Check Appointment Availability" and "Calculate Shopping Cart Totals with BigDecimal".
6. [x] Done when: The four reports contain no for or while .

#### Notes

- LocalDate - Stores only year, month and date. No timezone.
- LocalDateTime - Stores both the timezone and the YMD.
- Period - Measures a difference between dates.
- Duration - Measures difference between time. (java.time).
- Optional : Container may hold value or be empty. 
- BigDecimal : Performs precise decimal arithmetic. Used when rounding error risks. It stores exact decimal values. 
- Stream API : Processing pipeline over a data source, usually a List.
- starts with stream().keywords
- Terminal operations (condition checking and printing in same/one statement) performs an action and it cannot be reused.
- It does chain operations like filter->sort->map->collect.
- Few terminal operations are toList, count, anyMatch, forEach, findFirst.
- Method References : Used :: to refer to an existing method without calling it yet. The method runs later when the functional interface method is invoked. Helps in shortening the lambdas.
- Four types : static method (className::staticMethod), instance method of particular obj(object::instanceMethod),instance method of arbitrary obj(className::instanceMethod),constructor(className::new).

#### What I Learned

- Learnt to implement datetime api with bigDecimal. 
- Made efficient code using streams() api. 

#### Challenges/Mistakes

- Whenever the program is executed the reports also executing since it is in print statement but later I converted it into methods and will be called when it is needed. 

------------------------------------------------------------------------------------------------------------------------------------------

### Day 3: Maven and testing
1. [x] Watch (33 min): Section 7, all four lectures. Take the Maven and Java Project Structure quiz.
2. [x] Read: Maven in 5 Minutes, then the Writing Tests chapter of the JUnit 5 User Guide.
3. [x] Build: Convert TaskDesk to a Maven project with the standard folder layout. Add JUnit 5. Write at least 15 tests: every legal and illegal status move, each report, and the sort order.
4. [x] Log: Map npm to Maven in your own words: package.json , node_modules , scripts, lockfile.
5. [x] Drill: Two Exercism exercises that use collections or streams.
6. [x] Done when: mvn test is green and mvn package builds a jar that runs from the terminal.

#### Notes

- Maven is a project management tool and it helps to organize code, compilation, packages and runs test using structure.
- POM - Project Object Model. Maven is described in pom.xml.
- src/main/java - production code, src/main/resources - config and non java files, src/test/java - unit test etc., target/ - generated build output, pom.xml - project identity, java version, dependencies, plugins. 
- Maven project structure contains -> groupId:artificatId:version. groupId -> library group, artifcatId -> library name, version -> library version.
- The xml syntax for the structure is :dep--dep--groupId--/groupId--artifactId--/artifactId--version--/version--/deps--/depy.
- If you need an external library it should be declared in pom.xml.
- Common scopes -> compile(default), test, provided.
- JUnit tests are used to test our java program logic and methods. 
- @Test annotation is used for JUnit tests. 
- assertTrue(),assertFalse(),assertThrows(Exception.class,()), assertEquals(expected val,actual val) is a JUnit assertion.
- Lifecycle is the full build recipe(entire process), Phase is a one step in the recipe and plugin is the tool that does the actual work for the phase.
- mvn package -> gives the built output, run testcases, gives output. 1. validate, 2.compile, 3.test-compile, 4. test,5.package (JAR).
- Phases:
  - mvn compile -> compile java src code into .class file
  - mvn test -> compile + run tests.
  - mvn package -> compile + test + JAR in target/
  - mvn install -> everything in package + copy JAR to local maven code. 
  - mvn clean -> delete the target/ folder (starts fresh build)
- Plugin is what executes the phase. 
- The package phase produces a JAR folder. 
- syntax : java -jar target/example-abc-1.0.0.jar.
- To turn a profile on : mvn package -P"name".
- Profiles switch between dev,test, prod builds using -Pdev,-Ptest or -Pprod.
- Resource filtering replaces ${..} placeholders during mvn package. 
- A single module has one pom.xml, one src folders, one JAR.
- Multi-module architecture is used large scale applications. Separate layers that share code or build together.
- Root pom lists the child modules and shared settings. 
- Each child module links to the parent and can depend on other modules as needed.

#### What I Learned

- Converted my taskdesk java project into maven project structure layout. 
- Expanded my project structure and removed the compact middle packages for better readable structure. 
- Performed 12 test cases for legal and illegal status moves, reports and sort orders. Totally 17 tests are passed. 
- Maven project configured.
- JUnit tests running.
- mvn test successful.
- mvn package successful.
- JAR created and executed from the terminal.

#### Challenges/Mistakes

- Converting into maven resulted in compact middle packages and treated the inner folder as sources root, so removed the appearance of my project from compact middle packages to simple directory structure. 
------------------------------------------------------------------------------------------------------------------------------------------

### Day 4:  SQL refresh and JDBC basics

1. [x] Watch (33 min, plus any SQL you need): Section 9: Why JDBC Exists & Connecting Java to PostgreSQL; Statement vs PreparedStatement & SQL Injection; Reading ResultSet Data. From section 8, watch only what you need, such as the joins and entity-relationship lectures.
2. [x] Read: The pages on processing SQL statements and on prepared statements in Oracle's JDBC Basics.
3. [x] Build: Write schema.sql with users , tickets and comments tables and their foreign keys. Define a TicketRepository interface. Your in-memory code becomes InMemoryTicketRepository . Add JdbcTicketRepository with findAll , findById and save , using PreparedStatement only. Read database credentials from environment variables.
4. [x] Drill: Course exercise "Map Database Rows to Java Objects". If you skipped section 8, also do "Query an Online Store Database" to confirm you did not need it.
5. [x] Done when: A ticket saved through JDBC is visible in your database client.

#### Notes

- SQL stands for Structured Query Language. Used to store data in database and retrieve information as needed. Tables consists of rows and columns. Record is a row. RDBMS is the software or management system that used to manage the databases. Few databases are MySQL, PostgreSql, SQLite, MariaDB.
- Schema is a structure of the database.
- SERIAL command is used for auto-increment id.
- DECIMAL(5,2) tells it accept 5 numbers with 2 decimal points.
- Entity relationships defines the relation between two tables and its fields.
- SQL commands -> DDL (CREATE,ALTER,DROP,TRUNCATE,RENAME), DML(INSERT,UPDATE,DELETE,SELECT), DCL (GRANT,REVOKE), TCL(BEGIN,COMMIT,SAVEPOINT,ROLLBACK).
- DTO (Data Transfer Objects) -> transfer data between different layers of application. (between db and application layer). DQL (Data Query Language) -> part of DML that retrieves data from the DBs (SELECT).
- Database Normalization -> Reduce data redundancy and improve data integrity.
- Types are UNF, 1NF,2NF,3NF,BCNF, etc.
- INNER JOIN -> Gives common columns from both tables.
- LEFT JOIN -> intersection and left table.
- RIGHT JOIN -> intersection and right table.
- FULL OUTER JOIN -> intersection, left and right table.
- Aggregate functions -> SUM(), AVG(), COUNT(), MIN(),MAX(). 
- JDBC is a Java Database Connectivity and is Java's standard API which talks to relational DB.
- It starts a session and has statements that execute.
- To trigger a connection, use a try-catch exception to getConnection() from the DriverManager.
- PreparedStatement -> placeholder(?),binding (setString,setInt),index(starts at 1),executeQuery(SELECT),executeUpdate(INSERT,DELETE,UPDATE).

#### What I Learned

- Learnt how to design ER diagrams (scaler).
- Learnt to connect java to database using JDBC.
- Implemented a connection with JDBC and handled exception.
- Learnt about ResultSet and how it handles queries.
- Connected Java to PostgreSQL.
- Read database credentials from environment variables.
- Created and connected JdbcTicketRepository.
- Inserted users into PostgreSQL.
- Created a Java Ticket object.
- Used repository.save(ticket) to insert it.
- Verified the saved ticket in pgAdmin.

#### Challenges/Mistakes

------------------------------------------------------------------------------------------------------------------------------------------
### Day 5:  Transactions, finish v1

1. [x] Watch (26 min): Section 9: Inserting and Updating with JDBC; JDBC Transactions; Why Raw JDBC Becomes Painful. Take the JDBC Essentials quiz.
2. [x] Read: The Using Transactions page in Oracle's JDBC Basics.
3. [x] Build: Finish JdbcTicketRepository with update, delete and comments. Write assignAndComment , which assigns a ticket and adds a system comment in one transaction. Write a test that forces a failure and proves both changes roll back. Add a command-line flag that switches between the in-memory and JDBC repositories. Tag v1 .
4. [x] Drill: Course exercise "Transfer Money Atomically".
5. [x] Done when: The same menu works against memory and against PostgreSQL with no other code change.

#### Notes

- Update and Delete uses the executeUpdate() for updating and deleting the values.
- Transactions helps in data integrity and by that we can rollback the committed data. 
- For transactions, use connection.setAutoCommit(false) in try block, catch the exception -> if any exception arises you need to connection.rollback(); and in finally block do setAutoCommit(true);. So inside the try() -> you will need the try-with-resources(PreparedStatement) to execute the operations and will use the executeUpdate(), later you will connection.commit() after the operations.

#### What I Learned

- Implemented update() and delete() in my jdbcTicketRepository with sql query and preparedStatement.
- All 18 JUnit Tests passed.


#### Challenges/Mistakes

- The transaction did not rollback since I did not put connection.rollback(), later after including it, it worked.

------------------------------------------------------------------------------------------------------------------------------------------
### Week 2 checkpoint

### Proof task

Start from an empty folder. Create a Maven project with a Product record and 20 products defined in code. Write three stream queries: total stock value using BigDecimal , the cheapest product in each category, and the names of out-of-stock products in order. Add one custom exception and a JUnit test for each query. Then save and load the products through JDBC with a PreparedStatement .

I can, without looking anything up:

1. [x] Choose between a List , a Set and a Map , and explain the choice.
2. [x] Write a stream that filters, maps and groups.
3. [x] Explain checked and unchecked exceptions, and when I write my own.
4. [x] Use Optional without calling get() blindly.
5. [x] Explain why money uses BigDecimal and not double.
6. [x] Create a Maven project, add a dependency, run the tests and build a jar from the terminal.
7. [x] Explain why a PreparedStatement prevents SQL injection.
8. [x] Write a JDBC transaction with a commit and a rollback

#### Reading questions:
1. Which lifecycle phases run when you type mvn package ?
  - It compiles, tests, and loads a JAR file in the /target folder.
2. What is the difference between an intermediate and a terminal stream operation?
  - Terminal stream operation performs action like condition checking and printing in one statement and cannot be reused, few are ListOf(),count(),findFirst(), forEach(). Meanwhile, intermediate operations used to perform condition checking and is printed later, few are filter(), map(), etc.
3. What made raw JDBC painful for you this week? Keep the answer for Week 4.
------------------------------------------------------------------------------------------------------------------------------------------
## Week 3: Spring and Spring Boot REST

### Day 1: Why Spring, your first boot app, beans

1.[x] Watch (52 min): Section 11: Why Spring Framework Exists; Your First Spring Boot Project; Understanding Spring Beans.
2.[x] Read: The introduction and container overview in the Spring Framework reference, The IoC Container.
3.[x] Build: Generate a project named taskdesk-api at start.spring.io with Spring Web only. Move your model and service classes in. Add GET /api/health , which returns a status and the server time.
4.[x] Log: Start a one-page Express-to-Spring sheet. Begin with app.listen , routers, middleware and module imports.
5.[x] Drill: Type out the Spring guide Building a RESTful Web Service.
6.[x] Done when: The app starts with mvn spring-boot:run and the health endpoint answers in Postman.

#### Notes

- Spring framework makes java simple. Helps to build enterprise level and web applications with java. 
- Few annotations for API are @RestController, @RequestMapping, @GetMapping.
- Spring Boot application is compiled by : mvn spring-boot:run.
- Spring bean is a java object created,configured,injected and destroyed by the spring IoC container. It is registered with @Component or @Bean methods. The IoC(Inversion of Control) container creates objects, manages dependencies and wires the system.
- @Component -> marks a class as a bean candidate.
- Scope tells how many instances exists and how long they live. The default scope is singleton.
- The lifecycle phases include -> Create,Inject,Initialize,Use and Destroy
- @PostContruct hook is used after construction and injection.
- @PreDestroy hook is used before destruction.
- Scopes are singleton,prototype,request,session,application.

#### What I Learned

- Spring web is used to create a api based application which helps in service,controllers and models.
- Learnt to make api calls from postman using get request.

#### Challenges/Mistakes
  
------------------------------------------------------------------------------------------------------------------------------------------

### Day 2: Dependency Injection and auto-configuration

1.[x] Watch (31 min): Section 11: Dependency Injection in Spring; Spring Framework vs Spring Boot; How Spring Boot Auto-Configuration Works. Take the Spring and Spring Boot Fundamentals quiz.
2.[x] Read: Spring Boot reference: Externalized Configuration and Profiles.
3.[x] Build: Add the JDBC starter and the PostgreSQL driver. Make TicketService depend on the TicketRepository interface through its constructor. Register your Week 2 in-memory and JDBC repositories as beans, and choose between them with a profile. Move every setting into application.properties or an environment variable.
4.[x] Log: Start the app once with --debug . Note three things Spring Boot configured for you.
5.[x] Drill: Course exercise "Refactor to Dependency Injection".
6.[x] Done when: Changing the active profile switches storage with no code change.

#### Notes

- Dependency injection is a mechanism where an object receives its dependencies from outside instead of creating with 'new' keyword.
- @Autowired is used for field injection and constructor injection is the most preferred one. @Primary hook is used for default type and @Qualifier is used to pick a bean by name.
- In case of two beans use, @Primary to mark any one as default.
- Spring framework gives you core java tools like Dependency Injection and Spring MVC.
- Spring Boot sits on top of Spring with auto-configuration, embedded servers,starters and actuators to make app setup faster and hassle-free. Spring boot is basically automation of manual work.
- Spring framework can be used if there's a need for custom control over configuration and Spring boot can be used for modern REST APIs, prototypes and microservices.
- Spring boot starter parent configures the tomcat server.
- Spring boot auto-configuration -> focuses and configures spring applications based on dependencies. It first scans what libraries exists, loads the 'autoconfiguration.imports' and verifies and creates beans.
  
#### What I Learned

Three things Spring Boot configured automatically:

1. DataSourceAutoConfiguration
  - Spring Boot detected the JDBC starter and PostgreSQL driver.
  - It automatically configured a database connection using HikariCP.
2. DispatcherServletAutoConfiguration
  - Spring Boot configured the DispatcherServlet.
  - This is the component that receives incoming HTTP requests and routes them to your controllers.
3. JacksonAutoConfiguration
  - Spring Boot configured Jackson for JSON handling.
  - This allows your Java objects and responses to be converted into JSON.
  
#### Challenges/Mistakes

- Changed the @Autowired DI into constructor DI. 
-----------------------------------------------------------------------------------------------------------------------------------------
### Day 3: Controllers, DTOs, repositories

1.[x] Watch (68 min): Section 12: How Spring Handles Requests; Building REST Controllers & Data Transfer Objects (DTOs); Connecting to the Database: Repository Interfaces.
2.[x] Read: Type out the Spring guide Accessing Data with JPA.
3.[x] Build: Add Spring Data JPA. Make Ticket an entity and replace both hand-written repositories with one interface that extends JpaRepository . Add GET /api/tickets , GET /api/tickets/{id} and POST /api/ tickets . Use records for the request and response payloads, so an entity never leaves the service layer.
4.[x] Log: Compare today's repository with last Friday's JDBC code. Count the lines you deleted.
5.[x] Drill: Two Exercism exercises, to keep your plain Java sharp.
6.[x] Done when: A ticket created in Postman survives an app restart.

#### Notes

- A web server in spring boot helps the application listen for incoming HTTP requests and send back HTTP responses.
- MVC is an architectural pattern where code is organized and structured. Model, View, Controller.
- Controller is the entry point for HTTP requests.
- Its responsibilities include coordination the request-response flow and should not contain any business logic.
- Model represents app data.
- View renders the output. It can be JSON,XML.
- The response is handled by HttpMessageConvertors which converts into JSON.
- Spring MVC flow -> 
  - The client(eg.postman) sends a HTTP request to the embedded server(tomcat) which is listening on a particular port. 
  - The DispatcherServlet receives it and acts a front controller manager and delegates it to the HandlerMapping.
  - The HandlerMapping identifies the right controller method which the client requested from the set of methods and delegates to HandlerAdapter.
  - The HandlerAdapter is responsible for invoking the controller method and gives the control to the Controller.
  - The Controller invokes the service layer which handles the business logic.
  - If DB is included, then repository comes into place which talks with the DB. If not, the controller should return the value which is requested that can be POJO or DTO. 
  - The java object is converted into JSON to send as a response. It is converted using HttpMessageConverter.
  - The JSON is sent back as a response to the client.
- Few of the MVC packages names can be controllers,services,repositories,configs,utils,dtos.
- REST API is created inside controllers.
- @RequestMapping match requests based on URL, HTTP method,headers. Variants are Get,Post,Put,Delete,Patch.
- Repository allows the data access by connecting to databases.
- JPA manages all relational data. It defines the rules and APIs. Hibernate is used as a JPA provider.
- Spring data JPA sits on top of JPA. Implementation will be provided by hibernate which talks to the jdbc and gives result.
- h2 database,h2 console and jpa are installed in pom.xml.
- @Entity and @Table enables table creation. (class level annotation).
- @Id, @GeneratedValue(strategy=GenerationType.AUTO) -> generates unique ids.
- interface Repository extends the JpaRepository -> this allows the CRUD operations.

#### What I Learned

- Established relationship between Controllers, DTOs and repositories.
- Handled request and responses and connected repository interface which extends JpaRepository.
- Ticket is retrieved, created using @RequestMapping, @GetMapping, @RestController in controller package from postman. 
- The request and response are handled in dtos. 

#### Challenges/Mistakes

- Class name and Table name in database was different so the class was not recognized as proper table. So I included and mapped @Table = " ", to identify the right table. 
  
------------------------------------------------------------------------------------------------------------------------------------------

### Day 4: Service layer,updates and validation

1. [x] Watch (40 min): Section 12: Writing Business Logic: The Service Layer; Updating and Deleting Data (PUT, PATCH, DELETE); Validating API Inputs & Custom Rules.
2. [x] Read: The Annotated Controllers chapter, including its validation page, in the Spring Framework reference, Spring Web MVC.
3. [x] Build: Put status moves and assignment in TicketService , so the controller stays thin. Add PUT /api/tickets/{id} , PATCH /api/tickets/{id}/status , PATCH /api/tickets/{id}/assignee and DELETE /api/tickets/{id} . Add Bean Validation to the request records. Write one custom validator: an URGENT ticket needs a description of at least 20 characters.
4. [x] Drill: Course exercises "Service Layer: DTO Validation and Mapping" and "Apply a Partial User Profile Update".
5. [x] Done when: No controller method contains an if about business rules

#### Notes

- Service layer solves being an intermediate between controller and repository, @Service handles all the bean.
- Business logic will be handled by service layer, HTTP methods will be handled by controller and the data is fetched from the DB using the repository which follows a three tier architecture -> controller, service and repository.
- Validation can be done using @Bean or @Valid or @NotBlank.


#### What I Learned

- All status moves and assignments are implemented in service layer and all mappings are done. Made fields to validate with @Valid and @NotBlank.
- Created a customer validator which makes sure the description of a ticket contains at least 20 characters.

#### Challenges/Mistakes

------------------------------------------------------------------------------------------------------------------------------------------

### Day 5: Error Handling, tag v2

1. [x] Watch (21 min): Section 12: Handling Errors & Returning Meaningful API Responses; Mapping Database Entities to API Responses. Take the Spring MVC and REST API Development quiz.
2. [x] Read: The Error Responses page in the Spring Framework reference, Spring Web MVC.
3. [x] Build: Add one @RestControllerAdvice class. Return 404 for a missing ticket, 400 with field errors for failed validation, and 409 for an illegal status move, all in the same error shape. Add endpoints for users and for comments on a ticket. Finish your Express-to-Spring sheet. Tag v2 .
4. [x] Drill: Course exercises "Map Exceptions to API Error Responses" and "Review a Spring Boot REST API Before Production".
5. [x] Done when: Every error in your Postman collection returns the same JSON shape.

#### Notes

#### What I Learned

- Created a global exception handler which handles exception that arises in API request/response. 
- Created endpoints for Users and Comments. 

#### Challenges/Mistakes

- A blank name is created in postman, So handled it with @NotBlank, @Valid and exception handling.
------------------------------------------------------------------------------------------------------------------------------------------

### Week 3 checkpoint

### Proof task

Add a Label resource to TaskDesk from end to end: entity,repository, service, controller and payload records. Support POST /api/labels and GET /api/labels. A blank name returns 400, and a duplicate name returns 409. Show it working in Postman.

I can, without looking anything up:

1.[x] Explain what a bean is and how Spring decides which one to inject.
2.[x] Explain why constructor injection is preferred to field injection.
3.[x] Trace a request from the dispatcher servlet through controller, service and repository, and back.
4.[x] Explain why a controller does not return an entity.
5.[x] Add validation to a request and return field-level errors.
6.[x] Choose the status code for a create, a missing resource, a validation failure and a conflict.
7.[x] Change configuration for each environment with profiles and no code change.
8.[x] Explain what auto-configuration did for my data source

Reading questions:
- What is the difference between @Component , @Service , @Repository and @Bean ?
- What does Spring Boot add on top of the Spring Framework?
- Which Express habit had no direct Spring equivalent, and what did you do instead?

------------------------------------------------------------------------------------------------------------------------------------------

## Week 4: JPA and Hibernate

### Day 1: Entity mapping and query methods

1. [ ] Watch (45 min): Section 13: JPA & Hibernate: Entity Mapping Fundamentals; Spring Data JPA Repositories & Query Methods.
2. [ ] Read: The Query Methods pages in the Spring Data JPA reference.
3. [ ] Build: Tighten your mappings: column constraints, enums stored as strings, and created and updated timestamps. Add derived queries for tickets by status, by assignee and status, and a count by priority.Add one JPQL query that searches the title and description by keyword.
4. [ ] Log: Turn on SQL logging. Write down the SQL each endpoint fires and anything that surprises you.
5. [ ] Drill: Two Exercism exercises.
6. [ ] Done when: You can predict the SQL for each repository method before you run it.

#### Notes


#### What I Learned

SQL logging:

- Enabled Hibernate SQL logging.
- Enabled formatted SQL.
- Observed SQL generated by Hibernate.


#### Challenges/Mistakes

------------------------------------------------------------------------------------------------------------------------------------------
### Day 2: Sorting, pagination, projections

1. [ ] Watch (44 min): Section 13: Sorting & Pagination with Spring Data JPA; Projections & Aggregations in Spring Data JPA.
2. [ ] Read: The paging and sorting pages and the Projections page in the Spring Data JPA reference.
3. [ ] Build: Make GET /api/tickets accept status , priority , page , size and sort , and return a page with totals. Serve the list from a projection of id, title, status, priority and assignee name. Add GET /api/reports/summary with counts by status and by agent, computed in the database.
4. [ ] Drill: Course exercises "Build Pagination for Product Results" and "Build an Order Summary Projection".
5. [ ] Done when: The list endpoint never loads a full table, which you confirm in the SQL log.

#### Notes


#### What I Learned


#### Challenges/Mistakes

------------------------------------------------------------------------------------------------------------------------------------------
### Day 3: Persistence context and relationships

1. [ ] Watch (36 min): Section 13: Hibernate Entity Lifecycle & Persistence Context; Entity Relationships & JPA Mappings.
2. [ ] Read: The one-to-many and many-to-many mapping articles in Vlad Mihalcea's Hibernate tutorials.
3. [ ] Build: Map the relationships. A ticket has one reporter and one assignee. A ticket has many comments,mapped in both directions. Tickets and labels are many-to-many. Add endpoints to attach and remove labels and to list a ticket's comments.
4. [ ] Log: For each relationship, write which side owns it and why. Draw the entity diagram by hand.
5. [ ] Drill: One Exercism exercise.
6. [ ] Done when: Your schema has no foreign key column you did not intend

#### Notes


#### What I Learned

- Relationship mappings

1. Ticket - Comment (One-to-Many)
   - Owning side: Comment
   - Foreign key: comments.ticket_id
   - Inverse side: Ticket.comments

2. Ticket - Label (Many-to-Many)
   - Owning side: Ticket
   - Inverse side: Label.tickets
   - Join table: ticket_labels
   - Foreign keys: ticket_id, label_id

3. Ticket - User (Many-to-One)
   - Owning side: Ticket
   - Foreign keys: tickets.reporter_id and tickets.assignee_id

#### Challenges/Mistakes

------------------------------------------------------------------------------------------------------------------------------------------

### Day 4: Cascading, transactions, N+1

1. [ ] Watch (41 min): Section 13: JPA Cascading & Transactions; Fetch Strategies, Orphan Removal & N+1 Queries. Take the Hibernate and Spring Data JPA quiz.
2. [ ] Read: Vlad Mihalcea's N+1 query problem with JPA and Hibernate.
3. [ ] Build: Deleting a ticket removes its comments and never its users. Mark service methods that write more than once as transactional, and prove the rollback with a test. Then create an N+1 on purpose: list 50 tickets with assignee names and count the SQL statements. Fix it two different ways.
4. [ ] Log: Record the statement count before and after each fix.
5. [ ] Drill: Course exercise "Diagnose a Slow Spring Data JPA Application".
6. [ ] Done when: Listing 50 tickets fires no more than two SQL statements.

#### Notes


#### What I Learned


- Problem: Fetching 50 tickets and accessing each assignee caused 51 SQL statements:
- 1 query to fetch tickets.
- 50 queries to fetch assignees.

- Solution 1: JOIN FETCH :
- Used JPQL LEFT JOIN FETCH to retrieve tickets and assignees together.
- Result: 1 SQL statement.

- Solution 2: EntityGraph :
Used @EntityGraph(attributePaths = {"assignee"}) to specify
that assignees should be fetched with tickets.
Result: 1 SQL statement.

- Conclusion : Both approaches solved the N+1 problem.


#### Challenges/Mistakes

------------------------------------------------------------------------------------------------------------------------------------------

### Day 5: Test it properly, finish v3

1. [ ] Watch: No new video. Re-watch any section 13 lecture you could not rebuild from memory.
2. [ ] Read: The testing chapter of the Spring Boot reference, for repository tests, controller tests with MockMvc, and full application tests.
3. [ ] Build: Write a repository test for every custom query. Write controller tests for the success case and for 400, 404 and 409. Write one full test that creates a ticket, assigns it, comments on it and resolves it. Tag v3 .
4. [ ] Drill: None. The checkpoint proof task takes this slot.
5. [ ] Done when: mvn verify runs 30 or more tests and all pass.

#### Notes


#### What I Learned


#### Challenges/Mistakes

------------------------------------------------------------------------------------------------------------------------------------------

### Week 4 checkpoint

### Proof task

Add attachments to TaskDesk. A ticket has many attachments, each with a file name, a size and the user who uploaded it. Build a paginated GET /api/tickets/{id}/attachments served from a projection, and write one repository test. Then show from the SQL log that listing attachments for 20 tickets fires no more than two queries.

1. [ ] Map a one-to-many and a many-to-many relationship, and name the owning side.
2. [ ] Explain the persistence context, and why changing a managed entity saves without a call to save .
3. [ ] Explain lazy and eager fetching, and what causes a LazyInitializationException .
4. [ ] Spot an N+1 in the SQL log and fix it two ways.
5. [ ] Write a derived query and a JPQL query, and say when each fits.
6. [ ] Paginate and sort without loading the whole table.
7. [ ] Explain what @Transactional does and which layer it belongs in.
8. [ ] Write a repository test and a controller test.

Reading questions:

- Why is eager fetching not a fix for the N+1 problem?
- When is a projection a better choice than an entity?
- What does orphan removal do that cascade remove does not?