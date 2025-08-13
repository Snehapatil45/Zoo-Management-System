CREATE TABLE Feeding_Schedule (
    schedule_id INTEGER PRIMARY KEY,
    animal_id INTEGER,
    keeper_id INTEGER,
    feed_time TEXT,
    diet_given TEXT,
    FOREIGN KEY (animal_id) REFERENCES Animals(animal_id),
    FOREIGN KEY (keeper_id) REFERENCES Zookeepers(keeper_id)
);