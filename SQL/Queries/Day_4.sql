select *
  from tab;

--WAQTD the names of employee in ascending order
select ename
  from emp
 order by ename asc;

--WAQTD the name and salary of all salesman and arrange them according to the sal
select ename,
       sal
  from emp
 where job = 'SALESMAN'
 order by sal asc;

 -- ORDER BY
select deptno,
       sal,
       ename
  from emp
 order by deptno,
          sal,
          job;

-- WAQTD the DEPTNO and No of EMPLOYEES in ascending order of DEPTNO.
select deptno,
       count(ename)
  from emp
 group by deptno
 order by deptno;

-- WAQTD the DEPTNO and No of EMPLOYEES in ASCENDING order of COUNT
select deptno,
       count(ename) as no_emp
  from emp
 group by deptno
 order by count(ename) asc;

-- WAQTD the DEPTNO IN DESC ORDER AND SALARY IN ASC ORDER.
select deptno,
       sal
  from emp
 order by deptno desc,
          sal asc;

-- WAQTD the DEPTNO IN DESC ORDER AND SALARY IN DESC ORDER.
select deptno,
       sal
  from emp
 order by deptno,
          sal desc;

-- WAQTD the DEPTNO IN ASC ORDER AND SALARY IN DESC ORDER.
select deptno,
       sal
  from emp
 order by deptno,
          sal desc; -- BY DESFAULT DEPTNO IS SORTED BY ASCENDING ONLY.

-- LIMITING
-- WAQTD the print 3 employees
SELECT *
FROM EMP
LIMIT 3;

-- WAQTD THE 10TH HIGHEST SAL EMPLOYEES BASED ON THEIR SALARIES
SELECT *
FROM EMP
ORDER BY SAL DESC
LIMIT 1 OFFSET 9;

-- WAQTD THE HIREDDATE EMPLOYEES 11TH AND 12TH ON THEIR SALARIES
SELECT *
FROM EMP
ORDER BY HIREDDATE
LIMIT 2 OFFSET 10; -- Works only for MySQL.

-- WAQTD THE FETCH FIRST 5 EMPLOYEES ONLY
SELECT *
FROM EMP
FETCH FIRST 5 ENAME ONLY;

-- WATQD THE 7TH EMPLOYEE/RECORDS
SELECT * 
FROM EMP
OFFSET 6
FETCH NEXT 1 ENAME ONLY; -- Works only on MySQL

-- WAQTD THE NAME AND SAL OF EMPLOYEES EARNING MORE THAN 'ADAMS'
SELECT ENAME, SAL
FROM EMP
WHERE SAL > ( SELECT SAL
              FROM EMP
              WHERE ENAME = 'ADAMS');

-- WAQTD THE NAMES AND DEPTNO OF EMPLOYEES WORKING IN CHICAGO
SELECT ENAME, DEPTNO
FROM EMP
WHERE DEPTNO = (SELECT DEPTNO 
                FROM DEPT
                WHERE LOC = 'CHICAGO');

-- WAQTD DETAILS OF THE EMPLOYEES WORKING AS MANAGER IN THE LOCATION CHICAGO
SELECT * 
FROM EMP
WHERE JOB = 'MANAGER' AND  DEPTNO IN (SELECT DEPTNO
                            FROM DEPT
                            WHERE LOC = 'CHICAGO');

-- WAQTD NAME AND SAL OF THE EMPLOYEES EARNING MORE THAN KING IN THE DEPT ACCOUNTING.
SELECT ENAME, SAL
FROM EMP
WHERE SAL > (SELECT SAL
             FROM EMP
             WHERE ENAME = 'KING')
      AND DEPTNO = (SELECT DEPTNO
                    FROM DEPT
                    WHERE DNAME = 'ACCOUNTING');

-- WAQTD DETAILS OF THE EMPLOYEES WORKING AS SALESMAN IN THE DEPARTEMENT SALES.
SELECT *
FROM EMP
WHERE JOB = 'SALESMAN'
    AND
        DEPTNO = (SELECT DEPTNO 
                  FROM DEPT
                  WHERE DNAME = 'SALES');

-- WAQTD NAME , SAL , JOB , HIREDATE OF THE EMPLOYEES WORKING IN OPERATIONS DEPARTMENT AND HIRED BEFORE KING.
SELECT ENAME, SAL, JOB, HIREDATE
FROM EMP
WHERE DEPTNO = (SELECT DEPTNO 
                FROM DEPT
                WHERE DNAME = 'OPERATIONS')
      AND HIREDATE < (SELECT HIREDATE
                       FROM EMP
                       WHERE ENAME = 'KING');

-- DISPLAY ALL THE EMPLOYEES WHOSE DEPARTMENT NAME ENDS 'S' AND HE IS EARNING MORE THAN MILLER.
SELECT ENAME
FROM EMP
WHERE DEPTNO IN (SELECT DEPTNO
                FROM DEPT
                WHERE DNAME LIKE '%S')
    AND SAL > (SELECT SAL
               FROM EMP
               WHERE ENAME = 'MILLER');   

-- WAQTD DNAME OF THE EMPLOYEES WHOS NAMES HAS CHARACTER 'A' AND HIS SALARY IS GREATER THAN 2000.
SELECT DNAME 
FROM DEPT
WHERE DEPTNO IN (SELECT DEPTNO FROM EMP WHERE ENAME like '%A%' AND SAL >2000);
            

