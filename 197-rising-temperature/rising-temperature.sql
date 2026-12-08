# Write your MySQL query statement below
select w.id as Id
from Weather w
where w.temperature>(
    select m.temperature from Weather m where m.recordDate=DATE_SUB(w.recordDate,INTERVAL 1 DAY)
);