INSERT INTO countries(name, continent) VALUES ('Macedonia', 'Europe');
INSERT INTO countries(name, continent) VALUES ('Italy', 'Europe');

INSERT INTO authors(created_at, updated_at, name, surname, country_id) VALUES (now(), now(), 'Petar', 'Angjelkov', 1);
INSERT INTO authors(created_at, updated_at, name, surname, country_id) VALUES (now(), now(), 'Petko', 'Petkov', 2);

INSERT INTO books(created_at, updated_at, name, category, author_id, state, available_copies) VALUES (now(), now(), 'Lord of the Rings', 'FANTASY', 1, 'GOOD', 10);
INSERT INTO books(created_at, updated_at, name, category, author_id, state, available_copies) VALUES (now(), now(), 'Game of thrones', 'FANTASY', 2, 'BAD', 1);


/*-- select b.id, b.name, b.category, b.state, b.available_copies, a.name, a.surname, c.name
-- from books b join author a on b.author_id = a.id
-- join country c on a.country_id = c.id
-- where id = :id;*/