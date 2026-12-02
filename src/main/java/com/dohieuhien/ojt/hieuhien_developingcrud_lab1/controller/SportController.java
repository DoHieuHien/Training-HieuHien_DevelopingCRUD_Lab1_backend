package com.dohieuhien.ojt.hieuhien_developingcrud_lab1.controller;

import com.dohieuhien.ojt.hieuhien_developingcrud_lab1.client.SportClient;
import com.dohieuhien.ojt.hieuhien_developingcrud_lab1.service.SportService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.JsonNode;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/hien/sport")
@RequiredArgsConstructor
public class SportController {

    private static final MediaType XLSX =
            MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

    @Autowired
    private SportService sportService;

    @PostMapping("/elasticsearch/leagues/import")
    public Map<String, Object> importLeaguesToElasticsearch() {
        return sportService.importLeaguesToElasticsearch();
    }

    @PostMapping("/elasticsearch/matches/import")
    public Map<String, Object> importMatchesToElasticsearch() {
        return sportService.importMatchesToElasticsearch();
    }

    @GetMapping("/leagues")
    public Map<String, Object> leagues(@RequestParam(required = false) String key,
                                       @RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "10") int size) {
        return sportService.leagues(key, page, size);
    }

    @GetMapping("/leagues/options")
    public List<Map<String, Object>> leagueOptions() { return sportService.leagueOptions(); }

    @GetMapping("/leagues/export")
    public ResponseEntity<byte[]> exportLeagues(@RequestParam(required = false) String key) {
        return xlsx(sportService.exportLeagues(key), "leagues.xlsx");
    }

    @GetMapping("/matches")
    public Map<String, Object> matches(@RequestParam(required = false) String leagueShortcut,
                                       @RequestParam(required = false) String leagueSeason,
                                       @RequestParam(required = false) String key,
                                       @RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "10") int size) {
        return sportService.matches(leagueShortcut, leagueSeason,key, page, size);
    }

    @GetMapping("/matches/export")
    public ResponseEntity<byte[]> exportMatches(@RequestParam(required = false) String leagueShortcut,
                                                @RequestParam(required = false) String leagueSeason,
                                                @RequestParam(required = false) String key) {
        return xlsx(sportService.exportMatches(leagueShortcut, leagueSeason, key), "matches.xlsx");
    }

    private ResponseEntity<byte[]> xlsx(byte[] body, String name) {
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + name)
                .contentType(XLSX)
                .body(body);
    }
}
