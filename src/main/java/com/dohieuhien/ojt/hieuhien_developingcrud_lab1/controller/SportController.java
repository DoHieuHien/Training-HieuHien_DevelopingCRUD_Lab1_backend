package com.dohieuhien.ojt.hieuhien_developingcrud_lab1.controller;

import com.dohieuhien.ojt.hieuhien_developingcrud_lab1.service.SportService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("/leagues/import")
    public Map<String, Object> importLeagues() {
        return sportService.importLeagues();
    }

    @PostMapping("/matches/import")
    public Map<String, Object> importMatches(@RequestParam String leagueShortcut,
                                             @RequestParam String leagueSeason) {
        return sportService.importMatches(leagueShortcut, leagueSeason);
    }

    @PostMapping("/elasticsearch/leagues/import")
    public Map<String, Object> importLeaguesToElasticsearch() {
        return sportService.importLeaguesToElasticsearch();
    }

    @PostMapping("/elasticsearch/matches/import")
    public Map<String, Object> importMatchesToElasticsearch() {
        return sportService.importMatchesToElasticsearch();
    }

    @GetMapping("/leagues")
    public Map<String, Object> leagues(@RequestParam(required = false) String keyword,
                                       @RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "10") int size) {
        return sportService.leagues(keyword, page, size);
    }

    @GetMapping("/leagues/options")
    public List<Map<String, Object>> leagueOptions() { return sportService.leagueOptions(); }

    @GetMapping("/leagues/export")
    public ResponseEntity<byte[]> exportLeagues(@RequestParam(required = false) String keyword) {
        return xlsx(sportService.exportLeagues(keyword), "leagues.xlsx");
    }

    @GetMapping("/matches")
    public Map<String, Object> matches(@RequestParam(required = false) String leagueShortcut,
                                       @RequestParam(required = false) String leagueSeason,
                                       @RequestParam(required = false) String keyword,
                                       @RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "10") int size) {
        return sportService.matches(leagueShortcut, leagueSeason, keyword, page, size);
    }

    @GetMapping("/matches/export")
    public ResponseEntity<byte[]> exportMatches(@RequestParam(required = false) String leagueShortcut,
                                                @RequestParam(required = false) String leagueSeason,
                                                @RequestParam(required = false) String keyword) {
        return xlsx(sportService.exportMatches(leagueShortcut, leagueSeason, keyword), "matches.xlsx");
    }

    private ResponseEntity<byte[]> xlsx(byte[] body, String name) {
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + name)
                .contentType(XLSX)
                .body(body);
    }
}
