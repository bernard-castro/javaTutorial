package stream.validation.conn.error;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public enum ErrorType {

    /**
     * Error Code Ranges:
     * Fabric Gateway Validation errors code range (EQ-3142011 - EQ-3142100)
     * A side Validation errors code range (EQ-3142101 - EQ-3142200)
     * Z Side Validation errors code range (EQ-3142201 - EQ-3142300)
     * Service Profile Validation errors code range (EQ-3142301 - EQ-3142400)
     * Common Validator errors code range (EQ-3142401 - EQ-3142600)
     * Non-Generic Service Profile Validation errors code range (EQ-3142601 - EQ-3142700)
     * VC Migration Validation errors code range (EQ-3142701 - EQ-3142800)
     * VC Offline Validation errors code range (EQ-3142801 - EQ-3142900)
     */


    /**
     * Fabric Gateway Validation errors code range (EQ-3142011 - EQ-3142100)
     */
    FABRIC_GATEWAY_NOT_FOUND("EQ-3142011", "No Fabric Gateway found for the uuid provided"),
    FABRIC_GATEWAY_INVALID_STATE("EQ-3142012", "Fabric Gateway is not in PROVISIONED state"),
    FABRIC_GATEWAY_INVALID_METRO("EQ-3142013", "Invalid metro for gateway connection"),
    FABRIC_GATEWAY_INVALID_ENCAPSULATION("EQ-3142014", "Only either QINQ or DOT1Q port encapsulations are allowed for Fabric Gateway connections"),
    FABRIC_GATEWAY_INVALID_ACCESSPOINT_UUID("EQ-3142015"," access point uuid (platform) is mandatory for processing Fabric Gateway connection "),
    FABRIC_GATEWAY_INVALID_FG_PORT_PROJECT_MAPPING("EQ-3142016"," create connection request, FG, z-side port projectids should be same "),
    FABRIC_GATEWAY_INVALID_FG_PROJECT_MAPPING("EQ-3142017","Create connection request and FG projectIds should be same"),


    /**
     * A side Validation errors code range (EQ-3142101 - EQ-3142200)
     */
    DUPLICATE_ASIDE_VLAN("EQ-3142102", "This Connection either has a duplicate A-side VLAN ID for the port or the VLAN ID is being deleted and should be available soon."),
    INVALID_SPEED("EQ-3142103", "Invalid bandwidth value"),
    INVALID_A_SIDE_PORT_PRIORITY("EQ-3142104", "Port does not belong to expected priority"),
    INVALID_PORT_ENCAPSULATION("EQ-3142105", "Invalid port encapsulation"),
    INVALID_PORT_METRO("EQ-3142106", "Ports do not present in same metro"),
    INVALID_PORT_BUYOUT("EQ-3142107", "Ports do not have same type(buyout/standard)"),
    PRIMARY_PORT_REQUIRED("EQ-3142108", "For redundant connections, secondary buyer port can only be used for secondary connections"),
    SECONDARY_PORT_REQUIRED("EQ-3142109", "For redundant connections, primary buyer port can only be used for primary connections"),
    ASIDE_EXISTING_ACCESS_EPL_CONNECTION("EQ-3142110", "Aside port has existing E-Access connection and cannot be used for other type connection"),
    ASIDE_EXISTING_NON_ACCESS_EPL_CONNECTION("EQ-3142111", "Aside port has existing non E-Access connection and cannot be used for E-Access connection"),

    /**
     * Z Side Validation errors code range (EQ-3142201 - EQ-3142300)
     */
    INVALID_PORT_SPEED("EQ-3142201", "Selected speed is not supported by provider in the selected location"),
    INVALID_Z_SIDE_PORT_PRIORITY("EQ-3142202", "Port does not belong to expected priority"),
    INVALID_REMOTE_PORT("EQ-3142203","Invalid metro port"),
    DUPLICATE_ZSIDE_VLAN("EQ-3142205", "This Connection either has a duplicate Z-side VLAN ID for the port or the VLAN ID is being deleted and should be available soon."),
    INVALID_COMPANY_PROFILE("EQ-3142207", "Invalid or empty company profile"),
    INVALID_METRO("EQ-3142208", "Invalid or empty metro"),
    CONNECTION_SELLER_PORT_BANDWIDTH_NOT_AVAILABLE("EQ-3142209", "Seller port doesn't have bandwidth available to update connection."),
    INVALID_COMPANY_PROFILE_USER("EQ-3142210", "User does not match company profile organization"),
    CLOUDREACH_REQ_FIELD("EQ-3142211", "Required field for cloud reach scenario"),
    METROS_NOT_CONNECTED("EQ-3142213", "Metros are not remotely connected"),
    ZSIDE_UNTAGGED_PRIMARY_SECONDARY_PORT_UUID_CANNOT_BE_EQUAL("EQ-3142215","Port cannot be the same for primary and secondary connection"),
    ZSIDE_EXISTING_ACCESS_EPL_CONNECTION("EQ-3142216", "Zside port has existing E-Access connection and cannot be used for other type connection"),
    ZSIDE_EXISTING_NON_ACCESS_EPL_CONNECTION("EQ-3142217", "Zside port has existing non E-Access connection and cannot be used for E-Access connection"),
    ZSIDE_PORT_IN_REQUEST_NOT_FOUND("EQ-3142218", "Zside port not found in the request."),
    ZSIDE_PORT_NOT_IN_AMCRH_USER_PROJECTS("EQ-3142219", "Zside port does not exists in AM/CRH user projects with PLACE_VC_ORDER permission."),
    ZSIDE_SP_NOT_FOUND_IN_ENTITY("EQ-3142220", "Zside service profile not found in connection entity."),
    ZSIDE_SP_NOT_IN_AMCRH_USER_CRH_SP_LIST("EQ-3142219", "Zside service profile is not in AM/CRH user's CRH service profile list."),
    UNTAGGED_CONNECTION_ALREADY_EXISTS_ON_PORT("EQ-3142220", "Given zside port already has active untagged connection."),


    /**
     * Service Profile Validation errors code range (EQ-3142301 - EQ-3142400)
     */
    SERVICE_PROFILE_NOT_FOUND("EQ-3142301", "Given profile does not exist"),
    SELLER_DOES_NOT_EXIST("EQ-3142302", "CSP does not exist in required seller metro"),
    REDUNDANCY_NOT_ALLOWED("EQ-3142303","Only Primary connection allowed for this CSP"),
    INVALID_PROFILE_TYPE("EQ-3142304", "Private connections are not allowed on public profiles"),
    PORTS_NOT_PRESENT_IN_PROFILE("EQ-3142305", "Port not present in profile"),
    UNSUPPORTED_SERVICE_PROFILE_BANDWIDTH("EQ-3142306", "Requested bandwidth is not supported by service profile"),
    REMOTE_CONNECTION_NOT_ALLOWED("EQ-3142307", "Remote connection is not allowed for this service profile"),
    SERVICE_PROFILE_REQUIRES_AUTH_KEY("EQ-3142308", "Authentication key is required"),
    INVALID_SELLER_SIDE_VLAN("EQ-3142311", "Connection has duplicate zSide VLAN ID or the same VLAN ID is in the process of being deleted and should be freed up soon"),
    AUTH_KEY_MAX_SPEED_LIMIT("EQ-3142312","Given Speed is not allowed For the Auth Key you selected"),
    SERVICE_PROFILE_IS_NOT_ACTIVE("EQ-3142313","Service profile is not in active(approved) state"),
    REDUNDANCY_REQUIRED("EQ-3142314","Not allowed as CSP wants redundancy in new connection"),
    SELLER_REGION_REQUIRED("EQ-3142315", "Seller region required"),
    INVALID_SELLER_REGION("EQ-3142316", "Seller region is not valid"),
    VIRTUAL_DEVICES_NOT_PRESENT_IN_PROFILE("EQ-3142318", "Virtual Device not present in profile"),
    PROFILE_IS_NOT_ELIGIBLE_FOR_CONNECTION("EQ-3142319", "Service profile does not allow required connection type"),


    /**
     * Common Validator errors code range (EQ-3142401 - EQ-3142600)
     */
    USER_ACCOUNT_NOT_AUTHORIZED("EQ-3142401","Your account isn't authorized to perform this task. Contact your administrator for assistance."),
    PORT_DONT_HAVE_CREATE_CONNECTION_PERMISSION("EQ-3142402", "Do not have create connection permission on this port"),
    INVALID_PO_NUMBER("EQ-3142403","System is unable to validate the Purchase Order number"),
    REQUIRED_FIELD_PURCHASE_ORDER_NUMBER("EQ-3142404", "Missing purchase order number for PO bearing account"),
    INVALID_CONNECTION_PURCHASE_ORDER("EQ-3142405","We cannot find the purchase order number,Please verify that a valid purchase order number has been entered."),
    INVALID_PURCHASE_ORDER_LENGTH("EQ-3142406","Invalid Purchase order Number length"),
    INVALID_PORT_UUID("EQ-3142407", "Unable to fetch port details"),
    VLAN_NOT_AVAILABLE("EQ-3142408", "The entered VLAN is not available, please enter another VLAN."),


    INVALID_VALUE("EQ-3142501", "Invalid argument value passed"),
    INTERNAL_ERROR("EQ-3142502", "System is unable to process the request at this time due to some internal error."),
    INVALID_ARGUMENT("EQ-3142503", "Invalid argument passed"),
    VLAN_INNERTAG_REQUIRED("EQ-3142504", "Vlan inner tag required"),
    INVALID_WORKFLOW_TYPE("EQ-3142505", "Invalid Workflow type"),
    INVALID_REQUEST_FIELD("EQ-3142506", "Invalid request"),
    I4_PORT_SERVICE_CALL_FAILURE("EQ-3142507", "Port service call failed"),
    SPEED_LIMIT_EXCEEDED("EQ-3142508", "Speed limit exceeded"),
    CONNECTION_ALREADY_DELETED("EQ-3142509", "Connection already deleted"),
    CONNECTION_IN_TRANSIENT_STATE("EQ-3142510", "Connection is in transient state"),
    CONNECTION_ALREADY_APPROVED("EQ-3142511", "Connection already approved"),
    CONNECTION_ALREADY_REJECTED("EQ-3142512", "Connection already rejected"),
    INVALID_CONNECTION_STATUS("EQ-3142513", "Connection is in invalid state"),
    REDUNDANCY_GROUP_REQUIRED("EQ-3142514", "Redundancy group is required"),
    REDUNDANCY_PRIORITY_REQUIRED("EQ-3142515", "Redundancy priority is required"),
    INVALID_REDUNDANCY_GROUP("EQ-3142516", "Invalid redundancy group"),
    INVALID_REDUNDANCY_PRIORITY("EQ-3142517", "Invalid redundancy priority"),
    REQUIRED_FIELD("EQ-3142518", "Required field"),
    INVALID_CONNECTION_ID("EQ-3142519", "Connection does not exist or do not belong to user,Please check connection Id"),
    MISSING_SERVICE_PROFILE_METADATA("EQ-3142520", "Missing service profile metadata required for processing the API request"),
    I4_PORT_SEARCH_SERVICE_CALL_FAILURE("EQ-3142521", "Get virtual port by name call failed"),
    DUPLICATE_CONNECTION_NAME("EQ-3142522", "Same Name cannot be used for redundant connection"),
    CONNECTION_ALREADY_PROVISIONED("EQ-3142523", "Connection already provisioned"),
    CONNECTION_UPDATE_IN_PROGRESS("EQ-3142524", "Update on this connection is in progress. We will notify you when it is complete."),
    CONNECTION_MIGRATION_OR_BANDWIDTH_UPDATED_IN_24HR("EQ-3142525", "You may only submit one Connection migration or bandwidth change request every 24 hours because Equinix bills on a daily basis. Please re-submit this request again once that period has elapsed."),
    INVALID_CONNECTION_ACTION("EQ-3142526", "Invalid connection action"),
    INVALID_WORKFLOW_SUB_TYPE("EQ-3142527", "Invalid Workflow sub type"),
    INVALID_CONNECTION_FOR_BANDWIDTH_APPROVAL("EQ-3142528", "Invalid connection for bandwidth approval"),
    CONNECTION_UPDATE_REJECT_COMMENT_MISSING("EQ-3142529", "Reject comment is missing. Please provide it to reject the bandwidth update."),
    TOKEN_DOEST_NOT_EXIST("EQ-3142530", "Token does not exist, Please enter valid Token Id"),
    INVALID_SERVICE_TOKEN_FORMAT("EQ-3142531", "ServiceToken provided is in Invalid Format, Please enter valid ServiceToken"),
    INVALID_TOKEN_STATUS("EQ-3142532", "Token with Invalid Status to create connection, Please enter valid ServiceToken"),
    INVALID_TOKEN_TYPE("EQ-3142533", "Token with Invalid Type to create connection, Allowed types are VC_TOKEN"),
    INVALID_CONNECTION_TYPE("EQ-3142534", "Token with Invalid Connection Type to create connection, Allowed types are EVPL_VC"),
    TOKEN_SPEED_MISMATCH("EQ-3142535", "The connection bandwidth provided in the connection request exceeds the bandwidth Limit on ServiceToken"),
    METRO_MISMATCH("EQ-3142536", "Remote connection cannot be created with the provided ServiceToken"),
    INVALID_ISSUER_SIDE("EQ-3142537", "Token with Invalid Issuer Side to create connection"),
    CONNECTION_NOT_APPLICABLE("EQ-3142538",  "Action not applicable."),
    INVALID_CONNECTION_NAME_LENGTH("EQ-3142539", "Invalid connection name length"),
    INVALID_CONNECTION_NAME_PATTERN("EQ-3142540", "Invalid connection name pattern"),
    DUPLICATE_CONNECTION_SPEED("EQ-3142541", "Requested bandwidth is same as current bandwidth."),
    SPEED_NOT_AVAILABLE_IN_SUPPORTED_BANDWIDTHS("EQ-3142542", "Selected bandwidth is not supported by ZSide Service Token Vendor"),
    INVALID_UPDATE_OP_OR_PATH("EQ-3142543", "Invalid update op or path"),
    CONNECTION_UPDATE_NOT_ALLOWED("EQ-3142544", "Update on this connection is not currently supported."),
    INVALID_FORWARD_INVITATION_CONNECTION_REQUEST("EQ-3142545", "Given email address already exists in eligible approver list"),
    INVITATION_INTERNAL_ERROR("EQ-3142546", "System is unable to process invitation due to internal error."),
    RESEND_FORWARD_ALLOWED_ONLY_FOR_INVITATION_CONNECTION("EQ-3142548", "Resend or Forward action can be performed only on invitation based connections."),
    INVALID_DATA_TYPE("EQ-3142549", "Invalid data type"),
    I3_PORT_SEARCH_SERVICE_CALL_FAILURE("EQ-3142550", " Get virtual port by query parameters accountUcmId,product and metro code call failed "),
    INVALID_VIRTUAL_DEVICE_UUID("EQ-3142552", "Virtual Device is not valid to create connection, Please enter valid virtualDevice"),
    INVALID_VIRTUAL_DEVICE_CONFIG("EQ-3142553", "Virtual Device with invalid config to create connection, Please enter valid virtualDevice"),
    VIRTUAL_DEVICE_CONFIG_NOT_FOUND("EQ-3142554", "Virtual Device config not found for the given virtualDevice, Please enter valid virtualDevice"),
    VLAN_INNERTAG_NOT_REQUIRED("EQ-3142555", "Vlan inner tag not required"),
    INVALID_CONNECTION_REQUEST("EQ-3142556", "Fabric Gateway connections are only enabled for AmCrh(pilot) users"),
    FABRIC_GATEWAY_SERVICE_CALL_FAILURE("EQ-3142557", " Fabric Gateway service call failed for unknown reasons "),
    PAYLOAD_SYNTAX_ERROR("EQ-3142558", "Json syntax error, please check request body"),
    PORT_DOES_NOT_BELONGS_TO_USER("EQ-3142559", "Port does not exist or not belong to user"),
    CONNECTION_NAME_IS_SAME("EQ-3142560", "Connection name requested for change is the same existing name."),
    CONNECTION_UPDATE_REJECT_COMMENT_MORE_THAN_500("EQ-3142561", "Reject comment length should not exceed 500 characters."),
    INTERFACE_NOT_FOUND("EQ-3142562", "Interface details not found for the given virtualDevice, Please enter valid virtualDevice"),
    INVALID_INTERFACE_ID("EQ-3142563", "Interface Id is not valid to create connection, Please enter valid interface Id."),
    INVALID_INTERFACE_TYPE("EQ-3142564", "Interface Type is not valid to create connection, Allowed types are CLOUD and NETWORK"),
    INTERFACE_NOT_AVAILABLE("EQ-3142565", "Interface is not available for creating the connection, Please enter valid virtualDevice"),
    VIRTUAL_DEVICE_NOT_FOUND("EQ-3142566", "Virtual Device not found, Please enter a valid virtualDevice"),
    METHOD_NOT_SUPPORTED("EQ-3142569", "Method not supported, Please check the URL passed"),
    DUPLICATE_VLAN("EQ-3142570", "Connection has duplicate VLAN ID for port or the same VLAN ID is in the process of being deleted and should be freed up soon"),
    L2_PROFILE_UPDATE_NAME_OR_BANDWIDTH_NOT_ALLOWED("EQ-3142571", "Update name or bandwidth with L2_PROFILE zSide.type now allowed."),
    CONNECTION_NOT_SUPPORTED("EQ-3142572","This service is not supported at this time"),
    CONNECTION_UPDATE_JSON_PATCH_FAILED("EQ-3142573","System is unable to process the request at this time due to some internal error."),
    /**
     * Non-Generic Service Profile Validation errors code range (EQ-3142601 - EQ-3142700)
     */
    AUTH_KEY_VALIDATION_ERROR("EQ-3142601", "Error while validating Authorization Key"),
    AUTH_KEY_PORT_ERROR("EQ-3142602", "No ports found for the given Authorization Key"),
    AUTH_KEY_PORT_PROVIDER_PRIMARY_PORT_NOT_FOUND("EQ-3142603", "Provider primary port name '%s' not configured for given authorization key or not found"),
    AUTH_KEY_PORT_PROVIDER_SECONDARY_PORT_NOT_FOUND("EQ-3142604", "Provider secondary port name '%s' not configured for given authorization key or not found"),
    AUTH_KEY_METRO_ERROR("EQ-3142605", "Authorization key does not match the destination Metro. Please verify the Authorization key"),
    AUTH_KEY_UNIQ_FOUND("EQ-3142608", "Authorization key has already active connection, can't have more than one active connection for this Authorization key"),
    AUTH_KEY_NAMED_TAG_ERROR("EQ-3142609", "Error while validating Authorization Key, Peering Type / namedTag already in use"),
    AUTH_KEY_QNQ_PORT_EXISTS("EQ-3142610", "You can create up to two Azure redundant connections from Dot1Q ports or you can create only one Azure redundant connections from QinQ ports with one Service Key. Creating connections from Dot1Q and QinQ ports with the same Service Key is not allowed."),
    AUTH_KEY_EXCEEDS_MAXCOUNT("EQ-3142611", "You can create up to two Azure redundant connections from Dot1Q ports or you can create only one Azure redundant connections from QinQ ports with one Service Key. Creating connections from Dot1Q and QinQ ports with the same Service Key is not allowed."),
    PLATFORM_API_CALL_FAILED("EQ-3142612", "System is unable to process the request at this time due to some internal error."),
    AUTHKEY_REGEX_MISSMATCH("EQ-3142613", "Authentication key pattern did not match regex specification"),
    PLATFORM_API_CALL_NO_RESPONSE("EQ-3142617", "System is unable to process the request at this time due to some internal error"),
    PLATFORM_API_CALL_FAILED_UNKNOWN("EQ-3142618", "System is unable to process the request at this time due to some internal error"),
    REQUIRED_PEERING_TYPE("EQ-3142619", "Peering type is required"),
    INVALID_PEERING_TYPE("EQ-3142620", "Invalid peering type"),
    NOT_REQUIRED_PEERING_TYPE("EQ-3142621", "Peering type is not required"),
    MISMATCH_IN_ENCAPSULATION("EQ-3142622", "Creating connections from Dot1Q and QinQ ports with the same Service Key is not allowed"),

    /**
     * VC Migration Validation errors code range (EQ-3142701 - EQ-3142800)
     */
    VC_MIGRATION_INVALID_USER("EQ-3142701", "User not authorized to migrate connection"),
    VC_MIGRATION_CONNECTION_NOT_PROVISIONED("EQ-3142702", "Can only migrate Provisioned connection"),
    VC_MIGRATION_DIFFERENT_METRO("EQ-3142703", "Can not migrate to different Metro"),
    VC_MIGRATION_DIFFERENT_ENCAPSULATION("EQ-3142704", "Can not migrate to different Encapsulation Type"),
    VC_MIGRATION_DIFFERENT_BUYOUT("EQ-3142705", "Can not migrate to different Port Type (Standard-Buyout)"),
    VC_MIGRATION_DIFFERENT_PORT_PRIORITY("EQ-3142706", "Can not migrate to different Port Priority"),
    VC_MIGRATION_BANDWIDTH_NOT_AVAILABLE("EQ-3142707", "Port does not have bandwidth available to migrate connection(s)"),
    VC_MIGRATION_DIFFERENT_PORT("EQ-3142708", "Source and Destination ports cannot be same"),
    VC_MIGRATION_UNABLE_RESERVE_VLAN("EQ-3142710", "Unable to reserve/generate VLAN"),
    VC_MIGRATION_PORT_INFORMATION("EQ-3142711", "Unable to fetch port information"),
    VC_MIGRATION_VALUE_MISSING("EQ-3142715" ,"Values missing for comparison"),
    VC_MIGRATION_DUPLICATE_VLAN("EQ-3142717", "Unable to reserve VLAN"),
    VC_MIGRATION_WITH_SECOND_CONN_ON_PRIMARY_PORT("EQ-3142718", "Single port redundancy: This migration would leave a secondary connection alone on a primary port" ),
    VC_MIGRATION_WITH_PRIMARY_CONN_ON_SECONDARY_PORT("EQ-3142719", "Single port redundancy: This migration would leave a primary connection alone on a secondary port" ),
    VC_MIGRATION_ENCAPSULATION_UNTAGGEDEPL("EQ-3142720", "Can not migrate to untagged EPL Encapsulation Type"),
    VC_MIGRATION_PORT_PERMISSION("EQ-3142721", "User does not have permission to migrate connection to this port"),
    VC_MIGRATION_PORT_SERVICE_PROFILE("EQ-3142724", "Port does not belong to the service profile"),
    VC_MIGRATION_CONNECTION_TYPE_NOT_SUPPORTED("EQ-3142725", "Given connection is not eligible for VC migration"),
    VC_MIGRATION_PORT_ACCOUNT("EQ-3142726", "Can not migrate to port belonging to different Billing account"),
    VC_MIGRATION_PORT_SPEED("EQ-3142727", "Port speed can not be less than Connection speed"),
    VC_MIGRATION_CONNECTION_TYPE("EQ-3142728", "legacy connections are not supported for migration, please contact support for more information."),
    VC_MIGRATION_PORT_CUSTORG("EQ-3142729", "Can not migrate to port belonging to different CustOrg"),
    VC_MIGRATION_MIGRATE_ACTION_TYPE("EQ-3142731", "Invalid Connection Action Type to trigger migration retry, allowed type is MIGRATION_EVPL_VC"),
    VC_MIGRATION_DATA_INCONSISTENCY("EQ-3142732", "Data inconsistency for existing port, value in database and from Port api are different"),


    /**
     * NFV Error codes
      */
    MAXIMUM_TRIAL_CONNECTION("EQ-4014118", "Maximum Trial Device Connections Created");

    public final String errorCode;
    public final String errorMessage;

    ErrorType(String errorCode, String errorMessage) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }
}
