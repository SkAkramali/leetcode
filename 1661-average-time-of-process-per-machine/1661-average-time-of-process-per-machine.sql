with sample as (select e.machine_id, 
                    s.timestamp - e.timestamp as times 
                from activity as e
                join Activity as s on s.machine_id = e.machine_id
                 and s.process_id = e.process_id and s.activity_type = "end" and e.activity_type = "start"


    )

select machine_id, round((sum(times) / count(machine_id)), 3) as processing_time from sample 
group by machine_id;