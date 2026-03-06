package org.example.hibernate.bookProject.modelDAO;
import org.example.hibernate.bookProject.model.Book;
import org.example.hibernate.bookProject.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class BookDAO {

    public void saveBook(Book book) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(book);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void updateBook(Book book) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(book);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void deleteBook(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Book book = session.find(Book.class, id);
            if (book != null) {
                session.remove(book);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public Book getBook(int id) {
        Transaction transaction = null;
        Book book = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            book = session.find(Book.class, id);
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
        return book;
    }

    public List<Book> getAllBooks() {
        Transaction transaction = null;
        List<Book> books = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            books = session.createQuery("from Book", Book.class).getResultList();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
        return books;
    }

    public List<Book> searchBooks(String title, String author, String yearStr,
                                  String genre, String pagesStr, String keyword) {
        Transaction transaction = null;
        List<Book> books = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            StringBuilder hql = new StringBuilder("FROM Book WHERE 1=1");

            if (title != null && !title.trim().isEmpty())
                hql.append(" AND LOWER(title) LIKE :title");
            if (author != null && !author.trim().isEmpty())
                hql.append(" AND LOWER(author) LIKE :author");
            if (yearStr != null && !yearStr.trim().isEmpty())
                hql.append(" AND year = :year");
            if (genre != null && !genre.trim().isEmpty())
                hql.append(" AND LOWER(genre) LIKE :genre");
            if (pagesStr != null && !pagesStr.trim().isEmpty())
                hql.append(" AND pages = :pages");
            if (keyword != null && !keyword.trim().isEmpty())
                hql.append(" AND LOWER(description) LIKE :keyword");

            Query<Book> query = session.createQuery(hql.toString(), Book.class);

            if (title != null && !title.trim().isEmpty())
                query.setParameter("title",   "%" + title.toLowerCase() + "%");
            if (author != null && !author.trim().isEmpty())
                query.setParameter("author",  "%" + author.toLowerCase() + "%");
            if (yearStr != null && !yearStr.trim().isEmpty())
                query.setParameter("year",    Integer.parseInt(yearStr.trim()));
            if (genre != null && !genre.trim().isEmpty())
                query.setParameter("genre",   "%" + genre.toLowerCase() + "%");
            if (pagesStr != null && !pagesStr.trim().isEmpty())
                query.setParameter("pages",   Integer.parseInt(pagesStr.trim()));
            if (keyword != null && !keyword.trim().isEmpty())
                query.setParameter("keyword", "%" + keyword.toLowerCase() + "%");

            books = query.getResultList();

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
        return books;
    }
}