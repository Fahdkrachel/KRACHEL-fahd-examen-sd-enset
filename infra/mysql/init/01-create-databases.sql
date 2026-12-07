CREATE DATABASE IF NOT EXISTS account_db CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
CREATE DATABASE IF NOT EXISTS transaction_db CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;

GRANT ALL PRIVILEGES ON account_db.* TO 'bank_poc'@'%';
GRANT ALL PRIVILEGES ON transaction_db.* TO 'bank_poc'@'%';
