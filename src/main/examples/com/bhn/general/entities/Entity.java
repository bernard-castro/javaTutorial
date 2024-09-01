package com.bhn.general.entities;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.List;

import com.bhn.general.entities.jackson.EntityObjectMapper;


/**
 * This abstract class allows all business entities that inherit from it to support standard
 * Object class methods and entity attributes.
 *
 */
public abstract class Entity implements Cloneable, Serializable {

    static final long serialVersionUID = 1L;

    private static final EntityObjectMapper mapper = new EntityObjectMapper().enableIndent();

     /**
     * This method returns a string containing a structured, human readable version of the entity.
     *
     * @return The string version of the entity.
     */
    @Override
    public final String toString() {
        String repr = "";
        try {
            repr = mapper.writeValueAsString(this);
        } catch (IOException e) {
			throw new RuntimeException("Attempt to map entity to string failed", e);
		}
        return repr;
    }

    /**
     * This method determines whether or not two entities are equal.  Two entities are equal if all their
     * attributes and sub-entities are equal.
     *
     * @param object The object to be compared with this entity.
     * @return Whether or not the two entities are equal.
     */
    @Override
    public final boolean equals(Object object) {
        if (object == null) return false;
        if (this == object) return true;
        if (! (object instanceof Entity)) return false;
        Entity that = (Entity) object;
        return this.toString().equals(that.toString());
    }


    /**
     * This method returns a deep copy of the entity.  It is not very efficient and should be used sparingly,
     * primarily during unit testing.
     *
     * @return A copy of the entity.
     */
    public final Entity copy() {
        Entity result = (Entity) clone();
        return result;
    }


    /**
     * This method should work for all entities.  However, it is very inefficient and should only be used sparingly
     * and for unit testing.
     *
     * @return An exact copy of the entity.
     */
    @Override
    protected final Object clone() {
        Object result = null;
        try {
            ByteArrayOutputStream bout = new ByteArrayOutputStream();
            ObjectOutputStream cout = new ObjectOutputStream(bout);
            cout.writeObject(this);
            cout.flush();
            cout.close();
            byte[] bytes = bout.toByteArray();

            ByteArrayInputStream bin = new ByteArrayInputStream(bytes);
            ObjectInputStream cin = new ObjectInputStream(bin);
            result = cin.readObject();
            cin.close();
        } catch (IOException e) {
            throw new RuntimeException("Attempt to clone an entity failed", e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Attempt to clone an entity failed", e);
        }
        return result;
    }


    /**
     * This method will return an exception since an <code>Entity</code> does not contain an entityId.
     */
    @Override
    public int hashCode() {
        throw new RuntimeException("Cannot hash an entity that does not have an entity identifier.");
    }

    
    /**
     * This method validates the entity based on the OVal annotations on the attributes in the concrete entity class.
     *
     * @throws InvalidEntityException One or more attributes for this entity class violate the annotated constraints.
     */
    public void validate() throws InvalidEntityException {
        List<ErrorDetails> violations = ValidationHelper.validate(this);
        if (violations.isEmpty()) return; // no violations
        InvalidEntityException exception = new InvalidEntityException("service.invalid.entity", violations);
        throw exception;
    }
    // initialize OVal to use the SLF4J logger implementation
    static {
        net.sf.oval.internal.Log.setLoggerFactory(new net.sf.oval.logging.LoggerFactorySLF4JImpl());
    }

}
