package org.skypro.skyshop.model.search;

import java.util.UUID;

public interface Searchable {
    public String getSearchTerm();
    public String getTypeContent();
    public String getTitle();

    default String getStringRepresentation() {
        return getTitle() + " - " + getTypeContent();
    }
    UUID getId();
}

