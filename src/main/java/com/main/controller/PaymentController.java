package com.main.controller;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties.Json;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.main.model.PlanType;
import com.main.model.User;
import com.main.responce.PaymentLinkResponce;
import com.main.service.UserService;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;


@RestController
@RequestMapping("/api/payment")
public class PaymentController {

	@Value("${razorpay.api.key}")
	private String apiKey;

	@Value("${razorpay.api.secret}")
	private String apiSecret;
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/{planType}")
public ResponseEntity<PaymentLinkResponce> createPaymentLink(
        @PathVariable PlanType planType,
        @RequestHeader("Authorization") String jwt) throws Exception {

    User user = userService.findUserProfileByJwt(jwt);

    int amount = 399 * 100;

    if (planType.equals(PlanType.ANNUALLY)) {
        amount = amount * 12;
        amount = (int)(amount * 0.7);
    }

    RazorpayClient razorpayClient = new RazorpayClient(apiKey, apiSecret);

    JSONObject paymentLinkRequest = new JSONObject();
    paymentLinkRequest.put("amount", amount);
    paymentLinkRequest.put("currency", "INR");

    JSONObject customer = new JSONObject();
    customer.put("name", user.getFullName());
    customer.put("email", user.getEmail());

    paymentLinkRequest.put("customer", customer);

    JSONObject notify = new JSONObject();
    notify.put("email", true);

    paymentLinkRequest.put("notify", notify);

//    paymentLinkRequest.put(
//        "callback_url",
//        "http://localhost:5173/upgrade_plan/success?planType=" + planType
//    );
    paymentLinkRequest.put(
    	    "callback_url",
    	    "https://project-mangement-system-snowy.vercel.app/upgrade_plan/success?planType=" + planType
    	);

    PaymentLink payment = razorpayClient.paymentLink.create(paymentLinkRequest);

    String paymentLinkId = payment.get("id");
    String paymentLinkUrl = payment.get("short_url");

    PaymentLinkResponce res = new PaymentLinkResponce();
    res.setPayment_link_url(paymentLinkUrl);
    res.setPayment_Link_id(paymentLinkId);

    return new ResponseEntity<>(res, HttpStatus.CREATED);
}
}
