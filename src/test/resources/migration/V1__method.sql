CREATE OR REPLACE FUNCTION count_address_by_name_and_user_name(in city_name varchar, in user_name varchar) RETURNS INT
LANGUAGE plpgsql
AS $$
DECLARE
    address_count integer;
BEGIN
    SELECT count(*) INTO address_count FROM address a
    JOIN users u ON a.user_id = u.id
    WHERE a.city = city_name AND u.name LIKE user_name;
    RETURN address_count;
END; $$