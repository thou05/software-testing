---
aliases:
created: 202609180956
modified: 202612261822
tags:
---
## Quy trình kiểm thử hộp đen
- b1: Phân tích đặc tả yêu cầu của phần mềm hay chức năng, thành phần của phần mềm cần kiểm thử
- b2: Áp dụng một số kỹ thuật để xây dựng các ca kiểmthử (Test case) bao gồm: 
	- Giá trị đầu vào
	- Trạng thái của phần mềm  (UI, Feedback, etc.)
	- Giá trị đầu ra mong đợi
- b3: Thực hiện kiểm thử với các ca kiểm thử đã xác định để thu nhận kết quả
- b4: So sánh và đánh giá về trạng thái, giá trị đầu ra mong muốn.

## Khuôn mẫu đặc tả 1 ca kiểm thử


# các kỹ thuật kiểm thử hộp đen

### 1. Kỹ thuật phân lớp tương đương- Equivalence Partitioning
- đảm bảo các ca kiểm thử chạy 1 lần cho mỗi điều kiện.
- ý tưởng: phân loại các ca kiểm thử thành các nhóm (lớp tương đương) dựa trên các điều kiện đầu vào để sao cho các ca kiểm thử trên mỗi nhóm có cùng hành vi như nhau -> Chỉcầnchạy1 ca kiểm thử cho mỗi nhóm

- cách thực hiện
	- Xác định các lớp tương đương (thường chia thành lớp hợp lệ và không hợp lệ)
	- Xác định số lượng ca kiểm thử cần thiết (số lượng ca kiểm thử là số lớp tương đương)
	- Thiết kế Testcase
	- Thực thi Testcase.
	- So sánh và đánh giá về trạng thái, giá trị đầu ra mong muốn.

- ví dụ trong slide
	- Số lượng ca kiểm thử: `3 *3*3*3*2=162` cakiểmthử
	- thực tế: 10 ca kiểm thử
		- 1 ca cho các trường hợp đúng
		- n ca không hợp lệ ứng với mỗi biến
		- tổng = `1+2+2+2+2+1 = 10`


# BÀI TẬP
### bài 1
![[buoi5-Pasted image 20260918135607.png]]

![[buoi5-Pasted image 20260918140033.png]]

![[buoi5-Pasted image 20260918140047.png]]





-----
## References