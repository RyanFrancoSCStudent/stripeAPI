package ca.sheridancollege.stripegroup.implementations;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;

import ca.sheridancollege.stripegroup.beans.Payment;
import ca.sheridancollege.stripegroup.beans.Product;
import ca.sheridancollege.stripegroup.services.PaymentService;
import ca.sheridancollege.stripegroup.services.ProductService;
import ca.sheridancollege.stripegroup.services.StripeCheckoutService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class StripeCheckoutImpl implements StripeCheckoutService {

    private ProductService productService;

    private PaymentService paymentService;

    private StripeApi stripeApi;

   
    @Override
    public String createCheckout(Long productId)
            throws StripeException {

        Optional<Product> result =
                productService.findById(productId);

        if (result.isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND);
        }

        Product product = result.get();

        Session session = stripeApi.createSession(product);

        
        if (session.getId() == null
                || !session.getId().startsWith("cs_test_")
                || session.getUrl() == null
                || !session.getUrl().startsWith(
                        "https://checkout.stripe.com/")) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY);
        }

     
        Payment payment = Payment.builder()
                .product(product)
                .amount(product.getPrice())
                .currency("cad")
                .sessionId(session.getId())
                .status("PENDING")
                .build();

        // Saves payment to H2
        paymentService.save(payment);

        return session.getUrl();
    }

    // Verifies a successful payment
    @Override
    public String verify(String sessionId)
            throws StripeException {

        Optional<Payment> result =
                paymentService.findBySessionId(sessionId);

        if (result.isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND);
        }

        Payment payment = result.get();

       
        if ("PAID".equals(payment.getStatus())) {

            return "PAID";
        }

        Session session = stripeApi.getSession(sessionId);

        String productId =
                String.valueOf(payment.getProduct().getId());

      
        if (!sessionId.equals(session.getId())
                || !payment.getAmount().equals(
                        session.getAmountTotal())
                || !payment.getCurrency().equals(
                        session.getCurrency())
                || session.getMetadata() == null
                || !productId.equals(
                        session.getMetadata().get("productId"))) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY);
        }

        
        if ("complete".equals(session.getStatus())
                && "paid".equals(session.getPaymentStatus())) {

            payment.setStatus("PAID");

            paymentService.save(payment);

        } else if ("expired".equals(session.getStatus())
                && !"EXPIRED".equals(payment.getStatus())) {

            payment.setStatus("EXPIRED");

            paymentService.save(payment);
        }

        return payment.getStatus();
    }

    
    @Override
    public void receiveWebhook(String payload, String signature)
            throws StripeException {

        String sessionId =
                stripeApi.getWebhookSessionId(payload, signature);

        if (sessionId != null
                && paymentService.findBySessionId(sessionId)
                        .isPresent()) {

            verify(sessionId);
        }
    }
}