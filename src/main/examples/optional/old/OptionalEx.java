package optional.old;

import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import optional.old.Route.CRHResource;

import static java.util.Optional.ofNullable;

public class OptionalEx {

	public static void main(String[] args) {

		HttpServletRequest httpServletRequest = new TomcatHttpServletRequestImpl();

		Enumeration headerNames1 = httpServletRequest.getHeaderNames();
		
        Map<String, String> requestHeaders1 =
        		(Map<String, String>)
                Collections.list(httpServletRequest.getHeaderNames())
                        .stream()
                        .collect(Collectors.toMap(
                                name -> name,
                                httpServletRequest::getHeader));

		Map<String, String> requestHeaders2 = new HashMap<String, String>();

        Enumeration headerNames2 = httpServletRequest.getHeaderNames();
        while (headerNames2.hasMoreElements()) {
            String key = (String) headerNames2.nextElement();
            String value = httpServletRequest.getHeader(key);
            requestHeaders2.put(key, value);
        }

		Route route = new Route();
		CRHResource crhResource = new CRHResource();
		crhResource.setPath("request_header:USER-PROJECT-ID");
		route.setCrhResource(crhResource);
		List<String> list = Arrays.asList(ofNullable(requestHeaders2).map(header->header.get(route.getCrhResource().getPathValue())).orElse(null));
		System.out.println(list);

	}

}
