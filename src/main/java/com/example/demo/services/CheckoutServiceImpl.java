package com.example.demo.services;

import com.example.demo.dao.CartRepository;
import com.example.demo.dao.CustomerRepository;
import com.example.demo.entities.Cart;
import com.example.demo.entities.CartItem;
import com.example.demo.entities.Customer;
import com.example.demo.entities.StatusType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService{

    private CustomerRepository customerRepository;
    private CartRepository cartRepository;
    private final String errorMessage = "None.\nPlease add items to your cart before attempting to place an order. ";

    @Autowired
    public CheckoutServiceImpl(CustomerRepository customerRepository, CartRepository cartRepository){
        this.customerRepository = customerRepository;
        this.cartRepository = cartRepository;
    }
    //note: for some reason, @Getter and @Setter needed to be applied to specific properties to resolve the lombok issues... no ideas why. One was the status, maybe the amount of annotations on it confused lombok?
    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {
        Cart cart = purchase.getCart();

        //validation one: if the cart is null
        if(cart == null)
            return new PurchaseResponse(errorMessage + "Verbose: 'cart' was null.");

        String orderTrackingNumber = generateOrderTrackingNumber();
        cart.setOrderTrackingNumber(orderTrackingNumber);

        Set<CartItem> cartItems = purchase.getCartItems();
        if(cartItems == null)
            return new PurchaseResponse(errorMessage + "Verbose: 'cartItems' was null.");
        else if(cartItems.isEmpty())
            return new PurchaseResponse(errorMessage + "Verbose: 'cartItems' contained no elements.");
        cartItems.forEach(item -> {
            if(item != null){
                if(cart.getCartItems() == null)
                    cart.setCartItems(new HashSet<>());
                item.setCart(cart);
                Set<CartItem> tmp = cart.getCartItems();
                tmp.add(item);
                cart.setCartItems(tmp);
                if(item.getExcursions().isEmpty())
                    cart.setCartItems(null);
            }
        });
        if(cart.getCartItems() == null)
            return new PurchaseResponse("None. Please make sure that each vacation has at least one excursion.");
        Customer customer = customerRepository.findById(purchase.getCustomer().getId()).get(); //if we don't do this it breaks customer's divisions.
        if(customer.getCarts() == null)
            customer.setCarts(new HashSet<>());
        Set<Cart> tmp = customer.getCarts();
        tmp.add(cart);
        customer.setCarts(tmp);

        cart.setStatus(StatusType.ordered);
        cartRepository.save(cart);

        //we were never supposed to update the cusomter....
        //customerRepository.save(customer); //shouldn't need to save the cart to the cart repository (hopefully I won't eat these words later) [UPDATE: I ATE THEM]
        return new PurchaseResponse(orderTrackingNumber);
    }

    private String generateOrderTrackingNumber() {
        return UUID.randomUUID().toString();
    }
}
