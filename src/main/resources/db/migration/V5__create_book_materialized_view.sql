create materialized view book_preview_view as
select category, count(*) as number_of_books, sum(available_copies) as number_of_available_copies
from books
group by category;

create unique index idx_book_preview_view_id
    on book_preview_view(category);


