-- 1. Table: customer
create table customer (
  customer_id serial primary key,
  first_name varchar(50) not null,
  last_name varchar(50) not null,
  street varchar(100) not null,
  city varchar(50) not null,
  building_num varchar(20) not null,
  email varchar(100) unique not null,
  registration_date date default current_date
);

-- 2. Table: customer_phone
create table customer_phone (
  customer_id int not null,
  phone varchar(20) not null,
  primary key (customer_id, phone),
  foreign key (customer_id) references customer(customer_id) on delete cascade
);

-- 3. Table: category
create table category (
  category_id serial primary key,
  category_name varchar(100) unique not null,
  category_description text
);

-- 4. Table: coupon
create table coupon (
  coupon_id serial primary key,
  coupon_code varchar(50) unique not null,
  discount_value decimal(10,2) not null check (discount_value > 0),
  usage_limit int check (usage_limit > 0),
  discount_type varchar(20) check (discount_type in ('percentage', 'fixed')),
  expiry_date date not null,
  start_date date not null,
  minimum_order_amount decimal(10,2) default 0 check (minimum_order_amount >= 0),
  constraint chk_coupon_dates check (expiry_date >= start_date)
);

-- 5. Table: gift
create table gift (
  gift_id serial primary key,
  gift_name varchar(100) not null,
  price decimal(10,2) not null check (price > 0),
  description text,
  stock_quantity int not null check (stock_quantity >= 0),
  category_id int not null,
  foreign key (category_id) references category(category_id) on delete restrict
);

-- 6. Table: orders
create table orders (
  order_id serial primary key,
  order_date date not null default current_date,
  order_status varchar(30) default 'pending' check (order_status in ('pending', 'processing', 'shipped', 'delivered', 'cancelled')),
  shipping_street varchar(100) not null,
  shipping_city varchar(50) not null,
  shipping_building_num varchar(20) not null,
  customer_id int not null,
  coupon_id int,
  foreign key (customer_id) references customer(customer_id) on delete cascade,
  foreign key (coupon_id) references coupon(coupon_id) on delete set null
);

-- 7. Table: order_item
create table order_item (
  order_item_id serial primary key,
  unit_price decimal(10,2) not null check (unit_price > 0),
  quantity int not null check (quantity > 0),
  order_id int not null,
  gift_id int not null,
  foreign key (order_id) references orders(order_id) on delete cascade,
  foreign key (gift_id) references gift(gift_id) on delete restrict
);

-- 8. Table: payment
create table payment (
  payment_id serial primary key,
  payment_date date default current_date,
  payment_status varchar(30) check (payment_status in ('success', 'failed', 'pending')),
  payment_method varchar(30) check (payment_method in ('credit card', 'paypal', 'cash on delivery')),
  amount decimal(10,2) not null check (amount > 0),
  order_id int not null,
  foreign key (order_id) references orders(order_id) on delete cascade
);

-- 9. Table: delivery
create table delivery (
  delivery_id serial primary key,
  delivery_date date,
  delivery_status varchar(30) default 'preparing',
  tracking_number varchar(50) unique,
  delivery_fee decimal(10,2) default 0 check (delivery_fee >= 0),
  order_id int unique not null,
  foreign key (order_id) references orders(order_id) on delete cascade
);

-- 10. Table: customization
create table customization (
  customization_id serial primary key,
  customization_type varchar(50),
  personalized_text text,
  wrapping_style varchar(50),
  additional_cost decimal(10,2) default 0 check (additional_cost >= 0),
  order_item_id int not null,
  foreign key (order_item_id) references order_item(order_item_id) on delete cascade
);