package com.projectsq.ecommercem.Service;

import com.projectsq.ecommercem.DTO.OrderItemsDTO;
import com.projectsq.ecommercem.DTO.OrderRequestDTO;
import com.projectsq.ecommercem.DTO.PaymentDto;
import com.projectsq.ecommercem.Enum.Status;
import com.projectsq.ecommercem.Exceptions.*;
import com.projectsq.ecommercem.Model.*;
import com.projectsq.ecommercem.Repositories.*;
import org.aspectj.weaver.ast.Or;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private AddressRepository addressRepository;
    @Autowired
    private PaymentRepository paymentRepository;


    @Override
    public Order saveOrder(OrderRequestDTO request) {
        //check for customer and product and quantity
        Customer customer = customerRepository.findById(request.getCustomerId()).orElseThrow(() ->
                new CustomerNotFoundException(request.getCustomerId()));
        // saving order
        Order order = new Order();
        order.setCustomer(customer);

        // Address

        Address address = new Address();
        address.setCustomer(customer);
        address.setStreet(request.getShippingAddress().getStreet());
        address.setCity(request.getShippingAddress().getCity());
        address.setState(request.getShippingAddress().getState());
        address.setZip(request.getShippingAddress().getZip());


        order.setShippingAddress(address);
        addressRepository.save(address);


        //intiating total price

        double totalprice = 0;

        List<OrderItems> orderItemsList = new ArrayList<>();
        for (OrderItemsDTO items : request.getOrderitemdto()) {

            // todo : validation for prod

            Product pd = productRepository.findById(items.getProductId()).orElseThrow(() ->
                    new ProductNotFoundException(items.getProductId()));

            OrderItems orderItems = new OrderItems();


            // todo: validation for quantity

            Integer reqquantity = items.getQuantity();
            if (reqquantity <= pd.getQuantity()) {

                orderItems.setQuantity(reqquantity);
                //increasing price
                totalprice = totalprice + (reqquantity * pd.getPrice());
                // changing the quantity
                int newQuant = pd.getQuantity() - reqquantity;
                //pd.setQuantity(newQuant);
                //productRepository.save(pd);
            } else {
                throw new QuantityException(pd.getQuantity(), pd.getTitle());
            }


            orderItems.setProduct(pd);
            // bidirectional -- saving into orderItems
            orderItems.setOrder(order);

            orderItems.setPriceatpurchase(pd.getPrice()*items.getQuantity());

            orderItemsList.add(orderItems);
            //orderItemRepository.save(orderItems);

        }
        order.setOrderItems(orderItemsList);

        //todo: price calculation


        //tax
        double tax = calculateTax(address.getState().toLowerCase());
        order.setTax(tax);

        // total after tax
        double totalAfterTax = totalprice + (tax * totalprice / 100);


        // delvery fee
        double delivery = 0;
        if (totalAfterTax < 30) {
            totalAfterTax = totalAfterTax + 5;
        }

        order.setTotalprice(totalAfterTax);


        // todo: intiates payment mock

        //from user
        Payment payment = new Payment();
        payment.setMode(request.getPaymentdto().getMode());

        payment.setCardDetails(request.getPaymentdto().getCardDetails());

        //by application:
        payment.setTotalamount(totalAfterTax);

        // goes to third party API

        // response from  third party API  as failed
        //payment.setPaymentstatus("FAILED");


        //repsonse from API as sucess along with confirmation code

        payment.setPaymentstatus("SUCCESS");


        if (payment.getPaymentstatus().equals("SUCCESS")) {
            order.setStatus(Status.Placed);
            // intates a delivery to another API
            order.setDeliveryStatus(Status.DeliveryIntiated);

            // delivery API

            // if we get a reponse from another party API we will change status  to Delivered
            order.setDeliveryStatus(Status.Delivered);
            //confirmation code from third party api
            payment.setConfirmationcode("HGNKENDWONFR");
            // change quantity only if payment is successfull

            for(OrderItems items : orderItemsList){
                Product pd = items.getProduct();
                int newquant = pd.getQuantity()-items.getQuantity();
                pd.setQuantity(newquant);
                productRepository.save(pd);
            }
        } else {
            order.setStatus(Status.Notplaced);
        }


        order.setPayment(payment);
        paymentRepository.save(payment);
        order.setOrderDate(LocalDateTime.now());


        //paymentRepository.save(payment);

//        if(payment.getStatus().equals("FAILED")){
//            order.setStatus(Status.NOTPLACED);
//        }else{
//
//        order.setStatus(Status.Placed);
//        }


        return orderRepository.save(order);

    }


    @Override
    public Optional<Order> findOrderbyId(Long id) {
        if (orderRepository.existsById(id)) {
            return orderRepository.findById(id);
        } else {
            throw new CustomerNotFoundException(id);
        }
    }

    @Override
    public List<Order> findAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order changeStatus(Long id, Status status) {
        if (orderRepository.existsById(id)) {
            Optional<Order> current = orderRepository.findById(id);
            current.get().setStatus(status);
            return orderRepository.save(current.get());
        } else {
            throw new CustomerNotFoundException(id);
        }
    }

    @Override
    public Order cancel(Long orderid, Long customerid) {

        // get order

        Order order = orderRepository.findById(orderid).orElseThrow(() -> new OrderNotFoundException(orderid));

        // get customer
        //Customer customer = customerRepository.findById(customerid).orElseThrow(() ->
         //       new CustomerNotFoundException(customerid));

        //check if it is requested customer's order
        if (customerid != order.getCustomer().getCustomerid()) {
            throw new CancelOrderException("Cannot find Order");
        }
        // canceling the order
        if(order.getStatus().equals(Status.Cancelled)){
            throw new CancelOrderException("Your Order was already cancelled");
        }
        if(order.getStatus().equals(Status.Notplaced)){
            throw new CancelOrderException("Your Order was  never placed");
        }

        if(order.getStatus().equals(Status.Placed)&& (order.getDeliveryStatus().equals(Status.DeliveryIntiated))){
            throw new CancelOrderException("Delivery was already intiated, please cancel after your item was delivered");

        }
        if(order.getStatus().equals(Status.Placed)&& (order.getDeliveryStatus().equals(Status.Delivered))){
            //intiate return
            order.setStatus(Status.Cancelled);
            order.setDeliveryStatus(Status.ReturnIntiated);
            // traverse through each orderitem
            for(OrderItems orderItems : order.getOrderItems()) {
                //get order quntity
                int quantity = orderItems.getQuantity();

                //get prod
                Long productId = orderItems.getProduct().getProductId();
                Optional<Product> prod = productRepository.findByProductId(productId);
                //get prod quantity
                int prodQuanity = prod.get().getQuantity();
                prod.get().setQuantity(quantity+prodQuanity);
                productRepository.save(prod.get());
            }


        }
        return orderRepository.save(order);
    }


    // update order
    public Order update(Long id,Order order){
        Order current = orderRepository.findById(id).orElseThrow(() ->  new OrderNotFoundException(id));
        current.setStatus(order.getStatus());
        current.setPayment(order.getPayment());
        current.setShippingAddress(order.getShippingAddress());
        current.setCustomer(order.getCustomer());
    return orderRepository.save(current);
    }







    // Price Calcualtor:
    private static final Map<String, Double> STATE_TAX_MAP = new HashMap<>();
    static {
        STATE_TAX_MAP.put("texas", 8.25);
        STATE_TAX_MAP.put("california", 7.25);
        STATE_TAX_MAP.put("newyork", 4.00);
        STATE_TAX_MAP.put("florida", 6.00);
        STATE_TAX_MAP.put("illinois", 6.25);
        STATE_TAX_MAP.put("mexico", 5.00);
        STATE_TAX_MAP.put("northernmexico", 4.00);
        STATE_TAX_MAP.put("utah", 3.00);
        STATE_TAX_MAP.put("ohio", 5.00);

    }

    public double calculateTax(String state) {
        return STATE_TAX_MAP.getOrDefault(state, 5.0);
    }
}

/*
unit testing -

JUNIT
GIT

JENKINS
 */