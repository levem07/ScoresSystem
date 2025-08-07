package com.scoressystem.service;

import com.scoressystem.pojo.Scores;
import com.scoressystem.pojo.Subjects;

import java.util.List;
import java.util.Map;

public interface ScoresService {

    List<Scores> selectAllScoresByPage(Map<String, Object> map);

    long selectAllScoresCount(Map<String, Object> map);

    int deleteScoreById(Integer id);

    List<Scores> getAllScoresBySname(String SName);

    int addScore(Scores Score);

    Scores getScoreById(Integer id);

    int updateScore(Scores score);

    Scores getScoreByStuIdAndSubId(Integer stuId, Integer subId);

    double getScoresByStuId(Integer stuId);

    List<Scores> getMyAllSubjectsByStuId(Integer stuId);
}
