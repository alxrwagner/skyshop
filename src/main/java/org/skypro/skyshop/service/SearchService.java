package org.skypro.skyshop.service;

import org.skypro.skyshop.model.SearchResult;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SearchService {
    private final StorageService storageService;

    public SearchService(StorageService storageService) {
        this.storageService = storageService;
    }

    public List<SearchResult> search(String query){
        return storageService.getAll().values().stream()
                .filter(o -> o.getSearchTerm().toLowerCase().contains(query.toLowerCase()))
                .map(searchable -> new SearchResult(searchable.getId().toString(), searchable.getTitle(), searchable.getTypeContent()))
                .collect(Collectors.toCollection(ArrayList::new));
    }
}
