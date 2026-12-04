package com.cg.frontend.service;

import com.cg.frontend.dto.StoreDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class StoreService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${backend.api.url:http://localhost:8085/api/stores}")
    private String backendUrl;

    public List<StoreDTO> getAllStores() {
        try {
            JsonNode root = restTemplate.getForObject(backendUrl, JsonNode.class);
            if (root != null && root.has("_embedded") && root.get("_embedded").has("stores")) {
                JsonNode storesNode = root.get("_embedded").get("stores");
                StoreDTO[] stores = objectMapper.treeToValue(storesNode, StoreDTO[].class);
                return Arrays.asList(stores);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Collections.emptyList();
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
}