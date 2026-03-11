public class CommentController {

    public boolean saveComment(String comment, int rating) {

        if (comment == null) return false;

        if (comment.trim().length() < 3 || comment.trim().length() > 300)
            return false;

        if (rating < 1 || rating > 10)
            return false;

        if (comment.matches(".*[\"';.()%].*"))
            return false;

        return true;
    }
}