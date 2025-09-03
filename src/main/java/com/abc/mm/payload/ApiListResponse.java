package com.abc.mm.payload;

import java.util.List;

public record ApiListResponse<T>(
        List<T> content,
        int pageNo,
        int pageSize,
        long totalElement,
        int totalPages,
        boolean last
) {
}
