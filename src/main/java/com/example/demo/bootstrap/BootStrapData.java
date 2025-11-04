package com.example.demo.bootstrap;

import com.example.demo.dao.CartRepository;
import com.example.demo.dao.CustomerRepository;
import com.example.demo.dao.DivisionRepository;
import com.example.demo.entities.Cart;
import com.example.demo.entities.Customer;
import com.example.demo.entities.Division;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.Optional;

@Component
public class BootStrapData implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;
    private final CartRepository cartRepository;

    public BootStrapData(CustomerRepository customerRepository, DivisionRepository divisionRepository, CartRepository cartRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
        this.cartRepository = cartRepository;
    }
    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if(customerRepository.findAll().size() == 1){ //that is, we only have the default John Doe customer

            //THE BELOW IS CODE I WAS GOING TO ADD BUT THOUGHT BETTER OF.
            //The reason the below were originally 'fixed' was due to me not understanding that the SQL execution script in the lab environment neglected to add creation and last-updated dates; it is not indicative of my code's failure at all.
            /*
            //for some reason John Doe always has a null creation and update date, so we fix that on first touch of the db (only once or it would defeat the point of it)
            Customer johnDoe = customerRepository.findById(1L).get(); //wow I could've just put 'L' instead of .vauleOf. Oh well, doesn't really matter anyway
            johnDoe.setCreate_date(new Date());
            customerRepository.save(johnDoe);

            cartRepository.deleteById(2L); //this cart is broken and always gets pushed as 'pending' with zero items and null creation and last-updated dates even though those are nullable=false
            */

            //now actually add the five customers
            Optional<Division> california = divisionRepository.findById(Long.valueOf(4)), alaska = divisionRepository.findById(Long.valueOf(54)),
                    wales = divisionRepository.findById(Long.valueOf(102)), england = divisionRepository.findById(Long.valueOf(101)),
                    northwestTerritories = divisionRepository.findById(Long.valueOf(60));
            if(california.isPresent()){
                customerRepository.save(createCustomer("Bill", "Burns", "Old Mill Rd.", "01111", "(800)735-1010", california.get()));
            }
            if(alaska.isPresent()){
                customerRepository.save(createCustomer("Sam", "Hines", "Wagner Ave.", "88866", "(444)451-4433", alaska.get()));
            }
            if(wales.isPresent()){
                customerRepository.save(createCustomer("Holly", "Grave", "Jig Jig St.", "71717", "(333)131-1337", wales.get()));
            }
            if(england.isPresent()){
                customerRepository.save(createCustomer("Jim", "James", "Royal Rd.", "22922", "(111)101-0000", england.get()));
            }
            if(northwestTerritories.isPresent()){
                customerRepository.save(createCustomer("Neil", "Brian", "Castle Blvd.", "67699", "(565)322-9999", northwestTerritories.get()));
            }
        }
    }

    private Customer createCustomer(String firstName, String lastName, String address, String postal_code, String phone, Division division){
        Customer tmp = new Customer();
        tmp.setFirstName(firstName);
        tmp.setLastName(lastName);
        tmp.setAddress(address);
        tmp.setPostal_code(postal_code);
        tmp.setPhone(phone);
        tmp.setDivision(division);
        tmp.setCreate_date(new Date());
        return tmp;
    }
}
