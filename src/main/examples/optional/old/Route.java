package optional.old;

import org.apache.commons.lang3.StringUtils;

import lombok.Data;

@Data
public class Route {

    private String name;

    private String url;

    private boolean genericRoute;

    private boolean noAuth;

    private boolean requestBodyRequired;

    private boolean isAltRoute;

    private boolean crhEnabled;

    private CRHResource crhResource;

    private String[] queryParams;

    @Data
    public static class CRHResource {
        public enum ResourceLocation {
            REQUEST_BODY, REQUEST_QUERY, REQUEST_HEADER, REQUEST_URL
        }
        private String path;
        private String type;
        private boolean required;

        public String getPathValue() {
            return StringUtils.substringAfter(path,":");
        }

        public ResourceLocation getPathLocation() {
            return ResourceLocation.valueOf(StringUtils.substringBefore(path.toUpperCase(),":"));

        }

    }


}
