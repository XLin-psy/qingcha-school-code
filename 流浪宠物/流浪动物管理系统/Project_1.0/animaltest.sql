/*
SQLyog Ultimate v12.5.1 (64 bit)
MySQL - 8.0.22 : Database - strayanimals
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`strayanimals` /*!40100 DEFAULT CHARACTER SET utf8 */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `strayanimals`;

/*Table structure for table `admin` */

DROP TABLE IF EXISTS `admin`;

CREATE TABLE `admin` (
  `AdminID` int NOT NULL,
  `UserName` varchar(20) NOT NULL,
  `Account` varchar(20) NOT NULL,
  `PassWord` varchar(20) NOT NULL,
  `Email` varchar(20) NOT NULL,
  `LastDate` datetime DEFAULT NULL,
  `Telephone` varchar(11) NOT NULL,
  PRIMARY KEY (`AdminID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Data for the table `admin` */

insert  into `admin`(`AdminID`,`UserName`,`Account`,`PassWord`,`Email`,`LastDate`,`Telephone`) values (1,'Jack','520','520','1139049948@qq.com','2021-01-17 20:54:41','18740333822');

/*Table structure for table `adoptrelationship` */

DROP TABLE IF EXISTS `adoptrelationship`;

CREATE TABLE `adoptrelationship` (
  `ID` int NOT NULL,
  `UserID` int NOT NULL,
  `AnimalID` int NOT NULL,
  `AdoptDate` datetime DEFAULT NULL,
  `AdminID` int DEFAULT NULL,
  `State` int NOT NULL,
  `DealWith` int NOT NULL,
  PRIMARY KEY (`UserID`,`AnimalID`),
  KEY `FK_Reference_2` (`AnimalID`),
  KEY `FK_Reference_3` (`AdminID`),
  KEY `ID` (`ID`),
  CONSTRAINT `FK_Reference_1` FOREIGN KEY (`UserID`) REFERENCES `user` (`UserID`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `FK_Reference_2` FOREIGN KEY (`AnimalID`) REFERENCES `animal` (`AnimalID`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `FK_Reference_3` FOREIGN KEY (`AdminID`) REFERENCES `admin` (`AdminID`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Data for the table `adoptrelationship` */

/*Table structure for table `animal` */

DROP TABLE IF EXISTS `animal`;

CREATE TABLE `animal` (
  `AnimalID` int NOT NULL,
  `UserID` int NOT NULL,
  `FindDate` date NOT NULL,
  `VarietiesID` int NOT NULL,
  `Photo` mediumblob,
  `Sex` int NOT NULL,
  `Activity` varchar(255) NOT NULL,
  `Conditions` varchar(255) DEFAULT NULL,
  `State` int NOT NULL,
  `Describe` varchar(255) DEFAULT NULL,
  `AnimalName` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`AnimalID`),
  KEY `animal_varieties` (`VarietiesID`),
  KEY `animal_user` (`UserID`),
  CONSTRAINT `animal_user` FOREIGN KEY (`UserID`) REFERENCES `user` (`UserID`),
  CONSTRAINT `animal_varieties` FOREIGN KEY (`VarietiesID`) REFERENCES `varieties` (`VarietiesID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Data for the table `animal` */

/*Table structure for table `notice` */

DROP TABLE IF EXISTS `notice`;

CREATE TABLE `notice` (
  `NoticeID` int NOT NULL,
  `AnimalName` varchar(20) NOT NULL,
  `UserID` int NOT NULL,
  `LostDate` date DEFAULT NULL,
  `VarietiesID` int NOT NULL,
  `Photo` mediumblob,
  `Sex` int NOT NULL,
  `Describe` varchar(255) DEFAULT NULL,
  `State` int NOT NULL,
  `RetrieveDate` date DEFAULT NULL,
  `LostPlace` varchar(255) DEFAULT NULL,
  `releaseDate` datetime DEFAULT NULL,
  PRIMARY KEY (`NoticeID`),
  KEY `FK_Reference_4` (`UserID`),
  KEY `FK_notcice_varieties` (`VarietiesID`),
  CONSTRAINT `FK_notcice_varieties` FOREIGN KEY (`VarietiesID`) REFERENCES `varieties` (`VarietiesID`),
  CONSTRAINT `FK_Reference_4` FOREIGN KEY (`UserID`) REFERENCES `user` (`UserID`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Data for the table `notice` */

/*Table structure for table `user` */

DROP TABLE IF EXISTS `user`;

CREATE TABLE `user` (
  `UserID` int NOT NULL AUTO_INCREMENT,
  `Account` varchar(20) NOT NULL,
  `PassWord` varchar(20) NOT NULL,
  `UserName` varchar(20) NOT NULL,
  `Address` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `Sex` int DEFAULT NULL,
  `Birthday` date DEFAULT NULL,
  `Photo` mediumblob,
  `NickName` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `EditTime` date DEFAULT NULL,
  `Telephone` varchar(11) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `Experience` int DEFAULT NULL,
  PRIMARY KEY (`UserID`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8;

/*Data for the table `user` */

/*Table structure for table `varieties` */

DROP TABLE IF EXISTS `varieties`;

CREATE TABLE `varieties` (
  `VarietiesID` int NOT NULL,
  `name` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  PRIMARY KEY (`VarietiesID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Data for the table `varieties` */

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
