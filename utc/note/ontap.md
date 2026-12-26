---
aliases:
created: 202610211955
modified: 202610220546
tags:
---

với những bài như này thì có rất nhiều điều kiện và làm sao để đường thi thành đúng logic và các ca kiểm thử đưa ra những số hợp lý, làm bài như nào cho tuyến tính và tối ưu thời gian

Với những bài Kiểm thử phần mềm có nhiều điều kiện như `calculateElectricityBill()`, cách làm nhanh nhất không phải là đọc code rồi nghĩ ra từng ca kiểm thử một cách ngẫu nhiên. Em nên làm theo một quy trình cố định: tách điều kiện → vẽ luồng → xác định nhánh → chọn dữ liệu → tính kết quả → kiểm tra độ bao phủ.

Khi đã quen, em sẽ không bị rối dù hàm có nhiều `if`, `else`, `while`.

# 1. Quy trình làm bài trong phòng thi

## 1

Đọc code, đánh dấu các điều kiện

Khoanh `if`, `else if`, `while`, `for` và các điều kiện ghép `&&`, `||`. Chưa cần chọn dữ liệu ngay.

## 2

Vẽ CFG và tính độ phức tạp

Mỗi điều kiện tạo ra các nhánh True/False. Tính V(G)=D+1V(G)=D+1, với DD là số nút điều kiện.

## 3

Lập bảng điều kiện và nhánh

Ghi rõ mỗi điều kiện cần True hay False, rồi tìm dữ liệu thỏa mãn.

## 4

Tính expected result

Đi theo đúng thứ tự chạy của chương trình, đặc biệt chú ý `return` sớm, vòng lặp và các phép tính.

## 5

Kiểm tra đường đi và tối ưu test

Đảm bảo các nhánh cần kiểm thử đều được đi qua. Gộp các mục tiêu vào một test khi hợp lý, nhưng không làm mất khả năng kiểm soát kết quả.

# 2. Đừng chọn số trước khi hiểu điều kiện

Lấy chính bài điện của em. Ta có thể biến những điều kiện trong code thành bảng sau:

| Điều kiện              | Nhánh True               | Nhánh False    |
| ---------------------- | ------------------------ | -------------- |
| `kwhUsages == null`    | Trả về `-1`              | Tiếp tục xử lý |
| `i < kwhUsages.length` | Xử lý phần tử            | Thoát vòng lặp |
| `kwhUsages[i] < 0`     | Trả về `-2`              | Cộng số điện   |
| `kwhUsages[i] >= 300`  | Tăng `highUsageMonths`   | Không tăng     |
| `customerType == 1`    | Tính hóa đơn loại 1      | Xét loại 2     |
| `totalKwh > 500`       | Đơn giá 3000             | Đơn giá 2500   |
| `customerType == 2`    | Tính hóa đơn loại 2      | Trả về `-3`    |
| `highUsageMonths >= 3` | Trừ 100.000              | Không giảm     |
| `bill < 50000`         | Xét tiếp điều kiện       | Trả về hóa đơn |
| `bill > 0`             | Đặt hóa đơn thành 50.000 | Giữ nguyên     |

Mẹo quan trọng: Với mỗi điều kiện, hãy tự hỏi: “Tôi cần dữ liệu như thế nào để điều kiện này đúng? Và dữ liệu nào khiến nó sai?”

Em không cần nghĩ ra các con số phức tạp. Chỉ cần tìm số đơn giản nhất thỏa mãn từng nhánh.

# 3. Cách chọn số nhanh và đúng logic

Khi gặp điều kiện so sánh, hãy chọn số ở ba vị trí: nhỏ hơn, bằng và lớn hơn ngưỡng. Đây là cách hữu ích để kiểm thử biên.

Ví dụ, điều kiện:

```
totalKwh > 500
```

Các giá trị phù hợp:

|Mục tiêu|Giá trị|Kết quả nhánh|
|---|---|---|
|Nhỏ hơn ngưỡng|499|False|
|Ngay tại ngưỡng|500|False|
|Lớn hơn ngưỡng|501|True|

Vì điều kiện là `> 500`, nên 500 thuộc nhánh False, không phải True.

Tương tự:

```
kwhUsages[i] >= 300
```

|Giá trị|Kết quả|
|---|---|
|299|False|
|300|True|
|301|True|

Với điều kiện `>=`, số bằng ngưỡng đã là True.

## Còn khi có nhiều điều kiện kết hợp?

Ví dụ:

```
if (bill < 50000 && bill > 0)
```

Muốn đi vào nhánh True, phải thỏa mãn cả hai điều kiện cùng lúc:

0<bill<500000<bill<50000

Chọn `bill = 25000` là đơn giản nhất.

Muốn đi vào nhánh False, chỉ cần một trong hai điều kiện sai. Ví dụ:

- `bill = 0`: điều kiện `bill > 0` sai.
    
- `bill = 50000`: điều kiện `bill < 50000` sai.
    
- `bill = 60000`: điều kiện `bill < 50000` sai.
    

Đây là cách tư duy giúp em tránh nhầm lẫn giữa điều kiện riêng lẻ và điều kiện ghép.

# 4. Tối ưu số ca kiểm thử bằng cách nào?

Có một điểm cần phân biệt:

- Bao phủ câu lệnh (Statement Coverage): Các câu lệnh cần kiểm thử đã được thực thi.
    
- Bao phủ nhánh (Branch Coverage): Các nhánh True và False của điều kiện đã được thực thi.
    
- Bao phủ đường đi (Path Coverage): Kiểm thử các đường đi trong CFG theo tiêu chí yêu cầu; với vòng lặp, số đường đi có thể rất lớn hoặc vô hạn.
    
- Basis Path Testing: Chọn một tập đường đi độc lập, thường có số lượng bằng độ phức tạp chu trình V(G)V(G).
    

Muốn làm nhanh, em nên lập bảng mục tiêu trước, sau đó dùng một ca kiểm thử bao phủ nhiều mục tiêu khi các mục tiêu đó có thể xuất hiện trong cùng một lần chạy.

Ví dụ, với dữ liệu:

```
new double[]{300, 300, 300}
```

và `customerType = 2`, ta đồng thời kiểm tra được:

- Vòng lặp chạy qua nhiều phần tử.
    
- Điều kiện `kwhUsages[i] >= 300` là True.
    
- `highUsageMonths >= 3` là True.
    
- Nhánh giảm 100.000 được thực thi.
    

Hóa đơn được tính:

(300+300+300)×2000−100000=1700000(300+300+300)×2000−100000=1700000

Như vậy, một test có thể bao phủ nhiều mục tiêu. Tuy nhiên, nó không thay thế các test kiểm tra nhánh False của `kwhUsages[i] >= 300` hay trường hợp không được giảm tiền.

Một lưu ý nữa: số lượng test tối thiểu phụ thuộc vào tiêu chí bao phủ và cấu trúc CFG. Không phải cứ có 11 điều kiện là luôn cần đúng 11 test; cũng không thể kết luận chỉ 11 test là đủ nếu chưa đối chiếu các đường đi độc lập.

# 5. Mẫu bảng làm bài trong phòng thi

Em có thể dùng mẫu ngắn này để không mất thời gian suy nghĩ lan man:

|Test|Dữ liệu đầu vào|Nhánh cần kiểm tra|Kết quả mong đợi|
|---|---|---|---|
|TC01|`null`, loại 1|Mảng null → True|`-1`|
|TC02|`[-10]`, loại 1|Số điện âm → True|`-2`|
|TC03|`[10]`, loại 1|Hóa đơn nhỏ hơn mức tối thiểu|`50000`|
|TC04|`[500]`, loại 1|`totalKwh > 500` → False|`1250000`|
|TC05|`[501]`, loại 1|`totalKwh > 500` → True|`1503000`|
|TC06|`[300,300,300]`, loại 2|Đủ 3 tháng cao → True|`1700000`|
|TC07|`[100,100,100]`, loại 2|Đủ 3 tháng cao → False|`600000`|
|TC08|`[100]`, loại 3|Loại khách hàng không hợp lệ|`-3`|
|TC09|`[]`, loại 1|Vòng lặp không chạy|`0`|

Bảng này minh họa cách chọn test có chủ đích, chưa phải bảng chứng minh đầy đủ bao phủ mọi đường đi độc lập.

## 6. Phân bổ thời gian cho đề 60 phút

Một cách phân bổ thực tế:

- 5 phút: Đọc đề, đánh dấu điều kiện và các lệnh `return`.
    
- 10 phút: Vẽ CFG, đếm nút điều kiện, tính V(G)V(G).
    
- 15 phút: Xác định đường đi cần kiểm thử và lập bảng nhánh.
    
- 20 phút: Chọn dữ liệu, tính kết quả mong đợi và viết test case.
    
- 10 phút: Rà soát các nhánh bị bỏ sót, kết quả tính toán và lỗi logic.
    

Nếu bài thi yêu cầu viết CFG và đường đi độc lập, hãy hoàn thành phần đó trước khi viết JUnit. Nếu đề chỉ yêu cầu thiết kế test case, tập trung vào điều kiện, giá trị biên và expected result sẽ tiết kiệm thời gian hơn.

Điều quan trọng nhất em cần luyện: Đừng nhìn code rồi cố nhớ phải viết bao nhiêu test. Hãy nhìn từng điều kiện và xác định nhánh còn thiếu. Khi mọi nhánh và đường đi yêu cầu đều được đánh dấu, em sẽ biết mình còn phải làm gì.

Nếu muốn luyện thêm, em có thể chọn một trong hai cách:

Mình có thể hướng dẫn em luyện theo quy trình làm bài thi, từ CFG đến test case, để áp dụng được cho những đề khác.




-----
## References