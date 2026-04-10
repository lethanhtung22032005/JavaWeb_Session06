package mvc.session10.controller;

import mvc.session10.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {
    private static List<Book> bookList = new ArrayList<>();

    static {
        bookList.add(new Book(1,"Java1","LeThanhTung",15000));
        bookList.add(new Book(2,"Java2","TonyLe",20000));
        bookList.add(new Book(3,"Java3","LeTung",30000));
        bookList.add(new Book(4,"Java4","LeTony",40000));
    }

    @GetMapping
    public String getBooks(Model model) {
        model.addAttribute("books", bookList);
        model.addAttribute("pageTitle", "Danh sách sách");
        return "bookList";
    }

    @GetMapping("/{id}")
    public String viewDetails(@PathVariable int id, Model model) {
        Book book = bookList.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);
        model.addAttribute("book", book);
        model.addAttribute("pageTitle", "Chi tiết sách");
        return "book-details";
    }
}
