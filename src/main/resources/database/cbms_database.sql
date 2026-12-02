PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS users (
    user_id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    phone TEXT,
    email TEXT,
    address TEXT,
    registered_date TEXT
);

CREATE TABLE IF NOT EXISTS departments (
    department_id INTEGER PRIMARY KEY AUTOINCREMENT,
    department_name TEXT NOT NULL UNIQUE,
    head_name TEXT,
    contact_email TEXT,
    description TEXT
);

CREATE TABLE IF NOT EXISTS staff (
    staff_id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    phone TEXT,
    email TEXT,
    department_id INTEGER NOT NULL,
    designation TEXT,
    FOREIGN KEY (department_id) REFERENCES departments(department_id)
);

CREATE TABLE IF NOT EXISTS complaints (
    complaint_id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER NOT NULL,
    department_id INTEGER NOT NULL,
    category TEXT NOT NULL,
    subject TEXT NOT NULL,
    description TEXT,
    priority TEXT NOT NULL,
    status TEXT NOT NULL,
    created_date TEXT,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (department_id) REFERENCES departments(department_id)
);

CREATE TABLE IF NOT EXISTS complaint_assignments (
    assignment_id INTEGER PRIMARY KEY AUTOINCREMENT,
    complaint_id INTEGER NOT NULL,
    staff_id INTEGER NOT NULL,
    assigned_date TEXT,
    remarks TEXT,
    status TEXT NOT NULL,
    FOREIGN KEY (complaint_id) REFERENCES complaints(complaint_id),
    FOREIGN KEY (staff_id) REFERENCES staff(staff_id)
);

CREATE TABLE IF NOT EXISTS feedback (
    feedback_id INTEGER PRIMARY KEY AUTOINCREMENT,
    complaint_id INTEGER NOT NULL,
    user_id INTEGER NOT NULL,
    rating INTEGER NOT NULL,
    comments TEXT,
    feedback_date TEXT,
    FOREIGN KEY (complaint_id) REFERENCES complaints(complaint_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

CREATE UNIQUE INDEX IF NOT EXISTS idx_users_phone_unique
ON users (TRIM(phone))
WHERE phone IS NOT NULL AND TRIM(phone) <> '';

CREATE UNIQUE INDEX IF NOT EXISTS idx_users_email_unique
ON users (LOWER(TRIM(email)))
WHERE email IS NOT NULL AND TRIM(email) <> '';

-- Sample Data

INSERT INTO users (name, phone, email, address, registered_date) VALUES
('Arjun Sen', '9830011223', 'arjun.sen@example.com', 'Salt Lake, Kolkata', '2026-10-15'),
('Meera Das', '9830044556', 'meera.das@example.com', 'New Town, Kolkata', '2026-10-18'),
('Rohan Roy', '9830077889', 'rohan.roy@example.com', 'Behala, Kolkata', '2026-10-20'),
('Sneha Ghosh', '9830099001', 'sneha.ghosh@example.com', 'Dum Dum, Kolkata', '2026-10-22');

INSERT INTO departments (department_name, head_name, contact_email, description) VALUES
('IT & Network Support', 'Dr. S. Mukherjee', 'it.support@cbms.edu', 'Wi-Fi, lab systems, and portal issues'),
('Hostel & Facilities', 'Mr. R. Chatterjee', 'hostel@cbms.edu', 'Water, electricity, and room maintenance'),
('Academics & Exams', 'Prof. A. Banerjee', 'academics@cbms.edu', 'Timetable, marks, and exam queries'),
('Transport & Security', 'Mr. P. Dutta', 'transport@cbms.edu', 'Bus routes, passes, and campus safety');

INSERT INTO staff (name, phone, email, department_id, designation) VALUES
('Rajesh Kumar', '9874011111', 'rajesh.staff@cbms.edu', 1, 'Network Engineer'),
('Priya Sharma', '9874022222', 'priya.staff@cbms.edu', 2, 'Facilities Supervisor'),
('Anita Verma', '9874033333', 'anita.staff@cbms.edu', 3, 'Academic Coordinator'),
('Vikram Singh', '9874044444', 'vikram.staff@cbms.edu', 4, 'Transport Officer');

INSERT INTO complaints (user_id, department_id, category, subject, description, priority, status, created_date) VALUES
(1, 1, 'Network', 'Lab 3 Wi-Fi not connecting', 'Students cannot connect to Wi-Fi in Computer Lab 3 since morning.', 'High', 'In Progress', '2026-11-10'),
(2, 2, 'Maintenance', 'Water cooler leak on 2nd floor', 'Water cooler near Room 204 is leaking continuously.', 'Medium', 'Resolved', '2026-11-12'),
(3, 3, 'Examination', 'Admit card name spelling error', 'Last name is misspelled on the semester admit card.', 'High', 'Assigned', '2026-11-15'),
(4, 4, 'Transport', 'Route 4 morning bus delayed', 'Campus bus on Route 4 arrived 25 minutes late twice this week.', 'Low', 'Pending', '2026-11-18');

INSERT INTO complaint_assignments (complaint_id, staff_id, assigned_date, remarks, status) VALUES
(1, 1, '2026-11-10', 'Checking router configuration in Lab 3.', 'In Progress'),
(2, 2, '2026-11-12', 'Valve replaced and tested successfully.', 'Resolved'),
(3, 3, '2026-11-16', 'Forwarded correction request to exam cell.', 'Assigned');

INSERT INTO feedback (complaint_id, user_id, rating, comments, feedback_date) VALUES
(2, 2, 5, 'Quick response and clean repair by the maintenance team.', '2026-11-13');
