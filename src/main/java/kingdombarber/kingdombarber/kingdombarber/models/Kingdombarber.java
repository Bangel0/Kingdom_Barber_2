package kingdombarber.kingdombarber.kingdombarber.models;

import lombok.Builder;
import lombok.Data;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data                                               //Decoradores para ahorrar línea de codígos
@Builder(toBuilder = true)
@NoArgsConstructor                                  // Decorador para no tener que contruir un constructor vacio                    
@AllArgsConstructor                                 // Decorador para no tener que contruir un constructor inicializado
@Entity
@Table(name = "kingdombarber")
    //  
public class Kingdombarber {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    private String name;
    private String description;
    private boolean status;
}
