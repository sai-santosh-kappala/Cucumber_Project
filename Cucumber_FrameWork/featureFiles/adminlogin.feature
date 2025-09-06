@tag
Feature: 
i want to test login functionality 
@singledata
Scenario:
validate admin login with valid username and password 
Background:
 Given  i want to luanch url "http://orangehrm.qedgetech.com/" ina browser 
 When i enter usernsme as "Admin" and enter password as "Qedge123!@#"
 And  i click login buttion 
 Then  i validate url
 When  i close browser 
 @Multipledata 
 Scenario Outline:
Validate login with multiple data
Background:
 Given  i want to luanch url "http://orangehrm.qedgetech.com/" ina browser  
 When i enter usernsme as "<username>" and enter password as "<password>"
 And  i click login buttion 
 Then  i validate url
 When  i close browser
 Examples:
|username|password|
|Admin|Qedge123!@#|
|Admin|Qedge12|
|Admin||
||Qedge123!@#|
|||
|Admin|Qedge123!@#|
@addemp
Scenario Outline:
i want to add multiple employes
Background:
 Given  i want to luanch url "http://orangehrm.qedgetech.com/" ina browser 
 When i enter usernsme as "Admin" and enter password as "Qedge123!@#"
 And  i click login buttion 
 When navigate to add employee page
 When  i enter first name as "<FirstName>"
 When  i enter middle name as "<MiddleName>"
 When  i enter last name as "<LastName>"
 When  i capture emp id value 
 When i click save button 
 When  i captured Employee id value  
 When  i close browser 
 Examples:
|FirstName|MiddleName|Lastname|
|santosh133|Selenium1575|AsfPI4|
|santosh2234|Selenium35763|AzcPI5|
|santosh3345|Selenium3hn4|APzcvI6|
|santosh4896|Selenium3m5|APzcI7|
|santosh56875|Selenium3bnn6|APIzc8|
|santosh65678|Selenium3cxvv7|APIzcv9|
|santosh7445566|Selenium13xcv8|APcxvI10|
