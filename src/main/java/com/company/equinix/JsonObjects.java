//package com.equinix;
//
//import annotations.jsonconverter.annotation.JsonElement;
//import com.google.gson.Gson;
//import com.google.gson.JsonObject;
//
//import java.util.List;
//
//public class JsonObjects {
//    public static void main(String[] args) {
//        /*
//        [
//  {
//    "destinationMetro": "SV",
//    "defaultMaxSpeed": "10GB",
//    "maxRemoteSpeedAllowed": "100GB"
//  },
//  {
//    "destinationMetro": "SY",
//    "defaultMaxSpeed": "10GB",
//    "maxRemoteSpeedAllowed": "100GB"
//  },
//  {
//    "destinationMetro": "AM",
//    "defaultMaxSpeed": "10GB",
//    "maxRemoteSpeedAllowed": "100GB"
//  },
//  {
//    "destinationMetro": "LD",
//    "defaultMaxSpeed": "10GB",
//    "maxRemoteSpeedAllowed": "100GB"
//  },
//  {
//    "destinationMetro": "DC",
//    "defaultMaxSpeed": "10GB",
//    "maxRemoteSpeedAllowed": "100GB"
//  },
//  {
//    "destinationMetro": "TR",
//    "defaultMaxSpeed": "10GB",
//    "maxRemoteSpeedAllowed": "100GB"
//  }
//]
//         */
//        //database
//        //JsonObj
//        JsonObject jsonObj = new JsonObject();
//
//        List<ConnMetro> connMetros = ;
//
//    }
//
//    private static ConnMetro mapper(JsonObject dbObj) {
//        ConnMetro connMetro = new ConnMetro();
//        JsonObject jsonObj = new JsonObject();
//        connMetro.destinationMetro = jsonObj.get("destinationMetro");
//        Gson gson = new Gson();
//        gson.fromJson("", ConnMetro.class);
//        return connMetro;
//    }
//
//
//    private static class ConnMetro {
//        @JsonElement("destinationMetro")
//        String destinationMetro;
//        String defaultMaxSpeed;
//        String maxRemoteSpeedAllowed;
//    }
//}
