package ofr;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.bhn.general.entities.SimpleEntity;
import com.bhn.general.util.Guid;

public class FulfillmentOrder extends SimpleEntity {

	private static final long serialVersionUID = -399975822005428460L;

	/** The external order unique identifier */
	public Guid externalOrderId;

	/** Date of order */
	public Date orderDate;

	/** Source */
	public String source;

	/** Mercahnt ID */
	public String MID;

	/** Purchase Order Number */
	public String PONumber;

	/** Subtotal */
	public BigDecimal orderSubtotal;

	/** Total */
	public BigDecimal orderTotal;

	/**
	 * Collection of Status objects
	 * One-to-many
	 */
	public List<Status> statuses;

	/**
	 * Collection of OrderLineItem objects
	 * One-to-many
	 */
	public List<OrderLineItem> orderLineItems;

	/**
	 * Collection of Error objects
	 * Zero-to-many
	 */
	public List<Error> errors;

}
