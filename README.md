Car Offer Scraper (Java Selenium)
Overview

This project automates extraction of automobile offer data from a dynamic website and exports it into an Excel report.

Instead of manually copying offer details into spreadsheets, the program loads the page, processes dynamically rendered content, extracts structured data, and generates a ready-to-use report.

Problem Solved

Car offer pages load content dynamically and include marketing components that make manual data collection slow and error-prone.

This tool:

Opens the website automatically

Handles cookie popups

Scrolls to trigger lazy-loaded content

Identifies real offer cards

Extracts offer information

Exports structured data to Excel

Tech Stack

Java

Selenium WebDriver

Apache POI (Excel generation)

Maven

How It Works

text
Website  
   ↓  
Selenium loads page & triggers dynamic rendering  
   ↓  
Offer cards detected and parsed into objects  
   ↓  
Filtered structured dataset  
   ↓  
Excel report generated  
Architecture

OfferScraper → program entry point

SeatScraper → website extraction logic

Offer → data model

ExcelWriter → report generation

Separation of concerns allows adding new websites without changing export logic.

Key Challenges Handled

Lazy-loaded DOM content (scroll-triggered rendering)

Dynamic page synchronization using explicit waits

Filtering non-offer marketing blocks

Reliable element detection using relative XPath

Automated file generation with timestamped reports

Output

Running the program produces:

text
offers_<timestamp>.xlsx
Containing:

Car Name	Offer Description
SEAT Ibiza	Por 90€/mes...
SEAT León	Por 125€/mes...
How to Run

text
mvn clean install  
run OfferScraper.java  
Future Improvements

Headless execution

Multi-website support

Scheduled execution

Database storage
