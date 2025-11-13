-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: db_studentdocumentrequest
-- ------------------------------------------------------
-- Server version	8.0.42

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

--
-- Table structure for table `course`
--

DROP TABLE IF EXISTS `course`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `course` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `course_status_id` int DEFAULT '1',
  PRIMARY KEY (`id`),
  UNIQUE KEY `id` (`id`),
  KEY `course_status_id` (`course_status_id`),
  CONSTRAINT `course_ibfk_1` FOREIGN KEY (`course_status_id`) REFERENCES `course_status` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `course`
--

LOCK TABLES `course` WRITE;
/*!40000 ALTER TABLE `course` DISABLE KEYS */;
INSERT INTO `course` VALUES (1,'BSIT',1),(2,'BSCS',1),(3,'BSHM',1),(4,'BSTM',1),(5,'BSOAd',1),(6,'BECEd',1),(7,'BTLEd',1),(8,'BS C.ENGG',2),(9,'Sample Course 123',2);
/*!40000 ALTER TABLE `course` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `course_status`
--

DROP TABLE IF EXISTS `course_status`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `course_status` (
  `id` int NOT NULL AUTO_INCREMENT,
  `type` varchar(25) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `course_status`
--

LOCK TABLES `course_status` WRITE;
/*!40000 ALTER TABLE `course_status` DISABLE KEYS */;
INSERT INTO `course_status` VALUES (1,'Available'),(2,'Not Available');
/*!40000 ALTER TABLE `course_status` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `document`
--

DROP TABLE IF EXISTS `document`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `document` (
  `id` int NOT NULL AUTO_INCREMENT,
  `type` varchar(255) NOT NULL,
  `description` text,
  `price` int NOT NULL,
  `document_status_id` int DEFAULT '1',
  PRIMARY KEY (`id`),
  UNIQUE KEY `id` (`id`),
  KEY `document_status_id` (`document_status_id`),
  CONSTRAINT `document_ibfk_1` FOREIGN KEY (`document_status_id`) REFERENCES `document_status` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `document`
--

LOCK TABLES `document` WRITE;
/*!40000 ALTER TABLE `document` DISABLE KEYS */;
INSERT INTO `document` VALUES (1,'Honorable Dismissal','',200,1),(2,'Certificate of Grades','',200,1),(3,'Transcript of Records','',200,1),(4,'Good Moral Certificate','',200,1),(5,'Scholastic Record','This is a sample description',50,1),(6,'Certification, Authentication and Verification (CAV)','',200,1),(7,'To Cross-enroll Permit','',50,1),(8,'True Copy of Grades','',50,1),(9,'Certification of Registration (COR)','',50,1),(10,'Grades Form','A.Y and Semester/s required on request',50,1),(11,'Certificate of Graduation','',50,1),(12,'NO ID Issuance Certification','',50,1),(13,'NSTP Serial No. Certification','',50,1),(14,'CTC of Document','',50,1),(15,'Medium of Instruction (MOI)','',50,1),(17,'Sample Document','Sample Description',100,2);
/*!40000 ALTER TABLE `document` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `document_status`
--

DROP TABLE IF EXISTS `document_status`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `document_status` (
  `id` int NOT NULL AUTO_INCREMENT,
  `type` varchar(25) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `document_status`
--

LOCK TABLES `document_status` WRITE;
/*!40000 ALTER TABLE `document_status` DISABLE KEYS */;
INSERT INTO `document_status` VALUES (1,'Available'),(2,'Not available');
/*!40000 ALTER TABLE `document_status` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `mode_of_delivery`
--

DROP TABLE IF EXISTS `mode_of_delivery`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `mode_of_delivery` (
  `id` int NOT NULL AUTO_INCREMENT,
  `type` varchar(50) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `mode_of_delivery`
--

LOCK TABLES `mode_of_delivery` WRITE;
/*!40000 ALTER TABLE `mode_of_delivery` DISABLE KEYS */;
INSERT INTO `mode_of_delivery` VALUES (2,'Email');
/*!40000 ALTER TABLE `mode_of_delivery` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `notification`
--

DROP TABLE IF EXISTS `notification`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `notification` (
  `id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL,
  `notification_type` varchar(255) NOT NULL,
  `subject` varchar(255) NOT NULL,
  `message` text,
  `status` varchar(255) DEFAULT NULL,
  `sent_at` datetime DEFAULT NULL,
  `created_at` datetime NOT NULL,
  `error_message` text,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id` (`id`),
  KEY `user_id` (`user_id`),
  CONSTRAINT `notification_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `notification`
--

LOCK TABLES `notification` WRITE;
/*!40000 ALTER TABLE `notification` DISABLE KEYS */;
/*!40000 ALTER TABLE `notification` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `payment_credential`
--

DROP TABLE IF EXISTS `payment_credential`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `payment_credential` (
  `id` int NOT NULL AUTO_INCREMENT,
  `account_name` varchar(100) NOT NULL,
  `account_number` varchar(20) NOT NULL,
  `date_updated` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `payment_method` varchar(50) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `payment_credential`
--

LOCK TABLES `payment_credential` WRITE;
/*!40000 ALTER TABLE `payment_credential` DISABLE KEYS */;
INSERT INTO `payment_credential` VALUES (1,'PDM Registrar','0914 123 4567','2025-11-08 11:30:04','GCash');
/*!40000 ALTER TABLE `payment_credential` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `payment_info`
--

DROP TABLE IF EXISTS `payment_info`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `payment_info` (
  `id` int NOT NULL AUTO_INCREMENT,
  `request_id` int NOT NULL,
  `reference_no` varchar(255) NOT NULL,
  `amount` int NOT NULL,
  `date_paid` date DEFAULT NULL,
  `verified_by` int DEFAULT NULL,
  `verified_at` date DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id` (`id`),
  UNIQUE KEY `request_id` (`request_id`),
  KEY `verified_by` (`verified_by`),
  CONSTRAINT `payment_info_ibfk_1` FOREIGN KEY (`request_id`) REFERENCES `request` (`id`),
  CONSTRAINT `payment_info_ibfk_2` FOREIGN KEY (`verified_by`) REFERENCES `user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=63 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `payment_info`
--

LOCK TABLES `payment_info` WRITE;
/*!40000 ALTER TABLE `payment_info` DISABLE KEYS */;
INSERT INTO `payment_info` VALUES (56,103,'345345',200,'2025-11-10',15,'2025-11-10'),(57,104,'32453',200,'2025-11-10',15,'2025-11-10'),(58,105,'345345353',600,'2025-11-10',4,'2025-11-11'),(59,106,'23234',50,'2025-11-10',15,'2025-11-14'),(60,107,'3453534',400,'2025-11-10',45,'2025-11-10'),(61,108,'24234',400,'2025-11-14',4,'2025-11-14'),(62,109,'234243',50,'2025-11-14',45,'2025-11-14');
/*!40000 ALTER TABLE `payment_info` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `purpose`
--

DROP TABLE IF EXISTS `purpose`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `purpose` (
  `id` int NOT NULL AUTO_INCREMENT,
  `type` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `purpose`
--

LOCK TABLES `purpose` WRITE;
/*!40000 ALTER TABLE `purpose` DISABLE KEYS */;
INSERT INTO `purpose` VALUES (1,'For Employment'),(2,'For Reference'),(3,'For Financial Assistance'),(4,'For Scholarship');
/*!40000 ALTER TABLE `purpose` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `request`
--

DROP TABLE IF EXISTS `request`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `request` (
  `id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL,
  `request_status_id` int NOT NULL,
  `course_id` int NOT NULL,
  `student_no` varchar(255) DEFAULT NULL,
  `birth_date` varchar(255) DEFAULT NULL,
  `birth_place` varchar(255) DEFAULT NULL,
  `last_sem_attended` varchar(255) DEFAULT NULL,
  `present_home_add` varchar(255) DEFAULT NULL,
  `name_of_school_last_attended` varchar(255) DEFAULT NULL,
  `address_of_school_last_attended` varchar(255) DEFAULT NULL,
  `student_status_id` int NOT NULL,
  `purpose_id` int NOT NULL,
  `created_at` datetime NOT NULL,
  `updated_at` datetime NOT NULL,
  `remarks` text,
  `mode_of_delivery_id` int NOT NULL,
  `contact_no` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id` (`id`),
  KEY `user_id` (`user_id`),
  KEY `request_status_id` (`request_status_id`),
  KEY `course_id` (`course_id`),
  KEY `student_status_id` (`student_status_id`),
  KEY `purpose_id` (`purpose_id`),
  KEY `mode_of_delivery_id` (`mode_of_delivery_id`),
  CONSTRAINT `request_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`),
  CONSTRAINT `request_ibfk_2` FOREIGN KEY (`request_status_id`) REFERENCES `request_status` (`id`),
  CONSTRAINT `request_ibfk_4` FOREIGN KEY (`course_id`) REFERENCES `course` (`id`),
  CONSTRAINT `request_ibfk_5` FOREIGN KEY (`student_status_id`) REFERENCES `student_status` (`id`),
  CONSTRAINT `request_ibfk_6` FOREIGN KEY (`purpose_id`) REFERENCES `purpose` (`id`),
  CONSTRAINT `request_ibfk_7` FOREIGN KEY (`mode_of_delivery_id`) REFERENCES `mode_of_delivery` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=110 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `request`
--

LOCK TABLES `request` WRITE;
/*!40000 ALTER TABLE `request` DISABLE KEYS */;
INSERT INTO `request` VALUES (103,30,7,1,'PDM-2023-003120','08/11/2025','Lambakin','1st/ 2nd','Ilao Ilao','PDM','Abangan Sur',3,1,'2025-11-08 19:29:33','2025-11-10 09:02:29','',2,'09171234567'),(104,30,7,1,'PDM-2024-009231','01/11/2025','Bulacan','1st/ 2nd','Bulacan','PDM','Abangan Sur',3,4,'2025-11-10 08:58:22','2025-11-10 09:00:36','',2,'09171234567'),(105,31,7,1,'PDM-2012-002942','01/11/2025','Bulacan','2nd/ 2nd','Bulacan','PDM','Abangan Sur',1,2,'2025-11-10 09:27:24','2025-11-11 19:38:31','',2,'09231234567'),(106,33,7,2,'PDM-2023-002011','05/11/2025','Bulacan','1st/2nd','Bulacan','PDM','Abangan Sur',3,2,'2025-11-10 10:29:26','2025-11-14 00:40:42','',2,''),(107,32,5,4,'PDM-2024-002351','05/11/2025','Bulacan','1st/2nd','Bulacan','PDM','Abangan Sur',1,4,'2025-11-10 19:24:39','2025-11-10 19:26:43','',2,'09161234567'),(108,31,7,1,'PDM-2021-009202','04/11/2025','asdasd','SDFSSD','SDFSD','SDFSF','SDFSF',3,3,'2025-11-14 00:37:08','2025-11-14 00:37:47','',2,'09854010922'),(109,47,7,1,'PDM-2024-003707','11/05/1928','Lambakin','2nd/1st','Lambakin','PDM','Abangan Sur',3,2,'2025-11-14 00:43:48','2025-11-14 00:45:44','',2,'09854010922');
/*!40000 ALTER TABLE `request` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `request_history`
--

DROP TABLE IF EXISTS `request_history`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `request_history` (
  `id` int NOT NULL AUTO_INCREMENT,
  `request_id` int NOT NULL,
  `changed_by` int NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `notes` text,
  `request_status_id` int NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id` (`id`),
  KEY `request_id` (`request_id`),
  KEY `changed_by` (`changed_by`),
  KEY `request_status_id` (`request_status_id`),
  CONSTRAINT `request_history_ibfk_1` FOREIGN KEY (`request_id`) REFERENCES `request` (`id`),
  CONSTRAINT `request_history_ibfk_2` FOREIGN KEY (`changed_by`) REFERENCES `user` (`id`),
  CONSTRAINT `request_history_ibfk_3` FOREIGN KEY (`request_status_id`) REFERENCES `request_status` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=108 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `request_history`
--

LOCK TABLES `request_history` WRITE;
/*!40000 ALTER TABLE `request_history` DISABLE KEYS */;
INSERT INTO `request_history` VALUES (85,104,22,'2025-11-10 00:58:57','',3),(86,103,22,'2025-11-10 00:59:00','',3),(87,104,15,'2025-11-10 01:00:31','',5),(88,104,15,'2025-11-10 01:00:36','',7),(89,103,15,'2025-11-10 01:00:40','',5),(90,103,4,'2025-11-10 01:01:11','',5),(91,103,15,'2025-11-10 01:02:29','',7),(92,105,22,'2025-11-10 01:27:51','',3),(93,105,15,'2025-11-10 01:28:08','',5),(94,105,4,'2025-11-10 01:56:38','',5),(95,105,4,'2025-11-10 02:02:41','',5),(96,106,22,'2025-11-10 02:30:04','',3),(97,106,15,'2025-11-10 02:30:15','',5),(98,107,22,'2025-11-10 11:26:00','',3),(99,107,45,'2025-11-10 11:26:43','',5),(100,105,4,'2025-11-11 11:38:31','',7),(101,108,4,'2025-11-13 16:37:30','',3),(102,108,4,'2025-11-13 16:37:32','',5),(103,108,4,'2025-11-13 16:37:47','',7),(104,106,15,'2025-11-13 16:40:42','',7),(105,109,22,'2025-11-13 16:45:14','',3),(106,109,45,'2025-11-13 16:45:30','',5),(107,109,45,'2025-11-13 16:45:44','',7);
/*!40000 ALTER TABLE `request_history` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `request_status`
--

DROP TABLE IF EXISTS `request_status`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `request_status` (
  `id` int NOT NULL AUTO_INCREMENT,
  `type` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `request_status`
--

LOCK TABLES `request_status` WRITE;
/*!40000 ALTER TABLE `request_status` DISABLE KEYS */;
INSERT INTO `request_status` VALUES (1,'AWAITING_PAYMENT'),(2,'PAYMENT_SUBMITTED'),(3,'PAYMENT_VERIFIED'),(4,'PAYMENT_REJECTED'),(5,'PROCESSING_DOCUMENT'),(6,'READY_FOR_RELEASE'),(7,'RELEASED'),(8,'COMPLETED');
/*!40000 ALTER TABLE `request_status` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `requested_document`
--

DROP TABLE IF EXISTS `requested_document`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `requested_document` (
  `id` int NOT NULL AUTO_INCREMENT,
  `document_id` int NOT NULL,
  `quantity` int NOT NULL,
  `total_price` int NOT NULL,
  `request_id` int NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id` (`id`),
  KEY `document_id` (`document_id`),
  KEY `request_id` (`request_id`),
  CONSTRAINT `requested_document_ibfk_1` FOREIGN KEY (`document_id`) REFERENCES `document` (`id`),
  CONSTRAINT `requested_document_ibfk_2` FOREIGN KEY (`request_id`) REFERENCES `request` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=180 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `requested_document`
--

LOCK TABLES `requested_document` WRITE;
/*!40000 ALTER TABLE `requested_document` DISABLE KEYS */;
INSERT INTO `requested_document` VALUES (169,1,1,200,103),(170,2,1,200,104),(171,1,1,200,105),(172,3,1,200,105),(173,2,1,200,105),(174,10,1,50,106),(175,2,1,200,107),(176,1,1,200,107),(177,2,1,200,108),(178,4,1,200,108),(179,9,1,50,109);
/*!40000 ALTER TABLE `requested_document` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `role`
--

DROP TABLE IF EXISTS `role`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `role` (
  `id` int NOT NULL AUTO_INCREMENT,
  `type` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `role`
--

LOCK TABLES `role` WRITE;
/*!40000 ALTER TABLE `role` DISABLE KEYS */;
INSERT INTO `role` VALUES (1,'Admin'),(2,'Accounting'),(3,'Staff'),(4,'Student');
/*!40000 ALTER TABLE `role` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `student_status`
--

DROP TABLE IF EXISTS `student_status`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `student_status` (
  `id` int NOT NULL AUTO_INCREMENT,
  `type` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `student_status`
--

LOCK TABLES `student_status` WRITE;
/*!40000 ALTER TABLE `student_status` DISABLE KEYS */;
INSERT INTO `student_status` VALUES (1,'Alumnus'),(2,'Not Enrolled'),(3,'Enrolled');
/*!40000 ALTER TABLE `student_status` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `system_email_service_credential`
--

DROP TABLE IF EXISTS `system_email_service_credential`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `system_email_service_credential` (
  `id` int NOT NULL AUTO_INCREMENT,
  `provider_name` varchar(100) NOT NULL DEFAULT 'default',
  `email` varchar(50) NOT NULL,
  `app_password` varchar(50) NOT NULL,
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `system_email_service_credential`
--

LOCK TABLES `system_email_service_credential` WRITE;
/*!40000 ALTER TABLE `system_email_service_credential` DISABLE KEYS */;
INSERT INTO `system_email_service_credential` VALUES (1,'Gmail','noreply.amaialms@gmail.com','nlbv kvdt nkyr ftob','2025-10-31 05:51:03','2025-11-02 11:53:01');
/*!40000 ALTER TABLE `system_email_service_credential` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `id` int NOT NULL AUTO_INCREMENT,
  `role_id` int NOT NULL,
  `firstname` varchar(255) NOT NULL,
  `lastname` varchar(255) NOT NULL,
  `middlename` varchar(255) DEFAULT NULL,
  `email` varchar(255) NOT NULL,
  `password_hash` varchar(255) NOT NULL,
  `user_status_id` int DEFAULT '1',
  PRIMARY KEY (`id`),
  UNIQUE KEY `id` (`id`),
  UNIQUE KEY `email` (`email`),
  KEY `role_id` (`role_id`),
  KEY `user_status_id` (`user_status_id`),
  CONSTRAINT `user_ibfk_1` FOREIGN KEY (`role_id`) REFERENCES `role` (`id`),
  CONSTRAINT `user_ibfk_2` FOREIGN KEY (`user_status_id`) REFERENCES `user_status` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=48 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (4,1,'Mark','Victoriano','Macabale','admin@gmail.com','$2a$12$lKsy3fqn443NmkLCQUX6Z.Qmxkl8DBdzKIaVq1LEP11SIbtO6Yjne',1),(15,3,'Erwin','Capiping','Butete','staff@gmail.com','$2a$12$ZXTDCMlyJGOVS6BPLRfMr./MURJRuXQiffyp7Il82CwYzqKvpLrn2',3),(22,2,'Tony','Kalto','Yumul','accounting@gmail.com','$2a$12$Ov8yUcytLMDRXG0PPvvqf.PYt2pBpZFXLVHUwqjeDgHdrEGjIQSqu',1),(30,4,'Jejomar','Magallanes','Ong','student@gmail.com','$2a$12$uszqsxxlNyKjRr/i26UOr.zPyWSxsXjDjr.g9X7KnmB1KwIabS.WG',1),(31,4,'Jiro','Espinosa','Medina','student2@gmail.com','$2a$12$NF5NNe2EkcP6To4F0/G0fe.3N/fE.GBeWQGlZkaJb0eUYkSC4JvnG',3),(32,4,'Nathaniel','Arrelano','Guinto','student3@gmail.com','$2a$12$cNNi5145LiAe/b/GjKLFje2S92CxjEWrnIph/PfrJQPabfhmkqBRS',2),(33,4,'Aiden','Nicolas','Bernardino','Student4@gmail.com','$2a$12$4lAMeeg5quwL4oxyxVVBVOb11EO3t2Oinb.AC6kQhiM3qeyiOXEc.',1),(34,4,'Jess','Malabanan','del Mundo','Student5@gmail.com','$2a$12$ybEbmQGTUGx0RCUszmp3cONRhUDfRcJRlZIFSX325IhGtW8YCxRcm',1),(35,4,'John Lloyd','Eugenio','Alcantara','student6@gmail.com','$2a$12$04xgGWgv0IkX6paEoIujpuvScUBEX.eeOXbaYeBjWkfJ/VDcqSGCC',1),(36,4,'Ezekiel','Gabriel','Carpio','student7@gmail.com','$2a$12$BgXMMA36YwqqvMtM7wN8dOuW.9.Fh/6dmjxLOcId9hfX9MwO8HjBG',1),(37,4,'Luca','Manuel','Andres','student8@gmail.com','$2a$12$gnZg3heMKDzQTdNwpj5VTOF8r4h80Fy3d3WV5jGbTbg9.2m8Ux5zu',1),(38,4,'Fraley','Dela Cruz','Toledo','student9@gmail.com','$2a$12$uqzVuFhYarh9njTc0/uXo.z6VKNK6EtO9kg/5WtpJbOqrK4Gvpftu',1),(39,4,'Axel','Martinez','Cabrera','student10@gmail.com','$2a$12$s1bmakSsK1BJEqej8tJNsuZx8TeYyw5aY4J1BqAsQg5/xIqMLlqf.',1),(40,4,'Justine','Caballero','Cayabyab','student11@gmail.com','$2a$12$cbkEV3MLBhiMUxWmuG1YmOPpp8/gBP9OgKW9VTvx2E5swrbG2JpnK',1),(41,4,'Dwayne','Manuel','Macaraeg','student12@gmail.com','$2a$12$J3pKth/RnPkyyWToN4m9cOm9AItGaoZlFqY74WRtb7xksUnxZbt0G',1),(42,4,'Ash','Bautista','Bartolome','student13@gmail.com','$2a$12$tz99cYNHTDcxYbGXMXhtzOVp9pv8FnswxLf45BNz5cXrW8Y8EGwF2',1),(43,4,'Cedric','Concepcion','Cordero','student14@gmail.com','$2a$12$iuTQvnAqKxHHAP8QLa9X9./pu7fi8h7PQNPs0YxCGhlKsF4qjmPNO',1),(44,4,'Kyle','Villar','Sanchez','student15@gmail.com','$2a$12$L55yXVL6oF5KHlgugiG6LuDRD7ffNd6nNcsgx.qQUnVSr.jgqYltu',1),(45,3,'Abi','Villanueva','Husto','staff2@gmail.com','$2a$12$M92DqFtbT73N1dcy19yZdeVj7YE2P6rtKuhN8NzPaITH2MwWsXSqS',1),(46,4,'Joseph','Joestar','Wew','josephjoestarwew@gmail.com','$2a$12$WxCo8ST3ahdwyZnK.iFJ7.Iq4tKqMbtZFUSS9deCK37p5f8Ebt2Jm',3),(47,4,'Mark Joseph','Victoriano','Macabale','markjosephvictoriano20@gmail.com','$2a$12$e4B6zk3XNaBdggVyhKVliOTBXuanLsEYWkG0sOWAGtyhQ3KOaLgA2',3);
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_status`
--

DROP TABLE IF EXISTS `user_status`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_status` (
  `id` int NOT NULL AUTO_INCREMENT,
  `status_name` varchar(50) NOT NULL,
  `description` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_status`
--

LOCK TABLES `user_status` WRITE;
/*!40000 ALTER TABLE `user_status` DISABLE KEYS */;
INSERT INTO `user_status` VALUES (1,'Active','User account is active and can log in'),(2,'Inactive','User account is disabled'),(3,'To_Change_Password','User is required to change password on next login');
/*!40000 ALTER TABLE `user_status` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-11-14  1:33:52
