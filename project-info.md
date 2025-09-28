### DB Setup


CREATE USER 'rxadmin'@'%' IDENTIFIED BY 'rxadmin';
GRANT ALL PRIVILEGES ON optumrx.* TO 'rxadmin'@'%';
FLUSH PRIVILEGES;


Caused by: java.sql.SQLSyntaxErrorException: Access denied for user 'rxadmin'@'%' to database 'optumrx'

GRANT ALL PRIVILEGES ON optumrx.* TO 'rxadmin'@'%';
FLUSH PRIVILEGES;


### API Info

http://localhost:8080/swagger-ui/index.html