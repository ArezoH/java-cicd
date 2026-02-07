package cat.xaviersastre.jwtserver.service;

import cat.xaviersastre.jwtserver.dto.NoteRequest;
import cat.xaviersastre.jwtserver.dto.NoteResponse;
import cat.xaviersastre.jwtserver.model.Note;
import cat.xaviersastre.jwtserver.model.User;
import cat.xaviersastre.jwtserver.model.enums.NoteCategory;
import cat.xaviersastre.jwtserver.repository.NoteRepository;
import cat.xaviersastre.jwtserver.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NoteService {

    private final NoteRepository noteRepository;
    private final UserRepository userRepository;

    /**
     * Get the currently authenticated user
     */
    private User getAuthenticatedUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    /**
     * Create a new note for the authenticated user
     */
    public NoteResponse createNote(NoteRequest request) {
        User user = getAuthenticatedUser();

        Note note = new Note();
        note.setTitle(request.getTitle());
        note.setContent(request.getContent());
        note.setCategory(request.getCategory());
        note.setFavorite(request.isFavorite());
        note.setColor(request.getColor());
        note.setUser(user);

        Note savedNote = noteRepository.save(note);
        return convertToNoteResponse(savedNote);
    }

    /**
     * Get all notes for the authenticated user
     */
    public List<NoteResponse> getAllNotes() {
        User user = getAuthenticatedUser();
        return noteRepository.findByUserOrderByCreatedAtDesc(user).stream()
                .map(this::convertToNoteResponse)
                .collect(Collectors.toList());
    }

    /**
     * Get a specific note by ID (only if owned by authenticated user)
     */
    public NoteResponse getNoteById(Long id) {
        User user = getAuthenticatedUser();
        Note note = noteRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Note not found or not owned by user"));
        return convertToNoteResponse(note);
    }

    /**
     * Update a note (only if owned by authenticated user)
     */
    public NoteResponse updateNote(Long id, NoteRequest request) {
        User user = getAuthenticatedUser();
        Note note = noteRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Note not found or not owned by user"));

        note.setTitle(request.getTitle());
        note.setContent(request.getContent());
        note.setCategory(request.getCategory());
        note.setFavorite(request.isFavorite());
        note.setColor(request.getColor());

        Note updatedNote = noteRepository.save(note);
        return convertToNoteResponse(updatedNote);
    }

    /**
     * Delete a note (only if owned by authenticated user)
     */
    public void deleteNote(Long id) {
        User user = getAuthenticatedUser();
        Note note = noteRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Note not found or not owned by user"));
        noteRepository.delete(note);
    }

    /**
     * Get all favorite notes for the authenticated user
     */
    public List<NoteResponse> getFavoriteNotes() {
        User user = getAuthenticatedUser();
        return noteRepository.findByUserAndFavoriteTrueOrderByCreatedAtDesc(user).stream()
                .map(this::convertToNoteResponse)
                .collect(Collectors.toList());
    }

    /**
     * Get all notes by category for the authenticated user
     */
    public List<NoteResponse> getNotesByCategory(NoteCategory category) {
        User user = getAuthenticatedUser();
        return noteRepository.findByUserAndCategoryOrderByCreatedAtDesc(user, category).stream()
                .map(this::convertToNoteResponse)
                .collect(Collectors.toList());
    }

    /**
     * Convert Note entity to NoteResponse DTO
     */
    private NoteResponse convertToNoteResponse(Note note) {
        return new NoteResponse(
                note.getId(),
                note.getTitle(),
                note.getContent(),
                note.getCategory(),
                note.isFavorite(),
                note.getColor(),
                note.getCreatedAt(),
                note.getUpdatedAt()
        );
    }
}