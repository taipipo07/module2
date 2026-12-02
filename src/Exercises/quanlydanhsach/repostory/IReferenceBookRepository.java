package Exercises.quanlydanhsach.repostory;
import Exercises.quanlydanhsach.entity.ReferenceBook;
import java.util.List;

public interface IReferenceBookRepository {
    List<ReferenceBook> getAll();
    void add(ReferenceBook ReferenceBook);
    ReferenceBook findById(String id);
    boolean removeById(String id);
}
