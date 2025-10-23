<<<<<<< HEAD
	The Spring boot application provides a Restful API to calculate customer Reward points based on their
	 transacions.The reward calculation is dynamic and allows users to specify a time frame, making it  
	 scalable and flexible for various use cases.
	
	 	
	API Overview: Customer Reward Points
	Endpoint: http://localhost:8080/Transaction/customers
	
	This API calculates total reward points for a specified customer based on their transaction history over a 
	given number of months.

	
	1. Valid Request Example
	Request URL: http://localhost:8080/Transaction/customers?customerName=John&months=2
	
	Behavior: Calculates reward points for customer John over the past 2 months (current month + previous month).
	
	Sample Output Includes:
	customerName
	startDate and endDate of the calculation period
	totalPoints earned
	monthlyBreakdown of points
	transactionDetails used in the calculation
	
	
	2.Invalid months Parameter		
	Scenario:months less than 1
	Request URL	:	http://localhost:8080/Transaction/customers?customerName=John&months=0	
	Error Message:"Month cannot be less than 1"
	
	Scenario:months greater than 3	
	Request URL:http://localhost:8080/Transaction/customers?customerName=John&months=5	
	Error Message:"Month cannot be greater than 3"
	
	3.Missing or Empty customerName
	Scenario: Empty customer name		
	Request URL: http://localhost:8080/Transaction/customers?customerName=&months=2	
	Error Message"Customer name cannot be empty"
	
	
	4. Incorrect Endpoint Path
	scenario:Incorrect URL
	Request URL:http://localhost:8080/Transaction/customer
	Error Message: "Some exception occurred"
=======
The Spring boot application provides a Restful API to calculate customer Reward points based on their
 transacions.The reward calculation is dynamic and allows users to specify a time frame, making it  
 scalable and flexible for various use cases.
 
 Features 
 	1. Calculate Reward points for a customer within a given date range 
 	2. Calculate reward points for all the customers 
 	3. Detailed response including customer info, transactions, and total rewards
 	4. Modular architecture with service and repository layers
 	5. Easy to extend for additional reward logic or reporting 
>>>>>>> cc55d9aebbf733946957ffff6e74847dce4a5e2d
