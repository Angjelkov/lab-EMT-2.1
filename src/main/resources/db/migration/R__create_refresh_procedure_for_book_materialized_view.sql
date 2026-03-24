create or replace procedure book_preview_view()
language sql
AS $$
    refresh materialized view concurrently book_preview_view;
$$
