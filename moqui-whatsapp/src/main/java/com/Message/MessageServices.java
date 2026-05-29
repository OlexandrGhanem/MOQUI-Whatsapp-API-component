package com.Message;

import org.apache.commons.lang3.StringUtils;
import org.moqui.context.ExecutionContext;
import org.moqui.context.MessageFacade;
import org.moqui.context.UserFacade;
import org.moqui.entity.EntityFacade;
import org.moqui.service.ServiceFacade;
import org.moqui.util.ContextStack;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

public class MessageServices {

    public void CreateMessage(ExecutionContext ec) {
        ContextStack cs = ec.getContext();
        MessageFacade mf = ec.getMessage();
        EntityFacade ef = ec.getEntity();
        ServiceFacade sf = ec.getService();
        UserFacade uf = ec.getUser();

        String message = null;
        String businessID = null;
        String phoneNumber = null;
        String tokenID = null;

        message = (String) cs.getOrDefault("message", null);

        if (StringUtils.isBlank(message)) {
            mf.addError("Message content can't be blank");
            return;
        }

        phoneNumber = (String) cs.getOrDefault("phoneNumberID", null);
        if (StringUtils.isBlank(phoneNumber)) {
            mf.addError("Phone number can't be blank");
            return;
        }

        businessID = (String) cs.getOrDefault("businessID", null);
        if (StringUtils.isBlank(businessID)) {
            mf.addError("Business ID can't be blank");
            return;
        }

        tokenID = (String) cs.getOrDefault("tokenID",null);
        if (StringUtils.isBlank(tokenID)) {
            mf.addError("Token ID can't be blank");
            return;
        }

        long count = ef.find("Myconfig.MyConfig").condition("tokenID",tokenID).count();
        if(count == 0){
            mf.addError("Token doesn't exist");
            return;
        }


            Map<String, Object> resp = sf.sync()
                    .name("create#Myconfig.Message")
                    .parameter("phoneNumberID",phoneNumber)
                    .parameter("businessID",businessID)
                    .parameter("content",message)
                    .call();


                this.SendMessage(message,businessID,phoneNumber,tokenID, ec);
        }

        public void SendMessage(String content, String busID, String phoneNB,String tokenID , ExecutionContext ec){

        EntityFacade ef = ec.getEntity();
        MessageFacade mf  = ec.getMessage();

      String accessToken =  ef.find("Myconfig.MyConfig").condition("tokenID",tokenID).one().getString("accessToken");


      
            // The URL is constructed without an API version
            String url = "https://graph.facebook.com/" + busID + "/messages";

            // JSON body with 'preview_url' set to false
            String jsonBody = "{"
                    + "\"messaging_product\": \"whatsapp\","
                    + "\"recipient_type\": \"individual\","
                    + "\"to\": \"" + phoneNB + "\","
                    + "\"type\": \"text\","
                    + "\"text\": {"
                    + "\"preview_url\": false,"
                    + "\"body\": \"" + content + "\""
                    + "}"
                    + "}";

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + accessToken)
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            try {
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                System.out.println("Status Code: " + response.statusCode());
                System.out.println("Response Body: " + response.body());
                mf.addMessage("Response Body " + response.body() +"\nStatus Code: " + response.statusCode());
            } catch (IOException | InterruptedException e) {
                mf.addError("Failed , error " + e);
                e.printStackTrace();
            }


        }

        public void StartMessage(ExecutionContext ec){

        //TODO just update the value of the success parameter into Y





        }




    }

