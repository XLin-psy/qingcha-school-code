drop database if exists dc;
create database if not exists dc;
use dc;
# 菜品信息包括:编号、名称、价格、图片、口味等.
# 餐桌信息，包括:编号、位置、空闲状态、可坐人数等。
# 点餐信息包括:订单编号、点餐时间、所点菜品、总金额、是否结算、结账时间等。
-- 菜品信息表
create table user
(
    id     bigint      not null auto_increment comment '编号',
    name   varchar(50) not null comment '用户名',
    password varchar(50) comment '密码',
    primary key (id)
) comment ='用户信息';
insert into dc.user (id, name, password)
values  (1, 'a', 'a'),
        (2, '22', '22'),
        (3, '33', '33'),
        (5, 'aaa', '332');

create table dish
(
    id     bigint      not null auto_increment comment '菜品编号',
    name   varchar(50) not null comment '菜品',
    price  double      not null comment '菜品价格',
    flavor varchar(50) comment '菜品口味',
    primary key (id)
) comment ='菜品信息';
insert into dc.dish (id, name, price, flavor)
values  (1, '1', 1, '1'),
        (2, '1', 1, '1'),
        (3, '1', 1, '1'),
        (4, '122', 122, '122');

-- 餐桌信息表
create table dish_table
(
    id        bigint      not null auto_increment comment '餐桌编号',
    location  varchar(50) not null comment '餐桌位置',
    available varchar(50) not null comment '空闲状态',
    num       varchar(3)         not null comment '可坐人数',
    primary key (id)
) comment ='餐桌信息';
insert into dc.dish_table (id, location, available, num)
values  (1, '靠窗1', '空闲', '6'),
        (2, '靠窗2', '占用', '6'),
        (3, '门口2', '占用', '6');
-- 点餐信息表
create table orders
(
    id           bigint  not null auto_increment comment '订单编号',
    dish_id      bigint  not null comment '所点菜品',
    total        double   comment '总金额',
    is_settled   varchar(1) default '否' comment '是否结算',
    payment_time varchar(255) comment '结账时间',
    order_time   varchar(255)   comment '点餐时间',
    primary key (id)
) comment ='点餐信息';

create trigger  set_order_time
before insert on orders
for each row
begin
    set NEW.total = (select price from dish where dish.id=NEW.dish_id);
end;
