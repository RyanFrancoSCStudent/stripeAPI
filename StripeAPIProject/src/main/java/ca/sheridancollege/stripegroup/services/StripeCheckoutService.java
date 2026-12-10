package ca.sheridancollege.stripegroup.services;

import com.stripe.exception.StripeException;

public interface StripeCheckoutService {

    public String createCheckout(Long productId)
            throws StripeException;

    public String verify(String sessionId)
            throws StripeException;

    public void receiveWebhook(String payload, String signature)
            throws StripeException;

}