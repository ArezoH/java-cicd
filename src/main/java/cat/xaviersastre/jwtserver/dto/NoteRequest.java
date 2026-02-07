package cat.xaviersastre.jwtserver.dto;

import cat.xaviersastre.jwtserver.model.enums.NoteCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class NoteRequest {

    @NotBlank(message = "Title is required")
    @Size(min = 1, max = 100, message = "Title must be between 1 and 100 characters")
    private String title;

    @Size(max = 10000, message = "Content must be at most 10000 characters")
    private String content;

    @NotNull(message = "Category is required")
    private NoteCategory category;

    private boolean favorite = false;

    @Size(max = 20, message = "Color must be at most 20 characters")
    private String color;
}