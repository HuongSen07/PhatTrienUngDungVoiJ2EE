package com.example.BT05_2280602731_NguyenThiHuongSen.entity;

public class CartItem {

    private Book book;
    private int quantity;

    public CartItem() {
    }

    public CartItem(Book book, int quantity) {
        this.book = book;
        this.quantity = quantity;
    }

    public Book getBook() {
        return book;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        if (book == null || book.getPrice() == null) {
            return 0;
        }
        return book.getPrice() * quantity;
    }
}