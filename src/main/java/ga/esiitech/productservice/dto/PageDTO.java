package ga.esiitech.productservice.dto;

import org.springframework.data.domain.Page;

import java.util.List;

public class PageDTO <T>{

    private int number;             // numéro de la page (commence à 0)
    private int size;               // nombre d'éléments demandés par page
    private int totalPages;          // nombre d'éléments réellement dans cette page
    private boolean first;          // true si c'est la première page
    private int numberOfElements;   // nombre d'éléments réellement dans cette page
    private long totalElements;     // nombre total d'éléments, toutes pages confondues
    private boolean last;           // true si c'est la dernière page
    private List<T> content;        // les éléments de la page

    public PageDTO(Page<?> page, List<T> content) {
        this.number = page.getNumber();
        this.size = page.getSize();
        this.numberOfElements = page.getNumberOfElements();
        this.totalElements = page.getTotalElements();
        this.totalPages = page.getTotalPages();
        this.first = page.isFirst();
        this.last = page.isLast();
        this.content = content;
    }

    // Les getters sont indispensables : Jackson les utilise pour fabriquer le JSON.
    public int getNumber() {
        return number;
    }
    public int getSize() {
        return size;
    }
    public int getNumberOfElements() {
        return numberOfElements;
    }
    public long getTotalElements() {
        return totalElements;
    }
    public int getTotalPages() {
        return totalPages;
    }
    public boolean isFirst() {
        return first;
    }
    public boolean isLast() {
        return last;
    }
    public List<T> getContent() {
        return content;
    }

}

