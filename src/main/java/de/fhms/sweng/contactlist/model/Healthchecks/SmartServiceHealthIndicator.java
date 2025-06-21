package de.fhms.sweng.contactlist.model.Healthchecks;

//TODO ANPASSEN

/*@Component
public class SmartServiceHealthIndicator implements HealthIndicator {

    private final WebClient webClient;

    public SmartServiceHealthIndicator(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("http://orderservice").build();
    } //TODO anpassen 

    @Override
    public Health health() {
        try {
            long startTime = System.nanoTime();

            // Beispiel: Test-Endpunkt aufrufen und Resultat prüfen
            String response = webClient.post() //TODO aufruf anpassen 
                    .uri("/api/test/validateOrder")
                    .bodyValue("{\"orderId\":12345}")
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();  // block() hier, weil HealthIndicator synchron sein muss

            long durationMs = (System.nanoTime() - startTime) / 1_000_000;

            if (response != null && !response.isEmpty()) {
                if (durationMs > 1000) {
                    // Antwort zu langsam, aber noch UP mit Warnung
                    return Health.status("WARN")
                            .withDetail("responseTimeMs", durationMs)
                            .withDetail("message", "Response is slow but service is UP")
                            .build();
                } else {
                    return Health.up()
                            .withDetail("responseTimeMs", durationMs)
                            .build();
                }
            } else {
                return Health.down()
                        .withDetail("message", "Empty response")
                        .build();
            }

        } catch (Exception e) {
            return Health.down(e).withDetail("message", "Exception during health check").build();
        }
    }*/
//TODO noch hinzu !! 