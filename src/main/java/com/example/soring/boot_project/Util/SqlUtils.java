package com.example.soring.boot_project.Util;

public class SqlUtils {
    /**
     * valid table name: start with letter, allow a-z0-9_ and length reasonable.
     */
    public static boolean isValidTableName(String tableName) {
        if (tableName == null) return false;
        return tableName.matches("^[a-z][a-z0-9_]{2,63}$");
    }

    public static String quoteIdentifier(String id) {
        return "\"" + id.replace("\"", "") + "\"";
    }
}

