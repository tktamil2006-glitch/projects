package model;

import java.sql.Date;

public class StockHistory {
    private int historyId;
    private int productId;
    private String productName;
    private String changeType;
    private int quantity;
    private Date changeDate;

    public StockHistory(int historyId, int productId, String productName, String changeType, int quantity, Date changeDate) {
        this.historyId = historyId;
        this.productId = productId;
        this.productName = productName;
        this.changeType = changeType;
        this.quantity = quantity;
        this.changeDate = changeDate;
    }

    @Override
    public String toString() {
        return String.format("%-6d | %-6d | %-28s | %-10s | %-6d | %-12s",
                historyId, productId, productName, changeType, quantity, changeDate);
    }
}