package org.thou.bookstore.resource;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import org.thou.bookstore.model.Book;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

@Path("/books")
public class BookResource {
    @Context UriInfo ui;  //obj goi den 1 phan cua tomcat de xin url ma tomcat dang quan ly

    @GET
    @Produces(MediaType.APPLICATION_JSON)
//    public String sayHi(){
//        return "Em xinh Sophia say hi!!";
//    }
    public List<Book> getAll() {
        List<Book> books = new ArrayList<Book>();
        books.add(new Book("2425402340697", "Đời Ngắn Đừng Ngủ Dài", "Robin Sharma", 2, 2014));
        books.add(new Book("8788427845641", "Đừng Chạy Theo Số Đông","Kiên Trần",1,2020));

        return books;
    }

    @GET
    @Path("/one")
    @Produces(MediaType.APPLICATION_JSON)
    public Book getBook(){
        return new Book("2425402340697", "Đời Ngắn Đừng Ngủ Dài", "Robin Sharma", 2, 2014);
    }

//    @GET
//    @Path("{isbn}")
//    @Produces(MediaType.APPLICATION_JSON)
//    public Book getBy(@PathParam("isbn") String isbn){
//        return new Book(isbn, "Làm đĩ", "Vũ Trọng Phụng", 2, 2014);
//    }

    @GET
    @Path("{isbn}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getBy(@PathParam("isbn") String isbn){
        Book book = new Book(isbn, "Làm đĩ", "Vũ Trọng Phụng", 2, 2014);
        Response msg = Response.ok().entity(book).build();

        return msg;  //chủ động đóng gói 1 http response msg tra ve
    }


    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response create(Book book) throws URISyntaxException {
        //todo:goi dao de insert cuon sach

        System.out.println("Create: " + book);

        //return duong dan tro den cuon sach vua tao
        URI url = new URI(ui.getBaseUri() + "books" + book.getIsbn());

        Response msg = Response.created(url).build();
        return msg;
    }
}
