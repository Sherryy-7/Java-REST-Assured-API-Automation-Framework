package cucumber.common;


import io.restassured.http.Method;

public class Constants {
    /*Configuration*/
    public static final String SERVER_HOST = "server.url";
    public static final String SERVER_POST = "server.port";


    /*HTTP*/
    public static final String OPERATION_POST = "POST";
    public static final String OPERATION_GET = "GET";
    public static final String OPERATION_PUT = "PUT";
    public static final String OPERATION_DELETE = "DELETE";

    /*Headers*/

    public static final String HEADER_CLIENT_ID = "clientId";
    public static final String HEADER_CLIENT_ID_VALUE = "web";

    public static final String HEADER_CONTENT_TYPE = "Content-Type";
    public static final String HEADER_CONTENT_TYPE_VALUE = "Application/Json";

    /*URLS*/
    public static final String URL_POST_STUDENT_API = "url.post.create.student";
    public static final String URL_GET_STUDENT_API = "url.get.student";


}
