//public class ss01_bai1 {
//    private PaymentGateway gateway;
//
//    public RechargeService() {
//        // Lỗi: Tự khởi tạo thủ công (Hard-code dependency)
//        this.gateway = new InternalPaymentGateway();
//    }
//
//    public void processRecharge(String username, double amount) {
//        gateway.pay(amount);
//        System.out.println("Nạp " + amount + " cho " + username);
//    }
//}


// - Đoạn code sai nằm ở việc khởi tạo dependency bằng new InternalPaymentGateway() trong constructor
// - Cách viết này:
// + Vi phạm nguyên lý IoC (class tự kiểm soát dependency)
// + Gây tight coupling
// + Làm mất tính linh hoạt và khả năng mở rộng
// + Không thể thay đổi implementation mà không sửa code
// + Không tận dụng được Dependency Injection