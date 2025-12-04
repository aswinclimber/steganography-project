-- phpMyAdmin SQL Dump
-- version 4.5.2
-- http://www.phpmyadmin.net
--
-- Host: 127.0.0.1
-- Generation Time: Feb 25, 2025 at 05:21 PM
-- Server version: 5.7.9
-- PHP Version: 5.6.16

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `steganography`
--

-- --------------------------------------------------------

--
-- Table structure for table `complaints`
--

DROP TABLE IF EXISTS `complaints`;
CREATE TABLE IF NOT EXISTS `complaints` (
  `complaint_id` int(50) NOT NULL AUTO_INCREMENT,
  `sender_id` int(50) DEFAULT NULL,
  `complaint_des` varchar(50) DEFAULT NULL,
  `reply` varchar(50) DEFAULT NULL,
  `date` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`complaint_id`)
) ENGINE=MyISAM AUTO_INCREMENT=3 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `complaints`
--

INSERT INTO `complaints` (`complaint_id`, `sender_id`, `complaint_des`, `reply`, `date`) VALUES
(1, 22, 'late ', 'pending', '2024-12-17'),
(2, 2, 'ndndnd', 'pending', '2025-01-10');

-- --------------------------------------------------------

--
-- Table structure for table `department`
--

DROP TABLE IF EXISTS `department`;
CREATE TABLE IF NOT EXISTS `department` (
  `department_id` int(50) NOT NULL AUTO_INCREMENT,
  `login_id` int(50) DEFAULT NULL,
  `department_name` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`department_id`)
) ENGINE=MyISAM AUTO_INCREMENT=25 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `department`
--

INSERT INTO `department` (`department_id`, `login_id`, `department_name`) VALUES
(5, 6, 'navy'),
(7, 9, 'airforce'),
(8, 10, 'fireforce'),
(13, 19, 'army'),
(14, 24, 'Ai and machine learning'),
(15, 25, 'inteligence');

-- --------------------------------------------------------

--
-- Table structure for table `designation`
--

DROP TABLE IF EXISTS `designation`;
CREATE TABLE IF NOT EXISTS `designation` (
  `designation_id` int(50) NOT NULL AUTO_INCREMENT,
  `designation_name` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`designation_id`)
) ENGINE=MyISAM AUTO_INCREMENT=24 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `designation`
--

INSERT INTO `designation` (`designation_id`, `designation_name`) VALUES
(20, 'Aswin'),
(13, 'Haris'),
(15, 'Aparna'),
(23, 'anagha');

-- --------------------------------------------------------

--
-- Table structure for table `key_request`
--

DROP TABLE IF EXISTS `key_request`;
CREATE TABLE IF NOT EXISTS `key_request` (
  `key_request_id` int(11) NOT NULL AUTO_INCREMENT,
  `share_data_id` int(11) DEFAULT NULL,
  `key_file` varchar(1000) DEFAULT NULL,
  `status` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`key_request_id`)
) ENGINE=MyISAM AUTO_INCREMENT=5 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `key_request`
--

INSERT INTO `key_request` (`key_request_id`, `share_data_id`, `key_file`, `status`) VALUES
(1, 1, 'O4g0rXOd4lA0OdFe', 'Submitted'),
(2, 2, 'wOB8HYUKYJMx2MqM', 'Submitted'),
(3, 3, 'yzpMadtiZufQiYeL', 'Submitted'),
(4, 4, '4GaxXCT8zfx08YDT', 'Submitted');

-- --------------------------------------------------------

--
-- Table structure for table `login`
--

DROP TABLE IF EXISTS `login`;
CREATE TABLE IF NOT EXISTS `login` (
  `login_id` int(50) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) DEFAULT NULL,
  `password` varchar(50) DEFAULT NULL,
  `usertype` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`login_id`)
) ENGINE=MyISAM AUTO_INCREMENT=37 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `login`
--

INSERT INTO `login` (`login_id`, `username`, `password`, `usertype`) VALUES
(1, 'admin', 'admin', 'admin'),
(2, 'ana', 'ana', 'soldier'),
(3, 'aswin', '12345', 'department'),
(4, 'askfjewfi', 'dkqwdjwedj', 'department'),
(5, 'jehewjhf', 'ejdjwef', 'department'),
(6, 'aswin', 'a124', 'department'),
(7, 'sss', 'sss', 'soldier'),
(8, 'heloo', 'kujuju', 'department'),
(9, 'heloo', 'kujuju', 'department'),
(10, 'aeun', 'kuo222', 'department'),
(11, 'admin', 'admin', 'department'),
(12, 'admin', 'admin', 'department'),
(13, 'fsdfs', 'fdgfdg', 'department'),
(14, 'zoro12', '09876', 'soldier'),
(15, 'amirth007', 'opiumbird', 'soldier'),
(16, 'rhaghar01', '1234567', 'soldier'),
(17, 'rhaghar01', '1234567', 'soldier'),
(18, 'aswinku', '09876', 'department'),
(19, 'aswinku', '09876', 'department'),
(20, 'daemon77', '77daemon', 'soldier'),
(24, 'Aemond ', 'dracarys', 'department'),
(22, 'visery123', '098765', 'soldier'),
(25, 'sorloth', 'sevila', 'department'),
(26, 'diaz', 'realmadird', 'soldier'),
(27, 'diaz', 'realmadird', 'soldier');

-- --------------------------------------------------------

--
-- Table structure for table `notification`
--

DROP TABLE IF EXISTS `notification`;
CREATE TABLE IF NOT EXISTS `notification` (
  `notification_id` int(11) NOT NULL AUTO_INCREMENT,
  `title` varchar(50) DEFAULT NULL,
  `desc` varchar(50) DEFAULT NULL,
  `date` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`notification_id`)
) ENGINE=MyISAM AUTO_INCREMENT=4 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `notification`
--

INSERT INTO `notification` (`notification_id`, `title`, `desc`, `date`) VALUES
(1, 'heloo', 'whatsupp', '2024-09-28'),
(2, 'dhfghf', 'gfhgfh', '2024-10-06'),
(3, 'christmas', 'tommorow is leave', '2024-11-19');

-- --------------------------------------------------------

--
-- Table structure for table `share_data`
--

DROP TABLE IF EXISTS `share_data`;
CREATE TABLE IF NOT EXISTS `share_data` (
  `share_data_id` int(50) NOT NULL AUTO_INCREMENT,
  `u_data_id` int(50) DEFAULT NULL,
  `soldier_id` int(50) DEFAULT NULL,
  `date` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`share_data_id`)
) ENGINE=MyISAM AUTO_INCREMENT=5 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `share_data`
--

INSERT INTO `share_data` (`share_data_id`, `u_data_id`, `soldier_id`, `date`) VALUES
(1, 1, 1, '2025-01-10'),
(2, 2, 3, '2025-01-15'),
(3, 3, 3, '2025-01-15'),
(4, 5, 3, '2025-01-17');

-- --------------------------------------------------------

--
-- Table structure for table `soldier`
--

DROP TABLE IF EXISTS `soldier`;
CREATE TABLE IF NOT EXISTS `soldier` (
  `soldier_id` int(50) NOT NULL AUTO_INCREMENT,
  `login_id` int(50) DEFAULT NULL,
  `department_id` int(50) DEFAULT NULL,
  `soldier_name` varchar(50) DEFAULT NULL,
  `designation_id` int(50) DEFAULT NULL,
  PRIMARY KEY (`soldier_id`)
) ENGINE=MyISAM AUTO_INCREMENT=13 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `soldier`
--

INSERT INTO `soldier` (`soldier_id`, `login_id`, `department_id`, `soldier_name`, `designation_id`) VALUES
(1, 2, 5, 'Anahaga', 8),
(3, 7, 8, 'Ronald', 13),
(4, 15, 7, 'amirth', 15),
(5, 16, 11, 'rhagar', 8),
(7, 20, 13, 'daemon ', 19),
(9, 22, 5, 'visery', 20),
(11, 26, 14, 'brahim', 20);

-- --------------------------------------------------------

--
-- Table structure for table `upload_data`
--

DROP TABLE IF EXISTS `upload_data`;
CREATE TABLE IF NOT EXISTS `upload_data` (
  `u_data_id` int(50) NOT NULL AUTO_INCREMENT,
  `soldier_id` int(50) DEFAULT NULL,
  `title` varchar(50) DEFAULT NULL,
  `file` varchar(10000) DEFAULT NULL,
  `date` varchar(50) DEFAULT NULL,
  `key` varchar(10000) DEFAULT NULL,
  PRIMARY KEY (`u_data_id`)
) ENGINE=MyISAM AUTO_INCREMENT=6 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `upload_data`
--

INSERT INTO `upload_data` (`u_data_id`, `soldier_id`, `title`, `file`, `date`, `key`) VALUES
(1, 3, 'djdjdjdn', 'static/uploads/encoded_image_1736501913.png', '2025-01-10', 'O4g0rXOd4lA0OdFe'),
(2, 1, 'aswin', 'static/uploads/encoded_image_1736934526.png', '2025-01-15', 'wOB8HYUKYJMx2MqM'),
(3, 1, 'ejjdj', 'static/uploads/encoded_image_1736935528.png', '2025-01-15', 'yzpMadtiZufQiYeL'),
(4, 1, 'alert', 'static/uploads/encoded_image_1737102421.png', '2025-01-17', 'dLRAnrH5m651Cuct'),
(5, 1, 'alert', 'static/uploads/encoded_image_1737102425.png', '2025-01-17', '4GaxXCT8zfx08YDT');

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
