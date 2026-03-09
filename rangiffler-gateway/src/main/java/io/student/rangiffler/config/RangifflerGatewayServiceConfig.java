package io.student.rangiffler.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;


@Configuration
public class RangifflerGatewayServiceConfig {

    public static final int ONE_MB = 1024 * 1024;
    public static final String OPEN_API_AUTH_SCHEME = "bearer";

    private final String rangifflerGatewayBaseUri;

    @Autowired
    public RangifflerGatewayServiceConfig(
            @Value("${rangiffler-front.base-uri}")
            String rangifflerGatewayBaseUri) {
        this.rangifflerGatewayBaseUri = rangifflerGatewayBaseUri;
    }

//  @Bean
//  public Jaxb2Marshaller marshaller() {
//    Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
//    marshaller.setContextPath("jaxb.userdata");
//    return marshaller;
//  }
//
//  @Bean
//  public RestTemplate restTemplate(RestTemplateBuilder builder) {
//    return builder.build();
//  }
//
//  @Bean
//  public UserDataClient userDataClient(Jaxb2Marshaller marshaller,
//                                       RestTemplate restTemplate) {
//    if ("soap".equals(userdataClient)) {
//      SoapUserDataClient client = new SoapUserDataClient();
//      client.setDefaultUri(nifflerUserdataBaseUri + "/ws");
//      client.setMarshaller(marshaller);
//      client.setUnmarshaller(marshaller);
//      return client;
//    } else {
//      return new RestUserDataClient(
//          restTemplate,
//          nifflerUserdataBaseUri
//      );
//    }
//  }
//
//  @Bean
//  public OpenAPI openAPI() {
//    Server server = new Server();
//    server.setUrl(nifflerGatewayBaseUri);
//    return new OpenAPI()
//        .servers(List.of(server))
//        .info(new Info()
//            .title("Niffler Gateway API Documentation")
//            .version("1.0")
//            .description("API documentation with Swagger and SpringDoc"))
//        .addSecurityItem(new SecurityRequirement().addList(OPEN_API_AUTH_SCHEME))
//        .components(new Components()
//            .addSecuritySchemes(OPEN_API_AUTH_SCHEME, new SecurityScheme()
//                .name(OPEN_API_AUTH_SCHEME)
//                .type(SecurityScheme.Type.HTTP)
//                .scheme("bearer")
//                .bearerFormat("JWT")));
//  }
//
//  @Bean
//  public RuntimeWiringConfigurer runtimeWiringConfigurer() {
//    return wiringBuilder -> wiringBuilder.scalar(GqlVoidScalar.Void);
//  }
}
