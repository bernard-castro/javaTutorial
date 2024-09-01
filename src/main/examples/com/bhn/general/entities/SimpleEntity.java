package com.bhn.general.entities;

import java.util.Date;

import net.sf.oval.constraint.Length;

import com.bhn.general.util.Guid;


/**
 * This abstract class should be inherited by all root-level business entities
 * that do not have summary and details sections.
 *
 */
public abstract class SimpleEntity extends Entity implements Persistent {

	private static final long serialVersionUID = 2842554724256368266L;

	/**
     * The primary key for the entity.
     */
    public Guid entityId;

    /**
     * The primary key of the person that created the entity.
     */
    public Guid creatorId;


    /**
     * The primary key of the person that last updated the entity.
     */
    public Guid updaterId;

    /**
     * The date and time that the entity was created.
     */
    public Date createdTimestamp;


    /**
     * The date and time that the entity was last updated.
     */
    public Date updatedTimestamp;

    /**
     * Any notes associated with the last update of the entity.
     */
    @Length(max=255)
    public String notes;


	@Override
	public Guid getEntityId() {
		return this.entityId;
	}
	
	@Override
	public void setEntityId(Guid entityId) {
		this.entityId = entityId;
		
	}
	
	@Override
	public Guid getCreatorId() {
		return this.creatorId;
	}
	
	@Override
	public void setCreatorId(Guid creatorId) {
		this.creatorId = creatorId;
		
	}
	
	@Override
	public Date getCreatedTimestamp() {
		return this.createdTimestamp;
	}
	
	@Override
	public void setCreatedTimestamp(Date createdTimestamp) {
		this.createdTimestamp = createdTimestamp;
		
	}
	
	@Override
	public Guid getUpdaterId() {
		return this.updaterId;
	}
	
	@Override
	public void setUpdaterId(Guid updaterId) {
		this.updaterId =  updaterId;
	}
	
	@Override
	public Date getUpdatedTimestamp() {
		return this.updatedTimestamp;
	}
	
	@Override
	public void setUpdatedTimestamp(Date updatedTimestamp) {
		this.updatedTimestamp = updatedTimestamp;
	}
}
