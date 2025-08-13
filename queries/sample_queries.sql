-- All endangered species
SELECT * FROM Species WHERE endangered_level = 'High';

-- Animals under 3 years old
SELECT name, age FROM Animals WHERE age < 3;

-- Visitors in May 2025
SELECT * FROM Visitor_Tickets WHERE visit_date LIKE '2025-05%';

-- Total revenue
SELECT SUM(total_amount) AS total_income FROM Visitor_Tickets;

-- Full animal detail view
SELECT * FROM AnimalDetailsView;

-- Full feeding log
SELECT * FROM FeedingLogView;

-- Full medical history view
SELECT * FROM MedicalHistoryView;