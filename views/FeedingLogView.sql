CREATE VIEW FeedingLogView AS
SELECT
    f.feed_time,
    a.name AS animal_name,
    z.name AS zookeeper_name,
    f.diet_given
FROM Feeding_Schedule f
JOIN Animals a ON f.animal_id = a.animal_id
JOIN Zookeepers z ON f.keeper_id = z.keeper_id;
