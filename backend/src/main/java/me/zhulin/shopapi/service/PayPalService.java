package me.zhulin.shopapi.service;

import com.paypal.orders.*;
import me.zhulin.shopapi.entity.OrderMain;
import me.zhulin.shopapi.enums.OrderStatusEnum;
import me.zhulin.shopapi.exception.MyException;
import me.zhulin.shopapi.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class PayPalService {

    @Autowired
    private com.paypal.core.PayPalHttpClient payPalHttpClient;

    @Autowired
    private OrderRepository orderRepository;

    @Value("${paypal.successUrl}")
    private String successUrl;

    @Value("${paypal.cancelUrl}")
    private String cancelUrl;

    public OrderRequest createOrderRequest(OrderMain orderMain) {
        OrderRequest orderRequest = new OrderRequest();
        orderRequest.checkoutPaymentIntent(CheckoutPaymentIntent.CAPTURE);

        ApplicationContext applicationContext = new ApplicationContext()
                .brandName("Online Shopping Store")
                .landingPage(ApplicationContext.LandingPage.LOGIN)
                .shippingPreference(ApplicationContext.ShippingPreference.SET_PROVIDED_ADDRESS);

        orderRequest.applicationContext(applicationContext);

        List<PurchaseUnitRequest> purchaseUnitRequests = new ArrayList<>();
        PurchaseUnitRequest purchaseUnitRequest = new PurchaseUnitRequest()
                .referenceId(orderMain.getOrderId().toString())
                .description("Online Shopping Order")
                .amountWithBreakdown(new AmountWithBreakdown().currencyCode("USD")
                        .value(orderMain.getOrderAmount().toString())
                        .amountBreakdown(new AmountBreakdown().itemTotal(new Money().currencyCode("USD").value(orderMain.getOrderAmount().toString()))));

        List<Item> items = new ArrayList<>();
        orderMain.getProducts().forEach(productInOrder -> {
            Item item = new Item()
                    .name(productInOrder.getProductName())
                    .unitAmount(new Money().currencyCode("USD").value(productInOrder.getProductPrice().toString()))
                    .quantity(String.valueOf(productInOrder.getCount()));
            items.add(item);
        });
        purchaseUnitRequest.items(items);
        purchaseUnitRequests.add(purchaseUnitRequest);
        orderRequest.purchaseUnits(purchaseUnitRequests);

        return orderRequest;
    }

    public Order createOrder(OrderMain orderMain) throws IOException {
        OrderRequest orderRequest = createOrderRequest(orderMain);
        OrdersCreateRequest request = new OrdersCreateRequest().requestBody(orderRequest);
        request.prefer("return=representation");
        return payPalHttpClient.execute(request).result();
    }

    public Order captureOrder(String orderId) throws IOException {
        OrdersCaptureRequest request = new OrdersCaptureRequest(orderId);
        request.prefer("return=representation");
        return payPalHttpClient.execute(request).result();
    }

    public Order getOrderDetails(String orderId) throws IOException {
        OrdersGetRequest request = new OrdersGetRequest(orderId);
        return payPalHttpClient.execute(request).result();
    }

    @Transactional
    public void updateOrderStatus(String orderId, OrderStatusEnum status) {
        OrderMain orderMain = orderRepository.findByOrderId(Long.valueOf(orderId));
        if (orderMain == null) {
            throw new MyException("Order not found");
        }
        orderMain.setOrderStatus(status.getCode());
        orderRepository.save(orderMain);
    }
}
