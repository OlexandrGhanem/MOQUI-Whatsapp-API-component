package com.tutorial;

import org.apache.commons.lang3.StringUtils;
import org.moqui.context.ExecutionContext;
import org.moqui.context.MessageFacade;
import org.moqui.context.UserFacade;
import org.moqui.entity.EntityFacade;
import org.moqui.service.ServiceCallSync;
import org.moqui.service.ServiceFacade;
import org.moqui.util.ContextStack;

import java.util.Map;

public class EntityServices {
    public void createFloor(ExecutionContext ec) {

        // shortcuts for convenience
        ContextStack cs = ec.getContext();
        MessageFacade mf = ec.getMessage();
        EntityFacade ef = ec.getEntity();
        ServiceFacade sf = ec.getService();
        UserFacade uf = ec.getUser();

        //mf.addMessage("Hi");
        String floorIDstr;
        int floorID;

        try {
            floorIDstr = (String) cs.getOrDefault("floorID", null);
            floorID = Integer.parseInt(floorIDstr);
        }catch (NumberFormatException | NullPointerException e ){
            mf.addError("Invalid ID");
            return;
        }
        String floorSection = (String) cs.getOrDefault("floorSection",null);
        String floorName = (String) cs.getOrDefault("floorName",null);



        if (StringUtils.isEmpty(floorIDstr) || StringUtils.isBlank(floorIDstr)){
            mf.addError("Invalid ID");
            return;
        }else {
            long count  =  ef.find("tutorial.Floor").condition("floorID",floorID).count();
            if (count > 0){
                mf.addError("ID already exists.");
                return;
            }
        }
        if (!StringUtils.isNotBlank(floorSection)){
            mf.addError(" Floor Section cannot be empty");
            return;
        }

        if (!StringUtils.isNotBlank(floorName)){
            mf.addError("Floor Name cannot be empty");
            return;
        }


        Map<String, Object> resp = sf.sync().name("create#tutorial.Floor")
                .parameter("floorID",floorID)
                .parameter("floorSection",floorSection)
                .parameter("floorName",floorName)
                .call();


        mf.addMessage("Successfully added floor with id " + floorID);
        return;


    }
    public void deleteFloor(ExecutionContext ec){

        ContextStack cs = ec.getContext();
        MessageFacade mf = ec.getMessage();
        EntityFacade ef = ec.getEntity();
        ServiceFacade sf = ec.getService();
        UserFacade uf = ec.getUser();

        String floorIDstr;
        int floorID;

        try {
            floorIDstr = (String) cs.getOrDefault("floorID", null);
            floorID = Integer.parseInt(floorIDstr);
        }catch (NumberFormatException | NullPointerException e ){
            mf.addError("Invalid ID");
            return;
        }

        if (StringUtils.isEmpty(floorIDstr) || StringUtils.isBlank(floorIDstr)){
            mf.addError("Invalid ID");
            return;
        }else {
            long count  =  ef.find("tutorial.Floor").condition("floorID",floorID).count();
            if (count == 0){
                mf.addError("ID doesn't exist");
                return;
            }
        }


        Map<String, Object> resp = sf.sync().name("delete#tutorial.Floor")
                .parameter("floorID",floorID)
                .call();

        mf.addMessage("Successfully deleted floor with id " + floorID);
        return;

    }
    public void updateFloor(ExecutionContext ec){

        ContextStack cs = ec.getContext();
        MessageFacade mf = ec.getMessage();
        EntityFacade ef = ec.getEntity();
        ServiceFacade sf = ec.getService();
        UserFacade uf = ec.getUser();

        String floorIDstr;
        int floorID;

        try {
            floorIDstr = (String) cs.getOrDefault("floorID", null);
            floorID = Integer.parseInt(floorIDstr);
        }catch (NumberFormatException | NullPointerException e ){
            mf.addError("Invalid ID");
            return;
        }
        String floorSection = (String) cs.getOrDefault("floorSection",null);
        String floorName = (String) cs.getOrDefault("floorName",null);



        if (StringUtils.isEmpty(floorIDstr) || StringUtils.isBlank(floorIDstr)){
            mf.addError("Invalid ID");
            return;
        }else {
            long count  =  ef.find("tutorial.Floor").condition("floorID",floorID).count();
            if (count == 0){
                mf.addError("ID doesn't exist");
                return;
            }
        }


        ServiceCallSync resp = sf.sync().name("update#tutorial.Floor")
                .parameter("floorID",floorID);

        if (StringUtils.isNotBlank(floorSection)){
            resp.parameter("floorSection",floorSection);
        }
        if(StringUtils.isNotBlank(floorName)){
            resp.parameter("floorName",floorName);
        }
        resp.call();
        mf.addMessage("Successfully updated floor with id " + floorID);
        return;

    }
    public void createRoom(ExecutionContext ec){

        ContextStack cs = ec.getContext();
        MessageFacade mf = ec.getMessage();
        EntityFacade ef = ec.getEntity();
        ServiceFacade sf = ec.getService();
        UserFacade uf = ec.getUser();

        int roomID, floorID;
        String roomIDstr,floorIDstr;

        try {
            roomIDstr = (String) cs.getOrDefault("roomID", null);
            roomID = Integer.parseInt(roomIDstr);
        }catch (NumberFormatException | NullPointerException e ){
            mf.addError("Invalid room ID");
            return;
        }

        try {
            floorIDstr = (String) cs.getOrDefault("floorID", null);
            floorID = Integer.parseInt(floorIDstr);
        }catch (NumberFormatException | NullPointerException e ){
            mf.addError("Invalid floor ID");
            return;
        }

        if (StringUtils.isEmpty(roomIDstr) || StringUtils.isBlank(roomIDstr)){
            mf.addError("Invalid roomID");
            return;
        }else {
            long count  =  ef.find("tutorial.Room").condition("roomID",roomID).count();
            if (count > 0){
                mf.addError("roomID already exists.");
                return;
            }
        }


        if (StringUtils.isEmpty(floorIDstr) || StringUtils.isBlank(floorIDstr)){
            mf.addError("Invalid ID");
            return;
        }else {
            long count  =  ef.find("tutorial.Floor").condition("floorID",floorID).count();
            if (count == 0){
                mf.addError("floorID doesn't exist.");
                return;
            }
        }
        String roomType = (String) cs.getOrDefault("roomType",null);
        if (!StringUtils.isNotBlank(roomType)){
            mf.addError("Room type cannot be empty");
            return;
        }

        Map<String,Object> resp = sf.sync().name("create#tutorial.Room")
                .parameter("roomID",roomID)
                .parameter("roomType",roomType)
                .parameter("floorID",floorID)
                .call();


        mf.addMessage("Successfully added room with id " + roomID);
        return;
    }

    public void deleteRoom(ExecutionContext ec){
        ContextStack cs = ec.getContext();
        MessageFacade mf = ec.getMessage();
        EntityFacade ef = ec.getEntity();
        ServiceFacade sf = ec.getService();
        UserFacade uf = ec.getUser();

        String roomIDstr;
        int roomID;

        try {
            roomIDstr = (String) cs.getOrDefault("roomID", null);
            roomID = Integer.parseInt(roomIDstr);
        }catch (NumberFormatException | NullPointerException e ){
            mf.addError("Invalid ID");
            return;
        }

        if (StringUtils.isEmpty(roomIDstr) || StringUtils.isBlank(roomIDstr)){
            mf.addError("Invalid ID");
            return;
        }else {
            long count  =  ef.find("tutorial.Room").condition("roomID",roomID).count();
            if (count == 0){
                mf.addError("ID doesn't exist");
                return;
            }
        }
        Map<String, Object> resp = sf.sync().name("delete#tutorial.Room")
                .parameter("roomID",roomID)
                .call();

        mf.addMessage("Successfully deleted room with id " + roomID);
        return;

    }
    public void updateRoom(ExecutionContext ec){
        ContextStack cs = ec.getContext();
        MessageFacade mf = ec.getMessage();
        EntityFacade ef = ec.getEntity();
        ServiceFacade sf = ec.getService();
        UserFacade uf = ec.getUser();

        ServiceCallSync resp = sf.sync().name("update#tutorial.Room");

        int roomID, floorID = 0;
        String roomIDstr,floorIDstr;

        try {
            roomIDstr = (String) cs.getOrDefault("roomID", null);
            roomID = Integer.parseInt(roomIDstr);
        }catch (NumberFormatException | NullPointerException e ){
            mf.addError("Invalid room ID");
            return;
        }

        if (StringUtils.isEmpty(roomIDstr) || StringUtils.isBlank(roomIDstr)){
            mf.addError("Invalid roomID");
            return;
        }else {
            long count  =  ef.find("tutorial.Room").condition("roomID",roomID).count();
            if (count == 0){
                mf.addError("roomID doesn't exists.");
                return;
            }
            resp.parameter("roomID",roomID);

        }



        floorIDstr = (String) cs.getOrDefault("floorID", null);
        if (StringUtils.isNotBlank(floorIDstr)){
            try {
                floorID = Integer.parseInt(floorIDstr);
            }catch (NumberFormatException | NullPointerException e){
                mf.addError("Invalid floorID");
            }
            long count = ef.find("Floor").condition("floorID",floorID).count();
            if (count == 0){
                mf.addError("floorID doesn't exist");
                return;
            }
            resp.parameter("floorID",floorID);
        }


        String roomType = (String) cs.getOrDefault("roomType",null);
        if (StringUtils.isNotBlank(roomType)){
            resp.parameter("roomType",roomType);
        }


        resp.call();
        mf.addMessage("Successfully updated room with id " + roomID);
        return;
    }
    public void createEquipment(ExecutionContext ec){
        ContextStack cs = ec.getContext();
        MessageFacade mf = ec.getMessage();
        EntityFacade ef = ec.getEntity();
        ServiceFacade sf = ec.getService();
        UserFacade uf = ec.getUser();

        int equipmentID, locationID;
        String equipmentIDstr,locationIDstr;

        try {
            equipmentIDstr = (String) cs.getOrDefault("equipmentID", null);
            equipmentID = Integer.parseInt(equipmentIDstr);
        }catch (NumberFormatException | NullPointerException e ){
            mf.addError("Invalid equipment ID");
            return;
        }

        try {
            locationIDstr = (String) cs.getOrDefault("locationID", null);
            locationID = Integer.parseInt(locationIDstr);
        }catch (NumberFormatException | NullPointerException e ){
            mf.addError("Invalid location ID");
            return;
        }

        if (StringUtils.isEmpty(equipmentIDstr) || StringUtils.isBlank(equipmentIDstr)){
            mf.addError("Invalid equipmentID");
            return;
        }else {
            long count  =  ef.find("tutorial.Equipment").condition("equipmentID",equipmentID).count();
            if (count > 0){
                mf.addError("equipmentID already exists.");
                return;
            }
        }


        if (StringUtils.isEmpty(locationIDstr) || StringUtils.isBlank(locationIDstr)){
            mf.addError("Invalid locationID");
            return;
        }else {
            long count  =  ef.find("tutorial.Location").condition("locationID",locationID).count();
            if (count == 0){
                mf.addError("locationID doesn't exist.");
                return;
            }
        }
        String equipmentName = (String) cs.getOrDefault("equipmentName",null);
        if (!StringUtils.isNotBlank(equipmentName)){
            mf.addError("Equipment Name cannot be empty");
            return;
        }

        Map<String,Object> resp = sf.sync().name("create#tutorial.Equipment")
                .parameter("equipmentID",equipmentID)
                .parameter("equipmentName",equipmentName)
                .parameter("locationID",locationID)
                .call();

        mf.addMessage("Successfully added room with id " + equipmentID);
        return;
    }

    public void deleteEquipment(ExecutionContext ec){
        ContextStack cs = ec.getContext();
        MessageFacade mf = ec.getMessage();
        EntityFacade ef = ec.getEntity();
        ServiceFacade sf = ec.getService();
        UserFacade uf = ec.getUser();

        String equipmentIDstr;
        int equipmentID;

        try {
            equipmentIDstr = (String) cs.getOrDefault("equipmentID", null);
            equipmentID = Integer.parseInt(equipmentIDstr);
        }catch (NumberFormatException | NullPointerException e ){
            mf.addError("Invalid ID");
            return;
        }

        if (StringUtils.isEmpty(equipmentIDstr) || StringUtils.isBlank(equipmentIDstr)){
            mf.addError("Invalid ID");
            return;
        }else {
            long count  =  ef.find("tutorial.Equipment").condition("equipmentID",equipmentID).count();
            if (count == 0){
                mf.addError("ID doesn't exist");
                return;
            }
        }
        Map<String, Object> resp = sf.sync().name("delete#tutorial.Equipment")
                .parameter("equipmentID",equipmentID)
                .call();

        mf.addMessage("Successfully deleted equipment with id " + equipmentID);
        return;

    }
    public void updateEquipment(ExecutionContext ec){
        ContextStack cs = ec.getContext();
        MessageFacade mf = ec.getMessage();
        EntityFacade ef = ec.getEntity();
        ServiceFacade sf = ec.getService();
        UserFacade uf = ec.getUser();

        ServiceCallSync resp = sf.sync().name("update#tutorial.Equipment");

        int equipmentID, locationID = 0;
        String equipmentIDstr,locationIDstr;

        try {
            equipmentIDstr = (String) cs.getOrDefault("equipmentID", null);
            equipmentID = Integer.parseInt(equipmentIDstr);
        }catch (NumberFormatException | NullPointerException e ){
            mf.addError("Invalid room ID");
            return;
        }

        if (StringUtils.isEmpty(equipmentIDstr) || StringUtils.isBlank(equipmentIDstr)){
            mf.addError("Invalid equipmentID");
            return;
        }else {
            long count  =  ef.find("tutorial.Equipment").condition("equipmentID",equipmentID).count();
            if (count == 0){
                mf.addError("equipmentID doesn't exists.");
                return;
            }
            resp.parameter("equipmentID",equipmentID);

        }

        locationIDstr = (String) cs.getOrDefault("locationID", null);
        if (StringUtils.isNotBlank(locationIDstr)){
            try {
                locationID = Integer.parseInt(locationIDstr);
            }catch (NumberFormatException | NullPointerException e){
                mf.addError("Invalid locationID");
            }
            long count = ef.find("Location").condition("locationID",locationID).count();
            if (count == 0){
                mf.addError("locationID doesn't exist");
                return;
            }
            resp.parameter("locationID",locationID);
        }

        String equipmentName = (String) cs.getOrDefault("equipmentName",null);
        if (StringUtils.isNotBlank(equipmentName)){
            resp.parameter("equipmentName",equipmentName);
        }

        resp.call();
        mf.addMessage("Successfully updated equipment with id " + equipmentID);
        return;
    }

    public void createLocation(ExecutionContext ec){
        {
            ContextStack cs = ec.getContext();
            MessageFacade mf = ec.getMessage();
            EntityFacade ef = ec.getEntity();
            ServiceFacade sf = ec.getService();
            UserFacade uf = ec.getUser();

            int roomID, locationID;
            String roomIDstr ,locationIDstr;

            try {
                locationIDstr = (String) cs.getOrDefault("locationID", null);
                locationID = Integer.parseInt(locationIDstr);
            }catch (NumberFormatException | NullPointerException e ){
                mf.addError("Invalid location ID");
                return;
            }



            try {
                roomIDstr = (String) cs.getOrDefault("roomID", null);
                roomID = Integer.parseInt(roomIDstr);
            }catch (NumberFormatException | NullPointerException e ){
                mf.addError("Invalid room ID");
                return;
            }



            if (StringUtils.isEmpty(roomIDstr) || StringUtils.isBlank(roomIDstr)){
                mf.addError("Invalid roomID");
                return;
            }else {
                long count  =  ef.find("tutorial.Room").condition("roomID",roomID).count();
                if (count == 0){
                    mf.addError("roomID doesn't exists.");
                    return;
                }
            }


            if (StringUtils.isEmpty(locationIDstr) || StringUtils.isBlank(locationIDstr)){
                mf.addError("Invalid locationID");
                return;
            }else {
                long count  =  ef.find("tutorial.Location").condition("locationID",locationID).count();
                if (count > 0){
                    mf.addError("locationID already exists exist.");
                    return;
                }
            }
            String locationName = (String) cs.getOrDefault("locationName",null);
            if (!StringUtils.isNotBlank(locationName)){
                mf.addError("Location Name cannot be empty");
                return;
            }
            Map<String,Object> resp = sf.sync().name("create#tutorial.Location")
                    .parameter("locationID",locationID)
                    .parameter("locationName",locationName)
                    .parameter("roomID",roomID)
                    .call();

            mf.addMessage("Successfully added room with id " + roomID);
            return;
        }
    }
    public void deleteLocation(ExecutionContext ec){
        {
            ContextStack cs = ec.getContext();
            MessageFacade mf = ec.getMessage();
            EntityFacade ef = ec.getEntity();
            ServiceFacade sf = ec.getService();
            UserFacade uf = ec.getUser();

            String locationIDstr;
            int locationID;

            try {
                locationIDstr = (String) cs.getOrDefault("locationID", null);
                locationID = Integer.parseInt(locationIDstr);
            }catch (NumberFormatException | NullPointerException e ){
                mf.addError("Invalid ID");
                return;
            }

            if (StringUtils.isEmpty(locationIDstr) || StringUtils.isBlank(locationIDstr)){
                mf.addError("Invalid ID");
                return;
            }else {
                long count  =  ef.find("tutorial.Location").condition("locationID",locationID).count();
                if (count == 0){
                    mf.addError("ID doesn't exist");
                    return;
                }
            }
            Map<String, Object> resp = sf.sync().name("delete#tutorial.Location")
                    .parameter("locationID",locationID)
                    .call();

            mf.addMessage("Successfully deleted location with id " + locationID);
            return;

        }

    }
    public void updateLocation(ExecutionContext ec){
        ContextStack cs = ec.getContext();
        MessageFacade mf = ec.getMessage();
        EntityFacade ef = ec.getEntity();
        ServiceFacade sf = ec.getService();
        UserFacade uf = ec.getUser();

        ServiceCallSync resp = sf.sync().name("update#tutorial.Location");

        int locationID, roomID = 0;
        String locationIDstr,roomIDstr;

        try {
            locationIDstr = (String) cs.getOrDefault("locationID", null);
            locationID = Integer.parseInt(locationIDstr);
        }catch (NumberFormatException | NullPointerException e ){
            mf.addError("Invalid location ID");
            return;
        }

        if (StringUtils.isEmpty(locationIDstr) || StringUtils.isBlank(locationIDstr)){
            mf.addError("Invalid locationID");
            return;
        }else {
            long count  =  ef.find("tutorial.Location").condition("locationID",locationID).count();
            if (count == 0){
                mf.addError("locationID doesn't exists.");
                return;
            }
            resp.parameter("locationID",locationID);

        }

        roomIDstr = (String) cs.getOrDefault("roomID", null);
        if (StringUtils.isNotBlank(roomIDstr)){
            try {
                roomID = Integer.parseInt(roomIDstr);
            }catch (NumberFormatException | NullPointerException e){
                mf.addError("Invalid roomID");
            }
            long count = ef.find("Room").condition("roomID",roomID).count();
            if (count == 0){
                mf.addError("roomID doesn't exist");
                return;
            }
            resp.parameter("roomID",roomID);
        }

        String equipmentName = (String) cs.getOrDefault("locationName",null);
        if (StringUtils.isNotBlank(equipmentName)){
            resp.parameter("locationName",equipmentName);
        }

        resp.call();
        mf.addMessage("Successfully updated location with id " + locationID);
        return;
    }
    }
