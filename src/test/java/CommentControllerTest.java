import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CommentControllerTest {

    CommentController controller = new CommentController();

    @Test
    void validComment() {
        assertTrue(controller.saveComment("Nice product", 5));
    }

    @Test
    void tooShortComment() {
        assertFalse(controller.saveComment("Hi", 5));
    }

    @Test
    void tooLongComment() {
        String longText = "a".repeat(301);
        assertFalse(controller.saveComment(longText, 5));
    }

    @Test
    void invalidRatingLow() {
        assertFalse(controller.saveComment("Good", 0));
    }

    @Test
    void invalidRatingHigh() {
        assertFalse(controller.saveComment("Good", 11));
    }

    @Test
    void forbiddenCharacters() {
        assertFalse(controller.saveComment("Bad%", 5));
    }

    @Test
    void nullComment() {
        assertFalse(controller.saveComment(null, 5));
    }
    
    @Test
    void emojiOnlyComment() {
        assertTrue(controller.saveComment("😀😀😀😀", 5));
    }

    @Test
    void unicodeCharactersComment() {
        assertTrue(controller.saveComment("Привет мир", 5));
    }

    @Test
    void spacesOnlyComment() {
        assertFalse(controller.saveComment("   ", 5));
    }

    @Test
    void minimumBoundaryValid() {
        assertTrue(controller.saveComment("abc", 1));
    }

    @Test
    void maximumBoundaryValid() {
        String text = "a".repeat(300);
        assertTrue(controller.saveComment(text, 10));
    }

    @Test
    void forbiddenCharacterQuote() {
        assertFalse(controller.saveComment("bad\"", 5));
    }
}