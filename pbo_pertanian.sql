-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 15, 2026 at 01:28 AM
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
-- Database: `pbo_pertanian`
--

-- --------------------------------------------------------

--
-- Table structure for table `ikan_nila`
--

CREATE TABLE `ikan_nila` (
  `tahun` varchar(4) NOT NULL,
  `produksi` int(6) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `ikan_nila`
--

INSERT INTO `ikan_nila` (`tahun`, `produksi`) VALUES
('2020', 24422),
('2021', 22145),
('2022', 20874),
('2023', 22926),
('2024', 21547);

-- --------------------------------------------------------

--
-- Table structure for table `lahan_desa`
--

CREATE TABLE `lahan_desa` (
  `desa` varchar(15) NOT NULL,
  `pembenihan` decimal(5,2) NOT NULL,
  `pendederan` decimal(5,2) NOT NULL,
  `pembesaran` decimal(5,2) NOT NULL,
  `mina_padi` decimal(5,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `lahan_desa`
--

INSERT INTO `lahan_desa` (`desa`, `pembenihan`, `pendederan`, `pembesaran`, `mina_padi`) VALUES
('Arjasari', 9.00, 15.00, 14.00, 45.25),
('Ciawang', 13.00, 11.00, 15.00, 14.65),
('Cigadog', 2.00, 5.00, 7.00, 8.75),
('Jayamukti', 7.00, 5.00, 6.00, 7.25),
('Linggamulya', 3.00, 8.00, 11.00, 6.50),
('Linggawangi', 4.00, 7.00, 9.00, 10.33),
('Mandalagiri', 1.50, 3.00, 3.50, 5.34);

-- --------------------------------------------------------

--
-- Table structure for table `padi`
--

CREATE TABLE `padi` (
  `tahun` varchar(4) NOT NULL,
  `luas_panen` int(6) NOT NULL,
  `produksi` int(6) NOT NULL,
  `produktivitas` decimal(4,3) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `padi`
--

INSERT INTO `padi` (`tahun`, `luas_panen`, `produksi`, `produktivitas`) VALUES
('2020', 89420, 560395, 6.267),
('2021', 84923, 523805, 6.168),
('2022', 92823, 572717, 6.170),
('2023', 75668, 459380, 6.071),
('2024', 65264, 377338, 5.750);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `ikan_nila`
--
ALTER TABLE `ikan_nila`
  ADD PRIMARY KEY (`tahun`);

--
-- Indexes for table `lahan_desa`
--
ALTER TABLE `lahan_desa`
  ADD PRIMARY KEY (`desa`);

--
-- Indexes for table `padi`
--
ALTER TABLE `padi`
  ADD PRIMARY KEY (`tahun`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
