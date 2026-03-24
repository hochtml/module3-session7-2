package ex7_2;

public class main {
    public static void main(String[] args) {
        Book mybook = new Book();
        // Thiet lap thuoc tinh
        mybook.setTitle("Java Programming");
        mybook.setAuthor("John Doe");
        // Thiết lập tính hợp lệ
        mybook.setPrice(29.99);
        // Hiển thị thông tin sách
        System.out.println("Tiêu đề :" +mybook.getTitle());
        System.out.println("Tác giả :" +mybook.getAuthor());
        System.out.println("Giá cả :" +mybook.getPrice());
        // Thử thay doi gia thành công
        mybook.setPrice(35.50);
        System.out.println("Giá mới : "+ mybook.getPrice());
        // Thử thay doi khong hợp lệ
        mybook.setPrice(-5.00);
        System.out.println("Giá mới : "+ mybook.getPrice());
    }
}
