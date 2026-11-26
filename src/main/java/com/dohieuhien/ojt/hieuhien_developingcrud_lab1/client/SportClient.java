package com.dohieuhien.ojt.hieuhien_developingcrud_lab1.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import tools.jackson.databind.JsonNode;

import java.util.List;
import java.util.Map;

@FeignClient(name = "sport", url = "${sport.base-url}")
public interface SportClient {

        @PostMapping("/hien/sport/leagues/import")
        Map<String, Object> importLeagues();

        @PostMapping("/hien/sport/matches/import")
        Map<String, Object> importMatches(@RequestParam("leagueShortcut") String leagueShortcut,
                               @RequestParam("leagueSeason") String leagueSeason);


        @PostMapping("/hien/sport/elasticsearch/leagues/import")
        Map<String, Object> importLeagueToElasticsearch();

        @PostMapping("/hien/sport/elasticsearch/matches/import")
        Map<String, Object> importMatchesToElasticsearch();

        @GetMapping("/hien/sport/elasticsearch/options")
        List<Map<String, Object>> leagueOptions();

        @GetMapping("/hien/sport/leagues")
        Map<String, Object> leagues(@RequestParam(value = "keyword", required = false) String key,
                                    @RequestParam("page") int page,
                                    @RequestParam("size") int size);

        @GetMapping("/hien/sport/matches")
        Map<String, Object> matches(@RequestParam(value = "leagueShortcut", required = false) String leagueShortcut,
                         @RequestParam(value = "leagueSeason", required = false) String leagueSeason,
                         @RequestParam(value = "keyword", required = false) String key,
                         @RequestParam("page") int page, @RequestParam("size") int size);

        @GetMapping("/hien/sport/matches/export")
        ResponseEntity<byte[]> exportMatches(
                @RequestParam(value = "leagueShortcut", required = false) String leagueShortcut,
                @RequestParam(value = "leagueSeason", required = false) String leagueSeason,
                @RequestParam(value = "keyword", required = false) String key);

        @GetMapping("/hien/sport/leagues/export")
        ResponseEntity<byte[]> exportLeagues(@RequestParam(value = "keyword", required = false) String key);
    }

