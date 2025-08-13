CREATE TABLE Animals (
    animal_id INTEGER PRIMARY KEY,
    name TEXT NOT NULL,
    age INTEGER,
    gender TEXT,
    species_id INTEGER,
    enclosure_name TEXT,
    FOREIGN KEY (species_id) REFERENCES Species(species_id)
);