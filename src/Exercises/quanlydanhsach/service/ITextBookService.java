package Exercises.quanlydanhsach.service;
import Exercises.quanlydanhsach.entity.TextBook;
import java.util.List;

public interface ITextBookService {
    List<TextBook> getAll();
    boolean add(TextBook TextBook);
    TextBook findById(String id);
    boolean removeById(String id);
}
