DROP DATABASE IF EXISTS doctorspankaj;
CREATE DATABASE doctorspankaj;
USE doctorspankaj;

DROP TABLE IF EXISTS DoctorsDetails;

CREATE TABLE DoctorsDetails (
  id INT(6) UNSIGNED NOT NULL AUTO_INCREMENT,
  doctorName VARCHAR(50) NOT NULL,
  doctorRegistrationNumber VARCHAR(20) NOT NULL unique,
  qualification VARCHAR(30) NOT NULL,
  gender VARCHAR(10),
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

INSERT INTO DoctorsDetails (doctorName, doctorRegistrationNumber, qualification, gender) VALUES
('doctorA','123-456','MDDCH','Female'),
('doctorB','111-222','MSNeuro','Male'),
('doctorC','222-444','MDGynae','Female'),
('doctorD','199-998','MSNephro','Male'),
('doctorE','444-666','MDCardio','Female');

SELECT * FROM DoctorsDetails ;

INSERT INTO doctorsdetails (doctorName, doctorRegistrationNumber, qualification, gender) VALUES
('doctorPooja','376-487','MBBS','FeMale')

DROP TABLE doctorsdetails;

DELETE t1
FROM DoctorsDetails t1
JOIN DoctorsDetails t2
  ON t1.doctorName = t2.doctorName
 AND t1.doctorRegistrationNumber = t2.doctorRegistrationNumber
 AND t1.qualification = t2.qualification
 AND t1.gender = t2.gender
WHERE t1.id > t2.id;
