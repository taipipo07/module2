package Exercises.quanlydanhsach.service;
import Exercises.quanlydanhsach.entity.ReferenceBook;
import java.util.List;

public interface IReferenceBookService {
    List<ReferenceBook> getAll();
    boolean add(ReferenceBook ReferenceBook);
    ReferenceBook findById(String id);
    boolean removeById(String id);
}
