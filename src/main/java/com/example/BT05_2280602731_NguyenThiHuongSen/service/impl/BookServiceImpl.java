package com.example.BT05_2280602731_NguyenThiHuongSen.service.impl;

import com.example.BT05_2280602731_NguyenThiHuongSen.entity.Book;
import com.example.BT05_2280602731_NguyenThiHuongSen.repository.BookRepository;
import com.example.BT05_2280602731_NguyenThiHuongSen.service.BookService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository repo;

    public BookServiceImpl(BookRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Book> findAll() {
        return repo.findAll();
    }

    @Override
    public Book findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Book save(Book book) {
        return repo.save(book);
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}