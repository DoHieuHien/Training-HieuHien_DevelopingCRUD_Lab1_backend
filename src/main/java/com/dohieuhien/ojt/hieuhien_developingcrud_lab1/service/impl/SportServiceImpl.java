package com.dohieuhien.ojt.hieuhien_developingcrud_lab1.service.impl;

import com.dohieuhien.ojt.hieuhien_developingcrud_lab1.client.SportClient;
import com.dohieuhien.ojt.hieuhien_developingcrud_lab1.service.SportService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SportServiceImpl implements SportService {

    @Autowired
    private SportClient sportClient;

    @Override
    public Map<String, Object> importLeagues() {
        return sportClient.importLeagues();
    }

    @Override
    public Map<String, Object> importMatches(String leagueShortcut, String leagueSeason) {
        return sportClient.importMatches(leagueShortcut, leagueSeason);
    }

    @Override
    public Map<String, Object> importLeaguesToElasticsearch() {
        return sportClient.importLeagueToElasticsearch();
    }

    @Override
    public Map<String, Object> importMatchesToElasticsearch() {
        return sportClient.importMatchesToElasticsearch();
    }

    @Override
    public List<Map<String, Object>> leagueOptions() {
        return sportClient.leagueOptions();
    }

    @Override
    public Map<String, Object> leagues(String keyword, int page, int size) {
        return sportClient.leagues(keyword, Math.max(page, 0), clamp(size));
    }

    @Override
    public Map<String, Object> matches(String leagueShortcut, String leagueSeason, String keyword, int page, int size) {
        return sportClient.matches(leagueShortcut, leagueSeason, keyword, Math.max(page, 0), clamp(size));
    }

    @Override
    public byte[] exportLeagues(String keyword) {
        return sportClient.exportLeagues(keyword).getBody();
    }

    @Override
    public byte[] exportMatches(String leagueShortcut, String leagueSeason, String keyword) {
        return sportClient.exportMatches(leagueShortcut, leagueSeason, keyword).getBody();
    }

    private int clamp(int size) {
        return Math.min(Math.max(size, 1), 100);
    }
}
