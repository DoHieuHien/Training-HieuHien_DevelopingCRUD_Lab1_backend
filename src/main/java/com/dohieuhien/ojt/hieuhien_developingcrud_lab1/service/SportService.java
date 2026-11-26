package com.dohieuhien.ojt.hieuhien_developingcrud_lab1.service;

import java.util.List;
import java.util.Map;

public interface SportService {

    Map<String, Object> importLeagues();
    Map<String, Object> importMatches(String leagueShortcut, String leagueSeason);
    Map<String, Object> importLeaguesToElasticsearch();
    Map<String, Object> importMatchesToElasticsearch();
    List<Map<String, Object>> leagueOptions();
    Map<String, Object> leagues(String keyword, int page, int size);
    Map<String, Object> matches(String leagueShortcut, String leagueSeason, String keyword, int page, int size);
    byte[] exportLeagues(String keyword);
    byte[] exportMatches(String leagueShortcut, String leagueSeason, String keyword);

}
