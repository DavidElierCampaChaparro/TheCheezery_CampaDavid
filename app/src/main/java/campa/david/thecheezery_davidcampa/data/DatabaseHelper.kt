package campa.david.thecheezery_davidcampa.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import campa.david.thecheezery_davidcampa.data.CheezeryContract.ProductsEntry

class DatabaseHelper(context: Context):
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "cheezery.db"
        private const val DATABASE_VERSION = 2
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("PRAGMA foreign_keys=ON")
        val createTable = """
            CREATE TABLE ${ProductsEntry.TABLE_NAME} (
                ${ProductsEntry.COLUMN_ID} INTEGER PRIMARY KEY AUTOINCREMENT,
                ${ProductsEntry.COLUMN_NAME} TEXT NOT NULL,
                ${ProductsEntry.COLUMN_IMAGE} TEXT,
                ${ProductsEntry.COLUMN_PRICE} REAL NOT NULL,
                ${ProductsEntry.COLUMN_DESCRIPTION} TEXT,
                ${ProductsEntry.COLUMN_TYPE} TEXT
            )
        """.trimIndent()
        db.execSQL(createTable)

        val createComboTable = """
            CREATE TABLE ${CheezeryContract.CombosEntry.TABLE_NAME} (
                ${CheezeryContract.CombosEntry.COLUMN_ID} INTEGER PRIMARY KEY AUTOINCREMENT,
                ${CheezeryContract.CombosEntry.COLUMN_NAME} TEXT NOT NULL,
                ${CheezeryContract.CombosEntry.COLUMN_PRICE} REAL NOT NULL
            )
        """.trimIndent()
        db.execSQL(createComboTable)

        val createProductsComboTable = """
            CREATE TABLE ${CheezeryContract.ProductsComboEntry.TABLE_NAME} (
                ${CheezeryContract.ProductsComboEntry.COLUMN_ID} INTEGER PRIMARY KEY AUTOINCREMENT,
                ${CheezeryContract.ProductsComboEntry.COLUMN_COMBO_ID} INTEGER NOT NULL,
                ${CheezeryContract.ProductsComboEntry.COLUMN_PRODUCT_ID} INTEGER NOT NULL,
                FOREIGN KEY (${CheezeryContract.ProductsComboEntry.COLUMN_COMBO_ID}) REFERENCES ${CheezeryContract.CombosEntry.TABLE_NAME}(${CheezeryContract.CombosEntry.COLUMN_ID}),
                FOREIGN KEY (${CheezeryContract.ProductsComboEntry.COLUMN_PRODUCT_ID}) REFERENCES ${CheezeryContract.ProductsEntry.TABLE_NAME}(${CheezeryContract.ProductsEntry.COLUMN_ID})
            )
        """.trimIndent()
        db.execSQL(createProductsComboTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS ${CheezeryContract.ProductsComboEntry.TABLE_NAME}")
        db.execSQL("DROP TABLE IF EXISTS ${CheezeryContract.CombosEntry.TABLE_NAME}")
        db.execSQL("DROP TABLE IF EXISTS ${ProductsEntry.TABLE_NAME}")
        onCreate(db)
    }
}
