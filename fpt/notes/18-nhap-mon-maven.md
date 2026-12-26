Created: 202508270844

Tags: 

- maven chủ yếu chơi với java

## MAVEN là gì
- là 1 build-tool công cụ giúp ta đóng gói app ta thành file .jar .war,  tức biến source code - .java .html jsp thành file nhị phân - byte code -> .jar .war .apk
- nếu ko dùng maven, làm sao ra đc .jar .war
	- build tool khác: ANT, GRAGLE, IVY...
	- chủ động dùng các tool cung cấp sẵn trong thư mục jdk/bin -> rất mệt mỏi vì manual bằng tay nhiều
- `build tool`: là 1 phần mềm trợ giúp dân dev biên dịch source code và đóng gói app để đem đi cho user dùng
- vì tool khác nhau, nên hành trình để ra đc .jar .war là khác nhau, đích đến như nhau

- MAVEN, ANT... là 2 style tổ chức tài nguyên, bố trí các source code của dự án prj
	- viết code giống nhau
	- khác nhau ở cách lưu code ở đâu, thư mục nào, lưu thư viện ta dùng thêm ở đâu

- Làm prj/app ngoài việc viết code còn 1 việc cực kì quan trọng: 3rd-party library, dùng các thư viện phụ trợ từ bên ngoài .jar 
- MAVEN lo luôn cho việc mình quản lí các thư viện mình cần và đám lâu la của thư viện mình cần -> gọi là quản lí các DEPENDENCY
- đối với Maven, các thư viện/library được gọi tên mới: DEPENDENCY

- Cộng dồng/tín đồ Maven đã gom toàn bộ các file .jar trên thế giới cất vào 1 server trên internet và public server này cho cộng đồng 
	- https://mvnrepository.com/ : kho .jar toàn cầu - CENTRAL REPO

- Khai báo dependency mình cần theo cú pháp quy ước trc, theo chuẩn `xml`, tag <> để nói điều mình muốn
	- đặt mong ước về dependency mình cần vào 1 tập tin tên là `pom.xml`
	
- toàn bộ các thư viện khai báo để xài trong prj đặt trong `pom.xml` và lát hồi Maven sẽ tự lên kho tổng Central down về cất ở local máy mình, ở 1 nơi mà mọi prj sau này mình tạo đều có thể dùng chung
	- LOCAL REPO nằm ở : `C:\Users\tên-mình-login\.m2`

--- 
- sửa JAVA_HOME trong env
- dùng dependency 
	- `JUnit Jupiter (Aggregator)`: cái gom tất cả, 1 cái này là đủ
	- `surefile plugin`: lõi của maven, chơi với maven bắt buộc có cái này

- thư viện để chạy gọi là `plugin`
- thư viện để dùng `dependency`


- `import static` là dành riêng cho những hàm static, gọi hàm mà bỏ qua tên class

- câu lệnh mvn
	- `mvn clean`
	- `mvn package`

- https://www.toptal.com/developers/gitignore/

-----
## References
1.
