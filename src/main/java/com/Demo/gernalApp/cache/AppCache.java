package com.Demo.gernalApp.cache;

import com.Demo.gernalApp.entity.configJournalAppEntity;
import com.Demo.gernalApp.repository.configJournalAppRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AppCache {

    public enum keys{
        weather_api;
    }

    @Autowired
    private configJournalAppRepository configJournalApp;

    public Map<String,String> APP_CACHE;

    @PostConstruct
    public void init(){
        APP_CACHE = new HashMap<>();
        List<configJournalAppEntity> all = configJournalApp.findAll();
        for(configJournalAppEntity config:all){
            APP_CACHE.put(config.getKey(),config.getValue());
        }
    }

}
