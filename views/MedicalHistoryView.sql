CREATE VIEW MedicalHistoryView AS
SELECT
    m.checkup_date,
    a.name AS animal_name,
    m.health_issue,
    m.treatment,
    m.vet_name
FROM Medical_Records m
JOIN Animals a ON m.animal_id = a.animal_id;