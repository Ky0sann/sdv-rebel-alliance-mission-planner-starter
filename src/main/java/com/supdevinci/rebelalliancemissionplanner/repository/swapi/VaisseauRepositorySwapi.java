package com.supdevinci.rebelalliancemissionplanner.repository.swapi;

import com.supdevinci.rebelalliancemissionplanner.DTO.swapi.PageVaisseauSwapiDTO;
import com.supdevinci.rebelalliancemissionplanner.DTO.swapi.VaisseauSwapiDTO;
import com.supdevinci.rebelalliancemissionplanner.exception.SwapiTimeoutException;
import com.supdevinci.rebelalliancemissionplanner.exception.SwapiUnavailableException;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import com.supdevinci.rebelalliancemissionplanner.repository.VaisseauRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.net.SocketTimeoutException;
import java.net.http.HttpTimeoutException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@ConditionalOnProperty(name = "vaisseaux.source", havingValue = "swapi")
public class VaisseauRepositorySwapi implements VaisseauRepository {
    private final RestClient client;

    public VaisseauRepositorySwapi(RestClient.Builder builder, @Value("${swapi.base-url}") String baseUrl) {
        this.client = builder.baseUrl(baseUrl).build();
    }

    @Override
    public List<Vaisseau> findAll() {
        try {
            PageVaisseauSwapiDTO page = client.get()
                    .uri("/starships/")
                    .retrieve()
                    .body(PageVaisseauSwapiDTO.class);

            if (page == null || page.results() == null) {
                throw new RestClientException("La réponse SWAPI ne contient pas de catalogue");
            }

            List<Vaisseau> vaisseaux = new ArrayList<>();
            for (VaisseauSwapiDTO dto : page.results()) {
                convertir(dto).ifPresent(vaisseaux::add);
            }
            return vaisseaux;

        } catch (RestClientException e) {
            for (Throwable cause = e; cause != null; cause = cause.getCause()) {
                if (cause instanceof SocketTimeoutException
                        || cause instanceof HttpTimeoutException) {
                    throw new SwapiTimeoutException(e);
                }
            }
            throw new SwapiUnavailableException(e);
        }
    }

    @Override
    public Optional<Vaisseau> findById(int id) {
        return findAll().stream()
                .filter(vaisseau -> vaisseau.id() == id)
                .findFirst();
    }

    private Optional<Vaisseau> convertir(VaisseauSwapiDTO dto) {
        if (dto == null || dto.passengers() == null || dto.pilots() == null) {
            return Optional.empty();
        }

        try {
            int id = extraireId(dto.url());
            int capacite = Integer.parseInt(dto.passengers().trim());

            List<Integer> pilotes = dto.pilots().stream()
                    .map(this::extraireId)
                    .toList();

            Optional<List<Integer>> personnagesRequis = pilotes.isEmpty()
                    ? Optional.empty()
                    : Optional.of(pilotes);

            return Optional.of(new Vaisseau(id, dto.name(), capacite, personnagesRequis));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    private int extraireId(String url) {
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("URL de ressource absente");
        }

        String[] segments = url.split("/");
        if (segments.length == 0) {
            throw new IllegalArgumentException("Identifiant absent de l’URL");
        }
        return Integer.parseInt(segments[segments.length - 1]);
    }

}
