
package specifications;

import config.Config;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class RequestSpecs {

    public static RequestSpecification getRequestSpec() {
        return new RequestSpecBuilder()
                .addHeader("x-api-key", Config.API_KEY)
                .build();
    }

    public static RequestSpecification jsonRequestSpec() {
        return new RequestSpecBuilder()
                .addHeader("x-api-key", Config.API_KEY)
                .setContentType(ContentType.JSON)
                .build();
    }
}
