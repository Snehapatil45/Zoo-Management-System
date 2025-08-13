CREATE VIEW AnimalDetailsView AS
SELECT
    a.animal_id,
    a.name AS animal_name,
    a.age,
    a.gender,
    a.enclosure_name,
    s.species_name,
    s.diet_type
FROM Animals a
JOIN Species s ON a.species_id = s.species_id;