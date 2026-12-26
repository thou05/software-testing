---
aliases:
created: 202611281135
modified: 202612091721
tags:
---

**I. Lý thuyết**

1/ Khái niệm kiểm thử phần mềm, kiểm định, Thẩm định. Đặc điểm của kiểm thử phần mềm.
- Kiểm thử phần mềm: Kiểm thử phần mềm (Software testing) là một quá trình thực hiện trong một chương trình nhằm mục đích tìm kiếm các lỗi có thể xảy ra của chương trình. Trong khái niệm tổng thể, kiểm thử phần mềm được nhìn nhận là hai quá trình kiểm định và thẩm định cho một phần mềm.

- Kiểm định: Đánh giá các sản phẩm trung gian để kiểm tra xem nó có đáp ứng các yêu cầu cụ thể của từng giai đoạn không.

- Thẩm định: Đánh giá sản phẩm cuối cùng để kiểm tra xem nó có đáp ứng được yêu cầu nghiệp vụ không.

- Đặc điểm của kiểm thử phần mềm
	- Process: là một tiến trình không phải là một hành động đơn lẻ
	- All life cycle activities: được thực hiện trong mọi hoạt động của quy trình phát triển phần mềm cũng như trong mỗi một bước nhỏ của từng hoạt động đó.
	- As a program: cũng như phát triển một phần mềm, nó cần đầy đủ các bước bao gồm lên kế hoạch, phân tích, thiết kế, cài đặt, chuẩn bị môi trường cũng như thực thi để đưa ra kết quả cuối cùng.
	- Static vs dynamic:
		- Static test: thực hiện mà không cần phải thực thi chương trình. I.e. reviewing, inspection, …		
		- Dynamic test: thực hiện cần đến việc thực thi chương trình hoặc một phần của chương trình. I.e. unit test, integration test, system test …



2/ So sánh giữa kiểm định và thẩm định.

- Giống nhau: Cả hai đều là hoạt động quan trọng trong vòng đời phát triển phần mềm, giúp phát hiện sai sót và góp phần bảo đảm chất lượng.
- Khác nhau

| Nội dung                               | Kiểm định (Verification)                                                                                                                     | Thẩm định (Validation)                                                                              |
| -------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------- |
| **Giống nhau**                         | Cả hai đều là hoạt động quan trọng trong vòng đời phát triển phần mềm, giúp phát hiện sai sót và góp phần bảo đảm chất lượng.                |                                                                                                     |
| **Mục đích**                           | Kiểm tra kết quả của từng giai đoạn có đáp ứng yêu cầu đã đặt ra cho giai đoạn đó hay không, chẳng hạn thiết kế có phù hợp với đặc tả không. | Kiểm tra phần mềm có đáp ứng yêu cầu nghiệp vụ và nhu cầu sử dụng thực tế của người dùng hay không. |
| **Trả lời câu hỏi**                    | Ta có đang xây dựng sản phẩm **đúng theo đặc tả** không?                                                                                     | Ta có đang xây dựng **đúng sản phẩm người dùng cần** không?                                         |
| **Cách thực hiện trong mô hình chữ V** | Thường rà soát yêu cầu, phân tích và thiết kế mà không cần chạy chương trình.                                                                | Thường chạy chương trình qua các mức kiểm thử, từ kiểm thử đơn vị đến kiểm thử chấp nhận.           |


|            |                                                                                                                                                                                                                                                                                                                                           |                                                                                                                                                                                                                                                                                                             |
| ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
|            | Kiểm định                                                                                                                                                                                                                                                                                                                                 | Thẩm định                                                                                                                                                                                                                                                                                                   |
| Giống nhau | - Giúp đảm bảo bảo chất lượng phần mềm<br><br>- Giúp phát hiện lỗi và sai sót để có thể sửa chữa<br><br>- Đều là các hoạt động quan trọng trong vòng đời phát triển phần mềm<br><br>- Cần có căn cứ rõ ràng để đánh giá                                                                                                                   |                                                                                                                                                                                                                                                                                                             |
| Khác nhau  | - Đảm bảo đáp ứng các yêu cầu cụ thể của từng giai đoạn không.<br><br>- Kiểm tra xem sản phẩm có được xây dựng đúng theo yêu cầu và đặc điểm kỹ thuật thiết kế không.<br><br>- Kiểm tra xem "Chúng tôi xây dựng sản phẩm đúng không"?<br><br>- Được thực hiện mà không cần chạy phần mềm.<br><br>- Bao gồm tất cả các kỹ thuật test tĩnh. | - Đảm bảo đáp ứng được yêu cầu nghiệp vụ không.<br><br>- Xác định xem phần mềm có phù hợp với nhu cầu sử dụng và đáp ứng yêu cầu nghiệp vụ không.<br><br>- Kiểm tra "Chúng tôi xây dựng đúng sản phẩm"?<br><br>- Được thực hiện cùng với việc chạy phần mềm.<br><br>- Bao gồm tất cả các kỹ thuật test động |



3/ Quy trình kiểm thử phần mềm gồm những bước nào?


quy trình kiểm thử phần mềm (_Software Testing Life Cycle_) gồm **5 bước**:

1. **Lập kế hoạch kiểm thử (Test Planning).** Xác định mục tiêu kiểm thử.
2. **Phân tích và thiết kế kiểm thử (Test Analysis and Design).** Thiết kế các ca kiểm thử, xác định dữ liệu kiểm thử, môi trường, cơ sở hạ tầng và công cụ cần dùng.
3. **Triển khai và thực thi kiểm thử (Test Implementation and Execution).** Chạy các ca kiểm thử, ghi nhận kết quả, ghi lỗi phát hiện được và kiểm thử lại sau khi lỗi được sửa.
4. **Đánh giá tiêu chí kết thúc và báo cáo (Evaluating Exit Criteria and Reporting).** Đối chiếu kết quả với tiêu chí kết thúc để xác định có cần kiểm thử thêm hay không, sau đó lập báo cáo tổng kết.
5. **Kết thúc kiểm thử (Test Closure Activities).** Lưu trữ hồ sơ kiểm thử, chẳng hạn ca kiểm thử, kết quả và báo cáo.

**Thứ tự dễ nhớ** — Lập kế hoạch → Phân tích và thiết kế → Triển khai và thực thi → Đánh giá và báo cáo → Kết thúc.




Quy trình kiểm thử phần mềm gồm
- B1: Test Planning (Lập kế hoạch kiểm thử)
	- Xác định mục tiêu kiểm thử và phạm vi kiểm thử.
	- Lên kế hoạch tài nguyên, công cụ và thời gian thực hiện.
	- **Kết quả**: Kế hoạch kiểm thử (Test Plan).

- B2: **Test Analysis and Design (Phân tích và thiết kế kiểm thử)**
	- Thiết kế các trường hợp kiểm thử (Test Case).
	- Xác định dữ liệu kiểm thử và môi trường kiểm thử cần thiết.
	- **Kết quả**: Bộ Test Case và các tài liệu về dữ liệu kiểm thử.
- B3: **Test Implementation and Execution (Thực hiện kiểm thử)**
	- Thực thi các trường hợp kiểm thử.
	- Ghi nhận kết quả, phát hiện lỗi và ghi nhận vào hệ thống.
	- Thực hiện kiểm thử lại (re-testing) nếu cần.
	- **Kết quả**: Báo cáo kết quả kiểm thử và lỗi được ghi nhận.
- B4: **Evaluating Exit Criteria and Reporting (Đánh giá tiêu chí kết thúc và báo cáo)**
	- Đánh giá kết quả kiểm thử so với tiêu chí đặt ra.
	- Lập báo cáo tóm tắt kết quả kiểm thử.
	- Xác định xem có cần kiểm thử thêm không.
	- **Kết quả**: Báo cáo kiểm thử.
- B5: **Test Closure Activities (Hoạt động kết thúc kiểm thử)**
	- Tổng kết và lưu trữ các tài liệu kiểm thử.
	- Phân tích và cải tiến quy trình kiểm thử cho tương lai.
	- **Kết quả**: Lưu trữ kết quả và tài liệu kiểm thử.


6 giai đoạn cơ bản của STLC

- **Phân tích yêu cầu (Requirement Analysis):** Đọc hiểu tài liệu đặc tả, làm rõ điểm mơ hồ với các bên liên quan và xác định phạm vi cần kiểm thử. [[1](https://iteko.vn/node/83), [2](https://viblo.asia/p/quy-trinh-kiem-thu-phan-mem-software-testing-life-cycle-stlc-Qbq5QLvmlD8)]

- **Lập kế hoạch kiểm thử (Test Planning):** Xác định mục tiêu, phạm vi, lịch trình, nhân sự, thiết bị và công cụ kiểm thử; tạo tài liệu Test Plan. [[1](https://www.facebook.com/groups/phongvantester/posts/1199242631636156/), [2](https://viblo.asia/p/kiem-thu-phan-mem-la-gi-quy-trinh-kiem-thu-phan-mem-1VgZvayYKAw), [3](https://viblo.asia/p/quy-trinh-kiem-thu-phan-mem-software-testing-life-cycle-stlc-Qbq5QLvmlD8)]

- **Thiết kế kịch bản kiểm thử (Test Case Development):** Viết test case/checklist, chuẩn bị dữ liệu kiểm thử (test data), xây dựng script tự động (nếu có) và rà soát kịch bản. [[1](https://viblo.asia/p/quy-trinh-kiem-thu-phan-mem-software-testing-life-cycle-stlc-Qbq5QLvmlD8), [2](https://viblo.asia/p/kiem-thu-phan-mem-la-gi-quy-trinh-kiem-thu-phan-mem-1VgZvayYKAw)]

- **Thiết lập môi trường kiểm thử (Test Environment Setup):** Cấu hình phần cứng, phần mềm, mạng và dữ liệu nền; chạy smoke test để xác nhận môi trường sẵn sàng. [[1](https://anhtester.com/blog/cac-giai-doan-trong-quy-trinh-kiem-thu-phan-mem), [2](https://viblo.asia/p/quy-trinh-kiem-thu-phan-mem-software-testing-life-cycle-stlc-Qbq5QLvmlD8)]

- **Thực hiện kiểm thử (Test Execution):** Chạy test theo kịch bản, đối chiếu kết quả thực tế với kỳ vọng, ghi nhận bug, theo dõi sửa lỗi, thực hiện re-test và regression test. [[1](https://anhtester.com/blog/cac-giai-doan-trong-quy-trinh-kiem-thu-phan-mem), [2](https://viblo.asia/p/quy-trinh-kiem-thu-phan-mem-software-testing-life-cycle-stlc-Qbq5QLvmlD8), [3](https://viblo.asia/p/kiem-thu-phan-mem-la-gi-quy-trinh-kiem-thu-phan-mem-1VgZvayYKAw)]

- **Đóng chu trình kiểm thử (Test Cycle Closure):** Tổng hợp báo cáo kết quả kiểm thử, đánh giá mức độ đáp ứng tiêu chí phát hành, rút kinh nghiệm và lưu trữ tài liệu. [[1](https://iteko.vn/node/83), [2](https://viblo.asia/p/quy-trinh-kiem-thu-phan-mem-software-testing-life-cycle-stlc-Qbq5QLvmlD8), [3](https://viblo.asia/p/kiem-thu-phan-mem-la-gi-quy-trinh-kiem-thu-phan-mem-1VgZvayYKAw)]



4/ So sánh kiểm thử hộp đen và kiểm thử hộp trắng



5/ Nêu một số mức kiểm thử phần mềm.

-	Unit test:
•  Mức kiểm thử chi tiết nhất 
•  Kiểm tra từng thành phần, module, hàm riêng lẻ 
•  Thường do lập trình viên thực hiện 
•  Mục tiêu: Xác nhận logic hoạt động đúng của từng đoạn mã nhỏ nhất
-	Regression test:
•  Đảm bảo các thay đổi mới không ảnh hưởng đến chức năng hiện có 
•  Được thực hiện sau mỗi lần sửa đổi mã nguồn 
•  Lặp lại các test case đã từng thực thi trước đó
-	Intergration test:
•  Kiểm tra sự tương tác giữa các module, thành phần 
•  Đánh giá khả năng làm việc chung của các thành phần 
•  Phát hiện lỗi phát sinh khi các module kết nối với nhau 
•  Có 2 phương pháp chính: 
•	Tích hợp từ dưới lên (Bottom-up)
•	Tích hợp từ trên xuống (Top-down)
-	System test:
•  Kiểm tra toàn bộ hệ thống như một tổng thể 
•  Đánh giá các yêu cầu chức năng và phi chức năng 
•  Kiểm tra trải nghiệm người dùng 
•  Bao gồm các loại như: 
•	Kiểm thử hiệu năng
•	Kiểm thử tải
•	Kiểm thử an ninh
•	Kiểm thử khả năng sử dụng
-	Acceptance test:
•  Kiểm tra xem phần mềm có đáp ứng yêu cầu của khách hàng 
•  Thường được thực hiện bởi khách hàng hoặc người dùng cuối 
•  Hai loại chính: 
•	Kiểm thử chấp nhận alpha (nội bộ)
•	Kiểm thử chấp nhận beta (bên ngoài)



6/ Hãy nêu một ví dụ về lỗi phần mềm và ảnh hưởng của nó đối với người dùng cũng như nhà sản xuất phần mềm.

-	Disney’s Lion King: 1994 – 1995 (lỗi được phát hiện sau đêm 26/12/1994)
+ The Lion King Animated StoryBook: hệ thống không được kiểm thử trên các môi trường khác nhau
	Disney từ bỏ thị trường phần mềm.

-	Intel Pentium Floating Point Division Bug: 1994
(4195835 / 3145727) * 3145727 – 4195835 = ?
+ Intel đã phát hiện nhưng coi đây không phải là lỗi.
+ Khách hàng không chấp nhận  Intel phải thu hồi.
   400.000.000 $ để khắc phục hậu quả



7/ Nêu sự khác biệt giữa hai quá trình: kiểm định và thẩm định trong quy trình kiểm thử phần mềm.

8/ Quan niệm sau đây là đúng hay sai và hãy đưa ra lý do của mình:
“Kiểm thử phần mềm là qui trình chứng minh phần mềm không có lỗi”.


**9/ Hãy phân biệt các khái niệm “Error”, “Fault” và “Failure” trong kiểm thử phần mềm.**
- Error - lỗi
	Những vấn đề mà con người mắc phải trong quá trình phát triển các sản phẩm phần mềm. Khi lập trình viên phạm lỗi trong lập trình, ta gọi các lỗi đó là bug (con bọ). Lỗi có thể phát tán. Chẳng hạn, một lỗi về xác định yêu cầu có thể dẫn đến sai lầm về thiết kế và càng sai khi lập trình theo thiết kế này. Lỗi là nguyên nhân dẫn đến sai.
- Fault - sai
	Sai là kết quả của lỗi được thể hiện trong chương trình. Sai có thể khó bị phát hiện.
- Failure - thất bại
	Thất bại khi một lỗi được thực thi trong chương trình (lỗi xảy ra khi đã phân phối với người dùng)
	Trong kiểm thử phần mềm, chúng ta có thể quy chung về một khái niệm được gọi là bug (tester) hay defect (dev).
	Tùy trên mức độ ảnh hưởng của lỗi mà chúng ta có thể phân loại chúng: high, normal or low.

**10/ Hãy trình bày khái niệm về mục đích của một kiểm thử viên trong kiểm thử phần mềm.**
- Mục đích của một kiểm thử viên là tìm các lỗi, tìm thấy chúng một cách sớm nhất có thể và chắc chắn rằng chúng sẽ được sửa.
- _Đặc điểm của kiểm thử viên:_
	+ Họ là những người thám hiểm
	+ Họ rất nghiêm khắc
	+ Họ luôn sáng tạo
	+ Họ là những người cầu toàn
	+ Họ sử dụng óc phán đoán rất tốt
	+ Họ là người biết cách thuyết phục người khác
	+ Họ là những người rất khéo léo và thích ngoại giao

**11/ Tại sao phải kiểm thử phần mềm? Hãy trình bày hiểu biết của bạn về các quan niệm không đúng trong kiểm thử phần mềm.**
- _Phải kiểm thử phần mềm vì:_
	- Phần mềm do con người tạo ra và con người thì luôn có khả năng mắc lỗi.
	- Về mặt thực tiễn
		- Lỗi cần được phát hiện lỗi sớm nhất có thể, ngay tại các bước đầu tiên trong quá trình phát triển phần mềm.
		- Đảm bảo đưa ra sản phẩm chất lượng đến khách hàng nhằm có được độ tin cậy và sự hài lòng của khách hàng.
		- Giảm chi phí cho nhà phát triển trong việc bảo trì, bảo hành các sản phẩm.
		- Chi phí khắc phục lỗi thường lớn hơn nhiều so với chi phí thực hiện xây dựng phần mềm

- _Các quan niệm không đúng trong kiểm thử phần mềm:_
	+ Kiểm thử phần mềm là quy trình chứng minh phần mềm không có lỗi.
	+ Ta có thể kiểm thử phần mềm đầy đủ, nghĩa là đã vét cạn mọi hoạt động kiểm thử cần thiết.
	+ Tự động kiểm thử có thể thay thế kiểm thử viên để đảm bảo phần mềm chất lượng.
	-  Kiểm thử phần mềm là một công việc đơn giản và ai cũng có thể làm được mà không cần đào tạo hay huấn luyện.
	+ Kiểm thử chỉ thực hiện khi phần mềm đã hoàn thành hoặc mỗi module của nó đã hoàn thành và thực thi được.


12/ Hãy trình bày sự hiểu biết của bạn về kỹ thuật kiểm thử luồng dữ liệu trong kiểm thử hộp trắng?
- Mục tiêu của chương trình là việc xử lý dữ liệu. Dữ liệu được biểu diễn trong chương trình thông qua biến. => Bản chất của phương pháp kiểm thử luồng dữ liệu là việc kiểm thử chu trình sống của mỗi biến trong chương trình, trong module hay trong mỗi hàm của chương trình
- Đây là phương pháp kiểm thử chặt chẽ nhằm xác định được việc dùng không hợp lý của mỗi biến
	- Khai báo và nhập dữ liệu không đúng:dư thừa,không hợp lệ…
	- Thiếu định nghĩa, khởi tạo trước khi dùng
	- Biến định nghĩa nhưng không được dùng
	- etc...
- Phương pháp kiểm thử luồng dữ liệu được xây dựng dựa trên đồ thị luồng điều khiển mà tại đó, thay vì kiểm thử luồng thì người ta kiểm tra các trạng thái hoạt động của biến
- Mỗi biến bao gồm có 3 trạng thái: 
	- Khởi tạo (Definition– d) 
	- Sử dụng(Use–u) 
	- Kết thúc (Kill– k)
- 
- Quy trình kiểm thử luồng dữ liệu
	- B1: Từ thành phần kiểm thử, xây dựng đồ thị luồng điều khiển tương ứng– luồng điều khiển nhị phân
	- B2:Trên đồ thị luồng điều khiển, xây dựng đồ thì luồng dữ liệu
	- B3:Xác định độ phức tạp C(Vg) của đồ thị
	- B4:Với mỗi một biến trong chương trình
		- Xây dựng tối đa C đường thi hành tuyến tính độc lập dựa trên đồ thị luồng dữ liệu
		- Với mỗi đường thi hành tuyến tính, xác định các bất thường của trạng thái biến
		- Với mỗi trạng thái bất thường => lập báo cáo để đánh giá (bug?)



**II. Bài tập về kiểm thử hộp trắng**

Cho một hàm (1 đoạn) mã nguồn trong C, C++, Java.

1/ Vẽ đồ thị luồng điều khiển nhị phân

2/ Tính độ phức tạp của đồ thị

3/ Tìm các đường thi hành tuyến tính độc lập

4/ Đưa ra bảng các ca kiểm thử cho hàm đó (trong đó có các ca kiểm thử vòng lặp)

**III. Bài tập kiểm thử hộp đen**

Yêu cầu dựa trên 1 kỹ thuật nào đó để tính số ca kiểm thử và đưa ra các ca kiểm thử:

1/ Kỹ thuật phân lớp tương đương

2/ Kỹ thuật phân tích giá trị biên

3/ Kết hợp phân lớp tương đương và phân tích giá trị biên

4/ Kỹ thuật dùng bảng quyết đinh.

5/ Kỹ thuật dùng bảng chuyển trạng thái
 
6/ Kỹ thuật sử dụng lược đồ nhân quả


-----
## References