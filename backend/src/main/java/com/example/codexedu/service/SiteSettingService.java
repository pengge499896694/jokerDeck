package com.example.codexedu.service;

import com.example.codexedu.entity.SiteSettingRow;
import com.example.codexedu.mapper.SiteSettingMapper;
import org.springframework.stereotype.Service;

@Service
public class SiteSettingService {
  private final SiteSettingMapper mapper;

  public SiteSettingService(SiteSettingMapper mapper) {
    this.mapper = mapper;
  }

  public SiteSettingRow get() {
    mapper.ensureSingleton();
    return mapper.find();
  }

  public SiteSettingRow save(String introTitle, String introContent) {
    String title = (introTitle == null || introTitle.isBlank()) ? "网站介绍" : introTitle.trim();
    mapper.ensureSingleton();
    mapper.update(title, introContent == null ? "" : introContent);
    return mapper.find();
  }
}
