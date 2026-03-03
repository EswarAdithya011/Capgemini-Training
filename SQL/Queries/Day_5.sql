-- 1. WAQTD THE NAME OF EMPLOYEE EARNING MORE THAN THE AVG SALARY.
select ename
  from emp
 where sal > (
   select avg(sal)
     from emp
);

--2. WAQTD THE NAME OF EMPOYEE EARNING MORE THAN THE AVG SALARY OF THEIR DEPARTMENT. WITHOUT USING JOIN.
select ename
  from emp
 where sal > (
   select avg(sal)
     from emp
);

-- JOINS
-- EMP (14 RECORDS) AND DEPT TABLE (4 RECORDS) = 56 RECORDS
-- CROSS JOIN
select *
  from emp
 cross join dept;

-- 
select *
  from salgrade,
       dept;

-- INNER JOIN
-- 1. WATQD THE NAME OF EMPLOYEE AND HIS DEPARTMENT NAME. 
select ename,
       dname
  from emp
 inner join dept
on emp.deptno = dept.deptno;

-- 2. WATQD THE NAME OF EMPLOYEE, HIS JOB AND LOCATION.
select ename,
       job,
       loc
  from emp
 inner join dept
on emp.deptno = dept.deptno;

-- 3. WAQTD THE NAME, SALARY AND LOCATION OF ALL THE SALESMAN.
select ename,
       sal,
       loc
  from emp
 inner join dept
on emp.deptno = dept.deptno
 where job = 'SALESMAN';

-- LEFT JOIN
-- 1. WAQTD THE NAME OF DEPARTMENT AND THE NUMBER OF EMPLOYEES THERE.
select dname,
       count(empno)
  from emp
 inner join dept
on emp.deptno = dept.deptno
 group by dname;

-- WAQTD THE NAME OF DEPARTMENT AND THE NUMBER OF EMPLOYEES WORKING THERE IF THE AVG SALARY OF DEPT IS MORE THAN 2000.
select dname,
       count(empno)
  from dept
 inner join emp
on dept.deptno = emp.deptno
 group by dname
having avg(sal) > 2000;

-- WAQTD THE NAME OF DEPARTMENT AND THE NUMBER OF EMPLOYEES WORKING THERE IF THE AVG SALARY OF DEPT IS MORE THAN 2000. ARRANGE THEM IN ASC ORDER OF DEPT NAME.
select dname,
       count(empno)
  from dept
 inner join emp
on dept.deptno = emp.deptno
 group by dname
having avg(sal) > 2000
 order by dname asc;

-- WAQTD THE DEPARTMENT NAME, EMPLOYEE NAME AND HIS DEPARTMENT NUMBER.
select dname,
       ename,
       emp.deptno
  from dept
 inner join emp
on dept.deptno = emp.deptno;

-- WAQTD all the details of departments and their employees, including departments with no employees.
select dname,
       empno,
       ename,
       job,
       sal
  from dept
  left join emp
on dept.deptno = emp.deptno;

-- WAQTD department names and employee names, even if no employee exists.
select dname,
       ename
  from dept
  left join emp
on dept.deptno = emp.deptno;

-- WAQTD all DEPT locations with the employees working there.
select loc,
       ename
  from dept
 inner join emp
on dept.deptno = emp.deptno;

-- WAQTD DEPTNOs and matching EMPNOs, including departments without any employee.
select deptno,
       empno
  from dept
  left join emp
on dept.deptno = emp.deptno;

-- WAQTD department names and job roles if any assigned.
select dname,
       job
  from dept
  left join emp
on dept.deptno = emp.deptno
 where job is not null;

-- WAQTD hire dates of employees and department name ( or NULL )
select hiredate,
       dname
  from emp
  left join dept
on emp.deptno = dept.deptno;

-- WAQTD all departments and total number of employees if present. ( count for operations department should be 0 ).
select dname,
       count(empno)
  from dept
  left join emp
on dept.deptno = emp.deptno
 group by dname;

-- WAQTD DEPTNO and ENAME, including DEPTNOs without employees.
select emp.deptno,
       ename
  from dept
  left join emp
on dept.deptno = emp.deptno;

-- WAQTD departments if they have a MANAGER working in it.
select dname
  from dept
  left join emp
on dept.deptno = emp.deptno
 where job = 'MANAGER';

-- WAQTD all department names with average salary if any employee exists.
select dname,
       avg(sal)
  from dept
  left join emp
on dept.deptno = emp.deptno
 group by dname;

-- SELF JOIN
-- WAQTD THE NAME OF EMPLOYEE AND HIS MANAGER NAME.
select e.ename,
       m.ename
  from emp e
  join emp m
on e.mgr = m.empno;

-- WAQTD THE NAME OF THE EMPLOYEE AND HIS SALARY ALONG WITH MANAGER NAME AND SALARY.
select e.ename,
       e.sal,
       m.ename,
       m.sal
  from emp e
  join emp m
on e.mgr = m.empno;

-- WAQTD ENAME, MANAGER'S NAME ALONG WITH THEIR DEPTNO. IF EMPLOYEE IS WORKING AS CLERK.
select e.ename,
       m.ename,
       e.deptno
  from emp e
  join emp m
on e.mgr = m.empno
 where e.job = 'CLERK';

 -- WAQTD ename and manager's name along with their job if emp and manager are working for same designation.
select e.ename,
       m.ename,
       e.job
  from emp e
  join emp m
on e.mgr = m.empno
 where e.job = m.job;

-- WAQTD ename, salary, manager's name, manager's salary If manager earns more than employee.
select e.ename,
       e.sal,
       m.ename,
       m.sal
  from emp e
  join emp m
on e.mgr = m.empno
 where m.sal > e.sal;

-- WAQTD ename and manager's name along with manager's commission if manager earns commission.
select e.ename,
       m.ename,
       m.comm
  from emp e
  join emp m
on e.mgr = m.empno
 where m.comm is not null;

-- WAQTD NAME OF THE EMPLOYEE AND MANAGER'S DESIGNATION IF MANAGER WORKS IN DEPT 10 OR 20
select e.ename,
       m.job
  from emp e
  join emp m
on e.mgr = m.empno
 where m.deptno in ( 10,
                     20 );

-- WAQTD THE NAME OF MANAGERS AND NUMBER OF EMPLOYEES WORKING UNDER HIM.
select m.ename,
       count(e.ename) as "NO OF EMPLOYYES UNDER MANAGER"
  from emp e
  join emp m
on e.mgr = m.empno
 group by m.ename;

-- WAQTD EMP NAME AND HIS HIREDATE ALONG WITH MANAGER'S HIREDATE IF EMPLOYEE WAS HIRED BEFORE 1982.
select e.ename,
       e.hiredate,
       m.hiredate as "MANAGER HIREDATE"
  from emp e
  join emp m
on e.mgr = m.empno
 where e.hiredate < '01-JAN-1982';

-- WAQTD EMP NAME AND MANAGER'S COMM IF EMPLOYEE WORKS AS SALESMAN AND MANAGER WORKS IN DEPT 30
select e.ename,
       m.comm
  from emp e
  join emp m
on e.mgr = m.empno
 where e.job in 'SALESMAN'
   and m.deptno in 30;

-- WAQTD EMP NAME AND MANAGER NAME AND THEIR SALARIES IF EMPLOYEE EARNS MORE THAN MANAGER