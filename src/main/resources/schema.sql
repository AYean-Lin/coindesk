DROP TABLE IF EXISTS currency_mapping;

CREATE TABLE currency_mapping(
  code VARCHAR(10) PRIMARY KEY,
  name_zh VARCHAR(50) NOT NULL
);
