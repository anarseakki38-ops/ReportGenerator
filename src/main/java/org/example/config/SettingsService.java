package org.example.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.io.File;

@Service
public class SettingsService {

    private final String FILE_PATH = "settings.json";
    private final ObjectMapper mapper = new ObjectMapper();
    private SystemSettings settings;

    @PostConstruct
    public void loadOnStartup() throws Exception {
        settings = load();
    }

    public synchronized SystemSettings load() throws Exception {
        File file = new File(FILE_PATH);

        if (!file.exists()) {
            settings = new SystemSettings();
            mapper.writeValue(file, settings);
            return settings;
        }

        settings = mapper.readValue(file, SystemSettings.class);
        return settings;
    }

    public synchronized SystemSettings save(SystemSettings updated) throws Exception {
        this.settings = updated;
        mapper.writeValue(new File(FILE_PATH), updated);
        return updated;
    }

    public SystemSettings current() {
        return settings;
    }
}