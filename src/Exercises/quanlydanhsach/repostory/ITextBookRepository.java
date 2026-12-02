package Exercises.quanlydanhsach.repostory;
import Exercises.quanlydanhsach.entity.TextBook;
import java.util.List;

public interface ITextBookRepository {
    List<TextBook> getAll();
    void add(TextBook TextBook);
    TextBook findById(String id);
    boolean removeById(String id);
}
