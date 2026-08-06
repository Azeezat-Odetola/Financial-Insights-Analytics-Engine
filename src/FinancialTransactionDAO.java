import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FinancialTransactionDAO {

public void addTransaction(FinancialTransaction financialTransaction ){
    String addTransactionQuery = "INSERT INTO  financialTransaction (transactionId,title,description,amount,category,paymentMethod,date)" +
                                 "VALUES (?,?,?,?,?,?,?)";
    try(
        PreparedStatement preparedStatement = DBConnection.getConnection().prepareStatement(addTransactionQuery)){
        preparedStatement.setString(1, financialTransaction.getTransactionId());
        preparedStatement.setString(2, financialTransaction.getTitle());
        preparedStatement.setString(3, financialTransaction.getDescription());
        preparedStatement.setDouble(4, financialTransaction.getAmount());
        preparedStatement.setString(5, financialTransaction.getCategory());
        preparedStatement.setString(6, financialTransaction.getPaymentMethod());
        preparedStatement.setDate(7, new java.sql.Date(financialTransaction.getDate().getTime() ));
        preparedStatement.executeUpdate();
        System.out.println("Transaction added successfully!");
    } catch (SQLException e) {
        throw new RuntimeException(e);
    }

}


public void viewTransactions(String transactionIDToView){
    String viewQuery = "SELECT * FROM financialTransaction WHERE transactionId = ?";
    try(
        PreparedStatement preparedStatement = DBConnection.getConnection().prepareStatement(viewQuery)){
        preparedStatement.setString(1, transactionIDToView);
        ResultSet resultSet = preparedStatement.executeQuery();
        while(resultSet.next()){

            System.out.println("Transaction ID: " + resultSet.getString("transactionId"));
            System.out.println("Title: " + resultSet.getString("title"));
            System.out.println("Description: " + resultSet.getString("description"));
            System.out.println("Amount: " + resultSet.getDouble("amount"));
            System.out.println("Category: " + resultSet.getString("category"));
            System.out.println("Payment Method: " + resultSet.getString("paymentMethod"));
            System.out.println("Date: " + resultSet.getDate("date"));
            System.out.println("==========================");
        }


    } catch (SQLException e) {
        throw new RuntimeException(e);
    }

}

public void updateTransaction(FinancialTransaction updateFinancialTransaction){
    String updateQuery = "UPDATE financialTransaction " +
            "SET title = ?, description = ?, amount = ?, category = ?, paymentMethod = ?, date = ? WHERE transactionId = ? ";
    try(
        PreparedStatement preparedStatement = DBConnection.getConnection().prepareStatement(updateQuery)){

        preparedStatement.setString(1, updateFinancialTransaction.getTitle());
        preparedStatement.setString(2, updateFinancialTransaction.getDescription());
        preparedStatement.setDouble(3, updateFinancialTransaction.getAmount());
        preparedStatement.setString(4, updateFinancialTransaction.getCategory());
        preparedStatement.setString(5, updateFinancialTransaction.getPaymentMethod());
        preparedStatement.setDate(6, new java.sql.Date(updateFinancialTransaction.getDate().getTime() ));
        preparedStatement.setString(7, updateFinancialTransaction.getTransactionId());
        int rowsAffected = preparedStatement.executeUpdate();

        if (rowsAffected > 0) {
            System.out.println("Transaction updated successfully!");
        } else {
            System.out.println("No transaction found with that ID.");
        }
        System.out.println("Transaction updated successfully!");
    } catch (SQLException e) {
        throw new RuntimeException(e);
    }

}

public void deleteTransaction(String transactionIdToDelete ){
    String deleteQuery = "DELETE FROM financialTransaction WHERE transactionId = ?";
    try(
        PreparedStatement preparedStatement = DBConnection.getConnection().prepareStatement(deleteQuery)){
        preparedStatement.setString(1, transactionIdToDelete);
        int rowsAffected = preparedStatement.executeUpdate();

        if (rowsAffected > 0) {
            System.out.println("Transaction deleted successfully!");
        } else {
            System.out.println("No transaction found with that ID.");
        }
        System.out.println("Transaction ID: " + transactionIdToDelete + " deleted successfully!");


    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
}

public void searchTransaction(String transactionId) throws SQLException {
    String searchQuery = "SELECT title, description, amount, category, paymentMethod, date FROM financialTransaction WHERE transactionId = ?";
    try(PreparedStatement preparedStatement = DBConnection.getConnection().prepareStatement(searchQuery)){
        preparedStatement.setString(1, transactionId);
        try(ResultSet resultSet = preparedStatement.executeQuery()){

            if(resultSet.next()){

                System.out.println("Title: " + resultSet.getString("title"));
                System.out.println("Description: " + resultSet.getString("description"));
                System.out.println("Amount: " + resultSet.getDouble("amount"));
                System.out.println("Category: " + resultSet.getString("category"));
                System.out.println("Payment Method: " + resultSet.getString("paymentMethod"));
                System.out.println("Date: " + resultSet.getDate("date"));
            }
            else{
                System.out.println("Transaction not found.");
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
}

}