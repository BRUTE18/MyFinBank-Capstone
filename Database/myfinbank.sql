CREATE DATABASE  IF NOT EXISTS `myfinbank_db` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `myfinbank_db`;
-- MySQL dump 10.13  Distrib 8.0.36, for macos14 (arm64)
--
-- Host: localhost    Database: myfinbank_db
-- ------------------------------------------------------
-- Server version	9.7.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
SET @MYSQLDUMP_TEMP_LOG_BIN = @@SESSION.SQL_LOG_BIN;
SET @@SESSION.SQL_LOG_BIN= 0;

--
-- GTID state at the beginning of the backup 
--

SET @@GLOBAL.GTID_PURGED=/*!80000 '+'*/ 'f21b8014-4d59-11f1-9cb0-4b41632ebb21:1-303';

--
-- Table structure for table `approval_history`
--

DROP TABLE IF EXISTS `approval_history`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `approval_history` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `action` varchar(255) DEFAULT NULL,
  `action_date` datetime(6) DEFAULT NULL,
  `remarks` varchar(255) DEFAULT NULL,
  `loan_id` bigint DEFAULT NULL,
  `performed_by` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKfxwltp0iaynsic99s363bsv62` (`loan_id`),
  KEY `FKqvpwaecik1ywouwk9dq525eng` (`performed_by`),
  CONSTRAINT `FKfxwltp0iaynsic99s363bsv62` FOREIGN KEY (`loan_id`) REFERENCES `loan_applications` (`id`),
  CONSTRAINT `FKqvpwaecik1ywouwk9dq525eng` FOREIGN KEY (`performed_by`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `approval_history`
--

LOCK TABLES `approval_history` WRITE;
/*!40000 ALTER TABLE `approval_history` DISABLE KEYS */;
INSERT INTO `approval_history` VALUES (1,'UNDER_REVIEW','2026-06-11 15:19:57.041858','Application reviewed and forwarded to manager',1,2),(2,'APPROVED','2026-06-11 15:22:20.001085','Loan approved based on eligibility',1,3),(3,'REJECTED','2026-06-11 15:23:01.092907','Income eligibility not sufficient',1,3),(4,'ABEYANCE','2026-06-11 15:23:15.677261','Need additional documents',1,3);
/*!40000 ALTER TABLE `approval_history` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `loan_applications`
--

DROP TABLE IF EXISTS `loan_applications`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `loan_applications` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `applied_at` datetime(6) DEFAULT NULL,
  `emi` decimal(38,2) DEFAULT NULL,
  `interest_rate` decimal(38,2) DEFAULT NULL,
  `loan_amount` decimal(38,2) DEFAULT NULL,
  `status` enum('ABEYANCE','APPROVED','PENDING','REJECTED','UNDER_REVIEW') DEFAULT NULL,
  `tenure_months` int DEFAULT NULL,
  `vehicle_name` varchar(255) DEFAULT NULL,
  `vehicle_price` decimal(38,2) DEFAULT NULL,
  `customer_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKgr4xqwi9slsujp21qibi5nn0b` (`customer_id`),
  CONSTRAINT `FKgr4xqwi9slsujp21qibi5nn0b` FOREIGN KEY (`customer_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `loan_applications`
--

LOCK TABLES `loan_applications` WRITE;
/*!40000 ALTER TABLE `loan_applications` DISABLE KEYS */;
INSERT INTO `loan_applications` VALUES (1,'2026-06-11 15:12:05.711044',3673.16,9.50,80000.00,'ABEYANCE',24,'Honda Activa',95000.00,1),(2,'2026-06-11 15:27:31.123026',3673.16,9.50,80000.00,'PENDING',24,'Honda Activa',95000.00,1);
/*!40000 ALTER TABLE `loan_applications` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `email` varchar(255) NOT NULL,
  `name` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `role` enum('CUSTOMER','LOAN_OFFICER','MANAGER') DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK6dotkott2kjsp8vw4d0m25fb7` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'2026-06-11 15:02:40.275430','utkarsh@gmail.com','Utkarsh Raj','$2a$10$NtXNp6hTPonLRcMc2kvvPuIxS9owHl3gW.GG6TGs5InaWOczMCRDS','CUSTOMER'),(2,'2026-06-11 15:17:50.087981','officer@myfinbank.com','Loan Officer','$2a$10$A1xyjYb9bkQ9ncmKBmaGHO0mQlDYAq9XYQXX5fo1HwrUl9srH6Hm6','LOAN_OFFICER'),(3,'2026-06-11 15:18:06.929089','manager@myfinbank.com','Manager','$2a$10$8/Es0LC9Blc04Err52RgpehuXakr7XVPZIbOXh9Nv7uDC/8BDd5Sy','MANAGER'),(4,'2026-06-11 15:40:45.917935','m@gmail.com','Modi','$2a$10$2M26A8dEJmsQMlBlkFfdwO/eNh9W2BhhCMiVYMsoCvLnPYBAqafWm','CUSTOMER');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
SET @@SESSION.SQL_LOG_BIN = @MYSQLDUMP_TEMP_LOG_BIN;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-06-11 16:59:25
