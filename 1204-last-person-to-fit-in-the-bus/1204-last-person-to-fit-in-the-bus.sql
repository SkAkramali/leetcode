with persons as (select person_name, (select sum(weight) from queue  where turn <= e.turn) as total from queue as e)

select person_name from persons
where total <= 1000
 order by total desc limit 1;