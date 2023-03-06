package stream.validation.conn;

import stream.validation.conn.model.AccessPoint;
import stream.validation.conn.model.CompanyProfile;
import stream.validation.conn.model.ConnectionRequest;
import stream.validation.conn.model.ConnectionWorkflowData;
import stream.validation.conn.model.Location;
import stream.validation.conn.model.SideNode;

import java.util.Optional;
import java.util.function.Function;

@FunctionalInterface
public interface ConnectionValidationRule {

    void validate(ConnectionWorkflowData request);

    Function<ConnectionWorkflowData, Optional<SideNode>> optionalZSide = (data) ->
            Optional.ofNullable(data)
                    .map(ConnectionWorkflowData::getConnectionRequest)
                    .map(ConnectionRequest::getZside);

    Function<ConnectionWorkflowData, Optional<Location>> optionalZSideLocation = (data) ->
            optionalZSide.apply(data)
                    .map(SideNode::getAccessPoint)
                    .map(AccessPoint::getLocation);

    Function<ConnectionWorkflowData, Optional<CompanyProfile>> optionalZSideCompanyProfile = (data) ->
            optionalZSide.apply(data)
                    .map(SideNode::getCompanyProfile);
}
