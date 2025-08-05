package com.example.identityservice.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonInclude(JsonInclude.Include.NON_NULL) //những field nào null không xuất hiện trong json
public class ApiResponse <T>{
    @Builder.Default
    int code= 200;
    String message;
    T result;
}
