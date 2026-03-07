CREATE DATABASE mentor_mentee_db;

USE mentor_mentee_db;

CREATE TABLE mentors (
    mentor_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150),
    expertise VARCHAR(100)
    
);

CREATE TABLE mentees (
    mentee_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    interest VARCHAR(100),
    mentor_id INT,
    FOREIGN KEY (mentor_id) REFERENCES mentors(mentor_id)
);
select * from mentors;
select * from mentees;