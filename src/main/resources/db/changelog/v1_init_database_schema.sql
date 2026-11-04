CREATE TABLE vacation_balance
(
    employee_id          UUID         NOT NULL,
    balance              integer      NOT NULL,
    CONSTRAINT pk_vacation_balance PRIMARY KEY (employee_id)
);

CREATE TABLE vacation
(
    id            UUID        NOT NULL,
    employee_id   UUID        NOT NULL,
    start_date    date        NOT NULL,
    end_date      date        NOT NULL,
    status        VARCHAR(255),
    CONSTRAINT pk_vacation PRIMARY KEY (id)
);