insert into loan_application (applicant_name, amount, term_months, status, created_at)
select 'Ingrid Halvorsen', 1000.00, 3, 'NEW', now()
where not exists (select 1 from loan_application where applicant_name = 'Ingrid Halvorsen');

insert into loan_application (applicant_name, amount, term_months, status, created_at)
select 'Tomas Reyes', 12000.00, 24, 'APPROVED', now()
where not exists (select 1 from loan_application where applicant_name = 'Tomas Reyes');

insert into loan_application (applicant_name, amount, term_months, status, created_at)
select 'Sean O''Brien', 19.99, 1, 'NEW', now()
where not exists (select 1 from loan_application where applicant_name = 'Sean O''Brien');
