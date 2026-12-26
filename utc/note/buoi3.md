---
aliases:
created: 202608280947
modified: 202608281102
tags:
---

#### các bước kiểm thử dựa trên luồng điều khiển
- B1: vẽ đồ thị luồng điều khiển nhị phân
- B2: xác định độ phức tạp của đồ thị
	```
	C = P + 1 (P là số nút quyết định)
	```

- B3: xác định đường thi hành độc lập tuyến tính thông qua đồ thị
- B4: Với mỗi đường thi hành được tìm thấy ở B3 -> Xác định 1 ca kiểm thử tương ứng
- B5: Thực hiện kiểm thử vào báo cáo



#### kiểm thử vòng lặp đơn (7 ca kiểm thử)
```
1. Lặp 0 lần
2. Lặp 1 lần
3. Lặp 2 lần
4. Lặp k lần  (2 < k < n-1) với n là số lần lặp tối đa
5. Lặp n-1 lần
6. Lặp n lần
7. Lặp n+1 lần
```

>[!note] chú ý
>- Trong trường hợp 0 xác định được số lần lặp tối đa (n) thì chỉ cần thực hiện 4 ca kiểm thử đầu tiên
>- Nếu 0 có lần lặp n + 1 => thực hiện 6 ca kiểm thử đầu tiên






-----
## References