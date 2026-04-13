package ra.edu.ex05.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalStateException.class)
    public String handleIllegalStateException(IllegalStateException ex, Model model) {
        String errorMessage = ex.getMessage();

        // Kiểm tra xem lỗi có phải do vượt quá dung lượng không
        if (errorMessage != null && errorMessage.toLowerCase().contains("exceeds maximum")) {
            model.addAttribute("error", "Lỗi nghiêm trọng: File Banner tải lên có dung lượng vượt quá giới hạn 10MB của hệ thống.");
        } else {
            model.addAttribute("error", "Đã xảy ra lỗi trạng thái hệ thống: " + errorMessage);
        }

        return "combo-error"; // Trả về file giao diện hiển thị lỗi
    }
}