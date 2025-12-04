package financeapp;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.util.ArrayList;

public class TransactionManager {
    private final MongoCollection<Document> collection;

    public TransactionManager(){
        MongoDatabase db = financeapp.MongoDBConnection.getDatabase();
        collection = db.getCollection("transactions");
    }

    public void addTransaction(Transaction t){
        collection.insertOne(t.toDocument());
    }

    public ArrayList<Transaction> getAllTransactions(){
        ArrayList<Transaction> list = new ArrayList<>();
        MongoCursor<Document> cursor = collection.find().iterator();

        while (cursor.hasNext()) {
            Document d = cursor.next();

            String id = d.getObjectId("_id").toHexString();
            String category = d.getString("category");

            list.add(new Transaction(
                    d.getString("type"),
                    d.getDouble("amount"),
                    d.getString("description"),
                    id,
                    category
            ));
        }

        return list;
    }

    public double getTotalIncome(){
        double total = 0;
        for (Transaction t : getAllTransactions()) {
            if (t.getType().equals("Income")) {
                total += t.getAmount();
            }
        }
        return total;
    }

    public double getTotalExpense(){
        double total = 0;
        for (Transaction t : getAllTransactions()) {
            if (t.getType().equals("Expense")) {
                total += t.getAmount();
            }
        }
        return total;
    }

    public void updateTransaction(String id, String type, double amount, String description, String category) {
        collection.updateOne(
                new Document("_id", new org.bson.types.ObjectId(id)),
                new Document("$set", new Document("type", type)
                        .append("amount", amount)
                        .append("description", description)
                        .append("category", category))
        );
    }

    public void deleteTransaction(String id) {
        collection.deleteOne(new Document("_id", new org.bson.types.ObjectId(id)));
    }
}
