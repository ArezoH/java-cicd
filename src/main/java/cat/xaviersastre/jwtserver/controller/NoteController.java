package cat.xaviersastre.jwtserver.controller;

import cat.xaviersastre.jwtserver.dto.MessageResponse;
import cat.xaviersastre.jwtserver.dto.NoteRequest;
import cat.xaviersastre.jwtserver.dto.NoteResponse;
import cat.xaviersastre.jwtserver.model.enums.NoteCategory;
import cat.xaviersastre.jwtserver.service.NoteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
@Tag(name = "Notes", description = "Endpoints for note management. All endpoints require JWT authentication.")
public class NoteController {

    private final NoteService noteService;

    @Operation(summary = "Create a new note", description = "Create a new note for the authenticated user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Note created successfully",
                    content = @Content(schema = @Schema(implementation = NoteResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data",
                    content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized - JWT token required",
                    content = @Content)
    })
    @PostMapping
    public ResponseEntity<NoteResponse> createNote(@Valid @RequestBody NoteRequest request) {
        try {
            NoteResponse note = noteService.createNote(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(note);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Get all notes", description = "Retrieve all notes for the authenticated user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Notes retrieved successfully",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = NoteResponse.class)))),
            @ApiResponse(responseCode = "401", description = "Unauthorized - JWT token required",
                    content = @Content)
    })
    @GetMapping
    public ResponseEntity<List<NoteResponse>> getAllNotes() {
        List<NoteResponse> notes = noteService.getAllNotes();
        return ResponseEntity.ok(notes);
    }

    @Operation(summary = "Get note by ID", description = "Retrieve a specific note by its ID (must be owned by authenticated user)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Note found",
                    content = @Content(schema = @Schema(implementation = NoteResponse.class))),
            @ApiResponse(responseCode = "404", description = "Note not found or not owned by user",
                    content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized - JWT token required",
                    content = @Content)
    })
    @GetMapping("/{id}")
    public ResponseEntity<NoteResponse> getNoteById(@PathVariable Long id) {
        try {
            NoteResponse note = noteService.getNoteById(id);
            return ResponseEntity.ok(note);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Update a note", description = "Update an existing note (must be owned by authenticated user)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Note updated successfully",
                    content = @Content(schema = @Schema(implementation = NoteResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "Note not found or not owned by user",
                    content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized - JWT token required",
                    content = @Content)
    })
    @PutMapping("/{id}")
    public ResponseEntity<NoteResponse> updateNote(
            @PathVariable Long id,
            @Valid @RequestBody NoteRequest request) {
        try {
            NoteResponse note = noteService.updateNote(id, request);
            return ResponseEntity.ok(note);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Delete a note", description = "Delete a note (must be owned by authenticated user)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Note deleted successfully",
                    content = @Content(schema = @Schema(implementation = MessageResponse.class))),
            @ApiResponse(responseCode = "404", description = "Note not found or not owned by user",
                    content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized - JWT token required",
                    content = @Content)
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResponse> deleteNote(@PathVariable Long id) {
        try {
            noteService.deleteNote(id);
            return ResponseEntity.ok(new MessageResponse("Note deleted successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Get favorite notes", description = "Retrieve all notes marked as favorite for the authenticated user")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Favorite notes retrieved successfully",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = NoteResponse.class)))),
            @ApiResponse(responseCode = "401", description = "Unauthorized - JWT token required",
                    content = @Content)
    })
    @GetMapping("/favorites")
    public ResponseEntity<List<NoteResponse>> getFavoriteNotes() {
        List<NoteResponse> notes = noteService.getFavoriteNotes();
        return ResponseEntity.ok(notes);
    }

    @Operation(summary = "Get notes by category", description = "Filter notes by category (PERSONAL, WORK, STUDY, OTHER)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Notes retrieved successfully",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = NoteResponse.class)))),
            @ApiResponse(responseCode = "400", description = "Invalid category",
                    content = @Content),
            @ApiResponse(responseCode = "401", description = "Unauthorized - JWT token required",
                    content = @Content)
    })
    @GetMapping("/category/{category}")
    public ResponseEntity<List<NoteResponse>> getNotesByCategory(@PathVariable NoteCategory category) {
        try {
            List<NoteResponse> notes = noteService.getNotesByCategory(category);
            return ResponseEntity.ok(notes);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}