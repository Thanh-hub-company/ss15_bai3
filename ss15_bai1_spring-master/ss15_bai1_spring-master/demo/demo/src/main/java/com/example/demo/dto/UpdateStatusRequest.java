package com.example.demo.dto;

import com.example.demo.entity.OrderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateStatusRequest {

    @NotNull(message = "Trạng thái không được để trống")
    private OrderStatus status;
}