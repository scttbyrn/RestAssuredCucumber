*************To Run on mvn cmd line*******************
Step 1:
Go to root folder with pom.xml

Step 2:
run this cmd line "mvn test -Dcucumber.options="--tags @AddPlace"" //this works if the tags are mention in the runner file

it can be this mvn test -Dcucumber.options.filter.tags="@DeletePlace" // no need to declare the tags in runner file

mvn test -Dcucumber.filter.tags="@DeletePlace" // This the current working for this version.

Note:
This concept is use also on CICD Jenkins pipeline setup


*************Static object concepts*******************
Static is used to object with constant data that can use across to different methods

Examples:

w/ Static keywords

Static int i = 0; constant value is 0

passed method 1 = i = 0
passed method 2 = i = 0
passed method 3 = i = 0

w/o Static keywords

int i; dynamically change on every method

passed method 1 = i = 0
passed method 2 = i = 1
passed method 3 = i = 2

*************Cucumber Report HTML*******************

Step 1:
Add plugin of https://github.com/damianszczepanik/maven-cucumber-reporting with this site on
pom.xml project

Step 2:
Add current version of .jar files
	<groupId>net.masterthought</groupId>
					<artifactId>maven-cucumber-reporting</artifactId>
					<version>5.11.0</version>
					
Step 3:
go to cmd of the project which is contains pom.xml

always use mvn verify to trigger the cucumber html report

Example:

mvn test verify


