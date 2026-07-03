-- Doctors
INSERT INTO doctor(name, specialization, email)
VALUES
('Dr. Raj Kumar', 'Cardiologist', 'raj.kumar@gmail.com'),
('Dr. Anitha Sharma', 'Neurologist', 'anitha.sharma@gmail.com'),
('Dr. Vikram Rao', 'Orthopedic', 'vikram.rao@gmail.com'),
('Dr. Priya Nair', 'Dermatologist', 'priya.nair@gmail.com');


-- Patients
INSERT INTO patient(name, email, birth_date, gender, blood_group)
VALUES
('Ravi Kumar', 'ravi@gmail.com', '2000-05-12', 'MALE', 'A_POSITIVE'),
('Sneha Reddy', 'sneha@gmail.com', '1998-08-20', 'FEMALE', 'B_POSITIVE'),
('Arjun Singh', 'arjun@gmail.com', '2001-01-15', 'MALE', 'O_POSITIVE'),
('Meera Sharma', 'meera@gmail.com', '1999-11-25', 'FEMALE', 'AB_POSITIVE'),
('Kiran Rao', 'kiran@gmail.com', '1997-03-18', 'MALE', 'O_NEGATIVE'),
('Pooja Verma', 'pooja@gmail.com', '2002-07-10', 'FEMALE', 'A_NEGATIVE'),
('Rahul Das', 'rahul@gmail.com', '1996-12-05', 'MALE', 'B_NEGATIVE'),
('Anjali Patel', 'anjali@gmail.com', '2000-09-22', 'FEMALE', 'A_POSITIVE'),
('Vivek Sharma', 'vivek@gmail.com', '1995-04-14', 'MALE', 'AB_NEGATIVE'),
('Divya Nair', 'divya@gmail.com', '2001-06-30', 'FEMALE', 'O_POSITIVE'),
('Manoj Kumar', 'manoj@gmail.com', '1994-11-11', 'MALE', 'B_POSITIVE'),
('Priya Reddy', 'priya@gmail.com', '1999-02-28', 'FEMALE', 'A_POSITIVE'),
('Sandeep Singh', 'sandeep@gmail.com', '1998-10-19', 'MALE', 'O_NEGATIVE'),
('Lakshmi Rao', 'lakshmi@gmail.com', '2002-01-07', 'FEMALE', 'AB_POSITIVE'),
('Nikhil Varma', 'nikhil@gmail.com', '1997-08-16', 'MALE', 'B_NEGATIVE');


-- Appointments
INSERT INTO appointment(appointment_time, reason, patient_id, doctor_id)
VALUES
('2026-11-01 10:00:00', 'Heart checkup', 1, 1),
('2026-11-02 11:30:00', 'Migraine consultation', 2, 2),
('2026-11-03 09:15:00', 'Skin allergy treatment', 3, 4),
('2026-11-04 14:00:00', 'Knee pain consultation', 4, 3),
('2026-11-05 16:30:00', 'Blood pressure check', 5, 1),
('2026-11-06 12:00:00', 'Neurology follow up', 6, 2),
('2026-11-07 15:45:00', 'Bone fracture review', 7, 3),
('2026-11-08 17:00:00', 'Skin infection check', 8, 4);