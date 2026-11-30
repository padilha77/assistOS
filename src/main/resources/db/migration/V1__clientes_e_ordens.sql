create table clientes (
    id varchar(255) primary key,
    nome varchar(255) not null,
    cpf varchar(11) not null unique,
    telefone varchar(11) not null unique,
    email varchar(255) not null,
    rg varchar(9) not null unique
);

create table ordens (
    protocolo varchar(255) primary key,
    cliente_id varchar(255) not null,
    aparelho varchar(255) not null,
    status varchar(32) not null
);
