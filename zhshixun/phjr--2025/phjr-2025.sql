/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80030 (8.0.30)
 Source Host           : localhost:3306
 Source Schema         : phjr-2025

 Target Server Type    : MySQL
 Target Server Version : 80030 (8.0.30)
 File Encoding         : 65001

 Date: 04/12/2025 23:22:19
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for config
-- ----------------------------
DROP TABLE IF EXISTS `config`;
CREATE TABLE `config`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '配置参数名称',
  `value` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '配置参数值',
  `url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'url',
  `type` int NULL DEFAULT NULL COMMENT '参数类型',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 34 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '配置文件' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of config
-- ----------------------------
INSERT INTO `config` VALUES (1, 'picture1', 'upload/picture1.jpg', NULL, 1);
INSERT INTO `config` VALUES (2, 'picture2', 'upload/picture2.jpg', NULL, 1);
INSERT INTO `config` VALUES (3, 'picture3', 'upload/picture3.jpg', NULL, 1);
INSERT INTO `config` VALUES (7, 'APIKey', 'ihML0NfEM0jokUAuBD9tbYtW', NULL, 2);
INSERT INTO `config` VALUES (8, 'SecretKey', 'WK2bRUFf2uNe3oEoQXULpi8Y37aCvFdD', NULL, 2);
INSERT INTO `config` VALUES (11, 'baidu', '{\"appId\":\"49214550\",\"apiKey\":\"7Otjpv2kn0ljQk45qXOXh5MO\",\"secretKey\":\"BMfbXRbTIVaB4C3SbRTtGqDv1wHDvyXS\"}', NULL, 2);
INSERT INTO `config` VALUES (21, 'bLoginBackgroundImg', '', NULL, 3);
INSERT INTO `config` VALUES (22, 'bRegisterBackgroundImg', '', NULL, 3);
INSERT INTO `config` VALUES (23, 'bIndexBackgroundImg', '', NULL, 3);
INSERT INTO `config` VALUES (24, 'bTopLogo', '', NULL, 3);
INSERT INTO `config` VALUES (25, 'bHomeLogo', '', NULL, 3);
INSERT INTO `config` VALUES (26, 'fLoginBackgroundImg', '', NULL, 3);
INSERT INTO `config` VALUES (27, 'fRegisterBackgroudImg', '', NULL, 3);
INSERT INTO `config` VALUES (28, 'fTopLogo', '', NULL, 3);
INSERT INTO `config` VALUES (29, 'appLoginBackgroundImg', '', NULL, 3);
INSERT INTO `config` VALUES (30, 'appRegisterBackgroudImg', '', NULL, 3);
INSERT INTO `config` VALUES (31, 'appLoginLogo', '', NULL, 3);
INSERT INTO `config` VALUES (32, 'appRegLogo', '', NULL, 3);
INSERT INTO `config` VALUES (33, 'picture4', 'upload/1764687444010_170.gif', '', 1);

-- ----------------------------
-- Table structure for daihaikuan
-- ----------------------------
DROP TABLE IF EXISTS `daihaikuan`;
CREATE TABLE `daihaikuan`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `daikuanbianhao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款编号',
  `daikuanxiangmu` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款项目',
  `daikuantupian` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '贷款图片',
  `daikuanqixian` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款期限(月)',
  `daikuanlilv` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款利率',
  `daikuanjine` double NULL DEFAULT NULL COMMENT '贷款金额',
  `fangkuanshijian` datetime NULL DEFAULT NULL COMMENT '放款时间',
  `qiyebianhao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '企业编号',
  `qiyemingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '企业名称',
  `yinxingzhanghao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行账号',
  `yinxingmingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行名称',
  `haikuanzhuangtai` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '还款状态',
  `crossuserid` bigint NULL DEFAULT NULL COMMENT '跨表用户id',
  `crossrefid` bigint NULL DEFAULT NULL COMMENT '跨表主键id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '待还款' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of daihaikuan
-- ----------------------------
INSERT INTO `daihaikuan` VALUES (1, '2025-11-27 22:09:18', '贷款编号1', '电商运营贷', 'upload/daihaikuan_daikuantupian1.jpg,upload/daihaikuan_daikuantupian2.jpg,upload/daihaikuan_daikuantupian3.jpg', '3', '3.90%', 163, '2025-11-27 22:09:18', '007', '康泰医疗器械有限公司', '105', '太行发展银行', '已还款', 1, 1);
INSERT INTO `daihaikuan` VALUES (2, '2025-11-27 22:09:18', '贷款编号2', '设备采购贷', 'upload/daihaikuan_daikuantupian2.jpg,upload/daihaikuan_daikuantupian3.jpg,upload/daihaikuan_daikuantupian4.jpg', '27', '4.05%', 148, '2025-11-27 22:09:18', '004', '鑫盛国际贸易有限公司', '107', '绿洲惠民银行', '已还款', 2, 2);
INSERT INTO `daihaikuan` VALUES (3, '2025-11-27 22:09:18', '贷款编号3', '供应链协同贷', 'upload/daihaikuan_daikuantupian3.jpg,upload/daihaikuan_daikuantupian4.jpg,upload/daihaikuan_daikuantupian5.jpg', '7', '4.10%', 127, '2025-11-27 22:09:18', '010', '宏图广告传媒有限公司', '108', '中信银行中信卡', '已还款', 3, 3);
INSERT INTO `daihaikuan` VALUES (4, '2025-11-27 22:09:18', '贷款编号4', '科技企业创新贷', 'upload/daihaikuan_daikuantupian4.jpg,upload/daihaikuan_daikuantupian5.jpg,upload/daihaikuan_daikuantupian6.jpg', '4', '3.65%', 130, '2025-11-27 22:09:18', '011', '盛达农业发展有限公司', '104', '滨海发展银行', '已还款', 4, 4);
INSERT INTO `daihaikuan` VALUES (5, '2025-11-27 22:09:18', '贷款编号5', '园区互助贷', 'upload/daihaikuan_daikuantupian5.jpg,upload/daihaikuan_daikuantupian6.jpg,upload/daihaikuan_daikuantupian7.jpg', '2', '3.80%', 92, '2025-11-27 22:09:18', '009', '星辰教育培训有限公司', '103', '兴业银行兴业卡', '已还款', 5, 5);
INSERT INTO `daihaikuan` VALUES (6, '2025-11-27 22:09:18', '贷款编号6', '餐饮扩张贷', 'upload/daihaikuan_daikuantupian6.jpg,upload/daihaikuan_daikuantupian7.jpg,upload/daihaikuan_daikuantupian8.jpg', '20', '4.45%', 135, '2025-11-27 22:09:18', '017', '雅致装饰设计有限公司', '106', '光大银行阳光卡', '已还款', 6, 6);
INSERT INTO `daihaikuan` VALUES (7, '2025-11-27 22:09:18', '贷款编号7', '跨境贸易贷', 'upload/daihaikuan_daikuantupian7.jpg,upload/daihaikuan_daikuantupian8.jpg,upload/daihaikuan_daikuantupian1.jpg', '14', '3.95%', 109, '2025-11-27 22:09:18', '015', '博远企业管理咨询有限公司', '102', '西江惠民银行', '已还款', 7, 7);
INSERT INTO `daihaikuan` VALUES (9, '2025-12-03 22:19:17', '1764770177698', '学生创业贷', 'upload/1764770061516_428.png', '1', '1%', 10000, '2025-12-03 22:19:15', '111', 'hj123', '101', '东海浦发银行', '已还款', 28, 9);

-- ----------------------------
-- Table structure for daikuanfuwu
-- ----------------------------
DROP TABLE IF EXISTS `daikuanfuwu`;
CREATE TABLE `daikuanfuwu`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `daikuanxiangmu` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '贷款项目',
  `daikuantupian` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '贷款图片',
  `daikuanqixian` int NOT NULL COMMENT '贷款期限(月)',
  `daikuanlilv` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '贷款利率',
  `shenqingtiaojian` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '申请条件',
  `daikuanliucheng` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '贷款流程',
  `yinxingzhanghao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行账号',
  `yinxingmingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行名称',
  `clicktime` datetime NULL DEFAULT NULL COMMENT '最近点击时间',
  `clicknum` int NULL DEFAULT 0 COMMENT '点击次数',
  `discussnum` int NULL DEFAULT 0 COMMENT '评论数',
  `storeupnum` int NULL DEFAULT 0 COMMENT '收藏数',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '贷款服务' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of daikuanfuwu
-- ----------------------------
INSERT INTO `daikuanfuwu` VALUES (1, '2025-11-27 22:09:18', '电商运营贷', 'upload/1764861455739_616.png', 3, '3.90%', '电商入驻满1年近6个月流水超500万', '<p>线上提交流水证明资质审核自动授信签合同放款</p>', '105', '太行发展银行', '2025-12-04 23:17:27', 3, 0, 1);
INSERT INTO `daikuanfuwu` VALUES (2, '2025-11-27 22:09:18', '设备采购贷', 'upload/1764861503833_430.png', 27, '4.05%', '经营满2年有设备采购合同近1年无违法记录', '<p>提改造方案设备评估审核授信审批签约放款</p>', '107', '绿洲惠民银行', '2025-12-04 23:18:16', 4, 0, 2);
INSERT INTO `daikuanfuwu` VALUES (3, '2025-11-27 22:09:18', '供应链协同贷', 'upload/1764861537226_555.png', 7, '4.10%', '核心企业上下游合作满2年有稳定供货合同', '<p>核心企业推荐提合作证明审核授信签协议放款</p>', '108', '中信银行中信卡', '2025-12-04 23:18:49', 5, 0, 3);
INSERT INTO `daikuanfuwu` VALUES (4, '2025-11-27 22:09:18', '科技企业创新贷', 'upload/1764861481031_218.png', 4, '3.65%', '高新技术企业近2年研发投入占比超5%信用无逾期', '<p>提交项目报告资质审核技术评估授信签约放款</p>', '104', '滨海发展银行', '2025-12-04 23:17:49', 5, 0, 4);
INSERT INTO `daikuanfuwu` VALUES (5, '2025-11-27 22:09:18', '园区互助贷', 'upload/1764861424592_17.png', 2, '3.80%', '园区入驻满1年加入互助基金信用良好', '<p>园区推荐提互助证明审核授信签协议放款</p>', '103', '兴业银行兴业卡', '2025-12-04 23:16:54', 7, 0, 5);
INSERT INTO `daikuanfuwu` VALUES (6, '2025-11-27 22:09:18', '餐饮扩张贷', 'upload/1764861319125_532.png', 20, '4.45%', '连锁门店超3家近1年营收超800万卫生达标', '<p>提扩张方案门店评估资质审核授信审批放款</p>', '106', '光大银行阳光卡', '2025-12-04 23:15:10', 8, 0, 6);
INSERT INTO `daikuanfuwu` VALUES (7, '2025-11-27 22:09:18', '跨境贸易贷', 'upload/1764861383093_232.png', 14, '3.95%', '有进出口经营权近1年跨境营收超千万', '<p>提进出口合同报关单审核授信开信用证放款</p>', '102', '西江惠民银行', '2025-12-04 23:19:02', 12, 0, 7);
INSERT INTO `daikuanfuwu` VALUES (8, '2025-11-27 22:09:18', '文旅开发贷', 'upload/1764860353655_564.png,upload/1764860362801_921.png,upload/1764860367261_654.png', 6, '4.65%', '文旅企业注册满3年项目已备案有合规手续', '<p>提可行性报告实地调研风险评估授信签约放款</p>', '101', '东海浦发银行', '2025-12-04 22:58:48', 25, 0, 8);
INSERT INTO `daikuanfuwu` VALUES (9, '2025-12-03 21:54:42', '学生创业贷', 'upload/1764770061516_428.png', 1, '1%', '大学生', '<p>这是aaa</p>', '101', '东海浦发银行', '2025-12-04 22:09:06', 10, 0, 0);

-- ----------------------------
-- Table structure for daikuanjilu
-- ----------------------------
DROP TABLE IF EXISTS `daikuanjilu`;
CREATE TABLE `daikuanjilu`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `daikuanbianhao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款编号',
  `daikuanxiangmu` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款项目',
  `daikuantupian` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '贷款图片',
  `daikuanqixian` int NULL DEFAULT NULL COMMENT '贷款期限(月)',
  `daikuanlilv` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款利率',
  `daikuanjine` double NOT NULL COMMENT '贷款金额',
  `daikuanyongtu` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '贷款用途',
  `shenqingcailiao` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '申请材料',
  `daikuanshijian` datetime NULL DEFAULT NULL COMMENT '贷款时间',
  `yinxingzhanghao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行账号',
  `yinxingmingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行名称',
  `qiyebianhao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '企业编号',
  `qiyemingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '企业名称',
  `renlianshibie` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '人脸识别',
  `daikuanjifen` int NULL DEFAULT NULL COMMENT '贷款积分',
  `sfsh` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '审核回复',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `daikuanbianhao`(`daikuanbianhao` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '贷款记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of daikuanjilu
-- ----------------------------
INSERT INTO `daikuanjilu` VALUES (1, '2025-11-27 22:09:18', '1111111111', '电商运营贷', 'upload/daikuanjilu_daikuantupian1.jpg,upload/daikuanjilu_daikuantupian2.jpg,upload/daikuanjilu_daikuantupian3.jpg', 3, '3.90%', 163, '买设备', '', '2025-11-27 22:09:18', '105', '太行发展银行', '007', '康泰医疗器械有限公司', 'upload/daikuanjilu_renlianshibie1.jpg,upload/daikuanjilu_renlianshibie2.jpg,upload/daikuanjilu_renlianshibie3.jpg', 1, '是', '');
INSERT INTO `daikuanjilu` VALUES (2, '2025-11-27 22:09:18', '2222222222', '设备采购贷', 'upload/daikuanjilu_daikuantupian2.jpg,upload/daikuanjilu_daikuantupian3.jpg,upload/daikuanjilu_daikuantupian4.jpg', 27, '4.05%', 148, '买设备', '', '2025-11-27 22:09:18', '107', '绿洲惠民银行', '004', '鑫盛国际贸易有限公司', 'upload/daikuanjilu_renlianshibie2.jpg,upload/daikuanjilu_renlianshibie3.jpg,upload/daikuanjilu_renlianshibie4.jpg', 2, '是', '');
INSERT INTO `daikuanjilu` VALUES (3, '2025-11-27 22:09:18', '3333333333', '供应链协同贷', 'upload/daikuanjilu_daikuantupian3.jpg,upload/daikuanjilu_daikuantupian4.jpg,upload/daikuanjilu_daikuantupian5.jpg', 7, '4.10%', 127, '买设备', '', '2025-11-27 22:09:18', '108', '中信银行中信卡', '010', '宏图广告传媒有限公司', 'upload/daikuanjilu_renlianshibie3.jpg,upload/daikuanjilu_renlianshibie4.jpg,upload/daikuanjilu_renlianshibie5.jpg', 3, '是', '');
INSERT INTO `daikuanjilu` VALUES (4, '2025-11-27 22:09:18', '4444444444', '科技企业创新贷', 'upload/daikuanjilu_daikuantupian4.jpg,upload/daikuanjilu_daikuantupian5.jpg,upload/daikuanjilu_daikuantupian6.jpg', 4, '3.65%', 130, '买设备', '', '2025-11-27 22:09:18', '104', '滨海发展银行', '011', '盛达农业发展有限公司', 'upload/daikuanjilu_renlianshibie4.jpg,upload/daikuanjilu_renlianshibie5.jpg,upload/daikuanjilu_renlianshibie6.jpg', 4, '是', '');
INSERT INTO `daikuanjilu` VALUES (5, '2025-11-27 22:09:18', '5555555555', '园区互助贷', 'upload/daikuanjilu_daikuantupian5.jpg,upload/daikuanjilu_daikuantupian6.jpg,upload/daikuanjilu_daikuantupian7.jpg', 2, '3.80%', 92, '买设备', '', '2025-11-27 22:09:18', '103', '兴业银行兴业卡', '009', '星辰教育培训有限公司', 'upload/daikuanjilu_renlianshibie5.jpg,upload/daikuanjilu_renlianshibie6.jpg,upload/daikuanjilu_renlianshibie7.jpg', 5, '是', '');
INSERT INTO `daikuanjilu` VALUES (6, '2025-11-27 22:09:18', '6666666666', '餐饮扩张贷', 'upload/daikuanjilu_daikuantupian6.jpg,upload/daikuanjilu_daikuantupian7.jpg,upload/daikuanjilu_daikuantupian8.jpg', 20, '4.45%', 135, '买设备', '', '2025-11-27 22:09:18', '106', '光大银行阳光卡', '017', '雅致装饰设计有限公司', 'upload/daikuanjilu_renlianshibie6.jpg,upload/daikuanjilu_renlianshibie7.jpg,upload/daikuanjilu_renlianshibie8.jpg', 6, '是', '');
INSERT INTO `daikuanjilu` VALUES (7, '2025-11-27 22:09:18', '7777777777', '跨境贸易贷', 'upload/daikuanjilu_daikuantupian7.jpg,upload/daikuanjilu_daikuantupian8.jpg,upload/daikuanjilu_daikuantupian1.jpg', 14, '3.95%', 109, '买设备', '', '2025-11-27 22:09:18', '102', '西江惠民银行', '015', '博远企业管理咨询有限公司', 'upload/daikuanjilu_renlianshibie7.jpg,upload/daikuanjilu_renlianshibie8.jpg,upload/daikuanjilu_renlianshibie1.jpg', 7, '是', '');
INSERT INTO `daikuanjilu` VALUES (8, '2025-11-27 22:09:18', '8888888888', '文旅开发贷', 'upload/daikuanjilu_daikuantupian8.jpg,upload/daikuanjilu_daikuantupian1.jpg,upload/daikuanjilu_daikuantupian2.jpg', 6, '4.65%', 156, '买设备', '', '2025-11-27 22:09:18', '101', '东海浦发银行', '018', '顺达五金制品有限公司', 'upload/daikuanjilu_renlianshibie8.jpg,upload/daikuanjilu_renlianshibie1.jpg,upload/daikuanjilu_renlianshibie2.jpg', 8, '是', '');

-- ----------------------------
-- Table structure for daiqianyue
-- ----------------------------
DROP TABLE IF EXISTS `daiqianyue`;
CREATE TABLE `daiqianyue`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `daikuanbianhao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款编号',
  `daikuanxiangmu` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款项目',
  `daikuantupian` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '贷款图片',
  `daikuanqixian` int NULL DEFAULT NULL COMMENT '贷款期限(月)',
  `daikuanlilv` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款利率',
  `daikuanjine` double NULL DEFAULT NULL COMMENT '贷款金额',
  `qianyuecailiao` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '签约材料',
  `qianyuezhuangtai` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '签约状态',
  `yinxingzhanghao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行账号',
  `yinxingmingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行名称',
  `qiyebianhao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '企业编号',
  `qiyemingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '企业名称',
  `crossuserid` bigint NULL DEFAULT NULL COMMENT '跨表用户id',
  `crossrefid` bigint NULL DEFAULT NULL COMMENT '跨表主键id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '风控数据' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of daiqianyue
-- ----------------------------
INSERT INTO `daiqianyue` VALUES (1, '2025-11-27 22:09:18', '贷款编号1', '电商运营贷', 'upload/daiqianyue_daikuantupian1.jpg,upload/daiqianyue_daikuantupian2.jpg,upload/daiqianyue_daikuantupian3.jpg', 3, '3.90%', 163, '', '已签约', '105', '太行发展银行', '007', '康泰医疗器械有限公司', 1, 1);
INSERT INTO `daiqianyue` VALUES (2, '2025-11-27 22:09:18', '贷款编号2', '设备采购贷', 'upload/daiqianyue_daikuantupian2.jpg,upload/daiqianyue_daikuantupian3.jpg,upload/daiqianyue_daikuantupian4.jpg', 27, '4.05%', 148, '', '已签约', '107', '绿洲惠民银行', '004', '鑫盛国际贸易有限公司', 2, 2);
INSERT INTO `daiqianyue` VALUES (3, '2025-11-27 22:09:18', '贷款编号3', '供应链协同贷', 'upload/daiqianyue_daikuantupian3.jpg,upload/daiqianyue_daikuantupian4.jpg,upload/daiqianyue_daikuantupian5.jpg', 7, '4.10%', 127, '', '已签约', '108', '中信银行中信卡', '010', '宏图广告传媒有限公司', 3, 3);
INSERT INTO `daiqianyue` VALUES (4, '2025-11-27 22:09:18', '贷款编号4', '科技企业创新贷', 'upload/daiqianyue_daikuantupian4.jpg,upload/daiqianyue_daikuantupian5.jpg,upload/daiqianyue_daikuantupian6.jpg', 4, '3.65%', 130, '', '已签约', '104', '滨海发展银行', '011', '盛达农业发展有限公司', 4, 4);
INSERT INTO `daiqianyue` VALUES (5, '2025-11-27 22:09:18', '贷款编号5', '园区互助贷', 'upload/daiqianyue_daikuantupian5.jpg,upload/daiqianyue_daikuantupian6.jpg,upload/daiqianyue_daikuantupian7.jpg', 2, '3.80%', 92, '', '已签约', '103', '兴业银行兴业卡', '009', '星辰教育培训有限公司', 5, 5);
INSERT INTO `daiqianyue` VALUES (6, '2025-11-27 22:09:18', '贷款编号6', '餐饮扩张贷', 'upload/daiqianyue_daikuantupian6.jpg,upload/daiqianyue_daikuantupian7.jpg,upload/daiqianyue_daikuantupian8.jpg', 20, '4.45%', 135, '', '已签约', '106', '光大银行阳光卡', '017', '雅致装饰设计有限公司', 6, 6);
INSERT INTO `daiqianyue` VALUES (7, '2025-11-27 22:09:18', '贷款编号7', '跨境贸易贷', 'upload/daiqianyue_daikuantupian7.jpg,upload/daiqianyue_daikuantupian8.jpg,upload/daiqianyue_daikuantupian1.jpg', 14, '3.95%', 109, '', '已签约', '102', '西江惠民银行', '015', '博远企业管理咨询有限公司', 7, 7);
INSERT INTO `daiqianyue` VALUES (8, '2025-11-27 22:09:18', '贷款编号8', '文旅开发贷', 'upload/daiqianyue_daikuantupian8.jpg,upload/daiqianyue_daikuantupian1.jpg,upload/daiqianyue_daikuantupian2.jpg', 6, '4.65%', 156, '', '已签约', '101', '东海浦发银行', '018', '顺达五金制品有限公司', 8, 8);

-- ----------------------------
-- Table structure for discussdaikuanfuwu
-- ----------------------------
DROP TABLE IF EXISTS `discussdaikuanfuwu`;
CREATE TABLE `discussdaikuanfuwu`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint NOT NULL COMMENT '关联表id',
  `userid` bigint NOT NULL COMMENT '用户id',
  `avatarurl` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '头像',
  `nickname` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '用户名',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `reply` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '回复内容',
  `thumbsupnum` int NULL DEFAULT 0 COMMENT '赞',
  `crazilynum` int NULL DEFAULT 0 COMMENT '踩',
  `istop` int NULL DEFAULT 0 COMMENT '置顶(1:置顶,0:非置顶)',
  `tuserids` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '赞用户ids',
  `cuserids` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '踩用户ids',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '评论' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of discussdaikuanfuwu
-- ----------------------------

-- ----------------------------
-- Table structure for discussnews
-- ----------------------------
DROP TABLE IF EXISTS `discussnews`;
CREATE TABLE `discussnews`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint NOT NULL COMMENT '关联表id',
  `userid` bigint NOT NULL COMMENT '用户id',
  `avatarurl` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '头像',
  `nickname` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '用户名',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `reply` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '回复内容',
  `thumbsupnum` int NULL DEFAULT 0 COMMENT '赞',
  `crazilynum` int NULL DEFAULT 0 COMMENT '踩',
  `istop` int NULL DEFAULT 0 COMMENT '置顶(1:置顶,0:非置顶)',
  `tuserids` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '赞用户ids',
  `cuserids` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '踩用户ids',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '活动资讯评论' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of discussnews
-- ----------------------------

-- ----------------------------
-- Table structure for discussxuanchuanxinxi
-- ----------------------------
DROP TABLE IF EXISTS `discussxuanchuanxinxi`;
CREATE TABLE `discussxuanchuanxinxi`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint NOT NULL COMMENT '关联表id',
  `userid` bigint NOT NULL COMMENT '用户id',
  `avatarurl` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '头像',
  `nickname` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '用户名',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `reply` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '回复内容',
  `thumbsupnum` int NULL DEFAULT 0 COMMENT '赞',
  `crazilynum` int NULL DEFAULT 0 COMMENT '踩',
  `istop` int NULL DEFAULT 0 COMMENT '置顶(1:置顶,0:非置顶)',
  `tuserids` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '赞用户ids',
  `cuserids` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '踩用户ids',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '评论' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of discussxuanchuanxinxi
-- ----------------------------

-- ----------------------------
-- Table structure for fengkongguanliyuan
-- ----------------------------
DROP TABLE IF EXISTS `fengkongguanliyuan`;
CREATE TABLE `fengkongguanliyuan`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `guanliyuanzhanghao` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '管理员账号',
  `mima` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `guanliyuanxingming` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '管理员姓名',
  `xingbie` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '性别',
  `shouji` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '手机',
  `touxiang` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '头像',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `guanliyuanzhanghao`(`guanliyuanzhanghao` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1764778979499 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '风控管理员' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of fengkongguanliyuan
-- ----------------------------
INSERT INTO `fengkongguanliyuan` VALUES (41, '2025-11-27 22:09:18', '3006', '202cb962ac59075b964b07152d234b70', '马军', '女', '13590123456', 'upload/fengkongguanliyuan_touxiang1.jpg');
INSERT INTO `fengkongguanliyuan` VALUES (42, '2025-11-27 22:09:18', '3008', '202cb962ac59075b964b07152d234b70', '杨丽', '女', '13467890123', 'upload/fengkongguanliyuan_touxiang2.jpg');
INSERT INTO `fengkongguanliyuan` VALUES (43, '2025-11-27 22:09:18', '3001', '202cb962ac59075b964b07152d234b70', '罗琳', '女', '13501234567', 'upload/fengkongguanliyuan_touxiang3.jpg');
INSERT INTO `fengkongguanliyuan` VALUES (44, '2025-11-27 22:09:18', '3007', '202cb962ac59075b964b07152d234b70', '孙颖', '女', '13445678901', 'upload/fengkongguanliyuan_touxiang4.jpg');
INSERT INTO `fengkongguanliyuan` VALUES (45, '2025-11-27 22:09:18', '3003', '202cb962ac59075b964b07152d234b70', '吴敏', '女', '13412345678', 'upload/fengkongguanliyuan_touxiang5.jpg');
INSERT INTO `fengkongguanliyuan` VALUES (46, '2025-11-27 22:09:18', '3005', '202cb962ac59075b964b07152d234b70', '黄军', '女', '13578901234', 'upload/fengkongguanliyuan_touxiang6.jpg');
INSERT INTO `fengkongguanliyuan` VALUES (47, '2025-11-27 22:09:18', '3004', '202cb962ac59075b964b07152d234b70', '胡伟', '男', '13567890123', 'upload/fengkongguanliyuan_touxiang7.jpg');
INSERT INTO `fengkongguanliyuan` VALUES (48, '2025-11-27 22:09:18', '3002', '202cb962ac59075b964b07152d234b70', '宋琳', '女', '13434567890', 'upload/fengkongguanliyuan_touxiang8.jpg');
INSERT INTO `fengkongguanliyuan` VALUES (1764666301130, '2025-12-02 17:05:01', 'hj123', '202cb962ac59075b964b07152d234b70', 'hj', '男', '18756757435', '');

-- ----------------------------
-- Table structure for fengkongshuju
-- ----------------------------
DROP TABLE IF EXISTS `fengkongshuju`;
CREATE TABLE `fengkongshuju`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `daikuanbianhao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款编号',
  `daikuanxiangmu` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款项目',
  `daikuantupian` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '贷款图片',
  `daikuanqixian` int NULL DEFAULT NULL COMMENT '贷款期限(月)',
  `daikuanlilv` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款利率',
  `daikuanjine` double NULL DEFAULT NULL COMMENT '贷款金额',
  `diyajiazhi` double NOT NULL COMMENT '抵押价值',
  `yuezuixiaozhi` double NOT NULL COMMENT '月最小值',
  `zongfuzhaizhi` double NOT NULL COMMENT '总负债值',
  `eduzhi` double NOT NULL COMMENT '额度值',
  `qiyebianhao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '企业编号',
  `qiyemingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '企业名称',
  `yinxingzhanghao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行账号',
  `yinxingmingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '风控管理员' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of fengkongshuju
-- ----------------------------
INSERT INTO `fengkongshuju` VALUES (1, '2025-11-27 22:09:18', '贷款编号1', '电商运营贷', 'upload/1764861680533_758.png', 3, '3.90%', 163, 163, 163, 163, 163, '007', '康泰医疗器械有限公司', '105', '太行发展银行');
INSERT INTO `fengkongshuju` VALUES (2, '2025-11-27 22:09:18', '贷款编号2', '设备采购贷', 'upload/1764861670711_458.png', 27, '4.05%', 148, 148, 148, 148, 148, '004', '鑫盛国际贸易有限公司', '107', '绿洲惠民银行');
INSERT INTO `fengkongshuju` VALUES (3, '2025-11-27 22:09:18', '贷款编号3', '供应链协同贷', 'upload/1764861661773_735.png', 7, '4.10%', 127, 127, 127, 127, 127, '010', '宏图广告传媒有限公司', '108', '中信银行中信卡');
INSERT INTO `fengkongshuju` VALUES (4, '2025-11-27 22:09:18', '贷款编号4', '科技企业创新贷', 'upload/1764861652816_575.png', 4, '3.65%', 130, 130, 130, 130, 130, '011', '盛达农业发展有限公司', '104', '滨海发展银行');
INSERT INTO `fengkongshuju` VALUES (5, '2025-11-27 22:09:18', '贷款编号5', '园区互助贷', 'upload/1764861644168_622.png', 2, '3.80%', 92, 92, 92, 92, 92, '009', '星辰教育培训有限公司', '103', '兴业银行兴业卡');
INSERT INTO `fengkongshuju` VALUES (6, '2025-11-27 22:09:18', '贷款编号6', '餐饮扩张贷', 'upload/1764861635811_507.png', 20, '4.45%', 135, 135, 135, 135, 135, '017', '雅致装饰设计有限公司', '106', '光大银行阳光卡');
INSERT INTO `fengkongshuju` VALUES (7, '2025-11-27 22:09:18', '贷款编号7', '跨境贸易贷', 'upload/1764861619794_380.png', 14, '3.95%', 109, 109, 109, 109, 109, '015', '博远企业管理咨询有限公司', '102', '西江惠民银行');
INSERT INTO `fengkongshuju` VALUES (8, '2025-11-27 22:09:18', '贷款编号8', '文旅开发贷', 'upload/1764861609086_306.png', 6, '4.65%', 156, 156, 156, 156, 156, '018', '顺达五金制品有限公司', '101', '东海浦发银行');
INSERT INTO `fengkongshuju` VALUES (9, '2025-12-03 22:14:48', '1764770177698', '学生创业贷', 'upload/1764770061516_428.png', 1, '1%', 10000, 1111, 1, 1111, 11, '111', 'hj123', '101', '东海浦发银行');

-- ----------------------------
-- Table structure for friendlink
-- ----------------------------
DROP TABLE IF EXISTS `friendlink`;
CREATE TABLE `friendlink`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `picture` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '图片',
  `url` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '链接',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '友情链接' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of friendlink
-- ----------------------------
INSERT INTO `friendlink` VALUES (1, '2025-11-27 22:09:19', '爱奇艺', 'upload/fl_aqy.jpg', 'https://www.iqiyi.com/');
INSERT INTO `friendlink` VALUES (2, '2025-11-27 22:09:19', '百度', 'upload/fl_bd.jpg', 'https://www.baidu.com/');
INSERT INTO `friendlink` VALUES (3, '2025-11-27 22:09:19', '京东', 'upload/fl_jd.jpg', 'https://www.jd.com/');
INSERT INTO `friendlink` VALUES (4, '2025-11-27 22:09:19', '搜狐', 'upload/fl_sh.jpg', 'https://www.sohu.com/');
INSERT INTO `friendlink` VALUES (5, '2025-11-27 22:09:19', '腾讯', 'upload/fl_tx.jpg', 'https://www.qq.com/');
INSERT INTO `friendlink` VALUES (6, '2025-11-27 22:09:19', '网易', 'upload/fl_wy.jpg', 'https://www.163.com/');
INSERT INTO `friendlink` VALUES (7, '2025-11-27 22:09:19', '新浪', 'upload/fl_xl.jpg', 'https://www.sina.com.cn/');
INSERT INTO `friendlink` VALUES (8, '2025-11-27 22:09:19', '知乎', 'upload/fl_zh.jpg', 'https://www.zhihu.com/');

-- ----------------------------
-- Table structure for haikuanjilu
-- ----------------------------
DROP TABLE IF EXISTS `haikuanjilu`;
CREATE TABLE `haikuanjilu`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `daikuanbianhao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款编号',
  `daikuanxiangmu` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款项目',
  `daikuantupian` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '贷款图片',
  `daikuanqixian` int NULL DEFAULT NULL COMMENT '贷款期限(月)',
  `daikuanlilv` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款利率',
  `daikuanjine` double NULL DEFAULT NULL COMMENT '贷款金额',
  `haikuanshijian` datetime NULL DEFAULT NULL COMMENT '还款时间',
  `yinxingzhanghao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行账号',
  `yinxingmingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行名称',
  `qiyebianhao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '企业编号',
  `qiyemingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '企业名称',
  `crossuserid` bigint NULL DEFAULT NULL COMMENT '跨表用户id',
  `crossrefid` bigint NULL DEFAULT NULL COMMENT '跨表主键id',
  `ispay` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '未支付' COMMENT '是否支付',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '还款记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of haikuanjilu
-- ----------------------------
INSERT INTO `haikuanjilu` VALUES (1, '2025-11-27 22:09:18', '贷款编号1', '电商运营贷', 'upload/haikuanjilu_daikuantupian1.jpg,upload/haikuanjilu_daikuantupian2.jpg,upload/haikuanjilu_daikuantupian3.jpg', 3, '3.90%', 163, '2025-11-27 22:09:18', '105', '太行发展银行', '007', '康泰医疗器械有限公司', 1, 1, '已支付');
INSERT INTO `haikuanjilu` VALUES (2, '2025-11-27 22:09:18', '贷款编号2', '设备采购贷', 'upload/haikuanjilu_daikuantupian2.jpg,upload/haikuanjilu_daikuantupian3.jpg,upload/haikuanjilu_daikuantupian4.jpg', 27, '4.05%', 148, '2025-11-27 22:09:18', '107', '绿洲惠民银行', '004', '鑫盛国际贸易有限公司', 2, 2, '已支付');
INSERT INTO `haikuanjilu` VALUES (3, '2025-11-27 22:09:18', '贷款编号3', '供应链协同贷', 'upload/haikuanjilu_daikuantupian3.jpg,upload/haikuanjilu_daikuantupian4.jpg,upload/haikuanjilu_daikuantupian5.jpg', 7, '4.10%', 127, '2025-11-27 22:09:18', '108', '中信银行中信卡', '010', '宏图广告传媒有限公司', 3, 3, '已支付');
INSERT INTO `haikuanjilu` VALUES (4, '2025-11-27 22:09:18', '贷款编号4', '科技企业创新贷', 'upload/haikuanjilu_daikuantupian4.jpg,upload/haikuanjilu_daikuantupian5.jpg,upload/haikuanjilu_daikuantupian6.jpg', 4, '3.65%', 130, '2025-11-27 22:09:18', '104', '滨海发展银行', '011', '盛达农业发展有限公司', 4, 4, '已支付');
INSERT INTO `haikuanjilu` VALUES (5, '2025-11-27 22:09:18', '贷款编号5', '园区互助贷', 'upload/haikuanjilu_daikuantupian5.jpg,upload/haikuanjilu_daikuantupian6.jpg,upload/haikuanjilu_daikuantupian7.jpg', 2, '3.80%', 92, '2025-11-27 22:09:18', '103', '兴业银行兴业卡', '009', '星辰教育培训有限公司', 5, 5, '已支付');
INSERT INTO `haikuanjilu` VALUES (6, '2025-11-27 22:09:18', '贷款编号6', '餐饮扩张贷', 'upload/haikuanjilu_daikuantupian6.jpg,upload/haikuanjilu_daikuantupian7.jpg,upload/haikuanjilu_daikuantupian8.jpg', 20, '4.45%', 135, '2025-11-27 22:09:18', '106', '光大银行阳光卡', '017', '雅致装饰设计有限公司', 6, 6, '已支付');
INSERT INTO `haikuanjilu` VALUES (7, '2025-11-27 22:09:18', '贷款编号7', '跨境贸易贷', 'upload/haikuanjilu_daikuantupian7.jpg,upload/haikuanjilu_daikuantupian8.jpg,upload/haikuanjilu_daikuantupian1.jpg', 14, '3.95%', 109, '2025-11-27 22:09:18', '102', '西江惠民银行', '015', '博远企业管理咨询有限公司', 7, 7, '已支付');
INSERT INTO `haikuanjilu` VALUES (8, '2025-11-27 22:09:18', '贷款编号8', '文旅开发贷', 'upload/haikuanjilu_daikuantupian8.jpg,upload/haikuanjilu_daikuantupian1.jpg,upload/haikuanjilu_daikuantupian2.jpg', 6, '4.65%', 156, '2025-11-27 22:09:18', '101', '东海浦发银行', '018', '顺达五金制品有限公司', 8, 8, '已支付');
INSERT INTO `haikuanjilu` VALUES (9, '2025-12-03 22:19:47', '1764770177698', '学生创业贷', 'upload/1764770061516_428.png', 1, '1%', 10000, '2025-12-03 22:19:46', '101', '东海浦发银行', '111', 'hj123', 28, 9, '已支付');

-- ----------------------------
-- Table structure for jianglijilu
-- ----------------------------
DROP TABLE IF EXISTS `jianglijilu`;
CREATE TABLE `jianglijilu`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `qiyebianhao` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '企业编号',
  `qiyemingcheng` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '企业名称',
  `touxiang` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '头像',
  `zhanghudengji` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '账户等级',
  `jianglishijian` datetime NULL DEFAULT NULL COMMENT '奖励时间',
  `jianglineirong` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '奖励内容',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '奖励记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of jianglijilu
-- ----------------------------
INSERT INTO `jianglijilu` VALUES (1, '2025-11-27 22:09:18', '007', '康泰医疗器械有限公司', 'upload/jianglijilu_0071.jpg,upload/jianglijilu_0072.jpg,upload/jianglijilu_0073.jpg', '1级', '2025-11-27 22:09:18', '此处文本编辑框是内容详细的操作，您可以对框内现有的文字进行任意修改，无论是修改具体内容、调整语句逻辑还是增删文字都没问题；若要插入图片，点击上方工具栏的图片标识，选择本地图片文件，就能将图片插入并展示出来，所有操作都进行保存。​');
INSERT INTO `jianglijilu` VALUES (2, '2025-11-27 22:09:18', '004', '鑫盛国际贸易有限公司', 'upload/jianglijilu_0041.jpg,upload/jianglijilu_0042.jpg,upload/jianglijilu_0043.jpg', '1级', '2025-11-27 22:09:18', '此处文本编辑框是内容详细的操作，您可以对框内现有的文字进行任意修改，无论是修改具体内容、调整语句逻辑还是增删文字都没问题；若要插入图片，点击上方工具栏的图片标识，选择本地图片文件，就能将图片插入并展示出来，所有操作都进行保存。​');
INSERT INTO `jianglijilu` VALUES (3, '2025-11-27 22:09:18', '010', '宏图广告传媒有限公司', 'upload/jianglijilu_0101.jpg,upload/jianglijilu_0102.jpg,upload/jianglijilu_0103.jpg', '1级', '2025-11-27 22:09:18', '此处文本编辑框是内容详细的操作提示，您可以对现有文字进行修改，包括删除多余文字、替换不合适的表述等；插入图片时，既可以从本地选择图片上传，图片插入后会直接展示在编辑框中，完成操作后点击空白区域即可保存。');
INSERT INTO `jianglijilu` VALUES (4, '2025-11-27 22:09:18', '011', '盛达农业发展有限公司', 'upload/jianglijilu_0111.jpg,upload/jianglijilu_0112.jpg,upload/jianglijilu_0113.jpg', '1级', '2025-11-27 22:09:18', '编辑框中的默认提示允许您进行文字修改操作，像更正错别字、调整文字内容等都能轻松完成；插入图片的话，点击工具栏中的图片按钮，选择图片后即可在编辑框中展示，所有修改实时可见且支持随时编辑。​\n');
INSERT INTO `jianglijilu` VALUES (5, '2025-11-27 22:09:18', '009', '星辰教育培训有限公司', 'upload/jianglijilu_0091.jpg,upload/jianglijilu_0092.jpg,upload/jianglijilu_0093.jpg', '1级', '2025-11-27 22:09:18', '此编辑框内已详情的内容，您可以直接对现有文字进行修改，无论是调整文字内容、更正表述还是增减文字数量都能实现；若需插入图片，只需点击上方工具栏的图片图标，选择本地文件或输入图片链接即可插入展示，所有操作完成后提交后系统会保存您的修改。​');
INSERT INTO `jianglijilu` VALUES (6, '2025-11-27 22:09:18', '017', '雅致装饰设计有限公司', 'upload/jianglijilu_0171.jpg,upload/jianglijilu_0172.jpg,upload/jianglijilu_0173.jpg', '1级', '2025-11-27 22:09:18', '此编辑框内的默认内容为可编辑状态，您可对文字进行修改，比如调整语句顺序、更换文字内容等；插入图片时，支持上传图片，上传后图片会直接在编辑框中展示，也能一键删除不需要的图片。');
INSERT INTO `jianglijilu` VALUES (7, '2025-11-27 22:09:18', '015', '博远企业管理咨询有限公司', 'upload/jianglijilu_0151.jpg,upload/jianglijilu_0152.jpg,upload/jianglijilu_0153.jpg', '1级', '2025-11-27 22:09:18', '您看到的编辑框内默认提示可作为创作起点，支持对现有内容进行全面修改，包括删除冗余文字、替换表述方式等；插入图片时，既可以从本地上传，也能粘贴网络图片地址，图片插入后会直接在文本中展示，完成后点击空白处即可保存设置。​');
INSERT INTO `jianglijilu` VALUES (8, '2025-11-27 22:09:18', '018', '顺达五金制品有限公司', 'upload/jianglijilu_0182.jpg,upload/jianglijilu_0183.jpg', '1级', '2025-11-27 22:09:18', '<p>编辑框中展示的默认内容仅为示例，您可任意修改其中的文字表述，比如更换词语、调整语句顺序等；当需要插入图片时，点击编辑框上方的 “插入图片” 按钮，上传图片后即可直接在编辑框中展示。</p>');

-- ----------------------------
-- Table structure for kabao
-- ----------------------------
DROP TABLE IF EXISTS `kabao`;
CREATE TABLE `kabao`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yinxingmingcheng` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '银行名称',
  `yinxingkahao` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '银行卡号',
  `yinxingkazhao` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '银行卡照',
  `qiyebianhao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '企业编号',
  `qiyemingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '企业名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '企业' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of kabao
-- ----------------------------
INSERT INTO `kabao` VALUES (1, '2025-11-27 22:09:18', '太行发展银行', '4414024680135792468', 'upload/kabao_yinxingkazhao1.jpg,upload/kabao_yinxingkazhao2.jpg,upload/kabao_yinxingkazhao3.jpg', '007', '康泰医疗器械有限公司');
INSERT INTO `kabao` VALUES (2, '2025-11-27 22:09:18', '绿洲惠民银行', '4414234567890123456', 'upload/kabao_yinxingkazhao2.jpg,upload/kabao_yinxingkazhao3.jpg,upload/kabao_yinxingkazhao4.jpg', '004', '鑫盛国际贸易有限公司');
INSERT INTO `kabao` VALUES (3, '2025-11-27 22:09:19', '中信银行中信卡', '4414890123456789012', 'upload/kabao_yinxingkazhao3.jpg,upload/kabao_yinxingkazhao4.jpg,upload/kabao_yinxingkazhao5.jpg', '010', '宏图广告传媒有限公司');
INSERT INTO `kabao` VALUES (4, '2025-11-27 22:09:19', '滨海发展银行', '4414345678901234567', 'upload/kabao_yinxingkazhao4.jpg,upload/kabao_yinxingkazhao5.jpg,upload/kabao_yinxingkazhao6.jpg', '011', '盛达农业发展有限公司');
INSERT INTO `kabao` VALUES (5, '2025-11-27 22:09:19', '兴业银行兴业卡', '4414789012345678901', 'upload/kabao_yinxingkazhao5.jpg,upload/kabao_yinxingkazhao6.jpg,upload/kabao_yinxingkazhao7.jpg', '009', '星辰教育培训有限公司');
INSERT INTO `kabao` VALUES (6, '2025-11-27 22:09:19', '光大银行阳光卡', '4414123456789012345', 'upload/kabao_yinxingkazhao6.jpg,upload/kabao_yinxingkazhao7.jpg,upload/kabao_yinxingkazhao8.jpg', '017', '雅致装饰设计有限公司');
INSERT INTO `kabao` VALUES (7, '2025-11-27 22:09:19', '西江惠民银行', '4414468013579246803', 'upload/kabao_yinxingkazhao7.jpg,upload/kabao_yinxingkazhao8.jpg,upload/kabao_yinxingkazhao1.jpg', '015', '博远企业管理咨询有限公司');
INSERT INTO `kabao` VALUES (8, '2025-11-27 22:09:19', '东海浦发银行', '4414135792468013579', 'upload/kabao_yinxingkazhao8.jpg,upload/kabao_yinxingkazhao1.jpg,upload/kabao_yinxingkazhao2.jpg', '018', '顺达五金制品有限公司');
INSERT INTO `kabao` VALUES (9, '2025-12-03 22:03:26', '东海浦发银行', '豆包AI生成', 'upload/1764770587862_424.png', '111', 'hj123');

-- ----------------------------
-- Table structure for menu
-- ----------------------------
DROP TABLE IF EXISTS `menu`;
CREATE TABLE `menu`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `menujson` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '菜单',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '菜单' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of menu
-- ----------------------------
INSERT INTO `menu` VALUES (1, '2025-11-27 22:09:19', '[{\"backMenu\":[{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"贷款申请统计\",\"首页总数\",\"首页统计\",\"贷款额度计算\"],\"appFrontIcon\":\"cuIcon-flashlightopen\",\"buttons\":[\"查看\"],\"menu\":\"贷款记录\",\"menuJump\":\"列表\",\"tableName\":\"daikuanjilu\"}],\"menu\":\"贷款记录管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"电子签约\"],\"appFrontIcon\":\"cuIcon-cardboard\",\"buttons\":[\"查看\"],\"menu\":\"风控数据\",\"menuJump\":\"列表\",\"tableName\":\"fengkongshuju\"}],\"menu\":\"风控数据管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"签约\"],\"appFrontIcon\":\"cuIcon-link\",\"buttons\":[\"查看\",\"签约\"],\"menu\":\"待签约\",\"menuJump\":\"列表\",\"tableName\":\"daiqianyue\"}],\"menu\":\"待签约管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"放款\"],\"appFrontIcon\":\"cuIcon-link\",\"buttons\":[\"查看\"],\"menu\":\"已签约\",\"menuJump\":\"列表\",\"tableName\":\"yiqianyue\"}],\"menu\":\"已签约管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"放款金额统计\",\"首页总数\",\"首页统计\",\"逾期\",\"还款\"],\"appFrontIcon\":\"cuIcon-pic\",\"buttons\":[\"查看\",\"还款\"],\"menu\":\"待还款\",\"menuJump\":\"列表\",\"tableName\":\"daihaikuan\"}],\"menu\":\"待还款管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"逾期金额统计\",\"首页总数\",\"首页统计\",\"还款\"],\"appFrontIcon\":\"cuIcon-flashlightopen\",\"buttons\":[\"查看\",\"还款\",\"支付\"],\"menu\":\"已逾期\",\"menuJump\":\"列表\",\"tableName\":\"yiyuqi\"}],\"menu\":\"已逾期管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"支付\",\"还款金额统计\",\"首页总数\",\"首页统计\"],\"appFrontIcon\":\"cuIcon-goodsnew\",\"buttons\":[\"查看\",\"支付\"],\"menu\":\"还款记录\",\"menuJump\":\"列表\",\"tableName\":\"haikuanjilu\"}],\"menu\":\"还款记录管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-clothes\",\"buttons\":[\"查看\"],\"menu\":\"奖励记录\",\"menuJump\":\"列表\",\"tableName\":\"jianglijilu\"}],\"menu\":\"奖励记录管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-pay\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"卡包\",\"menuJump\":\"列表\",\"tableName\":\"kabao\"}],\"menu\":\"卡包管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-favor\",\"buttons\":[\"查看\",\"删除\"],\"menu\":\"我的收藏\",\"menuJump\":\"1\",\"tableName\":\"storeup\"}],\"menu\":\"我的收藏管理\"}],\"frontMenu\":[{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\",\"删除评论\",\"贷款申请\"],\"appFrontIcon\":\"cuIcon-link\",\"buttons\":[\"查看\",\"贷款申请\"],\"menu\":\"贷款服务列表\",\"menuJump\":\"列表\",\"tableName\":\"daikuanfuwu\"}],\"menu\":\"贷款服务模块\"}],\"hasBackLogin\":\"否\",\"hasBackRegister\":\"否\",\"hasFrontLogin\":\"是\",\"hasFrontRegister\":\"是\",\"roleName\":\"企业\",\"tableName\":\"qiye\"},{\"backMenu\":[{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\",\"删除评论\",\"贷款申请\"],\"appFrontIcon\":\"cuIcon-goodsnew\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\"],\"menu\":\"贷款服务\",\"menuJump\":\"列表\",\"tableName\":\"daikuanfuwu\"}],\"menu\":\"贷款服务管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"贷款申请统计\",\"首页总数\",\"首页统计\",\"贷款额度计算\"],\"appFrontIcon\":\"cuIcon-flashlightopen\",\"buttons\":[\"查看\",\"审核\",\"贷款申请统计\"],\"menu\":\"贷款记录\",\"menuJump\":\"列表\",\"tableName\":\"daikuanjilu\"}],\"menu\":\"贷款记录管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"电子签约\"],\"appFrontIcon\":\"cuIcon-cardboard\",\"buttons\":[\"查看\",\"电子签约\"],\"menu\":\"风控数据\",\"menuJump\":\"列表\",\"tableName\":\"fengkongshuju\"}],\"menu\":\"风控数据管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"签约\"],\"appFrontIcon\":\"cuIcon-link\",\"buttons\":[\"查看\"],\"menu\":\"待签约\",\"menuJump\":\"列表\",\"tableName\":\"daiqianyue\"}],\"menu\":\"待签约管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"放款\"],\"appFrontIcon\":\"cuIcon-link\",\"buttons\":[\"查看\",\"放款\"],\"menu\":\"已签约\",\"menuJump\":\"列表\",\"tableName\":\"yiqianyue\"}],\"menu\":\"已签约管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"放款金额统计\",\"首页总数\",\"首页统计\",\"逾期\",\"还款\"],\"appFrontIcon\":\"cuIcon-pic\",\"buttons\":[\"查看\",\"支付\",\"逾期\",\"放款金额统计\"],\"menu\":\"待还款\",\"menuJump\":\"列表\",\"tableName\":\"daihaikuan\"}],\"menu\":\"待还款管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"逾期金额统计\",\"首页总数\",\"首页统计\",\"还款\"],\"appFrontIcon\":\"cuIcon-flashlightopen\",\"buttons\":[\"查看\",\"逾期金额统计\"],\"menu\":\"已逾期\",\"menuJump\":\"列表\",\"tableName\":\"yiyuqi\"}],\"menu\":\"已逾期管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"支付\",\"还款金额统计\",\"首页总数\",\"首页统计\"],\"appFrontIcon\":\"cuIcon-goodsnew\",\"buttons\":[\"查看\",\"还款金额统计\"],\"menu\":\"还款记录\",\"menuJump\":\"列表\",\"tableName\":\"haikuanjilu\"}],\"menu\":\"还款记录管理\"}],\"frontMenu\":[{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\",\"删除评论\",\"贷款申请\"],\"appFrontIcon\":\"cuIcon-link\",\"buttons\":[\"查看\",\"贷款申请\"],\"menu\":\"贷款服务列表\",\"menuJump\":\"列表\",\"tableName\":\"daikuanfuwu\"}],\"menu\":\"贷款服务模块\"}],\"hasBackLogin\":\"是\",\"hasBackRegister\":\"是\",\"hasFrontLogin\":\"否\",\"hasFrontRegister\":\"否\",\"roleName\":\"银行管理员\",\"tableName\":\"yinxingguanliyuan\"},{\"backMenu\":[{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"等级奖励\"],\"appFrontIcon\":\"cuIcon-pic\",\"buttons\":[\"查看\",\"修改\",\"删除\",\"等级奖励\"],\"menu\":\"客户管理\",\"menuJump\":\"列表\",\"tableName\":\"qiye\",\"parentMenuName\":\"客户管理\",\"allbtns\":[{\"menu\":\"新增\"},{\"menu\":\"查看\"},{\"menu\":\"修改\"},{\"menu\":\"删除\"},{\"menu\":\"等级奖励\"}],\"id\":100099}],\"menu\":\"客户管理\",\"id\":1000},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\"],\"appFrontIcon\":\"cuIcon-news\",\"buttons\":[\"查看\",\"删除\",\"审核\"],\"menu\":\"银行管理员\",\"menuJump\":\"列表\",\"tableName\":\"yinxingguanliyuan\",\"parentMenuName\":\"银行管理员管理\",\"allbtns\":[{\"menu\":\"新增\"},{\"menu\":\"查看\"},{\"menu\":\"修改\"},{\"menu\":\"删除\"},{\"menu\":\"审核\"}],\"id\":200099}],\"menu\":\"银行管理员管理\",\"id\":2000},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-medal\",\"buttons\":[\"查看\",\"删除\",\"新增\"],\"menu\":\"风控管理员\",\"menuJump\":\"列表\",\"tableName\":\"fengkongguanliyuan\",\"parentMenuName\":\"风控管理员管理\",\"allbtns\":[{\"menu\":\"新增\"},{\"menu\":\"查看\"},{\"menu\":\"修改\"},{\"menu\":\"删除\"}],\"id\":300099}],\"menu\":\"风控管理员管理\",\"id\":3000},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\",\"删除评论\",\"贷款申请\"],\"appFrontIcon\":\"cuIcon-goodsnew\",\"buttons\":[\"查看\",\"删除\",\"查看评论\",\"删除评论\"],\"menu\":\"贷款服务\",\"menuJump\":\"列表\",\"tableName\":\"daikuanfuwu\",\"parentMenuName\":\"贷款服务管理\",\"allbtns\":[{\"menu\":\"新增\"},{\"menu\":\"查看\"},{\"menu\":\"修改\"},{\"menu\":\"删除\"},{\"menu\":\"查看评论\"},{\"menu\":\"删除评论\"},{\"menu\":\"贷款申请\"}],\"id\":400099},{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"贷款申请统计\",\"首页总数\",\"首页统计\",\"贷款额度计算\"],\"appFrontIcon\":\"cuIcon-flashlightopen\",\"buttons\":[\"查看\",\"删除\",\"审核\",\"贷款申请统计\"],\"menu\":\"贷款记录\",\"menuJump\":\"列表\",\"tableName\":\"daikuanjilu\",\"parentMenuName\":\"贷款服务管理\",\"allbtns\":[{\"menu\":\"新增\"},{\"menu\":\"查看\"},{\"menu\":\"修改\"},{\"menu\":\"删除\"},{\"menu\":\"审核\"},{\"menu\":\"贷款申请统计\"},{\"menu\":\"首页总数\"},{\"menu\":\"首页统计\"},{\"menu\":\"贷款额度计算\"}],\"id\":500099},{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"签约\"],\"appFrontIcon\":\"cuIcon-link\",\"buttons\":[\"查看\",\"删除\"],\"menu\":\"待签约\",\"menuJump\":\"列表\",\"tableName\":\"daiqianyue\",\"parentMenuName\":\"贷款服务管理\",\"allbtns\":[{\"menu\":\"新增\"},{\"menu\":\"查看\"},{\"menu\":\"修改\"},{\"menu\":\"删除\"},{\"menu\":\"签约\"}],\"id\":700099},{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"放款\"],\"appFrontIcon\":\"cuIcon-link\",\"buttons\":[\"查看\",\"删除\"],\"menu\":\"已签约\",\"menuJump\":\"列表\",\"tableName\":\"yiqianyue\",\"parentMenuName\":\"贷款服务管理\",\"allbtns\":[{\"menu\":\"新增\"},{\"menu\":\"查看\"},{\"menu\":\"修改\"},{\"menu\":\"删除\"},{\"menu\":\"放款\"}],\"id\":800099},{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"放款金额统计\",\"首页总数\",\"首页统计\",\"逾期\",\"还款\"],\"appFrontIcon\":\"cuIcon-pic\",\"buttons\":[\"查看\",\"删除\",\"放款金额统计\"],\"menu\":\"待还款\",\"menuJump\":\"列表\",\"tableName\":\"daihaikuan\",\"parentMenuName\":\"贷款服务管理\",\"allbtns\":[{\"menu\":\"新增\"},{\"menu\":\"查看\"},{\"menu\":\"修改\"},{\"menu\":\"删除\"},{\"menu\":\"放款金额统计\"},{\"menu\":\"首页总数\"},{\"menu\":\"首页统计\"},{\"menu\":\"逾期\"},{\"menu\":\"还款\"}],\"id\":900099},{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"逾期金额统计\",\"首页总数\",\"首页统计\",\"还款\"],\"appFrontIcon\":\"cuIcon-flashlightopen\",\"buttons\":[\"查看\",\"删除\",\"逾期金额统计\"],\"menu\":\"已逾期\",\"menuJump\":\"列表\",\"tableName\":\"yiyuqi\",\"parentMenuName\":\"贷款服务管理\",\"allbtns\":[{\"menu\":\"新增\"},{\"menu\":\"查看\"},{\"menu\":\"修改\"},{\"menu\":\"删除\"},{\"menu\":\"逾期金额统计\"},{\"menu\":\"首页总数\"},{\"menu\":\"首页统计\"},{\"menu\":\"还款\"}],\"id\":1000099},{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"支付\",\"还款金额统计\",\"首页总数\",\"首页统计\"],\"appFrontIcon\":\"cuIcon-goodsnew\",\"buttons\":[\"查看\",\"删除\",\"还款金额统计\"],\"menu\":\"还款记录\",\"menuJump\":\"列表\",\"tableName\":\"haikuanjilu\",\"parentMenuName\":\"贷款服务管理\",\"allbtns\":[{\"menu\":\"新增\"},{\"menu\":\"查看\"},{\"menu\":\"修改\"},{\"menu\":\"删除\"},{\"menu\":\"支付\"},{\"menu\":\"还款金额统计\"},{\"menu\":\"首页总数\"},{\"menu\":\"首页统计\"}],\"id\":1100099}],\"menu\":\"贷款管理\",\"id\":4000},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"电子签约\"],\"appFrontIcon\":\"cuIcon-cardboard\",\"buttons\":[\"查看\",\"删除\"],\"menu\":\"风控数据\",\"menuJump\":\"列表\",\"tableName\":\"fengkongshuju\",\"parentMenuName\":\"风控数据管理\",\"allbtns\":[{\"menu\":\"新增\"},{\"menu\":\"查看\"},{\"menu\":\"修改\"},{\"menu\":\"删除\"},{\"menu\":\"电子签约\"}],\"id\":600099}],\"menu\":\"风控数据管理\",\"id\":6000},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-clothes\",\"buttons\":[\"查看\",\"删除\",\"修改\"],\"menu\":\"奖励记录\",\"menuJump\":\"列表\",\"tableName\":\"jianglijilu\",\"parentMenuName\":\"平台活动管理\",\"allbtns\":[{\"menu\":\"新增\"},{\"menu\":\"查看\"},{\"menu\":\"修改\"},{\"menu\":\"删除\"}],\"id\":1200099},{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\",\"删除评论\"],\"appFrontIcon\":\"cuIcon-attentionfavor\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\",\"删除评论\"],\"menu\":\"宣传信息\",\"menuJump\":\"列表\",\"tableName\":\"xuanchuanxinxi\",\"parentMenuName\":\"平台活动管理\",\"allbtns\":[{\"menu\":\"新增\"},{\"menu\":\"查看\"},{\"menu\":\"修改\"},{\"menu\":\"删除\"},{\"menu\":\"查看评论\"},{\"menu\":\"删除评论\"}],\"id\":1300099},{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\",\"删除评论\"],\"appFrontIcon\":\"cuIcon-album\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\",\"删除评论\"],\"menu\":\"活动资讯\",\"menuJump\":\"列表\",\"tableName\":\"news\",\"parentMenuName\":\"平台活动管理\",\"allbtns\":[{\"menu\":\"新增\"},{\"menu\":\"查看\"},{\"menu\":\"修改\"},{\"menu\":\"删除\"},{\"menu\":\"查看评论\"},{\"menu\":\"删除评论\"}],\"id\":1400099},{\"allButtons\":[\"查看\",\"修改\",\"回复\",\"删除\"],\"appFrontIcon\":\"cuIcon-message\",\"buttons\":[\"查看\",\"回复\",\"删除\"],\"menu\":\"用户留言\",\"tableName\":\"messages\",\"parentMenuName\":\"平台活动管理\",\"allbtns\":[{\"menu\":\"查看\"},{\"menu\":\"修改\"},{\"menu\":\"回复\"},{\"menu\":\"删除\"}],\"id\":1500099},{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-present\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"友情链接\",\"tableName\":\"friendlink\",\"parentMenuName\":\"平台活动管理\",\"allbtns\":[{\"menu\":\"新增\"},{\"menu\":\"查看\"},{\"menu\":\"修改\"},{\"menu\":\"删除\"}],\"id\":1700099}],\"menu\":\"平台活动管理\",\"id\":12000},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-skin\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"轮播图管理\",\"tableName\":\"config/1\",\"parentMenuName\":\"系统管理\",\"allbtns\":[{\"menu\":\"新增\"},{\"menu\":\"查看\"},{\"menu\":\"修改\"},{\"menu\":\"删除\"}],\"id\":1600099},{\"allButtons\":[\"查看\",\"编辑名称\",\"编辑父级\",\"编辑权限\",\"删除\"],\"appFrontIcon\":\"cuIcon-skin\",\"buttons\":[\"查看\",\"编辑名称\",\"编辑父级\",\"删除\"],\"menu\":\"菜单列表\",\"tableName\":\"menu\",\"parentMenuName\":\"系统管理\",\"allbtns\":[{\"menu\":\"查看\"},{\"menu\":\"编辑名称\"},{\"menu\":\"编辑父级\"},{\"menu\":\"编辑权限\"},{\"menu\":\"删除\"}],\"id\":1800099}],\"menu\":\"系统管理\",\"id\":16000}],\"frontMenu\":[{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\",\"删除评论\",\"贷款申请\"],\"appFrontIcon\":\"cuIcon-link\",\"buttons\":[\"查看\",\"贷款申请\"],\"menu\":\"贷款服务列表\",\"menuJump\":\"列表\",\"tableName\":\"daikuanfuwu\"}],\"menu\":\"贷款服务模块\"}],\"hasBackLogin\":\"是\",\"hasBackRegister\":\"否\",\"hasFrontLogin\":\"否\",\"hasFrontRegister\":\"否\",\"roleName\":\"平台管理员\",\"tableName\":\"users\"},{\"backMenu\":[{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"贷款申请统计\",\"首页总数\",\"首页统计\",\"贷款额度计算\"],\"appFrontIcon\":\"cuIcon-flashlightopen\",\"buttons\":[\"查看\",\"贷款额度计算\"],\"menu\":\"贷款记录\",\"menuJump\":\"列表\",\"tableName\":\"daikuanjilu\"}],\"menu\":\"贷款记录管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"电子签约\"],\"appFrontIcon\":\"cuIcon-cardboard\",\"buttons\":[\"查看\",\"删除\",\"修改\"],\"menu\":\"风控数据\",\"menuJump\":\"列表\",\"tableName\":\"fengkongshuju\"}],\"menu\":\"风控数据管理\"}],\"frontMenu\":[{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\",\"删除评论\",\"贷款申请\"],\"appFrontIcon\":\"cuIcon-link\",\"buttons\":[\"查看\",\"贷款申请\"],\"menu\":\"贷款服务列表\",\"menuJump\":\"列表\",\"tableName\":\"daikuanfuwu\"}],\"menu\":\"贷款服务模块\"}],\"hasBackLogin\":\"是\",\"hasBackRegister\":\"否\",\"hasFrontLogin\":\"否\",\"hasFrontRegister\":\"否\",\"roleName\":\"风控管理员\",\"tableName\":\"fengkongguanliyuan\"}]');

-- ----------------------------
-- Table structure for messages
-- ----------------------------
DROP TABLE IF EXISTS `messages`;
CREATE TABLE `messages`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint NOT NULL COMMENT '留言人id',
  `username` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '用户名',
  `avatarurl` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '头像',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '留言内容',
  `cpicture` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '留言图片',
  `reply` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '回复内容',
  `rpicture` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '回复图片',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of messages
-- ----------------------------
INSERT INTO `messages` VALUES (1, '2025-11-27 22:09:19', 1, '用户名1', 'upload/messages_avatarurl1.jpg', '留言内容1', 'upload/messages_cpicture1.jpg', '回复内容1', 'upload/messages_rpicture1.jpg');
INSERT INTO `messages` VALUES (2, '2025-11-27 22:09:19', 2, '用户名2', 'upload/messages_avatarurl2.jpg', '留言内容2', 'upload/messages_cpicture2.jpg', '回复内容2', 'upload/messages_rpicture2.jpg');
INSERT INTO `messages` VALUES (3, '2025-11-27 22:09:19', 3, '用户名3', 'upload/messages_avatarurl3.jpg', '留言内容3', 'upload/messages_cpicture3.jpg', '回复内容3', 'upload/messages_rpicture3.jpg');
INSERT INTO `messages` VALUES (4, '2025-11-27 22:09:19', 4, '用户名4', 'upload/messages_avatarurl4.jpg', '留言内容4', 'upload/messages_cpicture4.jpg', '回复内容4', 'upload/messages_rpicture4.jpg');
INSERT INTO `messages` VALUES (5, '2025-11-27 22:09:19', 5, '用户名5', 'upload/messages_avatarurl5.jpg', '留言内容5', 'upload/messages_cpicture5.jpg', '回复内容5', 'upload/messages_rpicture5.jpg');
INSERT INTO `messages` VALUES (6, '2025-11-27 22:09:19', 6, '用户名6', 'upload/messages_avatarurl6.jpg', '留言内容6', 'upload/messages_cpicture6.jpg', '回复内容6', 'upload/messages_rpicture6.jpg');
INSERT INTO `messages` VALUES (7, '2025-11-27 22:09:19', 7, '用户名7', 'upload/messages_avatarurl7.jpg', '留言内容7', 'upload/messages_cpicture7.jpg', '回复内容7', 'upload/messages_rpicture7.jpg');
INSERT INTO `messages` VALUES (8, '2025-11-27 22:09:19', 8, '用户名8', 'upload/messages_avatarurl8.jpg', '留言内容8', 'upload/messages_cpicture8.jpg', '回复内容8', 'upload/messages_rpicture8.jpg');

-- ----------------------------
-- Table structure for news
-- ----------------------------
DROP TABLE IF EXISTS `news`;
CREATE TABLE `news`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `title` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标题',
  `introduction` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '简介',
  `picture` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '图片',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '内容',
  `name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '发布人',
  `headportrait` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '头像',
  `thumbsupnum` int NULL DEFAULT 0 COMMENT '赞',
  `crazilynum` int NULL DEFAULT 0 COMMENT '踩',
  `discussnum` int NULL DEFAULT 0 COMMENT '评论数',
  `storeupnum` int NULL DEFAULT 0 COMMENT '收藏数',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '活动资讯' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of news
-- ----------------------------
INSERT INTO `news` VALUES (1, '2025-11-27 22:09:19', '小微企业信用贷利率优惠活动开启', '我在大学一年级那一年，毫无悬念地把自己吃成了一个胖子。不是那种巨大的胖子，而是介于正规的肥胖和臃肿之间的尴尬体型，比标准体型重了15斤。于是，我的整个大学生活变成了电影《蝴蝶效应》系列，那只蝴蝶重达15斤', 'upload/1764860772091_533.png', '<p>我在大学一年级那一年，毫无悬念地把自己吃成了一个胖子。不是那种巨大的胖子，而是介于正规的肥胖和臃肿之间的尴尬体型，比标准体型重了15斤。于是，我的整个大学生活变成了电影《蝴蝶效应》系列，那只蝴蝶重达15斤。</p><p>首先，我皈依了减肥。我可以整整一天滴水不进，然后第二天中午，一个小时之内连续去三个食堂吃午饭，每次都是两荤一素、一两米饭加一瓶大可乐，像是一个人孢子分裂出了三个暴食症患者。其次，因为要么饿得百爪挠心，要么撑得寝食难安，我变成了一个昼夜颠倒的人，再加上觉得自己邋遢难看，不愿见人，便逃掉了很多课。其三，逃课的空虚让我花了大量时间网购，击败了全国90%以上的电商消费者，和快递员结下了深厚的友谊。我买的大多数是衣服，衣服又穿不进，羞愤难当，继续皈依减肥。总之，那是我非常不快乐的几年。因为难以接受自己，所以蜷缩着，拒绝他人。</p><p>我很久之后才知道，人用来自憎的大脑边缘系统，在童年时就已经形成。可是，用来开导自己、原谅自己、使自己变得强大的智慧，却往往在我们本该成熟的年纪依然不具备。每一世代的年轻人都是脆弱的、敏感的、容易受他人影响的。而对于正年轻的一代来说，这个挑战异乎寻常的艰难。</p><p>电影《楚门的世界》中提出了一个假设以及相应的解答:当一个人活在所有人的窥探之下，他应该怎么办?答案是:他逃走，获得自由。然而，如果所有人活在所有人的窥探之下，那又该如何逃避?这不是假设，而是正在悄然发生的现实。我们无时无刻不在朋友圈、微博、贴吧、个人主页上展现自己的生活，同时，也在同样的平台上窥探他人的生活。我们无时无刻不在评估他人，同时，也在接受他人的评估。“个性张扬”只是狐假虎威的外衣，为的是掩饰自卑与自恋此起彼伏、相爱相杀的脆弱。我们羡慕嫉妒他人，也努力把自己的生活修饰得让他人羡慕嫉妒。我们对他人的意见过于敏感，无法忍受不被“点赞”的人生。</p><p>社交网络的核心在于“社交”，社交的动力，是出于人们无法忍受孤独;人们之所以无法忍受孤独，是因为人们无法拷问自己。可是，总有一天，我们要站在镜子前，发现我们并不是自己创造出来的那个有趣、可爱、有吸引力、有能力的人。那么，你还喜欢镜子里的自己吗?或者，镜子里的你还喜欢自己吗?这个世界是否称赞你、羡慕你、爱你，在某种程度上是个不断膨胀的谎言。关键的问题在于，你是否对自己足够诚实，并且接受诚实之后的不完美。</p><p>失去的痛苦、被拒绝的痛苦、被伤害的痛苦、分别的痛苦，它们如此显眼地横在前行的路上，让人想逃遁到那个充满着“赞”的虚幻世界里。然而，我们是人，走在一条从摇篮到坟墓的路上，年轻在途中，衰老在途中。必须和真实的世界发生联系，而不是兀自为尚未发生的事情恐惧;必须和真实的人发生各种关系，而不是如一座座只能遥远眺望的孤岛。</p><p>那些杀不死我们的，它们有时并不会让我们更加强大，而只是成为一段诗意或自嘲的记忆。趁着年轻，输得起，看得开，去经历。那些杀不死我们的，它们在混沌而无序的未来里，并不能成为我们手中的武器，却为我们的存活，增加了反抗脆弱与敏感的韧性。</p>', '发布人1', 'upload/news_headportrait1.jpg', 1, 1, 0, 1);
INSERT INTO `news` VALUES (2, '2025-11-27 22:09:19', '专精特新企业贷款补贴活动启动', '大学之青春，人生之春，人生之王，人生之华也，宝贵的时光我们理当去珍惜。然而，当我们在青春布满藤墓的围墙上缓慢的攀行时;依旧游离在青春摇摆不定的尾巴上时;奋力想抓却抓不住，用力一扯，却又是散落一地的音符时;我们是否该回头思考了。零零碎碎的记忆，偶尔会闪过寂寞的长空，飘然在无际的苍穹，仅仅留下几颗闪烁的残星让我们自己深思，青春易逝，好比东逝的水—去不复还', 'upload/1764860762303_231.png', '<p>大学之青春，人生之春，人生之王，人生之华也，宝贵的时光我们理当去珍惜。然而，当我们在青春布满藤墓的围墙上缓慢的攀行时;依旧游离在青春摇摆不定的尾巴上时;奋力想抓却抓不住，用力一扯，却又是散落一地的音符时;我们是否该回头思考了。零零碎碎的记忆，偶尔会闪过寂寞的长空，飘然在无际的苍穹，仅仅留下几颗闪烁的残星让我们自己深思，青春易逝，好比东逝的水—去不复还。</p><p>青春是属于我们的，是人生最最美好的时光。我们应该好好把握住现在象牙塔的点点滴滴。大学对于我们来说很重要，这里充满了好奇、机遇和挑战。当我懵懵懂懂的走过了两年才突然发现原来大学是这样的，每个人有不同的选择，有不同的理想，也有不同的人生。但是无论怎样都是一个博学的过程，学做人，学知识，学生活..…...春是疯狂的，是充满激情的，是奋斗的，最重要的是我们要坚定我们的梦想，为了梦想付出一切，为了梦想坚持到底，这才是真正的青春。青春的梦想就是黑夜里的灯塔在我们迷茫时给予我们方向，就是力量的源泉在我们身陷逆境时给予我们最大的动力，就是爱的港湾在我们屡次失败时给予我们受伤的心灵以安慰。因此无论何时何地，都不能忘却心里坚守的那份沉甸甸的梦想。</p><p>青春的梦想很简单，可能是梦想成为学习的佼佼者让GPA无限趋于4.0，可能是梦想成为学生工作的杰出者当上主席为自己的从政事业奠定基础，也可能是梦想成为运动场上的超级明星拥有大量的球迷粉丝，也可能是梦想成为职场达人，面试无压力，就业有保障...….或许你觉得这些都算不上梦想，其实梦想并不分大小和轻重，不能说只有中国梦才算是梦想，梦想就是这样每个人有不同的定位，但都是值得去追逐的，去为之奋斗的。()拥有了梦想，就有了坚定的信念，海风再大海浪再大，也无法扼杀我们追逐胜利的信念。信念给我们坚持的勇气，勇气赐我们昂扬的斗志，斗志带我们摆脱厄运;拥有了梦想，就能化压力为动力，梦想会时刻在鞭策我们，鼓励我们，让我们审视自己，发现不足，奋力补救，让自己保持不懈的前进动力;拥有了梦想，我们就不会在迷茫的路上更加迷茫，我们就能在青春之歌复杂的五线谱中听到动人的旋律。</p><p>我们是大学生，是祖国的未来，是民族复兴的脊梁，面对如此重任，怎么能不胸怀大志，坚定梦想，在青春的道路上奋斗。“恰同学少年，风华正茂，书生意气，挥斥方道。”青春是黄金时段，我们要以梦想为方向，扬帆起航，努力拼搏，给我们即将失去的青春以最好的结局。人因梦想而伟大，让我们一起奏响青春的梦想之歌，为各自的梦想努力进发吧!</p>', '发布人2', 'upload/news_headportrait2.jpg', 2, 2, 0, 2);
INSERT INTO `news` VALUES (3, '2025-11-27 22:09:19', '出口企业跨境贷款便利化活动推出', '公元前一世纪，凯撒大帝率领他的军队抵达了英格兰，他决心要赢得这场战争，不管遇到什么情况都不会退却。为了让士兵们明白自己必胜的决心和信心，也为了断绝士兵们逃跑退缩的念头，凯撒命令士兵将运载他们的所有船只都烧毁。这使得军队的士气受到了莫大的鼓舞。后来他们获胜了', 'upload/1764860750501_379.png', '<p>公元前一世纪，凯撒大帝率领他的军队抵达了英格兰，他决心要赢得这场战争，不管遇到什么情况都不会退却。为了让士兵们明白自己必胜的决心和信心，也为了断绝士兵们逃跑退缩的念头，凯撒命令士兵将运载他们的所有船只都烧毁。这使得军队的士气受到了莫大的鼓舞。后来他们获胜了。</p><p>很多人在处理重要问题的时候，总是喜欢把这些问题暂且搁置在一边，等以后再做。他们没有决定的勇气和魄力，总是在着手做事的时候想给自己留一条后路，以免没有出路。对于他们来说，退路就是出路。但是，事实证明，这样是不会有任何成就的。</p><p>背水一战、破釜沉舟的军队往往能获得胜利。同样，一个做事不留退路、一心向前的人，不管遇到什么困难和障碍，他都不会后退，因为他没有路可以退。而那些人在为自己准备退路的同时就是在后退，他们立志不坚，把精力和时间投入到退缩的准备上，这种人绝不会获得成功。</p><p>一个人能否成功，关键在于他意志力的强弱。意志坚强的人不管遇到什么困难和障碍，都会百折不挠，想方设法地克服;意志薄弱的人一遇到麻烦，甚至在挫折还没有到来之前，他们就开始庸人自扰，彷徨失措，把精力都放在如何规避问题上，放在为自己铺设后路上。当困难一个接一个来时，他们就一步接一步后退，最后他们终将无路可退。</p><p>现实生活中，到处都充斥着这样的青年，他们富有上进心，希望有一番成就和作为，但是他们意志薄弱，没有必胜的决心，不敢破釜沉舟;他们始终左摇右摆，没有坚定的信念，一遇到挫折和困难，马上就缩回了进取的手和脚。这样的人，这样的心态，最后遭受失败也不足为奇。</p><p>不给自己留后路，让自己没有回旋的余地，方能竭尽全力，锐意进取，就算遇到千万困难，也不会退缩，因为回头也没有路了，不如不顾一切地前进，还能找到一线希望。有了这样一种“拼命”和“豁出去”了的信念，才能彻彻底底地消除心中的恐惧、犹豫、胆怯。当一个人不给自己任何退路的时候，他就什么都不怕了，勇气、信心、热忱等从心底油然而生，到最后自然能“置之死地而后生”。</p><p>面对严峻的问题和重要环节，周全而细致地考虑问题的各个方面也是应该的，但是过多地权衡，前怕狼后怕虎，一会儿这样一会儿那样，最终却还是原样，可以肯定地说，你不会有任何进展，甚至还会变得—塌糊涂。</p><p>出路和退路不是同义词，而是反义词，留退路就没有出路，因此，你应该只找出路，不留退路。大学生励志青春文章:培养积极的思维模式。</p>', '发布人3', 'upload/news_headportrait3.jpg', 3, 3, 0, 3);
INSERT INTO `news` VALUES (4, '2025-11-27 22:09:19', '供应链融资专属优惠活动官宣', '最近和几名大一的学生聊天，几名同学认为身边的人普遍都很迷茫，不知道该干什么，业余时间要么是对着电脑、要么是抱着手机刷微博。我问道:“为什么不找点事情做做，制定一个计划，哪怕是锻炼身体也好?4年也可以把身体锻炼得结实些。”当然，我也清楚，我的这些建议对他们来说，未必能有多大用。许多学生因为意志不坚定，没有老师的监督、逼迫，根本就无法做到', 'upload/1764860742615_159.png', '<p>最近和几名大一的学生聊天，几名同学认为身边的人普遍都很迷茫，不知道该干什么，业余时间要么是对着电脑、要么是抱着手机刷微博。我问道:“为什么不找点事情做做，制定一个计划，哪怕是锻炼身体也好?4年也可以把身体锻炼得结实些。”当然，我也清楚，我的这些建议对他们来说，未必能有多大用。许多学生因为意志不坚定，没有老师的监督、逼迫，根本就无法做到。</p><p>这让我想到前段时间蹿红网络的“悔过励志帖”——《同学，我大四了》，作者回首自己的大学4年，他感叹投入精力“充其量不过40%”︰每天上网时间少则4个小时，多则10个小时;考试永远是画画重点，在高呼“60分万岁”中与奖学金无缘。作者借自己求职受挫，写帖子以警醒后来人，不要等毕业时再后悔，就业难不仅仅是大学、社会的问题，也是自身的问题。</p><p>也许，这样的大学生不是一个两个，而是一个群体。然而，我总是怀疑这样的励志帖，甚至教师在课堂上苦口婆心地劝说，能对现实中的大学和大学生起到多大的影响和作用，很多时候恐怕只有“三分钟热度”的效应。毕竟，现实的窘境不是一天积累起来的，从小学到高中，学生们的学习都是被动地接受应试，隐藏着功利性的目的，也许从没有为主动学习感到过快乐，而在高中时代，有的教师甚至打出这样的励志宣言:等你考上大学，你就可以想干什么干什么了..…..乎，高中时代的目标是很清晰的，就是为了考上大学，而在一些高中生的眼里，大学甚至就好比是天堂，进了大学的门就可以放轻松了。</p><p>此前，有很多声音都认为大学越来越像培训机构，功利性学习正在整个大学蔓延，考证热、过早地职业化都是大学功利性学习最好的表现形式。在这种批判的声音中，“培训机构”总有被贬低的意味，难与大学之学术思想殿堂的高雅相媲美。但是，在这种批判的背后，还有一个现实问题被遮蔽，那就是很多大学生对自己的学习、对大学生活没有任何目标。</p><p>暨南大学舆情研究中心曾就“当代广州大学生生活与思想现状”作过详细的问卷调查，其中，接受调查的广州高校在读本科生共有191份有效样本，就“读大学的原因”、“大学第一印象”、“专业选择首要因素”等问题制作问卷调查并进行分析。结果显示，在未来规划方面，73.3%的同学表示只有粗略的想法，并无非常明确的目标。</p><p>如果说功利化的学习毕竟还有一个前进的目标，至少能体现出一种为了目标而奋斗的精神和奔头，而没有任何目标，漫无目的地混日子则更可怕，它体现的是一种虚无、意义的缺失。说实话，没有引导学生树立明确的奋斗目标、进而指引学生为之努力的大学，学生很难找到努力的方向，也找不到努力的意义，这还不如“培训机构”来得实在、来得有效用，至少，培训机构的目标很清晰，它能够给学生们一个实实在在看得见的效果，而没有任何目标、浑浑噩噩的大学生活，也许只会给很多学生带来悔过。</p><p>无论如何，混日子的大学生活是不可取的。一方面，高校应该在新生入学的时候，作好目标和方向的引导，甚至贯穿大学4年的学习过程;另一方面，还在迷途的大学生，应尽早为自己找个前进的方向，作好自我规划，对自己的未来和前途负责。</p>', '发布人4', 'upload/news_headportrait4.jpg', 4, 4, 0, 4);
INSERT INTO `news` VALUES (5, '2025-11-27 22:09:19', '无抵押信用贷便捷办理活动推出', '最坚强的人，是以宽容的态度面对自己缺点的人，而懦弱的人，则不敢面对自己的缺点，最终自暴自弃，葬送自己。只要有进取心，我们都能从失败的领域中，发现到达成功的途径;只要有自信心，我们身上的每一个缺陷，也都可以成为与众不同的优点', 'upload/1764860730232_424.png', '<p>最坚强的人，是以宽容的态度面对自己缺点的人，而懦弱的人，则不敢面对自己的缺点，最终自暴自弃，葬送自己。只要有进取心，我们都能从失败的领域中，发现到达成功的途径;只要有自信心，我们身上的每一个缺陷，也都可以成为与众不同的优点。</p><p>曾经有人特地赶赴日本，向三宅一生服装设计大师请教如何设计出独具一格的服装款式。三宅一生大师提出两个很有意思的观点:一是，设计的衣服，其实都是没有全部完成的，其余的创作空间，则是留给穿衣服的人去完成的;二是，选择布料时，会请厂商提供纺织、印染失败的布料，从这些“残次”的作品中寻找泉涌般的创作灵感，设计出最具独创性的作品。</p><p>这样一来，顾客才能穿出自己的风格，并使得同一件衣服，在不同的人身上，能有不同的效果。而且，以这样的概念设计出来的衣服，也不容易失败。正是因为这两个观点，三宅一生所设计的服装总是独一无二地能够引领世界潮流。</p><p>在艺术家的眼中，任何事物都是创作的最好材料，不管是枯木还是残破的布料，对他们而言，都是最具生命力的事物，在他们手中都能画腐朽为神奇。</p><p>朽木也能精雕，更何况我们自己。那些看起来弯曲、盘旋、似乎毫无用处的木料，往往最终能成为艺术品的原材料，因为这种不同，才特别珍贵。花点心思，身上的缺点也能变成独特的优点，就像艺术家们一般，顺着曲折的木头，创造出与众不同、完美无缺的惊世杰作。</p><p>励志文章3:一生学习，成就一生无知的人并不是没有学问的人，而是不明了自己的人。当一个有学问的人信赖书本、知识和权威，借着它们而了解自己，那么他便是愚蠢的。了解是由自我认识而来，而自我认识乃是一个人明白他自己的整个心理过程。因此，教育的真正意义是自我了解，因为整个生活是汇聚于我们每个人的身心的最高“机密”。</p><p>目前我们所谓的教育，只是由书本聚集见闻、知识，这是任何懂得阅读的人都办得到的。这种教育提供了一条巧妙的逃避自我之途，如同其他所有的逃避方式一样，它无可避免地制造出有增无减的苦难。冲突和混乱是由于我们和他人、事物、概念之间差错的关系而产生，除非我们了解此项关系而改变它，否则，知识的学习和堆砌，各种技能的获取，都只会将我们导向更深的混乱和毁灭。</p><p>我们将子女送入学校，学习一些技能，并希望借此来带动整个家庭的长久繁荣，至少在家长们年老的时候有养老保险，有稳定的照顾。我们对孩子最急切的渴望，就是将他塑造成一个能在一个领域中出类拔萃之人，希望给予他一个安全的经济地位。物质的获得有时候并不难，然而，技术的训练能使我们了解自己吗?</p><p>虽然，懂得念书写字、学习土木工程或其他某种职业，是必需的，然而技术能给予我们了解生活的能力吗?技术，无疑是次要的;如果技术是我们惟一奋力以求的东西，那么我们就摒弃了生活中最主要的东西了。</p><p>生活，是痛苦、喜悦、美、丑、爱等多种感受的综合，一旦我们将它整体地加以了解，那么这项了解在各方面都会创出它应有的技术。不过，相反的说法就不是真的了∶技术永远无法产生创造性的了解。</p><p>如果过分强调技术，我们便毁灭了人。磨练技能和效率，然而对生活却不了解，对思想、欲望的行踪不能领悟，只会使我们变得日益残暴无情，以致于触发战争，危害了我们肉体上的安全。由于我们的教育过重于单单培养技术，已经制造出许多科学家、数学家、造桥工程师、征服太空的人，但这些人了解生活的整体过程吗?一个专家能把生活本身完整地体验感受表达出来吗?或者他真的体验到生活了吗?有时候，当他不是专家时，反而更能直指生活的本质。一颗能够给予人辉煌一生的企图心，首先应当是一颗敏感的善良的热情的心，让我们对周围的一切保持孩童一样旺盛的好奇心。我们应当渴望了解新奇的事物，渴望探索未知的领域。只有在这种理念的支配下，我们才能不断地、孜孜以求地、乐此不疲地提升自己的认知和理解能力，改善自我，从而更接近成功的巅峰。</p>', '发布人5', 'upload/news_headportrait5.jpg', 5, 5, 0, 5);
INSERT INTO `news` VALUES (6, '2025-11-27 22:09:19', '技改项目贷款贴息政策活动官宣', '上天对每个老实人都是公平的，每个人每一天都是二十四个小时，每个人的所有时间都是一生;同时上天对每个老实人又是不公平的，给每一个人的时间不都是二十四个小时，给每一个人的所有时间不都是一生。这之间的区别就在于有无远大目标', 'upload/1764860720923_31.png', '<p>上天对每个老实人都是公平的，每个人每一天都是二十四个小时，每个人的所有时间都是一生;同时上天对每个老实人又是不公平的，给每一个人的时间不都是二十四个小时，给每一个人的所有时间不都是一生。这之间的区别就在于有无远大目标。</p><p>有大目标的人，生活永远是积极的，他们会朝着自己的目标不断前进;没有大目标的老实人浑浑噩噩，不思进取，最后被生活淘汰。</p><p>从前有个叫阿巴格的人生活在内蒙古草原上。有一次，年少的阿巴格和爸爸在草原上迷了路，阿巴格又累又怕，到最后快走不动了。爸爸就从兜里掏出五枚硬币，把一枚硬币埋在草地里，把其余四枚放在阿巴格的手上，说:“人生有五枚金币，童年、少年、青年、中年、老年各有一枚，你现在才用了一枚，就是埋在草地里的那一枚，你不能把五枚都扔在草原里，你要一点点地用，每一次都用出不同来，这样才不枉人生一世。今天我们一定要走出草原，你将来也一定要走出草原。世界很大，人活着，就要多走些地方，多看看，不要让你的金币没有用就扔掉。”在父亲的鼓励下，阿巴格走出了草原。长大后，阿巴格离开了家乡，成了一名十分优秀的船长。</p><p>目标是与一个人的愿望相联系的，是对未来的一种设想，它往往和目前的行动不直接联系。但目标又不能脱离现实的生活，现实生活中的某些现象如果符合了个人的需要，与个人的世界观一致，这些现实的因素就会以个人目标的形式表现出来。目标总是对现实生活的重新加工，舍弃其中某些成分，又对某些因素给予强调的过程，但它必须以对客观规律的认识为基础，符合客观规律。</p><p>能实现自己目标的老实人，对他个人而言，他是一个成功者，也是个幸福者。目标是成功的必要条件，虽然仅仅拥有目标，你不一定能取得成功;但是如果没有目标，成功对你而言就无从谈起。</p><p>远大的美好目标能吸引人努力为实现它而奋斗不止。</p>', '发布人6', 'upload/news_headportrait6.jpg', 6, 6, 0, 6);
INSERT INTO `news` VALUES (7, '2025-11-27 22:09:19', '短期流动资金贷款便捷申请活动推出', '自信是成功的前提，你拥有自信，就拥有成功的一半机会。相信自己是最棒的就一定会成就一定的事业。拥有自信的人之所以会心想事成、走向成功，是因为他们都有着巨大无比的潜能等着去开发;消极失败的心态之所以会使人怯弱无能、走向失败，是因为它使人放弃潜能的开发，让潜能在那里沉睡、白白浪费', 'upload/1764860708015_734.png', '<p>自信是成功的前提，你拥有自信，就拥有成功的一半机会。相信自己是最棒的就一定会成就一定的事业。拥有自信的人之所以会心想事成、走向成功，是因为他们都有着巨大无比的潜能等着去开发;消极失败的心态之所以会使人怯弱无能、走向失败，是因为它使人放弃潜能的开发，让潜能在那里沉睡、白白浪费。</p><p>我们大家都知道的人大脑拥有140亿个脑细胞，但我们思维意识只利用了脑细胞的很少部分，如能将更多的脑细胞从睡眠中激活出来，人的思维意识将更加强大。如果我们都能充满自信，就能创造人间奇迹，亦能创造一个最好的自己。</p><p>一个人相信自己是什么，就会是什么。一个人心里怎样想，就会成为怎样的人。这从心里学上讲是有一定的道理的。我们每一个人心里都有一幅心里蓝图，或是一幅自画像，有人称它为运作结果。如果你想象的是做最好的你，那么你就会在你内心的荧光屏上看到一个踌躇满志、不断进取、勇于开拓创新的自我。同时还会经常收到我做的很好，我以后还会做的更好之类的信息，这样你注定会成为一个最好的你。美国哲学家爱默生说:“人的一生正如他一天中所想的那样，你怎么想，怎么期待，就有怎样的人生。”美国有名的钢铁大王安德鲁·卡耐基就是一个充分发挥自己创造机会的楷模。他12岁时由英格兰移居美国，先是在一家纺织厂做工人，当时他的目标是“做全厂最出色的工人。”因为他经常这样想，以这样做，最终他实现了他的目标。后来命运有安排他当邮递员，他想的是怎样成为“全美最杰出的邮递员。”结果他的这一目标也实现了。他的一生总是根据自己所处的环境和地位塑造最佳的自己，他的座右铭就是“相信自己是最棒的。“</p><p>做一个最好的自己，不一定非要当什么“家”，也不一定非要出什么“名”，更不要与别人比高低、比大小。就像人的手指，有大有小，有长有短，他们各有所长，各有所短，你能说拇指比食指好吗?决定最好的你，既不是你拥有的物质财富的多少，也不是你身份的贵贱，关键是看你是否拥有实现自己理想的强烈愿望的程度，看你身上的潜力能否充分发挥。人们熟知的一些英雄模范，就是在平凡的工作岗位上充分发挥人的创新能力，做好自己身边的每一件小事，创造了做好的自己。</p><p>“塑造一个最好的自己”，这个目标人人都可以实现。你只意识到自己是大自然的一分子，坚信自己拥有“无限的能力”与“无限的可能”，这种坚定的信心能帮助你创造和谐的心理、生理韵律，建立起自己理想的自我形象，体现自己人格行为应该具有的魅力。</p>', '发布人7', 'upload/news_headportrait7.jpg', 7, 7, 0, 7);
INSERT INTO `news` VALUES (8, '2025-11-27 22:09:19', '低息经营贷限时申请活动启动', '一段时间以前，一位在港的大陆学生，因为学业的压力、前途的渺茫等诸多原因，选择了自杀。在讨论和反思的潮流中，有一位毕业生在校内网匿名发表了自己的故事。他说，自己当年在学校也曾经面临绝境，一文不名。他选择了做“乞丐学生”，坚持着念完了课程。回忆的一些情节让我印象深刻，比如，平时偷偷住电梯间，蓬头垢面如乞丐;实在很饿，学校举办餐会的时候默默进场埋头大吃', 'upload/1764860698586_823.png', '<p>一段时间以前，一位在港的大陆学生，因为学业的压力、前途的渺茫等诸多原因，选择了自杀。在讨论和反思的潮流中，有一位毕业生在校内网匿名发表了自己的故事。他说，自己当年在学校也曾经面临绝境，一文不名。他选择了做“乞丐学生”，坚持着念完了课程。回忆的一些情节让我印象深刻，比如，平时偷偷住电梯间，蓬头垢面如乞丐;实在很饿，学校举办餐会的时候默默进场埋头大吃。</p><p>“峣峣者易折，皎皎者易污。”能够从内地高校到香港读书的学子，都是一些很优秀的年轻人。不知道曾经高居象牙塔的书生，怎样狠下心，咬牙面对那一个天渊般的落差，以及旁人的目光和议论。</p><p>说到这里，很像一个《读者》式的励志故事。但是这种励志故事从来就不缺乏感动人的力量，因为虽然光明的尾巴不是人人都能够拥有，但是人人都有梦想，面对实现过程中的困难，其奋斗或者说挣扎，却常常和平凡如你我的人们相遇。</p><p>《当幸福来敲门/The Pursuit of Happyness》就是这样偶然被看到，又感动了我的电影。黑人克里斯是一名普普通通的医疗器械推销员，妻子忍受不了经济上的压力离开了他，留下5岁的儿子克里斯托夫和他相依为命。克里斯银行账户里只剩下21块钱，因为没钱付房租，他和儿子被撵出了公寓。费尽周折，克里斯赢得了在一家着名股票投资公司实习的机会，但是实习期间没有薪水，而且最终只有一人可以成功进入公司。</p><p>学妹曾经告诉我一个故事，让我每次想到都觉得莫名恐怖。她说，她硕士毕业去广东求职，一个中学要招几个老师，结果南来北往的硕士博士挤了快有一个礼堂。可想而知，竞争有多么残酷。看来，中外求职者都面临着同样的挑战。但是克里斯和许多“80后”的大学毕业生不同，他更加坚韧:为了节省时间，上班时候不喝水，以避免上厕所。以疯狂的速度给客户打电话，打完一个，直接按挂机键就拨下一个电话。白天，克里斯忍受着一次又一次被拒绝的失望，带着微笑在公司和客户之间穿梭。回家，则要带着儿子穿过污秽的街道，忍受房东的咆哮。</p><p>终于，交不起房租的父子俩流落街头。克里斯和儿子在午夜地铁里相对无言，儿子不能理解为什么不能回家住，爸爸却开始玩游戏:“我们通过时光机，到达古代了!”儿子立刻兴奋地配合起来，环顾左右。父子俩在“恐龙”的追杀下，逃到了一个“山洞”里，“山洞”是什么呢，其实是一间男厕所。克里斯搂着熟睡的儿子，坐靠在厕所的墙面。午夜的灯光很惨白，这个消瘦的、营养不良的父亲，默默地流下了泪水。</p><p>父子俩依旧为了幸福到来而努力。他们开始住收容所，面对有限的床位，这个奔跑起来像猎豹一样的人，有时候得把草原上的爆发力运用到打架上面来。儿子在简陋的收容所床上睡着了，父亲还在埋头修理推销的医疗器械，或者翻那本厚厚的笔试全书。</p><p>钱包磨损得厉害，而且，太瘪了，每张钱都很熟悉。老板要借5块钱，犹豫再三，摩挚着纸币，最终还是把钱送了出去。卖血。鲜血在塑料袋里面渗开，那是一个男人所能奉献的最后。拿着卖血的钱，克里斯仍然去买电子元件。一点点的希望，都要去坚持。</p><p>对于父母，最心酸的事儿是什么呢?就是子女的一点可怜的愿望得不到满足。克里斯托夫的惟一的玩偶“美国英雄”，在一次挤车的过程中掉到了地上。5岁的男孩悲伤欲绝，克里斯坚硬的表情下，读出的是面对困难的凶狠和惨痛。但是，无论多么深切的无望，都没有摧毁父子间的亲情与他们的信念，他们相信幸福总会落到自己的身上。“你是个好爸爸”，克里斯托夫跟着爸爸四处流浪，可是孩子的心灵，衡量的砝码和天使是—样的。</p><p>克里斯最终成为了投资公司的员工，看似冷漠的白人老板们，此时显出他们的些微温情。他忍住了泪水，颤抖着拿起自己的物品，走入了茫茫人海。在熙熙攘攘的人群中间，克里斯举起手，为自己鼓掌，那无声的，一下下重重的掌声，是在为自己喝彩。其实，克里斯托夫的“美国英雄”并没有失落。</p><p>这是一个非常典型的“美国梦”:一个人通过自己的努力，可以实现自己的梦想，幸福，会来敲门。很多人往往会关注对于梦想的树立，而往往忽略过程的艰辛。特别是，当面对一个看似无望的现实的时候，有多少人会坚持，多少人会放弃呢?生活总是在不断地修正，并且提醒我们，顺应大潮的人总是较有可能抵达成功的彼岸。可是，确实是有些人，愿意逆流而上。我相信，这是导演对于逆行者的一点鼓励。</p><p>那个香港的匿名毕业生后来博士毕业，找到了一份不错的工作，有了漂亮的妻子和可爱的孩子。这个强人在帖子里说，有什么坚持不下来的呢?只要有梦想</p>', '发布人8', 'upload/news_headportrait8.jpg', 8, 8, 0, 8);

-- ----------------------------
-- Table structure for qiye
-- ----------------------------
DROP TABLE IF EXISTS `qiye`;
CREATE TABLE `qiye`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `qiyebianhao` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '企业编号',
  `mima` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `qiyemingcheng` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '企业名称',
  `qiyedizhi` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '企业地址',
  `farenxingming` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '法人姓名',
  `lianxifangshi` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '联系方式',
  `shenfenzhenghao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '身份证号',
  `shenfenzhengzhao` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '身份证照',
  `yingyezhizhao` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '营业执照',
  `daikuanjifen` int NULL DEFAULT NULL COMMENT '贷款积分',
  `zhanghudengji` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '账户等级',
  `pingtaixinyong` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '平台信用',
  `touxiang` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '头像',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `qiyebianhao`(`qiyebianhao` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1764666452037 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '企业' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qiye
-- ----------------------------
INSERT INTO `qiye` VALUES (11, '2025-11-27 22:09:18', '007', 'e10adc3949ba59abbe56e057f20f883e', '康泰医疗器械有限公司', '武汉市洪山区光谷大道77号', '吴浩', '13300133007', '33010220080719019P', 'upload/qiye_shenfenzhengzhao1.jpg', '', 1, '1级', '☆☆☆☆☆', 'upload/qiye_touxiang1.jpg');
INSERT INTO `qiye` VALUES (12, '2025-11-27 22:09:18', '004', 'e10adc3949ba59abbe56e057f20f883e', '鑫盛国际贸易有限公司', '深圳市南山区科技园25号', '王芳', '13600136004', '11010219910202002Y', 'upload/qiye_shenfenzhengzhao2.jpg', '', 2, '1级', '☆☆☆☆☆', 'upload/qiye_touxiang2.jpg');
INSERT INTO `qiye` VALUES (13, '2025-11-27 22:09:18', '010', 'e10adc3949ba59abbe56e057f20f883e', '宏图广告传媒有限公司', '长沙市芙蓉区五一广场18号', '周杰', '13000130010', '44010320001111011H', 'upload/qiye_shenfenzhengzhao3.jpg', '', 3, '1级', '☆☆☆☆☆', 'upload/qiye_touxiang3.jpg');
INSERT INTO `qiye` VALUES (14, '2025-11-27 22:09:18', '011', 'e10adc3949ba59abbe56e057f20f883e', '盛达农业发展有限公司', '济南市历下区泉城路22号', '吴娟', '15900159011', '12010219940505005B', 'upload/qiye_shenfenzhengzhao4.jpg', '', 4, '1级', '☆☆☆☆☆', 'upload/qiye_touxiang4.jpg');
INSERT INTO `qiye` VALUES (15, '2025-11-27 22:09:18', '009', 'e10adc3949ba59abbe56e057f20f883e', '星辰教育培训有限公司', '西安市雁塔区长安南路45号', '钱敏', '13100131009', '61010220050416016M', 'upload/qiye_shenfenzhengzhao5.jpg', '', 5, '1级', '☆☆☆☆☆', 'upload/qiye_touxiang5.jpg');
INSERT INTO `qiye` VALUES (16, '2025-11-27 22:09:18', '017', 'e10adc3949ba59abbe56e057f20f883e', '雅致装饰设计有限公司', '昆明市五华区青年路40号', '田甜', '15300153017', '33010320090820020Q', 'upload/qiye_shenfenzhengzhao6.jpg', '', 6, '1级', '☆☆☆☆☆', 'upload/qiye_touxiang6.jpg');
INSERT INTO `qiye` VALUES (17, '2025-11-27 22:09:18', '015', 'e10adc3949ba59abbe56e057f20f883e', '博远企业管理咨询有限公司', '福州市鼓楼区东街口25号', '林巧', '15500155015', '12010119930404004A', 'upload/qiye_shenfenzhengzhao7.jpg', '', 7, '1级', '☆☆☆☆☆', 'upload/qiye_touxiang7.jpg');
INSERT INTO `qiye` VALUES (18, '2025-11-27 22:09:18', '018', 'e10adc3949ba59abbe56e057f20f883e', '顺达五金制品有限公司', '太原市小店区亲贤街36号', '冯超', '15200152018', '61010320060517017N', 'upload/qiye_shenfenzhengzhao8.jpg', '', 8, '1级', '☆☆☆☆☆', 'upload/qiye_touxiang8.jpg');
INSERT INTO `qiye` VALUES (1764666452036, '2025-12-02 17:07:32', '111', '698d51a19d8a121ce581499d7b701668', 'hj123', 'aaaaxcccc', 'hj', '18765656786', '', '', 'upload/1764666421455_642.png', 20, '10级', '☆☆☆☆☆', 'upload/1764768637661_527.jpg');

-- ----------------------------
-- Table structure for storeup
-- ----------------------------
DROP TABLE IF EXISTS `storeup`;
CREATE TABLE `storeup`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint NOT NULL COMMENT '用户id',
  `refid` bigint NULL DEFAULT NULL COMMENT '商品id',
  `tablename` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '表名',
  `name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `picture` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '图片',
  `type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '1' COMMENT '类型',
  `inteltype` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '推荐类型',
  `remark` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '收藏表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of storeup
-- ----------------------------

-- ----------------------------
-- Table structure for token
-- ----------------------------
DROP TABLE IF EXISTS `token`;
CREATE TABLE `token`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint NOT NULL COMMENT '用户id',
  `username` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '用户名',
  `tablename` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '表名',
  `role` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '角色',
  `token` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = 'token表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of token
-- ----------------------------
INSERT INTO `token` VALUES (1, 1, 'admin', 'users', '管理员', 'h3rku6yelfryhj4ph4r39k2qqfjyjg3n', '2025-11-27 22:11:58', '2025-12-05 00:21:53');
INSERT INTO `token` VALUES (2, 1764666197481, 'hj123', 'yinxingguanliyuan', '银行管理员', 'zko6w8tu72bh90yl5h5928iq9c2m1eu9', '2025-12-02 17:05:36', '2025-12-04 23:58:02');
INSERT INTO `token` VALUES (3, 1764666301130, 'hj123', 'fengkongguanliyuan', '风控管理员', 'bykbuw3xmcoows3w1lps1m7ht91bdcjz', '2025-12-02 17:05:51', '2025-12-02 23:56:14');
INSERT INTO `token` VALUES (4, 1764666452036, '111', 'qiye', '企业', 'rkfgzwga7xa699vsbta8mhb1uzof3rwb', '2025-12-02 17:07:38', '2025-12-04 23:08:43');
INSERT INTO `token` VALUES (5, 28, '101', 'yinxingguanliyuan', '银行管理员', 'xs4i022b75e18f2v2g7fpt0iblqw6cnm', '2025-12-03 21:41:09', '2025-12-05 00:15:47');
INSERT INTO `token` VALUES (6, 48, '3002', 'fengkongguanliyuan', '风控管理员', 'tw8x4kmk4idvrbmyd8ba4112st2hdf15', '2025-12-03 21:43:18', '2025-12-03 23:14:33');
INSERT INTO `token` VALUES (7, 26, '106', 'yinxingguanliyuan', '银行管理员', '1ajuwzphtndzni9z8qsn3z9iablfvqxb', '2025-12-04 23:15:02', '2025-12-05 00:15:03');
INSERT INTO `token` VALUES (8, 27, '102', 'yinxingguanliyuan', '银行管理员', 't1vrgj7gsjx8nmvr8kff3awcvankou6o', '2025-12-04 23:16:07', '2025-12-05 00:16:38');
INSERT INTO `token` VALUES (9, 25, '103', 'yinxingguanliyuan', '银行管理员', '6gaupg59cgc6xoqx8yt6nan53lfy8fno', '2025-12-04 23:16:50', '2025-12-05 00:16:51');
INSERT INTO `token` VALUES (10, 21, '105', 'yinxingguanliyuan', '银行管理员', 'x97t3qk347kh1miw5zjc7o7v7jcgryze', '2025-12-04 23:17:22', '2025-12-05 00:17:23');
INSERT INTO `token` VALUES (11, 24, '104', 'yinxingguanliyuan', '银行管理员', 'zkzgd26ipd9sfir25bbtm8zbqo3a2crj', '2025-12-04 23:17:45', '2025-12-05 00:17:46');
INSERT INTO `token` VALUES (12, 22, '107', 'yinxingguanliyuan', '银行管理员', '7j8g4gksina74fdf5v9eiv42drru5m4k', '2025-12-04 23:18:11', '2025-12-05 00:18:12');
INSERT INTO `token` VALUES (13, 23, '108', 'yinxingguanliyuan', '银行管理员', 'd2blk76m08kn4nfxr6rvabqryy83u7xq', '2025-12-04 23:18:41', '2025-12-05 00:18:42');
INSERT INTO `token` VALUES (14, 43, '3001', 'fengkongguanliyuan', '风控管理员', '3xm0byvfjb7op0i227qkehofe477fke0', '2025-12-04 23:19:47', '2025-12-05 00:19:47');

-- ----------------------------
-- Table structure for users
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `password` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `image` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '头像',
  `role` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '管理员' COMMENT '角色',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `username`(`username` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '平台管理员' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES (1, '2025-11-27 22:09:19', 'admin', 'admin', 'upload/1764861088500_196.png', '管理员');

-- ----------------------------
-- Table structure for xuanchuanxinxi
-- ----------------------------
DROP TABLE IF EXISTS `xuanchuanxinxi`;
CREATE TABLE `xuanchuanxinxi`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `xuanchuanbiaoti` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '宣传标题',
  `xuanchuanshijian` date NULL DEFAULT NULL COMMENT '宣传时间',
  `xuanchuanneirong` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '宣传内容',
  `xuanchuantupian` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '宣传图片',
  `discussnum` int NULL DEFAULT 0 COMMENT '评论数',
  `storeupnum` int NULL DEFAULT 0 COMMENT '收藏数',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '宣传信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xuanchuanxinxi
-- ----------------------------
INSERT INTO `xuanchuanxinxi` VALUES (1, '2025-11-27 22:09:18', '小微企业信用贷利率优惠活动开启', '2025-11-27', '<p>此处文本编辑框是内容详细的操作，您可以对框内现有的文字进行任意修改，无论是修改具体内容、调整语句逻辑还是增删文字都没问题；若要插入图片，点击上方工具栏的图片标识，选择本地图片文件，就能将图片插入并展示出来，所有操作都进行保存。​</p>', 'upload/1764860687181_492.png', 0, 1);
INSERT INTO `xuanchuanxinxi` VALUES (2, '2025-11-27 22:09:18', '专精特新企业贷款补贴活动启动', '2025-11-27', '<p>此处文本编辑框是内容详细的操作，您可以对框内现有的文字进行任意修改，无论是修改具体内容、调整语句逻辑还是增删文字都没问题；若要插入图片，点击上方工具栏的图片标识，选择本地图片文件，就能将图片插入并展示出来，所有操作都进行保存。​</p>', 'upload/1764860676637_442.png', 0, 2);
INSERT INTO `xuanchuanxinxi` VALUES (3, '2025-11-27 22:09:18', '出口企业跨境贷款便利化活动推出', '2025-11-27', '<p>此处文本编辑框是内容详细的操作提示，您可以对现有文字进行修改，包括删除多余文字、替换不合适的表述等；插入图片时，既可以从本地选择图片上传，图片插入后会直接展示在编辑框中，完成操作后点击空白区域即可保存。</p>', 'upload/1764860664530_7.png', 0, 3);
INSERT INTO `xuanchuanxinxi` VALUES (4, '2025-11-27 22:09:18', '供应链融资专属优惠活动官宣', '2025-11-27', '<p>编辑框中的默认提示允许您进行文字修改操作，像更正错别字、调整文字内容等都能轻松完成；插入图片的话，点击工具栏中的图片按钮，选择图片后即可在编辑框中展示，所有修改实时可见且支持随时编辑。​</p>', 'upload/1764860652643_354.png', 0, 4);
INSERT INTO `xuanchuanxinxi` VALUES (5, '2025-11-27 22:09:18', '无抵押信用贷便捷办理活动推出', '2025-11-27', '<p>此编辑框内已详情的内容，您可以直接对现有文字进行修改，无论是调整文字内容、更正表述还是增减文字数量都能实现；若需插入图片，只需点击上方工具栏的图片图标，选择本地文件或输入图片链接即可插入展示，所有操作完成后提交后系统会保存您的修改。​</p>', 'upload/1764860624724_310.png', 0, 5);
INSERT INTO `xuanchuanxinxi` VALUES (6, '2025-11-27 22:09:18', '技改项目贷款贴息政策活动官宣', '2025-11-27', '<p>此编辑框内的默认内容为可编辑状态，您可对文字进行修改，比如调整语句顺序、更换文字内容等；插入图片时，支持上传图片，上传后图片会直接在编辑框中展示，也能一键删除不需要的图片。</p>', 'upload/1764860612307_597.png', 0, 6);
INSERT INTO `xuanchuanxinxi` VALUES (7, '2025-11-27 22:09:18', '短期流动资金贷款便捷申请活动推出', '2025-11-27', '<p>您看到的编辑框内默认提示可作为创作起点，支持对现有内容进行全面修改，包括删除冗余文字、替换表述方式等；插入图片时，既可以从本地上传，也能粘贴网络图片地址，图片插入后会直接在文本中展示，完成后点击空白处即可保存设置。​</p>', 'upload/1764860441593_984.png', 0, 7);
INSERT INTO `xuanchuanxinxi` VALUES (8, '2025-11-27 22:09:18', '低息经营贷限时申请活动启动', '2025-11-27', '<p>这是一段真实的宣传内容</p>', 'upload/1764860412594_569.png', 0, 8);

-- ----------------------------
-- Table structure for yinxingguanliyuan
-- ----------------------------
DROP TABLE IF EXISTS `yinxingguanliyuan`;
CREATE TABLE `yinxingguanliyuan`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `yinxingzhanghao` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '银行账号',
  `mima` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码',
  `yinxingmingcheng` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '银行名称',
  `yinxingdizhi` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '银行地址',
  `fuzeren` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '负责人',
  `lianxifangshi` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '联系方式',
  `zizhiwenjian` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '资质文件',
  `touxiang` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '头像',
  `sfsh` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '审核回复',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `yinxingzhanghao`(`yinxingzhanghao` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1764666197482 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '银行管理员' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of yinxingguanliyuan
-- ----------------------------
INSERT INTO `yinxingguanliyuan` VALUES (21, '2025-11-27 22:09:18', '105', '202cb962ac59075b964b07152d234b70', '太行发展银行', '河北省石家庄市长安区中山东路265号', '王强', '13590123456', '', 'upload/yinxingguanliyuan_touxiang1.jpg', '是', '');
INSERT INTO `yinxingguanliyuan` VALUES (22, '2025-11-27 22:09:18', '107', '202cb962ac59075b964b07152d234b70', '绿洲惠民银行', '山东省济南市历下区泉城路188号', '赵芳', '13467890123', '', 'upload/yinxingguanliyuan_touxiang2.jpg', '是', '');
INSERT INTO `yinxingguanliyuan` VALUES (23, '2025-11-27 22:09:18', '108', '202cb962ac59075b964b07152d234b70', '中信银行中信卡', '湖北省武汉市江汉区解放大道690号', '刘洋', '13501234567', '', 'upload/yinxingguanliyuan_touxiang3.jpg', '是', '');
INSERT INTO `yinxingguanliyuan` VALUES (24, '2025-11-27 22:09:18', '104', '202cb962ac59075b964b07152d234b70', '滨海发展银行', '安徽省合肥市庐阳区长江中路98号', '张伟', '13445678901', '', 'upload/yinxingguanliyuan_touxiang4.jpg', '是', '');
INSERT INTO `yinxingguanliyuan` VALUES (25, '2025-11-27 22:09:18', '103', '202cb962ac59075b964b07152d234b70', '兴业银行兴业卡', '广东省广州市天河区天河路385号', '李静', '13412345678', '', 'upload/yinxingguanliyuan_touxiang5.jpg', '是', '');
INSERT INTO `yinxingguanliyuan` VALUES (26, '2025-11-27 22:09:18', '106', '202cb962ac59075b964b07152d234b70', '光大银行阳光卡', '陕西省西安市雁塔区长安南路45号', '刘敏', '13578901234', '', 'upload/yinxingguanliyuan_touxiang6.jpg', '是', '');
INSERT INTO `yinxingguanliyuan` VALUES (27, '2025-11-27 22:09:18', '102', '202cb962ac59075b964b07152d234b70', '西江惠民银行', '黑龙江省哈尔滨市南岗区果戈里大街327号', '李娜', '13567890123', '', 'upload/yinxingguanliyuan_touxiang7.jpg', '是', '');
INSERT INTO `yinxingguanliyuan` VALUES (28, '2025-11-27 22:09:18', '101', '202cb962ac59075b964b07152d234b70', '东海浦发银行', '湖南省长沙市芙蓉区五一大道358号', '刘芳', '13434567890', '', 'upload/yinxingguanliyuan_touxiang8.jpg', '是', '');
INSERT INTO `yinxingguanliyuan` VALUES (1764666197481, '2025-12-02 17:03:17', 'hj123', '202cb962ac59075b964b07152d234b70', '东海浦发银行', '111', '111', '18665694592', 'upload/1764666163103_685.png', 'upload/1764666165698_77.png', '是', '1');

-- ----------------------------
-- Table structure for yiqianyue
-- ----------------------------
DROP TABLE IF EXISTS `yiqianyue`;
CREATE TABLE `yiqianyue`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `daikuanbianhao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款编号',
  `daikuanxiangmu` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款项目',
  `daikuantupian` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '贷款图片',
  `daikuanqixian` int NULL DEFAULT NULL COMMENT '贷款期限(月)',
  `daikuanlilv` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款利率',
  `daikuanjine` double NULL DEFAULT NULL COMMENT '贷款金额',
  `qianyuecailiao` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '签约材料',
  `qianyueshijian` datetime NULL DEFAULT NULL COMMENT '签约时间',
  `yinxingzhanghao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行账号',
  `yinxingmingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '银行名称',
  `qiyebianhao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '企业编号',
  `qiyemingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '企业名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '已签约' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of yiqianyue
-- ----------------------------
INSERT INTO `yiqianyue` VALUES (1, '2025-11-27 22:09:18', '贷款编号1', '电商运营贷', 'upload/yiqianyue_daikuantupian1.jpg,upload/yiqianyue_daikuantupian2.jpg,upload/yiqianyue_daikuantupian3.jpg', 3, '3.90%', 163, '', '2025-11-27 22:09:18', '105', '太行发展银行', '007', '康泰医疗器械有限公司');
INSERT INTO `yiqianyue` VALUES (2, '2025-11-27 22:09:18', '贷款编号2', '设备采购贷', 'upload/yiqianyue_daikuantupian2.jpg,upload/yiqianyue_daikuantupian3.jpg,upload/yiqianyue_daikuantupian4.jpg', 27, '4.05%', 148, '', '2025-11-27 22:09:18', '107', '绿洲惠民银行', '004', '鑫盛国际贸易有限公司');
INSERT INTO `yiqianyue` VALUES (3, '2025-11-27 22:09:18', '贷款编号3', '供应链协同贷', 'upload/yiqianyue_daikuantupian3.jpg,upload/yiqianyue_daikuantupian4.jpg,upload/yiqianyue_daikuantupian5.jpg', 7, '4.10%', 127, '', '2025-11-27 22:09:18', '108', '中信银行中信卡', '010', '宏图广告传媒有限公司');
INSERT INTO `yiqianyue` VALUES (4, '2025-11-27 22:09:18', '贷款编号4', '科技企业创新贷', 'upload/yiqianyue_daikuantupian4.jpg,upload/yiqianyue_daikuantupian5.jpg,upload/yiqianyue_daikuantupian6.jpg', 4, '3.65%', 130, '', '2025-11-27 22:09:18', '104', '滨海发展银行', '011', '盛达农业发展有限公司');
INSERT INTO `yiqianyue` VALUES (5, '2025-11-27 22:09:18', '贷款编号5', '园区互助贷', 'upload/yiqianyue_daikuantupian5.jpg,upload/yiqianyue_daikuantupian6.jpg,upload/yiqianyue_daikuantupian7.jpg', 2, '3.80%', 92, '', '2025-11-27 22:09:18', '103', '兴业银行兴业卡', '009', '星辰教育培训有限公司');
INSERT INTO `yiqianyue` VALUES (6, '2025-11-27 22:09:18', '贷款编号6', '餐饮扩张贷', 'upload/yiqianyue_daikuantupian6.jpg,upload/yiqianyue_daikuantupian7.jpg,upload/yiqianyue_daikuantupian8.jpg', 20, '4.45%', 135, '', '2025-11-27 22:09:18', '106', '光大银行阳光卡', '017', '雅致装饰设计有限公司');
INSERT INTO `yiqianyue` VALUES (7, '2025-11-27 22:09:18', '贷款编号7', '跨境贸易贷', 'upload/yiqianyue_daikuantupian7.jpg,upload/yiqianyue_daikuantupian8.jpg,upload/yiqianyue_daikuantupian1.jpg', 14, '3.95%', 109, '', '2025-11-27 22:09:18', '102', '西江惠民银行', '015', '博远企业管理咨询有限公司');
INSERT INTO `yiqianyue` VALUES (8, '2025-11-27 22:09:18', '贷款编号8', '文旅开发贷', 'upload/yiqianyue_daikuantupian8.jpg,upload/yiqianyue_daikuantupian1.jpg,upload/yiqianyue_daikuantupian2.jpg', 6, '4.65%', 156, '', '2025-11-27 22:09:18', '101', '东海浦发银行', '018', '顺达五金制品有限公司');
INSERT INTO `yiqianyue` VALUES (9, '2025-12-03 22:18:49', '1764770177698', '学生创业贷', 'upload/1764770061516_428.png', 1, '1%', 10000, 'upload/1764771438778_209.png', '2025-12-03 22:18:46', '101', '东海浦发银行', '111', 'hj123');

-- ----------------------------
-- Table structure for yiyuqi
-- ----------------------------
DROP TABLE IF EXISTS `yiyuqi`;
CREATE TABLE `yiyuqi`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `daikuanbianhao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款编号',
  `daikuanxiangmu` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款项目',
  `daikuantupian` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '贷款图片',
  `daikuanqixian` int NULL DEFAULT NULL COMMENT '贷款期限(月)',
  `daikuanlilv` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '贷款利率',
  `daikuanjine` double NULL DEFAULT NULL COMMENT '逾期金额',
  `yuqishijian` datetime NULL DEFAULT NULL COMMENT '逾期时间',
  `qiyebianhao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '企业编号',
  `qiyemingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '企业名称',
  `yinxingzhanghao` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行账号',
  `yinxingmingcheng` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '银行名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '已逾期' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of yiyuqi
-- ----------------------------
INSERT INTO `yiyuqi` VALUES (1, '2025-11-27 22:09:18', '贷款编号1', '电商运营贷', 'upload/yiyuqi_daikuantupian1.jpg,upload/yiyuqi_daikuantupian2.jpg,upload/yiyuqi_daikuantupian3.jpg', 3, '3.90%', 163, '2025-11-27 22:09:18', '007', '康泰医疗器械有限公司', '105', '太行发展银行');
INSERT INTO `yiyuqi` VALUES (2, '2025-11-27 22:09:18', '贷款编号2', '设备采购贷', 'upload/yiyuqi_daikuantupian2.jpg,upload/yiyuqi_daikuantupian3.jpg,upload/yiyuqi_daikuantupian4.jpg', 27, '4.05%', 148, '2025-11-27 22:09:18', '004', '鑫盛国际贸易有限公司', '107', '绿洲惠民银行');
INSERT INTO `yiyuqi` VALUES (3, '2025-11-27 22:09:18', '贷款编号3', '供应链协同贷', 'upload/yiyuqi_daikuantupian3.jpg,upload/yiyuqi_daikuantupian4.jpg,upload/yiyuqi_daikuantupian5.jpg', 7, '4.10%', 127, '2025-11-27 22:09:18', '010', '宏图广告传媒有限公司', '108', '中信银行中信卡');
INSERT INTO `yiyuqi` VALUES (4, '2025-11-27 22:09:18', '贷款编号4', '科技企业创新贷', 'upload/yiyuqi_daikuantupian4.jpg,upload/yiyuqi_daikuantupian5.jpg,upload/yiyuqi_daikuantupian6.jpg', 4, '3.65%', 130, '2025-11-27 22:09:18', '011', '盛达农业发展有限公司', '104', '滨海发展银行');
INSERT INTO `yiyuqi` VALUES (5, '2025-11-27 22:09:18', '贷款编号5', '园区互助贷', 'upload/yiyuqi_daikuantupian5.jpg,upload/yiyuqi_daikuantupian6.jpg,upload/yiyuqi_daikuantupian7.jpg', 2, '3.80%', 92, '2025-11-27 22:09:18', '009', '星辰教育培训有限公司', '103', '兴业银行兴业卡');
INSERT INTO `yiyuqi` VALUES (6, '2025-11-27 22:09:18', '贷款编号6', '餐饮扩张贷', 'upload/yiyuqi_daikuantupian6.jpg,upload/yiyuqi_daikuantupian7.jpg,upload/yiyuqi_daikuantupian8.jpg', 20, '4.45%', 135, '2025-11-27 22:09:18', '017', '雅致装饰设计有限公司', '106', '光大银行阳光卡');
INSERT INTO `yiyuqi` VALUES (7, '2025-11-27 22:09:18', '贷款编号7', '跨境贸易贷', 'upload/yiyuqi_daikuantupian7.jpg,upload/yiyuqi_daikuantupian8.jpg,upload/yiyuqi_daikuantupian1.jpg', 14, '3.95%', 109, '2025-11-27 22:09:18', '015', '博远企业管理咨询有限公司', '102', '西江惠民银行');
INSERT INTO `yiyuqi` VALUES (8, '2025-11-27 22:09:18', '贷款编号8', '文旅开发贷', 'upload/yiyuqi_daikuantupian8.jpg,upload/yiyuqi_daikuantupian1.jpg,upload/yiyuqi_daikuantupian2.jpg', 6, '4.65%', 156, '2025-11-27 22:09:18', '018', '顺达五金制品有限公司', '101', '东海浦发银行');

SET FOREIGN_KEY_CHECKS = 1;
