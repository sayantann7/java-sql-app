show databases;
create database java_app;
use java_app;
show tables;

create table user(
	userID varchar(15) primary key,
	name varchar(30),
	email varchar(50),
	password varchar(50)
);

create table journalentry(
	entryID varchar(15) primary key,
	userID varchar(15),
	title varchar(100),
	content varchar(500),
	createdAt DATE DEFAULT (CURRENT_DATE),
	updatedAt DATE DEFAULT (CURRENT_DATE),
	foreign key (userID) references user(userID)
);

create table category(
	categoryID varchar(15) primary key,
	userID varchar(15),
	name varchar(30),
	foreign key (userID) references user(userID)
);

create table entryCategory(
	entryID varchar(15),
	categoryID varchar(15),
	foreign key (entryID) references journalentry(entryID),
	foreign key (categoryID) references category(categoryID),
	primary key(entryID, categoryID)
);

select * from user;
select * from journalentry;