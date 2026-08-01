use `unipds-modulo-1`;

SELECT step
     , type
     , amount
     , fraud
     , flagged_fraud
     , origin_name           as originName
     , origin_new_balance    as newBalance
     , origin_old_balance    as oldBalance
     , recipient_name        as recipientName
     , recipient_old_balance as recipientNewBalance
     , recipient_old_balance as recipientOldBalance
FROM tb_transaction
where origin_name = 'TEste';

select count(1)
from tb_transaction;

truncate tb_transaction;

insert into tb_transaction(step, type, amount, origin_name, origin_old_balance, origin_new_balance, recipient_name,
                           recipient_old_balance, recipient_new_balance, fraud, flagged_fraud)
values (?, ?, ?, ?, ?, ?, ?, ?, ?);

create table tb_transaction
(
    id                    int primary key auto_increment,
    step                  int         not null,
    type                  varchar(10) not null,
    amount                double      not null,
    fraud                 boolean     not null default 0,
    flagged_fraud         boolean     not null default 0,
    origin_name           varchar(50) not null,
    origin_old_balance    double      not null,
    origin_new_balance    double      not null,
    recipient_name        varchar(50) not null,
    recipient_old_balance double      not null,
    recipient_new_balance double      not null,
    check (type in ('PAYMENT', 'CASH_OUT', 'TRANSFER', 'DEBIT', 'CASH_IN'))
);
