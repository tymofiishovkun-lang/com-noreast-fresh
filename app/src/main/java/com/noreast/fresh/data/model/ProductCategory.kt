package com.noreast.fresh.data.model

import androidx.annotation.StringRes
import com.noreast.fresh.R

enum class ProductCategory(@field:StringRes val titleRes: Int) {
    VEGETABLES_FRUITS(R.string.category_vegetables_fruits),
    BEVERAGES(R.string.category_beverages),
    DAIRY(R.string.category_dairy),
    BAKERY_SNACKS(R.string.category_bakery_snacks),
}
