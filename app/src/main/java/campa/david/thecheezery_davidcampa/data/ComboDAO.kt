package campa.david.thecheezery_davidcampa.data

import android.content.ContentValues
import campa.david.thecheezery_davidcampa.data.CheezeryContract.CombosEntry
import campa.david.thecheezery_davidcampa.data.CheezeryContract.ProductsComboEntry
import campa.david.thecheezery_davidcampa.data.CheezeryContract.ProductsEntry
import campa.david.thecheezery_davidcampa.domain.Combo
import campa.david.thecheezery_davidcampa.domain.Product

class ComboDAO(private val dbHelper: DatabaseHelper) {

    fun insertCombo(combo: Combo, productIds: List<Int>): Long {
        val db = dbHelper.writableDatabase
        db.beginTransaction()
        try {
            val values = ContentValues().apply {
                put(CombosEntry.COLUMN_NAME, combo.name)
                put(CombosEntry.COLUMN_PRICE, combo.price)
            }
            val comboId = db.insert(CombosEntry.TABLE_NAME, null, values)

            if (comboId != -1L) {
                for (productId in productIds) {
                    val pcValues = ContentValues().apply {
                        put(ProductsComboEntry.COLUMN_COMBO_ID, comboId)
                        put(ProductsComboEntry.COLUMN_PRODUCT_ID, productId)
                    }
                    db.insert(ProductsComboEntry.TABLE_NAME, null, pcValues)
                }
                db.setTransactionSuccessful()
            }
            return comboId
        } finally {
            db.endTransaction()
        }
    }

    fun getAllCombos(): List<Combo> {
        val db = dbHelper.readableDatabase
        val combos = mutableListOf<Combo>()
        
        val cursor = db.query(
            CombosEntry.TABLE_NAME,
            null, null, null, null, null, null
        )

        with(cursor) {
            while (moveToNext()) {
                val id = getInt(getColumnIndexOrThrow(CombosEntry.COLUMN_ID))
                val name = getString(getColumnIndexOrThrow(CombosEntry.COLUMN_NAME))
                val price = getFloat(getColumnIndexOrThrow(CombosEntry.COLUMN_PRICE))
                
                val products = getProductsForCombo(id)
                combos.add(Combo(id, name, price, products))
            }
        }
        cursor.close()
        return combos
    }

    private fun getProductsForCombo(comboId: Int): List<Product> {
        val db = dbHelper.readableDatabase
        val products = mutableListOf<Product>()

        val query = """
            SELECT p.* FROM ${ProductsEntry.TABLE_NAME} p
            JOIN ${ProductsComboEntry.TABLE_NAME} pc ON p.${ProductsEntry.COLUMN_ID} = pc.${ProductsComboEntry.COLUMN_PRODUCT_ID}
            WHERE pc.${ProductsComboEntry.COLUMN_COMBO_ID} = ?
        """.trimIndent()

        val cursor = db.rawQuery(query, arrayOf(comboId.toString()))

        with(cursor) {
            while (moveToNext()) {
                val id = getInt(getColumnIndexOrThrow(ProductsEntry.COLUMN_ID))
                val name = getString(getColumnIndexOrThrow(ProductsEntry.COLUMN_NAME))
                val price = getFloat(getColumnIndexOrThrow(ProductsEntry.COLUMN_PRICE))
                val description = getString(getColumnIndexOrThrow(ProductsEntry.COLUMN_DESCRIPTION))
                val image = getString(getColumnIndexOrThrow(ProductsEntry.COLUMN_IMAGE))
                val type = getString(getColumnIndexOrThrow(ProductsEntry.COLUMN_TYPE))
                products.add(Product(id, name, price, image, description, type))
            }
        }
        cursor.close()
        return products
    }
}
