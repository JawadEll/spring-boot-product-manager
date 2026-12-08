package esit.ocsa.formation.spring_boot;
import org.hibernate.internal.util.Optional;
import org.springframework.stereotype.Service;

import java.util.List;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;




@Service
//ici viient le coposant Scan de detecter  Annotaion @service afin de le engistrer sur CONTAINER ioc (ApplicationContext) li fih beanFactory
//@Component // la meme chose pour @Componenet ms @Service et plus présie

public class ProductService {
    //@Autowired
    //يعني، فـ Java، ما يمكنش لكلاس أخرى توصل مباشرة لهاد l’attribut.
    //
    //ولكن Spring كيستعمل واحد le mécanisme ديال Java، سميتو Reflection.
    //
    //هاد mécanisme كيسمح ليه يدخل القيمة مباشرة فـ l’attribut، رغم أنه private، بلا ما يستعمل constructeur ولا setter.
    //
    //وهادشي واحد من الأسباب علاش كنفضلو l’injection par constructeur. كتكون la dépendance واضحة، وكيكون الكود ساهل فالتست
    //c'est ta dire que @Autowired makathtaremch  principe d'emcapsulation

    /// /----------------------
    // * final : empêche la réaffectation d'une variable
    // * après son initialisation.
    // *
    // * Un attribut final peut être initialisé :
    // * 1. Lors de sa déclaration.
    // * 2. Dans un bloc d'initialisation.
    // * 3. Dans le constructeur.
    // *
    // * Ici, on utilise le constructeur pour recevoir
    // * le Bean fourni par Spring (Dependency Injection).
    // */
    private final ProductRepository  productRepository ;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

public Product create (Product product ){
       return  productRepository.save(product);
}
public List<Product> getAll(){
        return  productRepository.findAll();
}
public  Product getProductById(Long id){
        return productRepository.findById(id).orElseThrow(null);
}


}