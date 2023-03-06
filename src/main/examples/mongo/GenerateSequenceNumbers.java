package mongo;

import com.mongodb.BasicDBObject;
import com.mongodb.DBCollection;
import com.mongodb.DBObject;
import com.mongodb.MongoClient;

public class GenerateSequenceNumbers {

    private static String DB_NAME = "FulfillmentOrder";
    private static String SEQUENCE_COLLECTION = "SequenceCollections";
    private static String REC_ID = "SequenceRecId";
    private static String FO_SEQ_NAME = "omsOrderIdseq";
    private static final String MONGO_KEY = "_id";
    private static final String MONGO_INC = "$inc";
    private static Integer BEGIN_IDX = 200000;

    public static DBCollection sequenceCollection;

    public static void main(String[] args) {
        MongoClient mongoClient = new MongoClient();
        sequenceCollection = mongoClient.getDB(DB_NAME).getCollection(SEQUENCE_COLLECTION);
        if (sequenceCollection.count() == 0) {
            createSequenceCollection();
        }
        System.out.println(getNextOmsOrderId());
        System.out.println(getNextOmsOrderId());

    }

    public static void createSequenceCollection() {

        BasicDBObject document = new BasicDBObject();
        document.append(MONGO_KEY, REC_ID);
        document.append(FO_SEQ_NAME, BEGIN_IDX);
        sequenceCollection.insert(document);
    }

    public static String getNextOmsOrderId() {

        BasicDBObject searchQuery = new BasicDBObject(MONGO_KEY, REC_ID);
        BasicDBObject increase = new BasicDBObject(FO_SEQ_NAME, 1);
        BasicDBObject updateQuery = new BasicDBObject(MONGO_INC, increase);
        DBObject result = sequenceCollection.findAndModify(searchQuery, null, null, false,
                updateQuery, true, false);

        return (String) result.get(FO_SEQ_NAME);
    }

}
