//package uri;
//
//import org.springframework.web.util.UriComponents;
//import org.springframework.web.util.UriComponentsBuilder;
//
//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
//public class UriComponentsBuilderExample {
//	public static void main(String[] args) {
//        UriComponents uriComponents = UriComponentsBuilder.fromUriString("http://port.equinix.com:80" + "/fabric/i4/port/{any}")
//                .buildAndExpand("1234567890");
//        String url = uriComponents.toUriString();
//        log.info("Fabric i4 port replace projectId URL: {} ", url);
//	}
//}
