package wallet.assignment;

import wallet.assignment.model.Wallet;
import wallet.assignment.repository.InMemoryRepository;


public class Main {


    public static void main(String[] args) {


        Wallet w1 = new Wallet(1L, 1000);
        Wallet w2 = new Wallet(2L, 500);


        w1.transfer(w2, 200);


        InMemoryRepository<Wallet> repo = new InMemoryRepository<>();
        repo.save(w1);
        repo.save(w2);


        CollectionComparisonDemo.run();
    }
}