//package util;
//
//import lombok.extern.slf4j.Slf4j;
//
//import java.io.UnsupportedEncodingException;
//import java.net.URLEncoder;
//import java.nio.charset.StandardCharsets;
//
//@Slf4j
//public class UriComponentsBuilderEx {
//
//    public static void main(String[] args) {
//        String username = "MultipleOrgs&Projects05";
//        String encodedUsername;
//        try {
//            encodedUsername = URLEncoder.encode(username, StandardCharsets.UTF_8.toString());
//        } catch(UnsupportedEncodingException e) {
//            log.error("umm:: username::{}, error::{}", username, e.getMessage());
//            encodedUsername = username;
//        }
//        String url = UriComponentsBuilder
//                .fromHttpUrl("http://www.uri.com")
//                .path("/iam/v1/userProfile")
//                .queryParam("username", encodedUsername)
//                .build()
//                .toString();
//        log.info(url);
//    }
//}
