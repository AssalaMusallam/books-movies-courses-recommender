package Utils;

import items.Book;
import items.Course;
import items.Movie;
import items.User;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CSVReader {
    private List<Book> books = new ArrayList<>();
    private List<Movie> movies = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private List<User> users = new ArrayList<>();

    public List<Book> getBooks() {
        return books;
    }
    public List<Movie> getMovies() {
        return movies;
    }
    public List<Course> getCourses() {
        return courses;
    }
    public List<User> getUsers() {
        return users;
    }


    public List<Book> readBooks(String path) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            return br.lines().map(line -> {
                String[] s = line.split(",");
                return new Book(s[0], s[1], Double.parseDouble(s[2]), s[3], s[4], s[5]);}).collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }
    public List<Movie> readMovies(String path) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            return br.lines().map(line -> {
                String[] s = line.split(",");
                return new Movie(s[0], s[1], Double.parseDouble(s[2]), s[3], s[4], s[5], Integer.parseInt(s[6]), s[7]);}).collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }
    public List<Course> readCourses(String path) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            return br.lines().map(line -> {
                String[] s = line.split(",");
                return new Course(s[0], s[1], Double.parseDouble(s[2]), s[3], s[4], s[5]);}).collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    public List<User> readUsers(String path) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            return br.lines().map(line -> {
                String[] s = line.split(",");
                List<String> genres = Arrays.asList(s[2].split(";"));
                return new User(s[0], s[1], genres, Double.parseDouble(s[3]), s[4], s[5], s[6], s[7]);}).collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }
    public void readAll(String booksPath, String moviesPath, String coursesPath, String usersPath) throws InterruptedException {

        Thread t1 = new Thread(() -> books = readBooks(booksPath));
        Thread t2 = new Thread(() -> movies = readMovies(moviesPath));
        Thread t3 = new Thread(() -> courses = readCourses(coursesPath));
        Thread t4 = new Thread(() -> users = readUsers(usersPath));

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();
    }


}
