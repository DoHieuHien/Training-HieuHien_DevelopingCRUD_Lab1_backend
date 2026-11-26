package com.dohieuhien.ojt.hieuhien_developingcrud_lab1.service.impl;

import com.dohieuhien.ojt.hieuhien_developingcrud_lab1.service.SportService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SportServiceImpl implements SportService {
    @Override
    public Map<String, Object> importLeagues() {
        return Map.of();
    }

    @Override
    public Map<String, Object> importMatches(String leagueShortcut, String leagueSeason) {
        return Map.of();
    }

    @Override
    public Map<String, Object> importLeaguesToElasticsearch() {
        return Map.of();
    }

    @Override
    public Map<String, Object> importMatchesToElasticsearch() {
        return Map.of();
    }

    @Override
    public List<Map<String, Object>> leagueOptions() {
        return List.of();
    }

    @Override
    public Map<String, Object> leagues(String keyword, int page, int size) {
        return Map.of();
    }

    @Override
    public Map<String, Object> matches(String leagueShortcut, String leagueSeason, String keyword, int page, int size) {
        return Map.of();
    }

    @Override
    public byte[] exportLeagues(String keyword) {
        return new byte[0];
    }

    @Override
    public byte[] exportMatches(String leagueShortcut, String leagueSeason, String keyword) {
        return new byte[0];
    }
}
