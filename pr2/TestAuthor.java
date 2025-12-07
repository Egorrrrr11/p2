package ru.mirea.egor.pr2;

public class TestAuthor {
    public static void main (String[] args){
        Author author1 = new Author("Марк Аврелий", "avreliy161@yandex.ru", 'M');
        System.out.println(author1);

        Author author2 = new Author("Вадим Зеланд", "zeland55@gmail.com", 'M');
        System.out.println(author2);

        Author author3 = new Author("Софья Ковалевская", "kovalsofa@yahoo.com", 'F');
        System.out.println(author3);

        Author author4 = new Author("Неизвестный", "unknown@somewhere.com", 'U');
        System.out.println(author4);
    }
}