/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.student.projects5;

/**
 *
 * @author PC
 */
class Book {
    String title;
    String author;
    int pages;

    Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }
}

public class Projects5 {
    public static void main(String[] args) {

        Book book1 = new Book("Java Basics", "John", 100);
        Book book2 = new Book("Programming", "Mary", 150);

        book1.display();
        book2.display();
    }
}
