package musicbackend.controller;

import musicbackend.entity.Music;
import musicbackend.repository.MusicRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/music")
public class MusicController {

    @Autowired
    private MusicRepository musicRepository;

    @GetMapping
    public List<Music> getAllMusic() {
        return musicRepository.findAll();
    }

    @PostMapping("/add")
    public Music addMusic(@RequestBody Music music) {
        return musicRepository.save(music);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteMusic(@PathVariable Long id) {
        musicRepository.deleteById(id);
    }
}

