INSERT INTO members (last_name, first_name, middle_name)
VALUES ('Иванов', 'Иван', 'Иванович'),
       ('Петров', 'Пётр', 'Петрович'),
       ('Денисов', 'Денис', NULL);

INSERT INTO qr_codes (code, member_id)
VALUES (gen_random_uuid(), 1),
       (gen_random_uuid(), 2),
       (gen_random_uuid(), 3);
