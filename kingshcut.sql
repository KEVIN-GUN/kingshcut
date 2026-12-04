-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 23, 2024 at 03:15 AM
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
-- Database: `kingshcut`
--

-- --------------------------------------------------------

--
-- Table structure for table `msservice`
--

CREATE TABLE `msservice` (
  `ServiceID` char(5) NOT NULL,
  `ServiceTypeID` char(5) DEFAULT NULL,
  `ServiceName` varchar(30) NOT NULL,
  `ServicePrice` int(11) NOT NULL,
  `ServiceDuration` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `msservice`
--

INSERT INTO `msservice` (`ServiceID`, `ServiceTypeID`, `ServiceName`, `ServicePrice`, `ServiceDuration`) VALUES
('SV001', 'ST001', 'Adult Haircut', 75000, 45),
('SV002', 'ST002', 'Down Perm', 175000, 90),
('SV003', 'ST002', 'Korean Perm', 400000, 90),
('SV004', 'ST001', 'Kids Haircut', 50000, 45),
('SV005', 'ST003', 'Basic Hair Color', 275000, 90),
('SV006', 'ST003', 'Fashion Hair Color', 300000, 90),
('SV007', 'ST004', 'Hair Loss Treatment', 125000, 60),
('SV008', 'ST004', 'Hair Repair Treatment', 150000, 60),
('SV009', 'ST004', 'Anti-Dandruff Treatment', 100000, 60),
('SV010', 'ST005', 'Hair Tattoo', 140000, 60),
('SV011', 'ST001', 'Cepak Ngehe', 10000, 30);

-- --------------------------------------------------------

--
-- Table structure for table `msservicetype`
--

CREATE TABLE `msservicetype` (
  `ServiceTypeID` char(5) NOT NULL,
  `ServiceTypeName` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `msservicetype`
--

INSERT INTO `msservicetype` (`ServiceTypeID`, `ServiceTypeName`) VALUES
('ST001', 'Haircut'),
('ST002', 'Hair Perming'),
('ST003', 'Hair Coloring'),
('ST004', 'Hair Treatment'),
('ST005', 'Hair Tattoo');

-- --------------------------------------------------------

--
-- Table structure for table `msuser`
--

CREATE TABLE `msuser` (
  `UserID` char(5) NOT NULL,
  `Username` varchar(30) NOT NULL,
  `UserPassword` varchar(20) NOT NULL,
  `UserEmail` varchar(40) NOT NULL,
  `UserRole` varchar(10) NOT NULL,
  `UserGender` varchar(10) NOT NULL,
  `UserPhoneNumber` varchar(12) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `msuser`
--

INSERT INTO `msuser` (`UserID`, `Username`, `UserPassword`, `UserEmail`, `UserRole`, `UserGender`, `UserPhoneNumber`) VALUES
('US001', 'khadmin', 'khadmin123', 'khadmin@gmail.com', 'Admin', 'Male', '085512312312'),
('US002', 'lucas', 'lucas123', 'lucas@gmail.com', 'User', 'Male', '081232321123'),
('US003', 'sophia', 'sophia123', 'sophia@gmail.com', 'User', 'Female', '0855122312'),
('US004', 'ethanadmin', 'ethanadmin123', 'ethanadmin@gmail.com', 'Admin', 'Male', '08551233127'),
('US005', 'avaadmin', 'avaadmin123', 'avaadmin@gmail.com', 'Admin', 'Female', '085553543321'),
('US006', 'olivia', 'olivia123', 'olivia@gmail.com', 'User', 'Female', '08157879123'),
('US007', 'liam', 'liam123', 'liam@gmail.com', 'User', 'Male', '08123344553'),
('US008', 'Nadine Aureri', 'nadine123', 'nadineaureri@gmail.com', 'User', 'Female', '6285625252'),
('US009', 'asd', 'asda', 'asdsdsdaas', 'User', 'Male', '6283281'),
('US010', 'Nadine Aureri', 'nadine123', 'nadine@gmail.com', 'User', 'Female', '628726262'),
('US011', 'nadine', 'nadine123', 'nadineaureri@gmail.com', 'User', 'Female', '6286262626'),
('US012', 'ferdinand gunawan', 'ferdi123', 'ferdigun@gmail.com', 'User', 'Male', '628128956878'),
('US013', 'Dave Reynara', 'dave12345', 'dave@gmail.com', 'User', 'Male', '081288779874');

-- --------------------------------------------------------

--
-- Table structure for table `reservationdetail`
--

CREATE TABLE `reservationdetail` (
  `ReservationID` char(5) NOT NULL,
  `ServiceID` char(5) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `reservationdetail`
--

INSERT INTO `reservationdetail` (`ReservationID`, `ServiceID`) VALUES
('RS001', 'SV001'),
('RS001', 'SV007'),
('RS002', 'SV001'),
('RS002', 'SV002'),
('RS003', 'SV001'),
('RS003', 'SV005'),
('RS004', 'SV006'),
('RS005', 'SV001'),
('RS005', 'SV007'),
('RS005', 'SV008'),
('RS005', 'SV009'),
('RS006', 'SV001'),
('RS006', 'SV002'),
('RS007', 'SV001'),
('RS007', 'SV006'),
('RS008', 'SV001'),
('RS008', 'SV010'),
('RS009', 'SV001'),
('RS009', 'SV003'),
('RS010', 'SV004'),
('RS016', 'SV006'),
('RS017', 'SV003'),
('RS018', 'SV006'),
('RS019', 'SV002');

-- --------------------------------------------------------

--
-- Table structure for table `reservationheader`
--

CREATE TABLE `reservationheader` (
  `ReservationID` char(5) NOT NULL,
  `UserID` char(5) NOT NULL,
  `ReservationDate` date NOT NULL,
  `StartReservationTime` time NOT NULL,
  `EndReservationTime` time NOT NULL,
  `ReservationStatus` varchar(15) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `reservationheader`
--

INSERT INTO `reservationheader` (`ReservationID`, `UserID`, `ReservationDate`, `StartReservationTime`, `EndReservationTime`, `ReservationStatus`) VALUES
('RS001', 'US001', '2024-01-19', '14:30:00', '16:15:00', 'Finished'),
('RS002', 'US002', '2024-01-19', '16:30:00', '18:45:00', 'Finished'),
('RS003', 'US003', '2024-01-20', '10:30:00', '12:45:00', 'Finished'),
('RS004', 'US004', '2024-01-20', '13:30:00', '15:00:00', 'Finished'),
('RS005', 'US005', '2024-01-21', '11:30:00', '15:45:00', 'Finished'),
('RS006', 'US006', '2024-01-22', '10:30:00', '12:45:00', 'Cancelled'),
('RS007', 'US007', '2024-01-23', '13:30:00', '15:45:00', 'Finished'),
('RS008', 'US002', '2024-01-24', '16:00:00', '17:45:00', 'Cancelled'),
('RS009', 'US003', '2024-01-24', '18:00:00', '20:15:00', 'Finished'),
('RS010', 'US004', '2024-01-25', '18:00:00', '18:45:00', 'Finished'),
('RS011', 'US002', '2024-12-21', '10:00:00', '10:45:00', 'Finished'),
('RS012', 'US002', '2024-12-21', '10:00:00', '10:45:00', 'Finished'),
('RS013', 'US002', '2024-12-23', '10:00:00', '10:45:00', 'Cancelled'),
('RS014', 'US002', '2024-12-21', '11:00:00', '12:30:00', 'Cancelled'),
('RS015', 'US003', '2024-12-23', '12:00:00', '13:30:00', 'Finished'),
('RS016', 'US003', '2024-12-27', '12:00:00', '13:30:00', 'Cancelled'),
('RS017', 'US003', '2025-01-03', '10:00:00', '11:30:00', 'In progress'),
('RS018', 'US003', '2024-12-23', '14:00:00', '15:30:00', 'In progress'),
('RS019', 'US002', '2025-01-11', '13:00:00', '14:30:00', 'Finished');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `msservice`
--
ALTER TABLE `msservice`
  ADD PRIMARY KEY (`ServiceID`),
  ADD KEY `ServiceTypeID` (`ServiceTypeID`);

--
-- Indexes for table `msservicetype`
--
ALTER TABLE `msservicetype`
  ADD PRIMARY KEY (`ServiceTypeID`);

--
-- Indexes for table `msuser`
--
ALTER TABLE `msuser`
  ADD PRIMARY KEY (`UserID`);

--
-- Indexes for table `reservationdetail`
--
ALTER TABLE `reservationdetail`
  ADD PRIMARY KEY (`ReservationID`,`ServiceID`),
  ADD KEY `ServiceID` (`ServiceID`);

--
-- Indexes for table `reservationheader`
--
ALTER TABLE `reservationheader`
  ADD PRIMARY KEY (`ReservationID`),
  ADD KEY `UserID` (`UserID`);

--
-- Constraints for dumped tables
--

--
-- Constraints for table `msservice`
--
ALTER TABLE `msservice`
  ADD CONSTRAINT `msservice_ibfk_1` FOREIGN KEY (`ServiceTypeID`) REFERENCES `msservicetype` (`ServiceTypeID`);

--
-- Constraints for table `reservationdetail`
--
ALTER TABLE `reservationdetail`
  ADD CONSTRAINT `reservationdetail_ibfk_1` FOREIGN KEY (`ReservationID`) REFERENCES `reservationheader` (`ReservationID`),
  ADD CONSTRAINT `reservationdetail_ibfk_2` FOREIGN KEY (`ServiceID`) REFERENCES `msservice` (`ServiceID`);

--
-- Constraints for table `reservationheader`
--
ALTER TABLE `reservationheader`
  ADD CONSTRAINT `reservationheader_ibfk_1` FOREIGN KEY (`UserID`) REFERENCES `msuser` (`UserID`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
