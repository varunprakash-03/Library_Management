package com.Library_Management.Model;

public abstract class LibraryModel {
    private int id;
    private String name;
    private String author;
    private boolean isIssued;

    public abstract void displaydetails();

    public int getId() {
        return id;
    }

    public void setId(int id) {
       this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public void setIssued(boolean issued) {
        this.isIssued = issued;
    }

    public static class Ebook extends LibraryModel{
        private double fileSize;
        private String format;

        public Ebook (int id,String title,String author,double size,String format){
            setId(id);
            setName(title);
            setAuthor(author);
            this.fileSize=size;
            this.format=format;
        }

        @Override
        public void displaydetails()
        {
            System.out.println("Ebook:"+getName()+"By"+getAuthor()+"Size:"+fileSize+"Format "+format);
        }
    }

    public static class PrintedBook extends LibraryModel{
        private int pages;
        private int copiesavailable;

        public PrintedBook(int id,String title,String author,int pages,int copies){
            setId(id);
            setName(title);
            setAuthor(author);
            this.pages=pages;
            this.copiesavailable=copies;
        }

        @Override
        public void displaydetails()
        {
            System.out.println("Printedbook:"+getName()+"By"+getAuthor()+"No Of Pages:"+pages+"Copies Available "+copiesavailable);
        }
    }

    public class User{
        private String userId;
        private String User;

    }
}
