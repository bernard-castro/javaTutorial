package ofr;

import java.util.List;

import com.bhn.general.entities.SimpleEntity;

public class OFR extends SimpleEntity {

	private static final long serialVersionUID = -4458289676688119969L;

	/** The name of the printer */
	public String printerName;

	/** The sequence number */
	public String sequenceNumber;

	/** The name of the file */
	public String filename;

	/**
	 * Collection of FulfillmentOrder orders
	 * One-to-many
	 */
	public List<FulfillmentOrder> fulfillmentOrders;
}
