package Exercises.quanlydanhsach.repostory;

import Exercises.quanlydanhsach.entity.TextBook;

import java.util.ArrayList;
import java.util.List;

public class TextBookRepository implements ITextBookRepository{
    private final List<TextBook> textBooks = new ArrayList<>();

    @Override
    public List<TextBook> getAll() {
        return textBooks;
    }
    @Override
    public void add(TextBook textBook) {
        textBooks.add(textBook);
    }
    public TextBook findById(String id){
        for (TextBook textBook : textBooks) {
            if (textBook.getId().equalsIgnoreCase(id)) {
                return textBook;
            }
        }
        return null;
    }

    @Override
    public boolean removeById(String id) {
        TextBook textBook = findById(id);
        if (textBook != null) {
            textBooks.remove(textBook);
            return true;
        }
        return false;
    }
}
