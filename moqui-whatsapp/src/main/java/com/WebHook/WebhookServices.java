package com.WebHook;

import org.apache.commons.lang3.StringUtils;
import org.moqui.context.ExecutionContext;
import org.moqui.context.MessageFacade;
import org.moqui.context.UserFacade;
import org.moqui.entity.EntityFacade;
import org.moqui.service.ServiceFacade;
import org.moqui.util.ContextStack;

public class WebhookServices {



    public void VerifyResponse(ExecutionContext ec){
        ContextStack cs = ec.getContext();
        MessageFacade mf = ec.getMessage();
        EntityFacade ef = ec.getEntity();
        ServiceFacade sf = ec.getService();
        UserFacade uf = ec.getUser();

        String mode , verify_token, challenge;

        String ver_token = "vibecode";


        mode = (String)cs.getOrDefault("mode", null);
        if (StringUtils.isBlank(mode)) {
            mf.addError("mode can't be blank");
            return;
        }

        verify_token = (String) cs.getOrDefault("verify_token",null);

        if (StringUtils.isBlank(verify_token)) {
            mf.addError("verify_token can't be blank");
            return;
        }

        challenge = (String) cs.getOrDefault("challenge",null);

        if (StringUtils.isBlank(challenge)) {
            mf.addError("challenge can't be blank");
            return;
        }


        if (mode.equals("subscribe") && verify_token.equals(ver_token)){
            //valid
            ec.getWeb().getSession().setAttribute("challenge",Integer.valueOf(challenge));
        }






    }

    public void EventResponse(String object, Object[] entry,String id, String[] changed_fields, Object[] changes , int time){



    }

}


