package com.bhn.general.entities;

import java.util.Date;
import com.bhn.general.util.Guid;

/**
 * Interface that defines the behaviour of all entities that need to be 
 * persisted to the backend store.
 * 
 */
public interface Persistent {
	
    Guid getEntityId();
    
    void setEntityId(Guid entityId);
    
    Guid getCreatorId();
    
    void setCreatorId(Guid creatorId);
    
    Date getCreatedTimestamp();
    
    void setCreatedTimestamp(Date createdTimestamp);
    
    Guid getUpdaterId();
    
    void setUpdaterId(Guid updaterId);
    
    Date getUpdatedTimestamp();
    
    void setUpdatedTimestamp(Date updatedTimestamp);

}
