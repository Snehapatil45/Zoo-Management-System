CREATE TABLE Medical_Records (
    record_id INTEGER PRIMARY KEY,
    animal_id INTEGER,
    checkup_date TEXT,
    health_issue TEXT,
    treatment TEXT,
    vet_name TEXT,
    FOREIGN KEY (animal_id) REFERENCES Animals(animal_id)
);