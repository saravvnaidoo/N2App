# N2 Breakdown Preventer

## What the App Does
This is a simple utility app built for bikers in Durban. It tells you how far 
you can travel on your current fuel and how much it will cost to fill up before 
you get stranded on the side of the N2. You enter your fuel level and your 
bike's consumption rate and the app does the rest.

## How to Use It
1. Open the app
2. Type in how many litres of fuel you currently have
3. Type in your bike's fuel consumption in km per litre
4. Tap the **Calculate** button
5. Your range and refill cost will appear on the screen

## Features
- Calculates how far you can travel based on current fuel
- Calculates how much it will cost to fill up your tank
- Handles empty inputs without crashing
- Handles non-numeric inputs without crashing

## Input Validation
- If either field is left empty the app will display a message asking you 
  to fill in both fields
- If you type letters or symbols instead of numbers the app will display 
  an error message telling you to enter numbers only

## How the Calculations Work
The **calculateRange** function multiplies your current litres by your 
consumption rate to give you the total distance you can travel.

The **calculateRefillCost** function works out how many litres you need 
to fill a 15 litre tank and multiplies that by the current petrol price 
to give you the total cost.

## Developer Notes
- **Developer:** Your Name Here
- **Module:** Mobile Application Development
- **Date:** April 2026
