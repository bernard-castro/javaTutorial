package webService;

//import org.apache.axis2.context.ConfigurationContext;
//import org.apache.axis2.context.ConfigurationContextFactory;
//
//import com.mercury.itg.ws.dm.client.DeleteRequestsDocument;
//import com.mercury.itg.ws.dm.client.DeleteRequestsResponseDocument;
//import com.mercury.itg.ws.dm.client.DemandServiceStub;
//import com.mercury.itg.ws.dm.client.Identifier;

public class ExampleDeleteRequests {
//	   protected ConfigurationContext ctx = null;
//
//	   public ExampleDeleteRequests() {
//	      String repositoryPath = System.getProperty("client.repository.dir");
//	      String axis2 = repositoryPath + "/conf/client-axis2.xml";
//	      try {
//	         ctx = ConfigurationContextFactory.createConfigurationContextFromFileSystem(repositoryPath, axis2);
//	      } catch (Exception e) {
//	         e.printStackTrace();
//	      }
//	   }
//
//	   /**
//	    * The main program
//	    */
//	   public static void main(String[] args) throws Exception {
//
//	      // parameter for demo purpose
//	      String serviceURL = "http://localhost:8080/itg/ppmservices/DemandService";
//	      String[] requestIds = {"30450", "30420", "30361", "30362"};
//	      
//	      // get the request
//	      (new ExampleDeleteRequests()).deleteRequests(serviceURL, requestIds);
//
//	   }
//
//	   private void deleteRequests(String serviceURL, String[] requestIds) throws Exception {
//
//	      // construct the Identifier array
//	      Identifier[] ids = new Identifier[requestIds.length];
//	      for(int i=0;i<requestIds.length;i++) {
//	         ids[i] = Identifier.Factory.newInstance();
//	         ids[i].setId(requestIds[i]);
//	      }
//
//	      // get Webservice handle
//	      DemandServiceStub stub = new DemandServiceStub(ctx, serviceURL);
//
//	      // Construct message to send
//	      DeleteRequestsDocument inDoc = DeleteRequestsDocument.Factory.newInstance();
//	      DeleteRequestsDocument.DeleteRequests deletes = inDoc.addNewDeleteRequests();
//	      deletes.setRequestIdsArray(ids);
//
//	      // Invoke web service
//	      DeleteRequestsResponseDocument outDoc = null;
//	      try {
//	         outDoc = stub.deleteRequests(inDoc);
//	      } catch (Exception e) {
//	         if (e instanceof org.apache.axis2.AxisFault) {
//	            org.apache.axis2.AxisFault xe = (org.apache.axis2.AxisFault) e;
//	            System.out.println(xe.getMessage());
//	            System.out.println("---detail---");
//	            Iterator iter = xe.getDetail().getChildElements();
//	            while(iter.hasNext()) {
//	               OMElement item = (OMElement) iter.next();
//	               System.out.println(item.getText());
//	            }           
//	            System.out.println("------------");
//	         } else {
//	            throw e;
//	         }
//	      }
//
//	      // Process the return request
//	      int returnCode = outDoc.getDeleteRequestsResponse().getReturn();
//	      System.out.println("Delete Requests Succeeded. Return Code: " + returnCode);
//	      
//	   }
}
