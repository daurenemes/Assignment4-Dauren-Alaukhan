CREATE TABLE accounts (
    account_id INT PRIMARY KEY,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    balance INT DEFAULT 0,
    pass VARCHAR(50)
);

CREATE TABLE computers (
    computer_id INT PRIMARY KEY,
    status CHAR(1) DEFAULT 'F',
    account_id INT REFERENCES accounts(account_id)
);

INSERT INTO accounts VALUES
    (1,'Dauren','Alaukhan',10000,'dauren2025'),
    (2,'Johan','Liebert',5000,'johan2025');

INSERT INTO computers VALUES
    (1,'F',NULL),(2,'F',NULL),(3,'F',NULL),(4,'F',NULL),(5,'F',NULL);
