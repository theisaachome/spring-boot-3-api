package com.abc.mm.payload;

import java.time.LocalDateTime;

public record ApiResponse<T>(
        String status,
        LocalDateTime timeStamp,
        T data
) {
}
