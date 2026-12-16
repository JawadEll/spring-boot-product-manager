package esit.ocsa.formation.spring_boot.service;
import esit.ocsa.formation.spring_boot.model.Product;
import esit.ocsa.formation.spring_boot.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class ProductService {
  private  final Productvalidateur productvalidateur;

  private final ProductRepository productRepository ;


   public ProductService(Productvalidateur productvalidateur ,ProductRepository productRepository ){
       this.productvalidateur =productvalidateur;
       this.productRepository = productRepository ;
   }


      //ajouter prod
  public Product create (Product product ){
     productvalidateur.ValidateurProduct(product);
       log.info("create product");
       return    productRepository.save(product);
  }


    //lister tous les  products
    public List <Product> getAllProduct(){
        log.info("lister tous les produits");
          return productRepository.findAll();
  }





    public Product getProductProductById(long id){
        return productRepository.findById((id))
                .orElseThrow(()->new RuntimeException("product not found"));
    }

/*
    public Product updateProduct(Long id  , Product productold ){
          productold.setId(id);
        Product productnew = getProductById(productold);

        productnew.setTitle(productold.getTitle());
        productnew.setPrice(productold.getPrice());

        return productRepository.save(productnew);
    }


 */
 /*
   public Product  updateProduct(Product exsiteProd , Long id ){
       /*   //répetitve de findByID
       Product product = productRepository.findById(id).
                  orElseThrow(()->new RuntimeException("product not found"));
         */
       // eviter la repetition  de findByID
 /*
       Product product =  getProductRepositoryById(id);
       product.setTitle(exsiteProd.getTitle());
       product.setPrice(exsiteProd.getPrice());

       return create(product);
      }
*/


      //****VERSION (final)updateProdut   pour eviter  Couplage fonctionnel  de create appeler et le eviter reptition (rescpecte le principe dry)
    public  Product updateProduct(Long id, Product newproduct){

        //Product product = productRepository.findById(id).orElseThrow(()->new RuntimeException("Not Found this Product"));

        //pricipe dry
     Product product = getProductProductById(id);

    productvalidateur.ValidateurProduct(newproduct);
        product.setPrice(newproduct.getPrice());

        product.setTitle(newproduct.getTitle());

        return  productRepository.save(product);
    }

    public void deleteProduct(Long id){
       //principe DRY
        Product product= getProductProductById(id);
       productRepository.delete(product);
    }
}
