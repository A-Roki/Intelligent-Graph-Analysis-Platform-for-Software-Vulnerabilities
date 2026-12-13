-- MySQL dump 10.13  Distrib 8.0.34, for macos13 (arm64)
--
-- Host: 124.156.201.114    Database: rissplat
-- ------------------------------------------------------
-- Server version	8.0.11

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
-- Table structure for table `vul_llm`
--

DROP TABLE IF EXISTS `vul_llm`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `vul_llm` (
  `ID` int(11) NOT NULL AUTO_INCREMENT,
  `llmID` varchar(45) NOT NULL,
  `fromID` varchar(45) DEFAULT NULL,
  `fileName` varchar(45) DEFAULT NULL,
  `uploadSrc` varchar(200) DEFAULT NULL,
  `addTime` datetime DEFAULT CURRENT_TIMESTAMP,
  `finishTime` datetime DEFAULT NULL,
  `state` int(11) NOT NULL DEFAULT '0' COMMENT '0: 无任何操作  1: 处理完成  2: 正在处理  3: 处理失败  4: 处理超时  5: token超4k',
  `model` varchar(45) DEFAULT NULL,
  `result` varchar(1000) DEFAULT NULL,
  `ava` varchar(45) NOT NULL DEFAULT '1',
  PRIMARY KEY (`ID`)
) ENGINE=InnoDB AUTO_INCREMENT=53 DEFAULT CHARSET=utf8;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `vul_llm`
--

LOCK TABLES `vul_llm` WRITE;
/*!40000 ALTER TABLE `vul_llm` DISABLE KEYS */;
/*!40000 ALTER TABLE `vul_llm` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2024-11-01  9:28:27
