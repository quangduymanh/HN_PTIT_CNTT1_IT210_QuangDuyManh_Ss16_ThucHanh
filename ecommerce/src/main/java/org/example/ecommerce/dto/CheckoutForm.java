package org.example.ecommerce.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CheckoutForm {
    @NotBlank(message = "Họ tên bắt buộc")
    private String customerName;

    @Email(message = "Email không hợp lệ")
    @NotBlank
    private String email;

    @NotBlank(message = "Số điện thoại bắt buộc")
    private String phone;

    @NotBlank(message = "Địa chỉ bắt buộc")
    private String address;
}
