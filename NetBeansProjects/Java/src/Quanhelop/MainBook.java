/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Quanhelop;

/**
 *
 * @author Admin
 */
public class MainBook {
    public static void main(String[] args) {
        Author author1 = new Author("Nguyen", "ntn@gmail.com");
        Author author2 = new Author("Nguyenkd", "ntkègrn@gmail.com");
        Author[] authorsList = {author1, author2};
        
        Book book1 = new Book("Lập trình", authorsList, 1235.6);
        
        System.out.println("Tên tác giả: " + book1.getAuthorNames());
    }
}
