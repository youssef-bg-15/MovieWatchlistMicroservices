-- Create table for Movie model
CREATE TABLE movie (
    id SERIAL PRIMARY KEY,
    title VARCHAR(255),
    director VARCHAR(255),
    main_actor VARCHAR(255),
    country VARCHAR(100),
    language VARCHAR(50),
    duration INTEGER,
    rating VARCHAR(20),
    genre VARCHAR(50)
);

-- Insert sample data
INSERT INTO movie (id, title, director, main_actor, country, language, duration, rating, genre) VALUES
(1, 'Inception', 'Christopher Nolan', 'Leonardo DiCaprio', 'USA', 'English', 148, 'PG-13', 'Action'),
(2, 'Mad Max: Fury Road', 'George Miller', 'Tom Hardy', 'Australia', 'English', 120, 'R', 'Action'),
(3, 'John Wick', 'Chad Stahelski', 'Keanu Reeves', 'USA', 'English', 101, 'R', 'Action'),
(4, 'The Dark Knight', 'Christopher Nolan', 'Christian Bale', 'USA', 'English', 152, 'PG-13', 'Action'),
(5, 'Gladiator', 'Ridley Scott', 'Russell Crowe', 'USA', 'English', 155, 'R', 'Action'),
(6, 'The Hangover', 'Todd Phillips', 'Bradley Cooper', 'USA', 'English', 100, 'R', 'Comedy'),
(7, 'Superbad', 'Greg Mottola', 'Jonah Hill', 'USA', 'English', 113, 'R', 'Comedy'),
(8, 'Step Brothers', 'Adam McKay', 'Will Ferrell', 'USA', 'English', 98, 'R', 'Comedy'),
(9, 'Bridesmaids', 'Paul Feig', 'Kristen Wiig', 'USA', 'English', 125, 'R', 'Comedy'),
(10, 'Anchorman', 'Adam McKay', 'Will Ferrell', 'USA', 'English', 94, 'PG-13', 'Comedy'),
(11, 'Se7en', 'David Fincher', 'Brad Pitt', 'USA', 'English', 127, 'R', 'Thriller'),
(12, 'Gone Girl', 'David Fincher', 'Ben Affleck', 'USA', 'English', 149, 'R', 'Thriller'),
(13, 'Shutter Island', 'Martin Scorsese', 'Leonardo DiCaprio', 'USA', 'English', 138, 'R', 'Thriller'),
(14, 'Prisoners', 'Denis Villeneuve', 'Hugh Jackman', 'USA', 'English', 153, 'R', 'Thriller'),
(15, 'The Silence of the Lambs', 'Jonathan Demme', 'Jodie Foster', 'USA', 'English', 118, 'R', 'Thriller'),
(16, 'Interstellar', 'Christopher Nolan', 'Matthew McConaughey', 'USA', 'English', 169, 'PG-13', 'SciFi'),
(17, 'Blade Runner 2049', 'Denis Villeneuve', 'Ryan Gosling', 'USA', 'English', 164, 'R', 'SciFi'),
(18, 'The Matrix', 'The Wachowskis', 'Keanu Reeves', 'USA', 'English', 136, 'R', 'SciFi'),
(19, 'Arrival', 'Denis Villeneuve', 'Amy Adams', 'USA', 'English', 116, 'PG-13', 'SciFi'),
(20, 'Dune', 'Denis Villeneuve', 'Timothee Chalamet', 'USA', 'English', 155, 'PG-13', 'SciFi');
