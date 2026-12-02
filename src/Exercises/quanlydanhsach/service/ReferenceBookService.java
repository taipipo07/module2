package Exercises.quanlydanhsach.service;

import Exercises.quanlydanhsach.entity.ReferenceBook;
import Exercises.quanlydanhsach.repostory.IReferenceBookRepository;

import java.util.List;

public class ReferenceBookService implements IReferenceBookService{
    private final IReferenceBookRepository referenceBookRepository;
    public ReferenceBookService (IReferenceBookRepository referenceBookRepository){
        this.referenceBookRepository = referenceBookRepository;
    }

    @Override
    public List<ReferenceBook> getAll() {
        return referenceBookRepository.getAll();
    }
    @Override
    public boolean add(ReferenceBook referenceBook) {
        if (referenceBook == null) {
            return false;
        }
        //Kiểm tra định dạng ID
        if (referenceBook.getId() == null || !referenceBook.getId().matches("^STK-\\d{3}$")) {
            return false;
        }
        if (referenceBook.getPrice() <= 0) {
            return false;
        }
        if (findById(referenceBook.getId()) != null) {
            return false;
        }

        referenceBookRepository.add(referenceBook);
        return true;
    }
    public ReferenceBook findById(String id){
        return referenceBookRepository.findById(id);
    }

    @Override
    public boolean removeById(String id) {
        return referenceBookRepository.removeById(id);
    }
}

