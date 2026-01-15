Created: 202508301544

Tags: 

- download
	- tomcat
	- ngrok 

- port, ip

```xml
<!--in tomcat-user-->
 <role rolename="manager"/>
    <role rolename="admin"/>
    <role rolename="manager-gui"/>
    <role rolename="manager-script"/>
    <role rolename="manager-jmx"/>
    <role rolename="manager-status"/>
    <user username="thou" password="thou" roles="manager,admin,manager-gui,manager-script,manager-jmx,manager-status" />
```

- set env
	```
	CATALINA_HOME  C:\Program Files\apache-tomcat-10.1.41
	```
- edit path: add `%CATALINA_HOME%\BIN`

- `ngrok http 8080`

--
- postman: tool kiem thu api
- java-env.bat
	```
	@ECHO OFF
	
	TITLE Thiet lap linh hoat bien moi truong trong Java va Tomcat
	
	ECHO Chay file nay tu dong lenh cmd voi quyen Adminstrator
	
	REM Thay the JDK cu bang JDK moi, va nguoc lai
	ECHO Thay the JDK cu bang JDK moi, va nguoc lai
	SETX JAVA_HOME "%JAVA_HOME:jdk1.8.0_251=jdk-18%" /m
	
	REM Thay the Tomcat cu bang Tomcat moi, va nguoc lai
	ECHO Thay the Tomcat cu bang Tomcat moi, va nguoc lai
	SETX CATALINA_HOME "%CATALINA_HOME:apache-tomcat-8.5.81=apache-tomcat-10.0.22%" /m
	
	PAUSE
	```

- dependency
	- lombok
	- jersey container: bộ thư viện chạy song song tomcat
	- jersey inject: cầu nối giữa tomcat và jersey
	- convert từ object thành json

- more
	- JWT
	- Swagger UI: document/test api luon, clone 1 so tinh nang cua Postman

-----
## References
1.
