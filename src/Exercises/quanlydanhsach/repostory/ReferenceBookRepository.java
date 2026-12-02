package Exercises.quanlydanhsach.repostory;

import Exercises.quanlydanhsach.entity.ReferenceBook;

import java.util.ArrayList;
import java.util.List;

public class ReferenceBookRepository implements IReferenceBookRepository{
    private final List<ReferenceBook> referenceBooks = new ArrayList<>();

    @Override
    public List<ReferenceBook> getAll() {
        return referenceBooks;
    }
    @Override
    public void add(ReferenceBook referenceBook) {
        referenceBooks.add(referenceBook);
    }
    public ReferenceBook findById(String id){
        for (ReferenceBook referenceBook : referenceBooks) {
            if (referenceBook.getId().equalsIgnoreCase(id)) {
                return referenceBook;
            }
        }
        return null;
    }

    @Override
    public boolean removeById(String id) {
        ReferenceBook referenceBook = findById(id);
        if (referenceBook != null) {
            referenceBooks.remove(referenceBook);
            return true;
        }
        return false;
    }
}
