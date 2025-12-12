package org.example.config;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/settings")
@CrossOrigin(origins = "*")
public class SettingsController {

    @Autowired
    private SettingsService settingsService;

    @GetMapping
    public SystemSettings getSettings() throws Exception {
        return settingsService.load();
    }

    @PostMapping
    public SystemSettings saveSettings(@RequestBody SystemSettings settings) throws Exception {
        return settingsService.save(settings);
    }
}
