-- WAQTD THE NAME OF ALL EMPLOYEES HIS CURRENT JOB_TITLE AND PREVIOUS JOB_TITLE
select distinct e.first_name,
                cj.job_title as current_job_title,
                pj.job_title as previous_job_title
  from employees e
  join jobs cj
on e.job_id = cj.job_id
  left join job_history jh -- WE NEED RECORDS OF UNMATCHED EMPLOYEES ALSO THAT'S WHY LEFT JOIN  
on e.employee_id = jh.employee_id
  left join jobs pj
on pj.job_id = jh.job_id;

-- Co-related Subquery
-- EMPLOYEE EARNIN MORE THAN THE AVERAGE SALARY OF HIS DEPARTMENT
select ename,
       sal
  from employees e1
 where sal > (
   select avg(sal)
     from employees e2
    where e1.deptno = e2.deptno
);