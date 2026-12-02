package Exercises.quanlydanhsach.service;

import Exercises.quanlydanhsach.entity.TextBook;
import Exercises.quanlydanhsach.repostory.ITextBookRepository;

import java.util.List;

public class TextBookService implements ITextBookService{
    private final ITextBookRepository textBookRepository;
    public TextBookService (ITextBookRepository textBookRepository){
        this.textBookRepository = textBookRepository;
    }

    @Override
    public List<TextBook> getAll() {
        return textBookRepository.getAll();
    }
    @Override
    public boolean add(TextBook textBook) {
        if (textBook == null) {
            return false;
        }
        // Kiểm tra định dạng ID
        if (textBook.getId() == null || !textBook.getId().matches("^STK-\\d{3}$")) {
            return false;
        }
        if (textBook.getPrice() <= 0) {
            return false;
        }
        if (findById(textBook.getId()) != null) {
            return false;
        }

        textBookRepository.add(textBook);
        return true;
    }
    public TextBook findById(String id){
        return textBookRepository.findById(id);
    }

    @Override
    public boolean removeById(String id) {
        return textBookRepository.removeById(id);
    }
}

