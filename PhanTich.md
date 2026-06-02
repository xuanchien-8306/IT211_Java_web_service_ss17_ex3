# PHẦN 1 - PHÂN TÍCH LOGIC

## Nên sử dụng @Secured hay @PreAuthorize?

Trong yêu cầu:

> "Chỉ người tạo ra một tác vụ mới được phép xóa tác vụ đó"

cần ưu tiên sử dụng **@PreAuthorize**.

### Sự khác biệt giữa @Secured và @PreAuthorize

#### @Secured

`@Secured` chỉ hỗ trợ kiểm tra vai trò (Role) hoặc quyền (Authority).

Ví dụ:

```java
@Secured("ROLE_PO")
public void createProject() {
}
```

Hoặc:

```java
@Secured({"ROLE_DEV","ROLE_QA"})
public void updateTask() {
}
```

Nó chỉ kiểm tra người dùng có role phù hợp hay không, không thể kiểm tra dữ liệu đầu vào của phương thức hoặc gọi các phương thức nghiệp vụ để xác minh quyền sở hữu tài nguyên.

---

#### @PreAuthorize

`@PreAuthorize` sử dụng biểu thức SpEL (Spring Expression Language).

Ví dụ:

```java
@PreAuthorize("hasRole('PO')")
```

Hoặc:

```java
@PreAuthorize("#username == authentication.name")
```

Hoặc:

```java
@PreAuthorize("@taskService.isTaskOwner(#taskId, authentication.name)")
```

`@PreAuthorize` có thể:

* Kiểm tra role.
* Truy cập tham số phương thức.
* Truy cập thông tin người dùng đăng nhập.
* Gọi phương thức của Bean trong Spring.
* Kết hợp nhiều điều kiện logic phức tạp.

---

## Lý do lựa chọn @PreAuthorize

Yêu cầu:

> Chỉ người tạo task hoặc Product Owner mới được xóa task.

Đây là điều kiện phụ thuộc vào dữ liệu thực tế trong hệ thống:

* Ai là người tạo task.
* Người hiện tại đang đăng nhập là ai.
* Người đó có phải Product Owner hay không.

Ví dụ:

```java
@PreAuthorize(
    "hasRole('PO') or @taskService.isTaskOwner(#taskId, authentication.name)"
)
```

Trong trường hợp này Spring phải gọi đến `taskService` để kiểm tra quyền sở hữu task dựa trên dữ liệu trong cơ sở dữ liệu.

`@Secured` không thể thực hiện được yêu cầu này vì nó chỉ kiểm tra role đơn thuần.

Do đó, **@PreAuthorize là lựa chọn phù hợp và linh hoạt hơn để triển khai phân quyền ở mức phương thức (Method Level Security)**.
