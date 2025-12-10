create table shopee_user
(
    id       bigint primary key auto_increment,
    username varchar(50) unique,
    phone    bigint unique NOT NULL,
    email    varchar(50) unique,
    password varchar(20)   NOT NULL
)

