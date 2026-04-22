package btvn.ss13.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "medicines")
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor

public class Medicine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String unit;

}
/*
1. Vì sao Hibernate cần @Id?
Trong mô hình ORM (Object-Relational Mapping), Hibernate phải có một cơ chế để gắn duy nhất một đối tượng Java với một dòng dữ liệu cụ thể trong cơ sở dữ liệu.
Annotation @Id được dùng để xác định trường đó là khóa chính (Primary Key).
Quản lý trạng thái: Hibernate dựa vào ID này để theo dõi thực thể trong Persistence Context, chẳng hạn kiểm tra đối tượng đã tồn tại hay chưa, rồi quyết định cập nhật hoặc thêm mới.
Truy vấn: Nhờ ID này, các hàm như findById() hoặc deleteById() mới hoạt động đúng.
2. Làm sao đặt tên bảng khác với tên Class?
Theo mặc định, Hibernate sẽ lấy tên Class làm tên bảng. Nếu muốn đổi tên, ta dùng annotation @Table cùng thuộc tính name.
 */