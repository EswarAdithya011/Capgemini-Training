select *
  from tab;

-- WAQTD THE FIRST NAME AND LAST NAME OF ALL THE EMPLOYEES.
select first_name,
       last_name
  from employees;

-- WAQTD THE NAME OF EMPLOYEE AND HIS DEPARTMENT NAME.
select first_name,
       last_name,
       department_name
  from employees e
  join departments d
on e.department_id = d.department_id;

select *
  from locations;
select *
  from departments;

-- NESTED QUERIES
-- WAQTD FIRST_NAME, DEPARTMENT_NAME, CITY
select e.first_name,
       d.department_name,
       l.city
  from employees e
  join departments d
on e.department_id = d.department_id
  join locations l
on l.location_id = d.location_id;

-- WQATD CITY NAME AND NUMBER OF EMPLOYEES
select l.city,
       count(e.employee_id) as "NO OF EMPLOYEES"
  from locations l
  join departments d
on d.location_id = l.location_id
  join employees e
on e.department_id = d.department_id
 group by l.city;


select *
  from regions;
select *
  from departments;
-- WAQTD REGION NAME AND THE NAME OF DEPARTMENTS PRESENT IN THAT REGION
select r.region_name,
       d.department_name
  from regions r
  join countries c
on r.region_id = c.region_id
  join locations l
on c.country_id = l.country_id
  join departments d
on l.location_id = d.location_id;