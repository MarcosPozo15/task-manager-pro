package com.taskmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryDTO {

    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 1, max = 50)
    private String name;

    @Size(max = 200)
    private String description;

    private int taskCount;
}
