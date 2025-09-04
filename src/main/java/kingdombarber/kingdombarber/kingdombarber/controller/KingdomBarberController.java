package kingdombarber.kingdombarber.kingdombarber.controller;

import java.util.List;
import java.util.ArrayList;
import kingdombarber.kingdombarber.kingdombarber.models.Kingdombarber;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/v1/kingdombarber")
@RequiredArgsConstructor
public class KingdomBarberController {
    
    @GetMapping
    public ResponseEntity<List<Kingdombarber>> getAllKingdombarber(){
        List<Kingdombarber> kingdombarber = new ArrayList<>(); 
        kingdombarber.add(new Kingdombarber(1L, "Tarea #1", "Description #1", false));
        return ResponseEntity.ok(kingdombarber);
    }
}
