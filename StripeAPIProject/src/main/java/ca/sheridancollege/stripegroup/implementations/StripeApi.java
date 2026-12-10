package ca.sheridancollege.stripegroup.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.stripe.StripeClient;
import com.stripe.exception.SignatureVerificationException;
import com.stripe.exception.StripeException;
import com.stripe.model.Event;
import com.stripe.model.checkout.Session;
import com.stripe.net.Webhook;
import com.stripe.param.checkout.SessionCreateParams;
import com.stripe.param.checkout.SessionCreateParams.LineItem;
import com.stripe.param.checkout.SessionCreateParams.LineItem.PriceData;
import com.stripe.param.checkout.SessionCreateParams.LineItem.PriceData.ProductData;
import com.stripe.param.checkout.SessionRetrieveParams;

import ca.sheridancollege.stripegroup.beans.Product;
import tools.jackson.databind.ObjectMapper;

@Component
public class StripeApi {

    @Value("${stripe.secret-key}")
    private String secretKey;

    @Value("${stripe.webhook-secret}")
    private String webhookSecret;

    @Value("${store.frontend-url}")
    private String frontendUrl;

    @Autowired
    private ObjectMapper objectMapper;

    // Creates a connection using our Stripe test key
    private StripeClient getClient() {

        if (!secretKey.startsWith("sk_test_")
                && !secretKey.startsWith("rk_test_")) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE);
        }

        return new StripeClient(secretKey);
    }

   
    public Session createSession(Product product)
            throws StripeException {

        StripeClient client = getClient();

        // Product info including price ----------------------------------------------------------------------------------------------------------------------------------------
        ProductData productData = ProductData.builder()
                .setName(product.getName())
                .build();

       
        PriceData priceData = PriceData.builder()
                .setCurrency("cad")
                .setUnitAmount(product.getPrice())
                .setProductData(productData)
                .build();

        // ------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        LineItem item = LineItem.builder()
                .setPriceData(priceData)
                .setQuantity(1L)
                .build();

        
        SessionCreateParams params = SessionCreateParams.builder()
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .addLineItem(item)
                .putMetadata("productId",
                        String.valueOf(product.getId()))
                .setSuccessUrl(frontendUrl
                        + "/?session_id={CHECKOUT_SESSION_ID}")
                .setCancelUrl(frontendUrl
                        + "/?cancelled=true")
                .build();

        return client.v1().checkout().sessions().create(params);
    }

    
    public Session getSession(String sessionId)
            throws StripeException {

        StripeClient client = getClient();

        SessionRetrieveParams params =
                SessionRetrieveParams.builder().build();

        return client.v1().checkout().sessions()
                .retrieve(sessionId, params);
    }

    
    public String getWebhookSessionId(
            String payload, String signature) {

        if (!webhookSecret.startsWith("whsec_")) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE);
        }

        try {

            Event event = Webhook.constructEvent(
                    payload, signature, webhookSecret);

            if ("checkout.session.completed".equals(event.getType())
                    || "checkout.session.async_payment_succeeded"
                            .equals(event.getType())
                    || "checkout.session.expired"
                            .equals(event.getType())) {

                return objectMapper.readTree(payload)
                        .path("data")
                        .path("object")
                        .path("id")
                        .asString("");
            }

            return null;

        } catch (SignatureVerificationException e) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST);
        }
    }
}