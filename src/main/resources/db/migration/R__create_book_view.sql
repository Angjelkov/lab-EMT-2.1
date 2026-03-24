create or replace view book_view as
select b.id, b.name, b.category, b.state, b.available_copies, a.name as author_name, a.surname as author_surname, c.name as country_name
            from books b join authors a on b.author_id = a.id
            join countries c on a.country_id = c.id