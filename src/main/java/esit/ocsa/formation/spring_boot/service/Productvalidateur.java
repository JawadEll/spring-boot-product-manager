package esit.ocsa.formation.spring_boot.service;
import esit.ocsa.formation.spring_boot.model.Product;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
//Ici on indique   à spring de crere et gerer un beans de cette class Productvalidateur  //
@Component
public class Productvalidateur { // objective de cette class centratliser la validation du produit (verifie les valeurs du produit avant engistrement dans la base)
    // comment ? eviter empty ou null ou espace title
    // 0 ou moin de zero
    //isBlank()  pour eviter les espaces isEmpty ne suffi pas
    public  void ValidateurProduct (Product product){
            if(product == null )throw new IllegalArgumentException("OBJET NULL");
            String title = product.getTitle();
            BigDecimal price = product.getPrice();
        if (title == null || title.isBlank())
//    IllegalArgumentException  se base sur les argumment de la methode ValidateurProduct pour appliquer la validation
        {throw  new IllegalArgumentException("produit doit prendre son nom");}
        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0)
        {throw  new IllegalArgumentException("le prix doit etre positve");}

    }


}
