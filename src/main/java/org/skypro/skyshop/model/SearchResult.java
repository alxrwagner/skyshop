package org.skypro.skyshop.model;

import org.skypro.skyshop.model.search.Searchable;

public class SearchResult {
    private final String id;
    private final String title;
    private final String contentType;

    public SearchResult(String id, String name, String contentType) {
        this.id = id;
        this.title = name;
        this.contentType = contentType;
    }

    public SearchResult fromSearchable(Searchable obj){
        return new SearchResult(obj.getId().toString(), obj.getTitle(), obj.getTypeContent());
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContentType() {
        return contentType;
    }
}
