package com.ConfigCred;


import org.apache.commons.lang3.StringUtils;
import org.moqui.context.ExecutionContext;
import org.moqui.context.MessageFacade;
import org.moqui.context.UserFacade;
import org.moqui.entity.EntityFacade;
import org.moqui.service.ServiceFacade;
import org.moqui.util.ContextStack;

import java.util.Map;

public class ConfigServices {


    public void createConfig(ExecutionContext ec){
        ContextStack cs = ec.getContext();
        MessageFacade mf = ec.getMessage();
        EntityFacade ef = ec.getEntity();
        ServiceFacade sf = ec.getService();
        UserFacade uf = ec.getUser();

        String accToken = null;

        accToken = (String) cs.getOrDefault("accessToken",null);

        if (StringUtils.isBlank(accToken)){
            mf.addError("Access Token cannot be empty.");
            return;
        }

        Map<String,Object> resp = sf.sync()
                .name("create#Myconfig.MyConfig")
                .parameter("accessToken", accToken)
                .call();


        mf.addMessage("Successfully added Access token with value " + accToken);

    }

    public void deleteConfig(ExecutionContext ec){
        ContextStack cs = ec.getContext();
        MessageFacade mf = ec.getMessage();
        EntityFacade ef = ec.getEntity();
        ServiceFacade sf = ec.getService();
        UserFacade uf = ec.getUser();

        String tokenID = null;

        tokenID = (String) cs.getOrDefault("tokenID",null);

        if (StringUtils.isBlank(tokenID)){
            mf.addError("Access Token cannot be empty.");
            return;
        }

        long count = ef.find("Myconfig.MyConfig").condition("tokenID",tokenID).count();
        if (count == 0){
            mf.addError("Token with ID "+ tokenID +" doesnt exist.");
        }

        Map<String,Object> resp = sf.sync()
                .name("delete#Myconfig.MyConfig")
                .parameter("tokenID", tokenID)
                .call();


        mf.addMessage("Successfully deleted Access token with ID: " + tokenID) ;

    }
}
