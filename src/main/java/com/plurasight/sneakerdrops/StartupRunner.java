package com.plurasight.sneakerdrops;

import com.plurasight.sneakerdrops.data.BrandRepository;
import com.plurasight.sneakerdrops.data.SneakerRepository;
import com.plurasight.sneakerdrops.models.Brand;
import com.plurasight.sneakerdrops.models.Sneaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private final BrandRepository brandRepository;
    private final SneakerRepository sneakerRepository;

    @Autowired
    public StartupRunner(BrandRepository brandRepository, SneakerRepository sneakerRepository) {
        this.brandRepository = brandRepository;
        this.sneakerRepository = sneakerRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        seedData();
        for(Brand b : brandRepository.findAll()){
            System.out.println(b.getId() + " - " + b.getName());
        }


    }

    private void seedData(){
        if(brandRepository.count() == 0){
            brandRepository.save(new Brand("Nike"));
            brandRepository.save(new Brand("Adidas"));
            brandRepository.save(new Brand("New Balance"));

        }

        if(sneakerRepository.count() == 0){
            sneakerRepository.save(new Sneaker("Air Jordan 1", 65, 1985));
            sneakerRepository.save(new Sneaker("Air Force 1", 90, 1982));
            sneakerRepository.save(new Sneaker("Yeezy Boost 250 V2", 220, 2016));
            sneakerRepository.save(new Sneaker("Adidas Superstar", 100, 1970));
            sneakerRepository.save(new Sneaker("New Balance 550", 110, 1989));
            sneakerRepository.save(new Sneaker("New Balance 990", 100, 1982));
        }
    }
}
