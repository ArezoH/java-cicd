package cat.xaviersastre.jwtserver.dto;

import cat.xaviersastre.jwtserver.model.enums.NoteCategory;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NoteResponse {

    private Long id;
    private String title;
    private String content;
    private NoteCategory category;
    private boolean favorite;
    private String color;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public NoteResponse(Long id, String title, String content, NoteCategory category,
                        boolean favorite, String color, LocalDateTime createdAt,
                        LocalDateTime updatedAt) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.category = category;
        this.favorite = favorite;
        this.color = color;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}