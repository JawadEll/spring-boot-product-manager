package esit.ocsa.formation.spring_boot;

import esit.ocsa.formation.spring_boot.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository//   annotation @repo permet identifier un composant resposensable d'accées au donner
// optionnel sur  les interface qui herite de jpa repository <<extends JpaRepository>>
// mais (et recommender sur la class d'inplementation manulement   )


/// interface hérite du JpaRepository 'interface gennerique'
public interface ProductRepository extends JpaRepository<Product,Long> {


}
