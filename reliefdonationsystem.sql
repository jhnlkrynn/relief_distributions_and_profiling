-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Oct 20, 2025 at 11:27 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `reliefdonationsystem`
--

-- --------------------------------------------------------

--
-- Table structure for table `beneficiaries`
--

CREATE TABLE `beneficiaries` (
  `id` int(11) NOT NULL,
  `first_name` varchar(50) NOT NULL,
  `last_name` varchar(50) NOT NULL,
  `contact_number` varchar(20) DEFAULT NULL,
  `address` text DEFAULT NULL,
  `family_size` int(11) NOT NULL,
  `status` enum('Active','Inactive') DEFAULT 'Active',
  `date_registered` date DEFAULT curdate()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `beneficiaries`
--

INSERT INTO `beneficiaries` (`id`, `first_name`, `last_name`, `contact_number`, `address`, `family_size`, `status`, `date_registered`) VALUES
(1, 'Mark', 'Aquino', '098365374884', 'Nasugbu', 3, 'Active', '2025-03-04'),
(2, 'John', 'Martinez', '0963525774564', 'Nasugbu', 4, 'Inactive', '2025-03-04'),
(3, 'Cherry', 'Fernandez', '097356374735', 'Nasugbu', 2, 'Active', '2018-03-07'),
(4, 'John', 'Lee', '09123456789', 'Nasugbu', 4, 'Active', '2024-01-10'),
(5, 'Maria', 'Cruz', '09234567890', 'Lian', 6, 'Active', '2024-01-12'),
(6, 'Pedro', 'Santos', '09345678901', 'Calatagan', 5, 'Inactive', '2024-01-15'),
(7, 'Ana', 'Reyes', '09456789012', 'Tuy', 3, 'Active', '2024-01-18'),
(8, 'Carlos', 'Gomez', '09567890123', 'Balayan', 7, 'Active', '2024-01-20'),
(9, 'Jessica', 'Torres', '09678901234', 'Nasugbu', 2, 'Inactive', '2024-01-22'),
(10, 'Michael', 'Ramos', '09789012345', 'Lian', 4, 'Active', '2024-01-25'),
(11, 'Samantha', 'Mendoza', '09890123456', 'Calatagan', 5, 'Inactive', '2024-01-28'),
(12, 'Joshua', 'Dela Cruz', '09901234567', 'Tuy', 6, 'Active', '2024-02-01'),
(13, 'Angela', 'Fernandez', '09012345678', 'Balayan', 3, 'Active', '2024-02-03'),
(14, 'Daniel', 'Garcia', '09123456780', 'Nasugbu', 5, 'Inactive', '2024-02-06'),
(15, 'Catherine', 'Villanueva', '09234567881', 'Lian', 4, 'Active', '2024-02-10'),
(16, 'Fernando', 'Diaz', '09345678982', 'Calatagan', 3, 'Active', '2024-02-14'),
(17, 'Isabel', 'Santiago', '09456789083', 'Tuy', 6, 'Inactive', '2024-02-18'),
(18, 'Ricardo', 'Pascual', '09567890184', 'Balayan', 5, 'Active', '2024-02-22'),
(19, 'Sophia', 'Gutierrez', '09678901285', 'Nasugbu', 2, 'Active', '2024-02-26'),
(20, 'Andrew', 'Castillo', '09789012386', 'Lian', 4, 'Inactive', '2024-03-01'),
(21, 'Elena', 'Lopez', '09890123487', 'Calatagan', 5, 'Active', '2024-03-05'),
(22, 'Jonathan', 'Navarro', '09901234588', 'Tuy', 6, 'Active', '2024-03-09'),
(23, 'Monica', 'Domingo', '09012345689', 'Balayan', 3, 'Inactive', '2024-03-13'),
(24, 'Lucas', 'Flores', '09123456790', 'Nasugbu', 5, 'Active', '2024-03-17'),
(25, 'Gabriela', 'Jimenez', '09234567891', 'Lian', 4, 'Inactive', '2024-03-21'),
(26, 'Thomas', 'Velasco', '09345678992', 'Calatagan', 3, 'Active', '2024-03-25'),
(27, 'Camila', 'Ocampo', '09456789093', 'Tuy', 6, 'Active', '2024-03-29'),
(28, 'Rafael', 'Salazar', '09567890194', 'Balayan', 5, 'Inactive', '2024-04-02'),
(29, 'Bianca', 'Lazaro', '09678901295', 'Nasugbu', 2, 'Active', '2024-04-06'),
(30, 'Martin', 'Aguilar', '09789012396', 'Lian', 4, 'Active', '2024-04-10'),
(31, 'Victoria', 'Bautista', '09890123497', 'Calatagan', 5, 'Inactive', '2024-04-14'),
(32, 'Samuel', 'Valdez', '09901234598', 'Tuy', 6, 'Active', '2024-04-18'),
(33, 'Diana', 'Estrada', '09012345699', 'Balayan', 3, 'Active', '2024-04-22'),
(34, 'Noah', 'Ferrer', '09123456700', 'Nasugbu', 5, 'Inactive', '2024-04-26'),
(35, 'Clarissa', 'Cortez', '09234567801', 'Lian', 4, 'Active', '2024-04-30'),
(36, 'Miguel', 'Roldan', '09345678902', 'Calatagan', 3, 'Active', '2024-05-04'),
(37, 'Amelia', 'Padilla', '09456789003', 'Tuy', 6, 'Inactive', '2024-05-08'),
(38, 'Oliver', 'Soriano', '09567890104', 'Balayan', 5, 'Active', '2024-05-12'),
(39, 'Jessica', 'Macaraeg', '09678901205', 'Nasugbu', 2, 'Active', '2024-05-16'),
(40, 'Christian', 'Ortega', '09789012306', 'Lian', 4, 'Inactive', '2024-05-20'),
(41, 'Natalie', 'Villamor', '09890123407', 'Calatagan', 5, 'Active', '2024-05-24'),
(42, 'Ethan', 'De Leon', '09901234508', 'Tuy', 6, 'Active', '2024-05-28'),
(43, 'Carla', 'Fernandez', '09012345609', 'Balayan', 3, 'Inactive', '2024-06-01'),
(44, 'Bryan', 'Dizon', '09123456710', 'Nasugbu', 5, 'Active', '2024-06-05'),
(45, 'Mariana', 'Lim', '09234567811', 'Lian', 4, 'Inactive', '2024-06-09'),
(46, 'Kevin', 'Trinidad', '09345678912', 'Calatagan', 3, 'Active', '2024-06-13'),
(47, 'Lucia', 'Magsaysay', '09456789013', 'Tuy', 3, 'Active', '2025-03-04'),
(48, 'Daniel', 'Rosales', '09567890114', 'Balayan', 5, 'Inactive', '2024-06-21'),
(49, 'Gabrielle', 'Escobar', '09678901215', 'Nasugbu', 2, 'Active', '2024-06-25'),
(50, 'Vincent', 'Samson', '09789012316', 'Lian', 4, 'Active', '2024-06-29'),
(51, 'Sophia', 'Reynoso', '09890123417', 'Calatagan', 5, 'Inactive', '2024-07-03'),
(52, 'Cesar', 'Bonifacio', '0964684454677', 'Nasugbu', 3, 'Active', '2022-03-04');

-- --------------------------------------------------------

--
-- Table structure for table `distributions`
--

CREATE TABLE `distributions` (
  `id` int(11) NOT NULL,
  `beneficiary_id` int(11) NOT NULL,
  `item_id` int(11) NOT NULL,
  `quantity_given` int(11) NOT NULL,
  `date_distributed` date DEFAULT curdate(),
  `remarks` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `donations`
--

CREATE TABLE `donations` (
  `id` int(11) NOT NULL,
  `donor_name` varchar(100) NOT NULL,
  `donation_type` enum('Food','Clothing','Medicine','Others') NOT NULL,
  `item_name` varchar(100) NOT NULL,
  `quantity` int(11) NOT NULL,
  `expiry_date` date DEFAULT NULL,
  `date_donated` date DEFAULT curdate()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `donations`
--

INSERT INTO `donations` (`id`, `donor_name`, `donation_type`, `item_name`, `quantity`, `expiry_date`, `date_donated`) VALUES
(1, 'Alex', 'Food', 'Noodles', 3, '2026-03-14', '2025-03-23'),
(2, 'Allen', 'Others', 'Soap', 8, NULL, '2025-03-23'),
(3, 'Lee', 'Others', 'Flashlight', 25, NULL, '2025-03-02'),
(4, 'Brian', 'Food', 'Canned Beans', 12, '2026-05-20', '2024-03-15'),
(5, 'Sophie', 'Clothing', 'Jackets', 20, NULL, '2024-03-16'),
(6, 'Daniel', 'Medicine', 'Paracetamol', 50, '2025-12-31', '2024-03-17'),
(7, 'Emma', 'Food', 'Rice', 100, '2026-08-10', '2024-03-18'),
(8, 'Liam', 'Others', 'Batteries', 40, NULL, '2024-03-19'),
(9, 'Sophia', 'Food', 'Biscuits', 30, '2026-02-28', '2024-03-20'),
(10, 'Ethan', 'Clothing', 'T-Shirts', 15, NULL, '2024-03-21'),
(11, 'Olivia', 'Food', 'Milk Powder', 10, '2026-07-14', '2024-03-22'),
(12, 'Mason', 'Others', 'Sleeping Bags', 5, NULL, '2024-03-24'),
(13, 'Ava', 'Medicine', 'First Aid Kit', 10, '2025-11-10', '2024-03-25'),
(14, 'Noah', 'Food', 'Cereal', 18, '2026-04-15', '2024-03-26'),
(15, 'Lucas', 'Clothing', 'Blankets', 30, NULL, '2024-03-27'),
(16, 'Isabella', 'Others', 'Candles', 20, NULL, '2024-03-28'),
(17, 'Elijah', 'Food', 'Pasta', 15, '2026-06-01', '2024-03-29'),
(18, 'Charlotte', 'Medicine', 'Bandages', 35, '2025-10-20', '2024-03-30'),
(19, 'Benjamin', 'Food', 'Canned Tuna', 50, '2026-01-15', '2024-03-31'),
(20, 'Harper', 'Others', 'Solar Lights', 7, NULL, '2024-04-01'),
(21, 'Henry', 'Food', 'Cooking Oil', 5, '2026-12-25', '2024-04-02'),
(22, 'Amelia', 'Clothing', 'Gloves', 18, NULL, '2024-04-03'),
(23, 'James', 'Food', 'Corned Beef', 25, '2026-09-10', '2024-04-04'),
(24, 'Evelyn', 'Others', 'Power Banks', 10, NULL, '2024-04-05'),
(25, 'Alexander', 'Medicine', 'Vitamin C', 40, '2025-08-30', '2024-04-06'),
(26, 'Mia', 'Food', 'Coffee', 22, '2026-05-22', '2024-04-07'),
(27, 'Michael', 'Clothing', 'Socks', 50, NULL, '2024-04-08'),
(28, 'Abigail', 'Others', 'Torches', 15, NULL, '2024-04-09'),
(29, 'William', 'Food', 'Sugar', 30, '2026-07-05', '2024-04-10'),
(30, 'Ella', 'Medicine', 'Antiseptic Cream', 12, '2025-09-18', '2024-04-11'),
(31, 'David', 'Food', 'Instant Soup', 20, '2026-08-29', '2024-04-12'),
(32, 'Sofia', 'Clothing', 'Raincoats', 10, NULL, '2024-04-13'),
(33, 'Joseph', 'Others', 'Multi-tools', 8, NULL, '2024-04-14'),
(35, 'Logan', 'Medicine', 'Pain Relievers', 20, '2025-07-15', '2024-04-16'),
(36, 'Grace', 'Food', 'Powdered Juice', 40, '2026-04-30', '2024-04-17'),
(37, 'Daniel', 'Clothing', 'Winter Hats', 25, NULL, '2024-04-18'),
(38, 'Victoria', 'Others', 'Portable Stoves', 5, NULL, '2024-04-19'),
(39, 'Jackson', 'Food', 'Peanut Butter', 15, '2026-06-25', '2024-04-20'),
(40, 'Lily', 'Medicine', 'Cough Syrup', 18, '2025-08-10', '2024-04-21'),
(41, 'Sebastian', 'Food', 'Muffins', 12, '2026-03-30', '2024-04-22'),
(42, 'Zoe', 'Others', 'Duct Tape', 10, NULL, '2024-04-23'),
(43, 'Matthew', 'Food', 'Oats', 22, '2026-02-12', '2024-04-24'),
(44, 'Aubrey', 'Medicine', 'Eye Drops', 15, '2025-09-05', '2024-04-25'),
(45, 'Jack', 'Clothing', 'Thermal Wear', 8, NULL, '2024-04-26'),
(46, 'Madison', 'Others', 'Hand Warmers', 12, NULL, '2024-04-27'),
(47, 'Luke', 'Food', 'Honey', 5, '2026-10-10', '2024-04-28'),
(48, 'Hannah', 'Medicine', 'Adhesive Bandages', 30, '2025-12-01', '2024-04-29'),
(49, 'Owen', 'Others', 'Camping Gear', 7, NULL, '2024-04-30'),
(50, 'Nicole', 'Clothing', 'Clothes', 23, NULL, '2023-03-08'),
(51, 'Christian', 'Food', 'Fruits', 67, '2027-03-13', '2025-03-03'),
(52, 'Daniel', 'Food', 'Towel', 75, NULL, '2023-03-02'),
(53, 'Luke', 'Clothing', 'Clothes', 10, NULL, '2025-03-02');

-- --------------------------------------------------------

--
-- Table structure for table `evacuation_areas`
--

CREATE TABLE `evacuation_areas` (
  `id` int(11) NOT NULL,
  `area_name` varchar(255) NOT NULL,
  `location` text NOT NULL,
  `total_rooms` int(11) NOT NULL,
  `capacity_per_room` int(11) NOT NULL,
  `total_capacity` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `evacuation_areas`
--

INSERT INTO `evacuation_areas` (`id`, `area_name`, `location`, `total_rooms`, `capacity_per_room`, `total_capacity`) VALUES
(1, 'Nasugbu Evacuation Area', 'Nasugbu, Batangas', 10, 50, 500),
(2, 'Lian Evacuation Area', 'Lian, Batangas', 8, 40, 320),
(3, 'Calatagan Evacuation Area', 'Calatagan, Batangas', 6, 30, 180),
(4, 'Balayan Evacuation Area', 'Balayan, Batangas', 12, 60, 720),
(5, 'Tuy Evacuation Area', 'Tuy, Batangas', 7, 35, 245);

-- --------------------------------------------------------

--
-- Table structure for table `evacuation_data`
--

CREATE TABLE `evacuation_data` (
  `id` int(11) NOT NULL,
  `evacuation_area_name` varchar(255) NOT NULL,
  `location` text NOT NULL,
  `room_number` varchar(50) NOT NULL,
  `room_capacity` int(11) NOT NULL,
  `current_occupants` int(11) DEFAULT 0,
  `family_name` varchar(255) DEFAULT NULL,
  `number_of_members` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `evacuation_data`
--

INSERT INTO `evacuation_data` (`id`, `evacuation_area_name`, `location`, `room_number`, `room_capacity`, `current_occupants`, `family_name`, `number_of_members`) VALUES
(1, 'Nasugbu Evacuation Area', 'Nasugbu', 'Room 101', 5, 2, 'Garcia', 3),
(3, 'Lian Evacuation Area', 'Lian', 'Room 201', 6, 3, 'Reyes', 3),
(5, 'Calatagan Evacuation Area', 'Calatagan', 'Room 301', 4, 2, 'Mendoza', 2),
(7, 'Balayan Evacuation Area', 'Balayan', 'Room 401', 12, 12, 'Villanueva', 6),
(9, 'Tuy Evacuation Area', 'Tuy', 'Room 501', 9, 6, 'Fernandez', 5),
(11, 'Nasugbu Evacuation Area', 'Nasugbu, Batangas', 'Room 101', 10, 5, 'Dela Cruz', 3),
(12, 'Nasugbu Evacuation Area', 'Nasugbu, Batangas', 'Room 102', 15, 7, 'Reyes', 4),
(13, 'Nasugbu Evacuation Area', 'Nasugbu, Batangas', 'Room 103', 12, 6, 'Mendoza', 2),
(14, 'Lian Evacuation Area', 'Lian, Batangas', 'Room 201', 12, 6, 'Gonzales', 5),
(15, 'Lian Evacuation Area', 'Lian, Batangas', 'Room 202', 8, 4, 'Santos', 2),
(16, 'Lian Evacuation Area', 'Lian, Batangas', 'Room 203', 14, 8, 'Torres', 3),
(17, 'Calatagan Evacuation Area', 'Calatagan, Batangas', 'Room 301', 10, 5, 'Lopez', 3),
(18, 'Calatagan Evacuation Area', 'Calatagan, Batangas', 'Room 302', 18, 9, 'Bautista', 6),
(19, 'Calatagan Evacuation Area', 'Calatagan, Batangas', 'Room 303', 20, 10, 'Diaz', 4),
(20, 'Balayan Evacuation Area', 'Balayan, Batangas', 'Room 401', 15, 12, 'Castro', 5),
(21, 'Balayan Evacuation Area', 'Balayan, Batangas', 'Room 402', 12, 6, 'Fernandez', 3),
(22, 'Balayan Evacuation Area', 'Balayan, Batangas', 'Room 403', 16, 7, 'Villanueva', 4),
(23, 'Tuy Evacuation Area', 'Tuy, Batangas', 'Room 501', 14, 7, 'Garcia', 4),
(24, 'Tuy Evacuation Area', 'Tuy, Batangas', 'Room 502', 10, 5, 'Hernandez', 2),
(25, 'Tuy Evacuation Area', 'Tuy, Batangas', 'Room 503', 17, 9, 'Ramos', 6),
(26, 'Nasugbu Auditorium', 'Nasugbu', '101', 10, 6, 'Dela Cruz', 6),
(27, 'Nasugbu Elementary School', 'Nasugbu', '102', 8, 4, 'Reyes', 4),
(28, 'Nasugbu Covered Court', 'Nasugbu', 'Not Applicable', 400, 8, 'Santos', 8),
(29, 'Barangay Hall Nasugbu', 'Nasugbu', 'Not Applicable', 15, 10, 'Garcia', 10),
(30, 'Nasugbu Gymnasium', 'Nasugbu', 'Not Applicable', 500, 7, 'Torres', 7),
(31, 'Lian Central School', 'Lian', '201', 12, 7, 'Castillo', 7),
(32, 'Lian Evacuation Center', 'Lian', '202', 10, 5, 'Fernandez', 5),
(33, 'Lian Covered Court', 'Lian', 'Not Applicable', 400, 9, 'Gonzales', 9),
(34, 'Lian Sports Complex', 'Lian', '204', 20, 12, 'Mendoza', 12),
(35, 'Lian Community Hall', 'Lian', 'Not Applicable', 15, 8, 'Aquino', 8),
(36, 'Calatagan Municipal Hall', 'Calatagan', 'Not Applicable', 15, 6, 'Rodriguez', 6),
(37, 'Calatagan High School', 'Calatagan', '302', 12, 8, 'Delos Santos', 8),
(38, 'Calatagan Covered Gym', 'Calatagan', '303', 15, 10, 'Villanueva', 10),
(39, 'Calatagan Sports Arena', 'Calatagan', '304', 20, 15, 'Bautista', 15),
(40, 'Calatagan Evacuation Center', 'Calatagan', '305', 18, 7, 'Perez', 7),
(41, 'Balayan National High School', 'Balayan', '401', 12, 7, 'Morales', 7),
(42, 'Balayan Gymnasium', 'Balayan', 'Not Applicable', 500, 5, 'Lopez', 5),
(43, 'Balayan Evacuation Center', 'Balayan', '403', 15, 9, 'Martinez', 9),
(44, 'Balayan Community Hall', 'Balayan', 'Not Applicable', 15, 15, 'Gutierrez', 12),
(45, 'Balayan Covered Court', 'Balayan', 'Not Applicable', 400, 12, 'Cruz', 8),
(46, 'Tuy Auditorium', 'Tuy', '501', 10, 6, 'Jimenez', 6),
(47, 'Tuy Central School', 'Tuy', '502', 12, 8, 'Ramos', 8),
(48, 'Tuy Sports Complex', 'Tuy', '503', 15, 10, 'Alvarez', 10),
(49, 'Tuy Covered Gym', 'Tuy', '504', 20, 15, 'Diaz', 15),
(50, 'Tuy Evacuation Hall', 'Tuy', 'Not Applicable', 15, 7, 'Santiago', 7),
(51, 'Nasugbu Integrated School', 'Nasugbu', '106', 20, 10, 'Velasco', 10),
(52, 'Lian Disaster Center', 'Lian', '206', 15, 7, 'Toribio', 7),
(53, 'Calatagan Public School', 'Calatagan', '306', 10, 5, 'Estrada', 5),
(54, 'Balayan Technical Institute', 'Balayan', '406', 12, 8, 'Padilla', 8),
(55, 'Tuy Municipal Hall', 'Tuy', 'Not Applicable', 15, 9, 'Salazar', 9),
(56, 'Nasugbu Evacuation Shelter', 'Nasugbu', '107', 10, 6, 'Domingo', 6),
(57, 'Lian Emergency Center', 'Lian', '207', 15, 10, 'Lorenzo', 10),
(58, 'Calatagan Youth Center', 'Calatagan', '307', 12, 8, 'Ferrer', 8),
(59, 'Balayan Civic Center', 'Balayan', '407', 20, 12, 'Gomez', 12),
(60, 'Tuy Covered Court', 'Tuy', 'Not Applicable', 400, 7, 'De Leon', 7),
(61, 'Nasugbu Barangay Hall', 'Nasugbu', 'Not Applicable', 15, 9, 'Aguilar', 9),
(62, 'Lian Gymnasium', 'Lian', 'Not Applicable', 500, 7, 'Vargas', 7),
(63, 'Calatagan Municipal Gym', 'Calatagan', '308', 10, 5, 'Miranda', 5),
(64, 'Balayan Evacuation Hall', 'Balayan', 'Not Applicable', 15, 8, 'Navarro', 8),
(65, 'Tuy National High School', 'Tuy', '508', 15, 10, 'Castro', 10),
(66, 'Nasugbu Elementary School', 'Nasugbu', '104', 10, 5, 'Cruz', 5),
(67, 'Nasugbu Elementary School', 'Nasugbu', '105', 12, 6, 'Bautista', 6),
(68, 'Nasugbu Integrated School', 'Nasugbu', '204', 18, 8, 'Lopez', 8),
(69, 'Lian Central School', 'Lian', '304', 14, 7, 'Torres', 7),
(70, 'Lian Central School', 'Lian', '305', 10, 4, 'Reyes', 4),
(71, 'Calatagan High School', 'Calatagan', '604', 14, 6, 'Fernandez', 6),
(72, 'Calatagan High School', 'Calatagan', '605', 16, 9, 'Gomez', 9),
(73, 'Calatagan Public School', 'Calatagan', '703', 12, 6, 'Aguilar', 6),
(74, 'Balayan National High School', 'Balayan', '904', 15, 8, 'Vargas', 8),
(75, 'Balayan National High School', 'Balayan', '905', 12, 5, 'Miranda', 5),
(76, 'Balayan Technical Institute', 'Balayan', '1003', 18, 10, 'Salazar', 10),
(77, 'Tuy Central School', 'Tuy', '1204', 14, 7, 'Navarro', 7),
(78, 'Tuy Central School', 'Tuy', '1205', 12, 5, 'De Leon', 5),
(79, 'Tuy National High School', 'Tuy', '1303', 16, 8, 'Jimenez', 8),
(80, 'Nasugbu Elementary School', 'Nasugbu', '106', 10, 5, 'Cruz', 5),
(81, 'Nasugbu Elementary School', 'Nasugbu', '107', 12, 6, 'Bautista', 6),
(82, 'Nasugbu Integrated School', 'Nasugbu', '108', 18, 8, 'Lopez', 8),
(83, 'Nasugbu Integrated School', 'Nasugbu', '109', 14, 7, 'Santos', 7),
(84, 'Lian Central School', 'Lian', '206', 14, 7, 'Torres', 7),
(85, 'Lian Central School', 'Lian', '207', 10, 4, 'Reyes', 4),
(86, 'Lian Disaster Center', 'Lian', '208', 15, 9, 'Mendoza', 9),
(87, 'Calatagan High School', 'Calatagan', '306', 14, 6, 'Fernandez', 6),
(88, 'Calatagan High School', 'Calatagan', '307', 16, 9, 'Gomez', 9),
(89, 'Calatagan Public School', 'Calatagan', '308', 12, 6, 'Aguilar', 6),
(90, 'Calatagan Public School', 'Calatagan', '309', 15, 10, 'Miranda', 10),
(91, 'Balayan National High School', 'Balayan', '406', 15, 8, 'Vargas', 8),
(92, 'Balayan National High School', 'Balayan', '407', 12, 5, 'Miranda', 5),
(93, 'Balayan Technical Institute', 'Balayan', '408', 18, 10, 'Salazar', 10),
(94, 'Balayan Technical Institute', 'Balayan', '409', 20, 12, 'Navarro', 12),
(95, 'Tuy Central School', 'Tuy', '506', 14, 7, 'De Leon', 7),
(96, 'Tuy Central School', 'Tuy', '507', 12, 5, 'Jimenez', 5),
(97, 'Tuy National High School', 'Tuy', '508', 16, 8, 'Castro', 8),
(98, 'Tuy National High School', 'Tuy', '509', 18, 9, 'Santiago', 9),
(99, 'Nasugbu Elementary School', 'Nasugbu', '106', 10, 5, 'Cruz', 5),
(100, 'Nasugbu Elementary School', 'Nasugbu', '107', 12, 6, 'Bautista', 6),
(101, 'Nasugbu Integrated School', 'Nasugbu', '108', 18, 8, 'Lopez', 8),
(102, 'Nasugbu Integrated School', 'Nasugbu', '109', 14, 7, 'Santos', 7),
(103, 'Lian Central School', 'Lian', '206', 14, 7, 'Torres', 7),
(104, 'Lian Central School', 'Lian', '207', 10, 4, 'Reyes', 4),
(105, 'Lian Disaster Center', 'Lian', '208', 15, 9, 'Mendoza', 9),
(106, 'Calatagan High School', 'Calatagan', '306', 14, 6, 'Fernandez', 6),
(107, 'Calatagan High School', 'Calatagan', '307', 16, 9, 'Gomez', 9),
(108, 'Calatagan Public School', 'Calatagan', '308', 12, 6, 'Aguilar', 6),
(109, 'Calatagan Public School', 'Calatagan', '309', 15, 10, 'Miranda', 10),
(110, 'Balayan National High School', 'Balayan', '406', 15, 8, 'Vargas', 8),
(111, 'Balayan National High School', 'Balayan', '407', 12, 5, 'Miranda', 5),
(112, 'Balayan Technical Institute', 'Balayan', '408', 18, 10, 'Salazar', 10),
(113, 'Balayan Technical Institute', 'Balayan', '409', 20, 12, 'Navarro', 12),
(114, 'Tuy Central School', 'Tuy', '506', 14, 7, 'De Leon', 7),
(115, 'Tuy Central School', 'Tuy', '507', 12, 5, 'Jimenez', 5),
(116, 'Tuy National High School', 'Tuy', '508', 16, 8, 'Castro', 8),
(117, 'Tuy National High School', 'Tuy', '509', 18, 9, 'Santiago', 9);

-- --------------------------------------------------------

--
-- Table structure for table `evacuees`
--

CREATE TABLE `evacuees` (
  `id` int(11) NOT NULL,
  `family_name` varchar(255) NOT NULL,
  `number_of_members` int(11) NOT NULL,
  `assigned_room_id` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `relief_distribution`
--

CREATE TABLE `relief_distribution` (
  `id` int(11) NOT NULL,
  `beneficiary_id` int(11) DEFAULT NULL,
  `relief_item` varchar(255) DEFAULT NULL,
  `quantity` int(11) DEFAULT NULL,
  `date_distributed` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `relief_distribution`
--

INSERT INTO `relief_distribution` (`id`, `beneficiary_id`, `relief_item`, `quantity`, `date_distributed`) VALUES
(2, 3, 'Solar Lights', 2, '2025-03-02'),
(3, 1, 'Noodles', 3, '2024-04-01'),
(4, 2, 'Soap', 8, '2024-04-02'),
(5, 3, 'Flashlight', 25, '2024-04-03'),
(6, 4, 'Canned Beans', 12, '2024-04-04'),
(7, 5, 'Jackets', 20, '2024-04-05'),
(8, 6, 'Paracetamol', 50, '2024-04-06'),
(9, 7, 'Rice', 100, '2024-04-07'),
(10, 8, 'Batteries', 40, '2024-04-08'),
(11, 9, 'Biscuits', 30, '2024-04-09'),
(12, 10, 'T-Shirts', 15, '2024-04-10'),
(13, 11, 'Milk Powder', 10, '2024-04-11'),
(14, 12, 'Sleeping Bags', 5, '2024-04-12'),
(15, 13, 'First Aid Kit', 10, '2024-04-13'),
(16, 14, 'Cereal', 18, '2024-04-14'),
(17, 15, 'Blankets', 30, '2024-04-15'),
(18, 16, 'Candles', 20, '2024-04-16'),
(19, 17, 'Pasta', 15, '2024-04-17'),
(20, 18, 'Bandages', 35, '2024-04-18'),
(21, 19, 'Canned Tuna', 50, '2024-04-19'),
(22, 20, 'Solar Lights', 7, '2024-04-20'),
(23, 21, 'Cooking Oil', 5, '2024-04-21'),
(24, 22, 'Gloves', 18, '2024-04-22'),
(25, 23, 'Corned Beef', 25, '2024-04-23'),
(26, 24, 'Power Banks', 10, '2024-04-24'),
(27, 25, 'Vitamin C', 40, '2024-04-25'),
(28, 26, 'Coffee', 22, '2024-04-26'),
(29, 27, 'Socks', 50, '2024-04-27'),
(30, 28, 'Torches', 15, '2024-04-28'),
(31, 29, 'Sugar', 30, '2024-04-29'),
(32, 30, 'Antiseptic Cream', 12, '2024-04-30'),
(33, 31, 'Instant Soup', 20, '2024-05-01'),
(34, 32, 'Raincoats', 10, '2024-05-02'),
(35, 33, 'Multi-tools', 8, '2024-05-03'),
(36, 34, 'Chocolate', 35, '2024-05-04'),
(37, 35, 'Pain Relievers', 20, '2024-05-05'),
(38, 36, 'Powdered Juice', 40, '2024-05-06'),
(39, 37, 'Winter Hats', 25, '2024-05-07'),
(40, 38, 'Portable Stoves', 5, '2024-05-08'),
(41, 39, 'Peanut Butter', 15, '2024-05-09'),
(42, 40, 'Cough Syrup', 18, '2024-05-10'),
(43, 41, 'Muffins', 12, '2024-05-11'),
(44, 42, 'Duct Tape', 10, '2024-05-12'),
(45, 43, 'Oats', 22, '2024-05-13'),
(46, 44, 'Eye Drops', 15, '2024-05-14'),
(47, 45, 'Thermal Wear', 8, '2024-05-15'),
(48, 46, 'Hand Warmers', 12, '2024-05-16'),
(49, 47, 'Honey', 5, '2024-05-17'),
(50, 48, 'Adhesive Bandages', 30, '2024-05-18'),
(51, 49, 'Camping Gear', 7, '2024-05-19'),
(52, 50, 'Cereal', 18, '2024-05-20'),
(53, 51, 'Rice', 5, '2023-05-02'),
(54, 52, 'Rice', 2, '2024-03-06'),
(55, 4, 'Towel', 10, '2024-03-08'),
(56, 52, 'T-Shirts', 2, '2025-03-05');

-- --------------------------------------------------------

--
-- Table structure for table `relief_items`
--

CREATE TABLE `relief_items` (
  `id` int(11) NOT NULL,
  `item_name` varchar(255) NOT NULL,
  `quantity` int(11) NOT NULL CHECK (`quantity` >= 0),
  `expiry_date` date DEFAULT NULL,
  `date_received` date NOT NULL,
  `source_donation_id` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `rooms`
--

CREATE TABLE `rooms` (
  `id` int(11) NOT NULL,
  `evacuation_area_id` int(11) NOT NULL,
  `room_number` varchar(50) NOT NULL,
  `capacity` int(11) NOT NULL,
  `current_occupants` int(11) DEFAULT 0,
  `area_id` int(11) NOT NULL,
  `family_name` varchar(255) NOT NULL,
  `no of members` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `username`, `password`) VALUES
(1, 'Luke', '12345');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `beneficiaries`
--
ALTER TABLE `beneficiaries`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `distributions`
--
ALTER TABLE `distributions`
  ADD PRIMARY KEY (`id`),
  ADD KEY `beneficiary_id` (`beneficiary_id`),
  ADD KEY `item_id` (`item_id`);

--
-- Indexes for table `donations`
--
ALTER TABLE `donations`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `evacuation_areas`
--
ALTER TABLE `evacuation_areas`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `evacuation_data`
--
ALTER TABLE `evacuation_data`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `evacuees`
--
ALTER TABLE `evacuees`
  ADD PRIMARY KEY (`id`),
  ADD KEY `assigned_room_id` (`assigned_room_id`);

--
-- Indexes for table `relief_distribution`
--
ALTER TABLE `relief_distribution`
  ADD PRIMARY KEY (`id`),
  ADD KEY `beneficiary_id` (`beneficiary_id`);

--
-- Indexes for table `relief_items`
--
ALTER TABLE `relief_items`
  ADD PRIMARY KEY (`id`),
  ADD KEY `source_donation_id` (`source_donation_id`);

--
-- Indexes for table `rooms`
--
ALTER TABLE `rooms`
  ADD PRIMARY KEY (`id`),
  ADD KEY `evacuation_area_id` (`evacuation_area_id`),
  ADD KEY `fk_area` (`area_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `beneficiaries`
--
ALTER TABLE `beneficiaries`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=53;

--
-- AUTO_INCREMENT for table `distributions`
--
ALTER TABLE `distributions`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `donations`
--
ALTER TABLE `donations`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=54;

--
-- AUTO_INCREMENT for table `evacuation_areas`
--
ALTER TABLE `evacuation_areas`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `evacuation_data`
--
ALTER TABLE `evacuation_data`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=118;

--
-- AUTO_INCREMENT for table `evacuees`
--
ALTER TABLE `evacuees`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `relief_distribution`
--
ALTER TABLE `relief_distribution`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=57;

--
-- AUTO_INCREMENT for table `relief_items`
--
ALTER TABLE `relief_items`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `rooms`
--
ALTER TABLE `rooms`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `distributions`
--
ALTER TABLE `distributions`
  ADD CONSTRAINT `distributions_ibfk_1` FOREIGN KEY (`beneficiary_id`) REFERENCES `beneficiaries` (`id`),
  ADD CONSTRAINT `distributions_ibfk_2` FOREIGN KEY (`item_id`) REFERENCES `donations` (`id`);

--
-- Constraints for table `evacuees`
--
ALTER TABLE `evacuees`
  ADD CONSTRAINT `evacuees_ibfk_1` FOREIGN KEY (`assigned_room_id`) REFERENCES `rooms` (`id`) ON DELETE SET NULL;

--
-- Constraints for table `relief_distribution`
--
ALTER TABLE `relief_distribution`
  ADD CONSTRAINT `relief_distribution_ibfk_1` FOREIGN KEY (`beneficiary_id`) REFERENCES `beneficiaries` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `relief_items`
--
ALTER TABLE `relief_items`
  ADD CONSTRAINT `relief_items_ibfk_1` FOREIGN KEY (`source_donation_id`) REFERENCES `donations` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `rooms`
--
ALTER TABLE `rooms`
  ADD CONSTRAINT `fk_area` FOREIGN KEY (`area_id`) REFERENCES `evacuation_areas` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `rooms_ibfk_1` FOREIGN KEY (`evacuation_area_id`) REFERENCES `evacuation_areas` (`id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
