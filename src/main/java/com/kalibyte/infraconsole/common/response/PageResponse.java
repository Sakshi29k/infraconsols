package com.kalibyte.infraconsole.common.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PageResponse<T> {

    private List<T> content;
    private int pageNumber;
    private int pageSize;
    private long totalElements;
    private int totalPages;
    private boolean last;
    private boolean first;
    private boolean empty;

    /**
     * Build from Spring Page with same type
     * @param page Spring Data Page
     * @return PageResponse
     */
    public static <T> PageResponse<T> from(Page<T> page) {
        return PageResponse.<T>builder()
                .content(page.getContent())
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .first(page.isFirst())
                .empty(page.isEmpty())
                .build();
    }

    /**
     * Build from Spring Page with type conversion (Entity → DTO)
     * @param page Spring Data Page
     * @param mapper Function to convert entity to DTO
     * @return PageResponse
     */
    public static <T, R> PageResponse<R> from(Page<T> page, Function<T, R> mapper) {
        List<R> content = page.getContent().stream()
                .map(mapper)
                .collect(Collectors.toList());

        return PageResponse.<R>builder()
                .content(content)
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .first(page.isFirst())
                .empty(page.isEmpty())
                .build();
    }

    /**
     * Alias for from() method - Build from Spring Page with same type
     * @param page Spring Data Page
     * @return PageResponse
     */
    public static <T> PageResponse<T> of(Page<T> page) {
        return from(page);
    }

    /**
     * Alias for from() method - Build from Spring Page with type conversion
     * @param page Spring Data Page
     * @param mapper Function to convert entity to DTO
     * @return PageResponse
     */
    public static <T, R> PageResponse<R> of(Page<T> page, Function<T, R> mapper) {
        return from(page, mapper);
    }
}