SELECT p.firstName,p.lastName,a.city,a.state 
FROM Person AS p LEFT JOIN Address as a on
p.personId = a.personId;