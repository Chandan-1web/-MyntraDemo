$projectRoot = "D:\Path\To\MyntraDemo"
$tomcat = "C:\Path\To\apache-tomcat-10.1.x"

$env:JAVA_HOME = "C:\Program Files\Java\jdk-25.0.2"
$env:JRE_HOME = $env:JAVA_HOME
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"

$env:MYNTRADEMO_DB_URL = "jdbc:mysql://localhost:3306/myntrademo_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Kolkata"
$env:MYNTRADEMO_DB_USERNAME = "root"
$env:MYNTRADEMO_DB_PASSWORD = "YOUR_MYSQL_PASSWORD_HERE"

Copy-Item "$projectRoot\target\MyntraDemo.war" "$tomcat\webapps\MyntraDemo.war" -Force

cd "$tomcat\bin"
.\catalina.bat run