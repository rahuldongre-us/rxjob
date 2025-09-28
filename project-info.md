### DB Setup


CREATE USER 'rxadmin'@'%' IDENTIFIED BY 'rxadmin';
GRANT ALL PRIVILEGES ON optumrx.* TO 'rxadmin'@'%';
FLUSH PRIVILEGES;


Caused by: java.sql.SQLSyntaxErrorException: Access denied for user 'rxadmin'@'%' to database 'optumrx'

GRANT ALL PRIVILEGES ON optumrx.* TO 'rxadmin'@'%';
FLUSH PRIVILEGES;
