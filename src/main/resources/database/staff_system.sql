-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Apr 10, 2026 at 03:34 AM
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
-- Database: `staff_system`
--

-- --------------------------------------------------------

--
-- Table structure for table `app_user`
--

CREATE TABLE `app_user` (
  `user_id` int(11) NOT NULL,
  `username` varchar(100) NOT NULL,
  `password` varchar(255) NOT NULL,
  `full_name` varchar(150) NOT NULL,
  `status` int(11) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `app_user`
--

INSERT INTO `app_user` (`user_id`, `username`, `password`, `full_name`, `status`) VALUES
(1, 'admin', 'admin123', 'System Administrator', 1);

-- --------------------------------------------------------

--
-- Table structure for table `department`
--

CREATE TABLE `department` (
  `dept_id` bigint(20) NOT NULL,
  `dept_name` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `department`
--

INSERT INTO `department` (`dept_id`, `dept_name`) VALUES
(1, 'IT'),
(2, 'HR'),
(3, 'Finance'),
(4, 'Operations');

-- --------------------------------------------------------

--
-- Table structure for table `employee_application`
--

CREATE TABLE `employee_application` (
  `app_id` bigint(20) NOT NULL,
  `full_name` varchar(150) NOT NULL,
  `date_of_birth` date DEFAULT NULL,
  `gender` char(1) DEFAULT NULL,
  `nationality` varchar(100) DEFAULT NULL,
  `ic_number` varchar(20) DEFAULT NULL,
  `email` varchar(150) DEFAULT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `address` text DEFAULT NULL,
  `city` varchar(100) DEFAULT NULL,
  `postcode` varchar(10) DEFAULT NULL,
  `position` varchar(100) DEFAULT NULL,
  `dept_id` bigint(20) DEFAULT NULL,
  `join_date` date DEFAULT NULL,
  `salary` decimal(12,2) DEFAULT NULL,
  `employment_type` varchar(20) DEFAULT NULL,
  `education_level` varchar(50) DEFAULT NULL,
  `institution` varchar(150) DEFAULT NULL,
  `skills` text DEFAULT NULL,
  `has_certification` tinyint(1) DEFAULT 0,
  `lang_english` tinyint(1) DEFAULT 0,
  `lang_malay` tinyint(1) DEFAULT 0,
  `lang_mandarin` tinyint(1) DEFAULT 0,
  `remarks` text DEFAULT NULL,
  `status` int(11) DEFAULT 1,
  `created_at` datetime DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `employee_application`
--

INSERT INTO `employee_application` (`app_id`, `full_name`, `date_of_birth`, `gender`, `nationality`, `ic_number`, `email`, `phone`, `address`, `city`, `postcode`, `position`, `dept_id`, `join_date`, `salary`, `employment_type`, `education_level`, `institution`, `skills`, `has_certification`, `lang_english`, `lang_malay`, `lang_mandarin`, `remarks`, `status`, `created_at`) VALUES
(1, 'AMAR BIN MOHD KAMAL', '1111-11-11', 'M', 'Malaysian', '1111223333', 'amarkamal@mda.gov.my', '1111111111', 'aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa', 'Select a city111', '111111', '111111111111111', 2, '1111-11-10', 1111.00, 'Part Time', 'Masters', '11111', '111', 0, 1, 1, 0, '11', 1, '2026-04-10 09:25:59');

-- --------------------------------------------------------

--
-- Table structure for table `navbar`
--

CREATE TABLE `navbar` (
  `navbar_id` int(11) NOT NULL,
  `navbar_name` varchar(100) NOT NULL,
  `parent_id` int(11) DEFAULT NULL,
  `mapping_path` varchar(200) DEFAULT NULL,
  `icon` varchar(100) DEFAULT NULL,
  `seq` int(11) DEFAULT 0,
  `status` int(11) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `navbar`
--

INSERT INTO `navbar` (`navbar_id`, `navbar_name`, `parent_id`, `mapping_path`, `icon`, `seq`, `status`) VALUES
(1, 'Dashboard', NULL, 'dashboard', 'bi-house-fill', 1, 1),
(2, 'Management', NULL, NULL, NULL, 2, 1),
(3, 'Staff List', 2, 'staff', 'bi-people', 1, 1),
(4, 'Add Staff', 2, 'staff/form', 'bi-person-plus', 2, 1),
(5, 'testing main section', 2, '', 'bi-person-plus', 2, 1),
(6, 'Applications', NULL, NULL, 'bi-file-person', 3, 1),
(7, 'App List', 5, 'application/list', 'bi-list-ul', 1, 1),
(8, 'New App', 5, 'application/form', 'bi-plus-circle', 2, 1);

-- --------------------------------------------------------

--
-- Table structure for table `page_web`
--

CREATE TABLE `page_web` (
  `page_id` int(11) NOT NULL,
  `page_module` int(11) NOT NULL,
  `mapping_path` varchar(200) NOT NULL,
  `page_sources` varchar(200) NOT NULL,
  `title_page` varchar(200) NOT NULL,
  `status` int(11) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `page_web`
--

INSERT INTO `page_web` (`page_id`, `page_module`, `mapping_path`, `page_sources`, `title_page`, `status`) VALUES
(1, 1, 'dashboard', 'dashboard', 'Dashboard', 1),
(2, 1, 'staff', 'staff/staff-list', 'Staff List', 1),
(3, 1, 'staff/form', 'staff/staff-form', 'Staff Form', 1),
(4, 1, 'application/list', 'application/application-list', 'Application List', 1),
(5, 1, 'application/form', 'application/application-form', 'Application Form', 1);

-- --------------------------------------------------------

--
-- Table structure for table `role`
--

CREATE TABLE `role` (
  `role_id` bigint(20) NOT NULL,
  `role_name` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `role`
--

INSERT INTO `role` (`role_id`, `role_name`) VALUES
(1, 'Manager'),
(2, 'Senior Staff'),
(3, 'Junior Staff'),
(4, 'Admin');

-- --------------------------------------------------------

--
-- Table structure for table `staff`
--

CREATE TABLE `staff` (
  `staff_id` bigint(20) NOT NULL,
  `staff_no` varchar(50) NOT NULL,
  `staff_name` varchar(150) NOT NULL,
  `staff_age` int(11) NOT NULL,
  `gender` varchar(10) NOT NULL,
  `status` int(11) NOT NULL DEFAULT 1,
  `role_id` bigint(20) DEFAULT NULL,
  `dept_id` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `staff`
--

INSERT INTO `staff` (`staff_id`, `staff_no`, `staff_name`, `staff_age`, `gender`, `status`, `role_id`, `dept_id`) VALUES
(1, 'STF001', 'Ahmad Rizal', 30, 'Male', 0, 1, 1),
(2, 'STF002', 'Siti Aminah', 28, 'Female', 1, 3, 2),
(4, 'a', 'a', 1, 'Male', 1, 1, 1);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `app_user`
--
ALTER TABLE `app_user`
  ADD PRIMARY KEY (`user_id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- Indexes for table `department`
--
ALTER TABLE `department`
  ADD PRIMARY KEY (`dept_id`);

--
-- Indexes for table `employee_application`
--
ALTER TABLE `employee_application`
  ADD PRIMARY KEY (`app_id`),
  ADD KEY `dept_id` (`dept_id`);

--
-- Indexes for table `navbar`
--
ALTER TABLE `navbar`
  ADD PRIMARY KEY (`navbar_id`);

--
-- Indexes for table `page_web`
--
ALTER TABLE `page_web`
  ADD PRIMARY KEY (`page_id`);

--
-- Indexes for table `role`
--
ALTER TABLE `role`
  ADD PRIMARY KEY (`role_id`);

--
-- Indexes for table `staff`
--
ALTER TABLE `staff`
  ADD PRIMARY KEY (`staff_id`),
  ADD KEY `role_id` (`role_id`),
  ADD KEY `dept_id` (`dept_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `app_user`
--
ALTER TABLE `app_user`
  MODIFY `user_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `department`
--
ALTER TABLE `department`
  MODIFY `dept_id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `employee_application`
--
ALTER TABLE `employee_application`
  MODIFY `app_id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `navbar`
--
ALTER TABLE `navbar`
  MODIFY `navbar_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT for table `page_web`
--
ALTER TABLE `page_web`
  MODIFY `page_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `role`
--
ALTER TABLE `role`
  MODIFY `role_id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `staff`
--
ALTER TABLE `staff`
  MODIFY `staff_id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `employee_application`
--
ALTER TABLE `employee_application`
  ADD CONSTRAINT `employee_application_ibfk_1` FOREIGN KEY (`dept_id`) REFERENCES `department` (`dept_id`);

--
-- Constraints for table `staff`
--
ALTER TABLE `staff`
  ADD CONSTRAINT `staff_ibfk_1` FOREIGN KEY (`role_id`) REFERENCES `role` (`role_id`),
  ADD CONSTRAINT `staff_ibfk_2` FOREIGN KEY (`dept_id`) REFERENCES `department` (`dept_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
