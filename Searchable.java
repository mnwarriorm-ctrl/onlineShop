package onlineshop;

import java.util.List;

/**
 * Searchable Interface - Хайлтын интерфэйс
 */
public interface Searchable<T> {
    /**
     * Нэрээр хайх
     * @param name Хайх нэр
     * @return Олдсон объект
     */
    T searchByName(String name);

    /**
     * Бүгдийг авах
     * @return Бүх жагсаалт
     */
    List<T> getAll();
}
