package org.example.projectm5.model.entity;

public enum OrderStatus {
    WAITING,    // Đơn hàng mới chờ xác nhận
    CONFIRM,    // Đã xác nhận
    DELIVERY,   // Đang giao hàng
    SUCCESS,    // Đã giao hàng
    CANCEL,     // Đã hủy đơn
    DENIED      // Bị từ chối
}
