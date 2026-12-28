-- Fictional BMSCE-inspired campus demo data. Run after schema.sql.
-- These are illustrative records, not official college schedules.
USE event_ops;
START TRANSACTION;
INSERT IGNORE INTO venue (venue_code,venue_name,address,city,capacity,facilities) VALUES
('BMS-CR','Centenary Auditorium','BMSCE Campus, Basavanagudi','Bengaluru',400,'Stage,Projector,Audio'),
('BMS-CS','Computer Science Seminar Hall','BMSCE Campus, CSE Block','Bengaluru',100,'WiFi,Projector,Whiteboard'),
('BMS-EE','Electrical Innovation Lab','BMSCE Campus, Electrical Block','Bengaluru',60,'Workbenches,Display,WiFi'),
('BMS-LIB','Library Discussion Centre','BMSCE Campus, Library','Bengaluru',80,'WiFi,Display'),
('BMS-OPEN','Campus Exhibition Courtyard','BMSCE Campus, Basavanagudi','Bengaluru',300,'Stage,Audio,WiFi');
INSERT IGNORE INTO speaker (speaker_name,organisation,email,expertise) VALUES
('Dr. Kavya Iyer','BMSCE Demo Faculty','kavya@bmsce-demo.example','Machine learning'),
('Prof. Arvind Rao','BMSCE Demo Faculty','arvind@bmsce-demo.example','Embedded systems'),
('Dr. Nisha Kulkarni','BMSCE Demo Faculty','nisha@bmsce-demo.example','Sustainable engineering'),
('Prof. Ritu Sharma','BMSCE Demo Faculty','ritu@bmsce-demo.example','Product design'),
('Aditya Mehta','Campus Demo Alumni','aditya@bmsce-demo.example','Entrepreneurship'),
('Farah Ali','Campus Demo Alumni','farah@bmsce-demo.example','Cloud engineering');
INSERT IGNORE INTO event (event_code,event_name,event_type,start_date,end_date,description,event_status,event_capacity) VALUES
('BMS-AI-27','BMSCE AI & Data Summit','Conference','2027-01-12','2027-01-13','Student and faculty talks on applied AI and data projects.','PUBLISHED',180),
('BMS-ROBO-27','RoboVerse Robotics Workshop','Workshop','2027-01-16','2027-01-16','Hands-on robotics prototypes and demonstrations.','PUBLISHED',60),
('BMS-HACK-27','Campus CodeSprint','Hackathon','2027-01-22','2027-01-23','Team coding challenge for campus developers.','PUBLISHED',120),
('BMS-START-27','Founders Studio','Seminar','2027-01-28','2027-01-28','Alumni conversations about building a startup.','PUBLISHED',90),
('BMS-CLOUD-27','Cloud Engineering Lab','Workshop','2027-02-04','2027-02-04','Practical cloud architecture exercises.','PUBLISHED',70);
INSERT INTO session (event_id,venue_id,speaker_id,session_title,start_date_time,end_date_time,session_capacity)
SELECT e.event_id,v.venue_id,s.speaker_id,x.title,CONCAT(e.start_date,' 10:00:00'),CONCAT(e.start_date,' 11:00:00'),v.capacity
FROM (
 SELECT 'BMS-AI-27' code,'BMS-CR' venue,'kavya@bmsce-demo.example' speaker,'Applied AI keynote' title
 UNION ALL SELECT 'BMS-ROBO-27','BMS-EE','arvind@bmsce-demo.example','Robotics prototyping'
 UNION ALL SELECT 'BMS-HACK-27','BMS-CS','farah@bmsce-demo.example','CodeSprint kickoff'
 UNION ALL SELECT 'BMS-START-27','BMS-LIB','aditya@bmsce-demo.example','From idea to startup'
 UNION ALL SELECT 'BMS-CLOUD-27','BMS-CS','farah@bmsce-demo.example','Cloud architecture lab'
) x JOIN event e ON e.event_code=x.code JOIN venue v ON v.venue_code=x.venue
JOIN speaker s ON s.email=x.speaker
LEFT JOIN session old ON old.event_id=e.event_id AND old.session_title=x.title
WHERE old.session_id IS NULL;
COMMIT;
