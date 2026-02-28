CREATE TABLE customers(
                          id INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          name VARCHAR(50) NOT NULL,
                          address VARCHAR(50) NOT NULL,
                          phone VARCHAR(20) NOT NULL
)