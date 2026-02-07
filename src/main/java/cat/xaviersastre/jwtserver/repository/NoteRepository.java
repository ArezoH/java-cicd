package cat.xaviersastre.jwtserver.repository;

import cat.xaviersastre.jwtserver.model.Note;
import cat.xaviersastre.jwtserver.model.User;
import cat.xaviersastre.jwtserver.model.enums.NoteCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {

    List<Note> findByUserOrderByCreatedAtDesc(User user);

    Optional<Note> findByIdAndUser(Long id, User user);

    List<Note> findByUserAndFavoriteTrueOrderByCreatedAtDesc(User user);

    List<Note> findByUserAndCategoryOrderByCreatedAtDesc(User user, NoteCategory category);
}