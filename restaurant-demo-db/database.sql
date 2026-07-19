/*
SQLyog Community v13.1.6 (64 bit)
MySQL - 8.0.11 : Database - test
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`test` /*!40100 DEFAULT CHARACTER SET utf8 */;

USE `test`;

/*Table structure for table `restaurant_admin` */

DROP TABLE IF EXISTS `restaurant_admin`;

CREATE TABLE `restaurant_admin` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(32) DEFAULT NULL COMMENT '用户名',
  `password` varchar(32) DEFAULT NULL COMMENT '密码',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8;

/*Data for the table `restaurant_admin` */

insert  into `restaurant_admin`(`id`,`username`,`password`) values 
(1,'admin','111111'),
(2,'test','111111');

/*Table structure for table `restaurant_category` */

DROP TABLE IF EXISTS `restaurant_category`;

CREATE TABLE `restaurant_category` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(16) DEFAULT NULL COMMENT '名称',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8;

/*Data for the table `restaurant_category` */

insert  into `restaurant_category`(`id`,`name`) values 
(1,'餐具'),
(2,'川香麻辣'),
(3,'爽口凉菜'),
(4,'酒水'),
(5,'东北菜'),
(7,'主食');

/*Table structure for table `restaurant_customer` */

DROP TABLE IF EXISTS `restaurant_customer`;

CREATE TABLE `restaurant_customer` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `mobile` varchar(16) DEFAULT NULL COMMENT '手机号',
  `name` varchar(16) DEFAULT NULL COMMENT '姓名',
  `balance` double(10,2) DEFAULT NULL COMMENT '余额',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

/*Data for the table `restaurant_customer` */

insert  into `restaurant_customer`(`id`,`mobile`,`name`,`balance`) values 
(1,'13100001111','张民',0.00),
(2,'13100002222','李女士',0.00);

/*Table structure for table `restaurant_dish` */

DROP TABLE IF EXISTS `restaurant_dish`;

CREATE TABLE `restaurant_dish` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(16) DEFAULT NULL COMMENT '菜名',
  `price` double(10,2) DEFAULT NULL COMMENT '价格',
  `category_id` int(11) DEFAULT NULL COMMENT '分类id',
  `category_name` varchar(16) DEFAULT NULL COMMENT '分类名',
  `info` varchar(50) DEFAULT NULL COMMENT '介绍',
  `status` varchar(16) DEFAULT NULL COMMENT '状态',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8;

/*Data for the table `restaurant_dish` */

insert  into `restaurant_dish`(`id`,`name`,`price`,`category_id`,`category_name`,`info`,`status`) values 
(1,'消毒餐具',2.00,1,'餐具','','上架'),
(2,'鱼香肉丝',39.90,2,'川香麻辣','下饭神器','上架'),
(3,'干锅土豆片',24.90,2,'川香麻辣','','上架'),
(4,'地三鲜',29.90,5,'东北菜','','上架'),
(5,'可口可乐',9.00,4,'酒水','','上架'),
(6,'手撕包菜',21.90,2,'川香麻辣','','上架'),
(7,'米饭',2.00,7,'主食','','上架'),
(9,'皮蛋豆腐',19.90,3,'爽口凉菜','','上架');

/*Table structure for table `restaurant_item` */

DROP TABLE IF EXISTS `restaurant_item`;

CREATE TABLE `restaurant_item` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `dish` varchar(16) DEFAULT NULL COMMENT '菜品',
  `price` double(10,2) DEFAULT NULL COMMENT '单价',
  `num` int(11) DEFAULT NULL COMMENT '数量',
  `amount` double(10,2) DEFAULT NULL COMMENT '总价',
  `order_id` int(11) DEFAULT NULL COMMENT '订单',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8;

/*Data for the table `restaurant_item` */

insert  into `restaurant_item`(`id`,`dish`,`price`,`num`,`amount`,`order_id`) values 
(1,'消毒餐具',2.00,2,4.00,1),
(2,'鱼香肉丝',39.90,1,39.90,1),
(3,'干锅土豆片',24.90,1,24.90,1),
(4,'米饭',2.00,2,4.00,1),
(5,'消毒餐具',2.00,2,4.00,2),
(6,'鱼香肉丝',39.90,1,39.90,2),
(7,'手撕包菜',21.90,1,21.90,2),
(8,'可口可乐',9.00,2,18.00,2);

/*Table structure for table `restaurant_order` */

DROP TABLE IF EXISTS `restaurant_order`;

CREATE TABLE `restaurant_order` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `table_id` varchar(16) DEFAULT NULL COMMENT '桌号',
  `created_time` varchar(20) DEFAULT NULL COMMENT '时间',
  `amount` double(10,2) DEFAULT NULL COMMENT '金额',
  `status` varchar(16) DEFAULT NULL COMMENT '状态',
  `remark` varchar(50) DEFAULT NULL COMMENT '备注',
  `coupon` double(10,2) DEFAULT NULL COMMENT '优惠',
  `customer` varchar(16) DEFAULT NULL COMMENT '会员信息',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

/*Data for the table `restaurant_order` */

insert  into `restaurant_order`(`id`,`table_id`,`created_time`,`amount`,`status`,`remark`,`coupon`,`customer`) values 
(1,'2号桌','2024-08-23 18:10:28',120.70,'已结账','免辣',0.70,'13100001111'),
(2,'1号桌','2024-08-23 18:13:47',83.80,'未结账','',0.00,NULL);

/*Table structure for table `restaurant_record` */

DROP TABLE IF EXISTS `restaurant_record`;

CREATE TABLE `restaurant_record` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `mobile` varchar(16) DEFAULT NULL COMMENT '手机号',
  `created_time` varchar(20) DEFAULT NULL COMMENT '时间',
  `amount` double(10,2) DEFAULT NULL COMMENT '交易金额',
  `balance` double(10,2) DEFAULT NULL COMMENT '余额',
  `detail` varchar(20) DEFAULT NULL COMMENT '交易内容',
  `remark` varchar(20) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8;

/*Data for the table `restaurant_record` */

insert  into `restaurant_record`(`id`,`mobile`,`created_time`,`amount`,`balance`,`detail`,`remark`) values 
(1,'13100001111','2024-08-23 18:17:51',10.00,10.00,'充值',''),
(2,'13100001111','2024-08-23 18:18:24',10.00,0.00,'消费','1');

/*Table structure for table `restaurant_table` */

DROP TABLE IF EXISTS `restaurant_table`;

CREATE TABLE `restaurant_table` (
  `id` varchar(16) NOT NULL COMMENT '桌号',
  `type` varchar(16) DEFAULT NULL COMMENT '类型',
  `seat` varchar(16) DEFAULT NULL COMMENT '座位数',
  `status` varchar(16) DEFAULT NULL COMMENT '状态',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Data for the table `restaurant_table` */

insert  into `restaurant_table`(`id`,`type`,`seat`,`status`) values 
('1号桌','大厅','4人桌','有客'),
('2号桌','大厅','4人桌','有客'),
('3号桌','大厅','8人桌','空闲'),
('4号桌','大厅','8人桌','空闲'),
('5号桌','大厅','6人桌','空闲'),
('666','包间','12人桌','空闲'),
('6号桌','大厅','3人桌','空闲'),
('888','包间','12人桌','空闲'),
('999','大厅','12人桌','空闲');

/*Table structure for table `restaurant_user` */

DROP TABLE IF EXISTS `restaurant_user`;

CREATE TABLE `restaurant_user` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(32) DEFAULT NULL COMMENT '用户名',
  `password` varchar(32) DEFAULT NULL COMMENT '密码',
  `name` varchar(32) DEFAULT NULL COMMENT '姓名',
  `gender` varchar(32) DEFAULT NULL COMMENT '性别',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8;

/*Data for the table `restaurant_user` */

insert  into `restaurant_user`(`id`,`username`,`password`,`name`,`gender`) values 
(1,'zhangsan','111111','张三','男'),
(3,'lisi','111111','李四','女'),
(4,'wangwu','111111','王五','女');

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
