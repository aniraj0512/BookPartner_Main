package com.cg.frontend.service;

import com.cg.frontend.dto.StoreDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class StoreService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${backend.api.url:http://localhost:8080/api/stores}")
    private String backendUrl;

    public List<StoreDTO> getAllStores() {
        StoreDTO[] stores = restTemplate.getForObject(backendUrl, StoreDTO[].class);
        return stores != null ? Arrays.asList(stores) : Collections.emptyList();
    }

    public StoreDTO getStoreById(String id) {
        return restTemplate.getForObject(backendUrl + "/" + id, StoreDTO.class);
    }

    public void createStore(StoreDTO store) {
        restTemplate.postForObject(backendUrl, store, StoreDTO.class);
    }

    public void updateStore(String id, StoreDTO store) {
        restTemplate.put(backendUrl + "/" + id, store);
    }

    public void deleteStore(String id) {
        restTemplate.delete(backendUrl + "/" + id);
    }
}