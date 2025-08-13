CREATE TABLE Birth_Records (
    birth_id INTEGER PRIMARY KEY,
    animal_id INTEGER,
    birth_date TEXT,
    species_id INTEGER,
    mother_id INTEGER,
    father_id INTEGER,
    FOREIGN KEY (animal_id) REFERENCES Animals(animal_id),
    FOREIGN KEY (species_id) REFERENCES Species(species_id)
);