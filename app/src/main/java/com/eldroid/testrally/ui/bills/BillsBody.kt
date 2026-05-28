package com.eldroid.testrally.ui.bills

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.eldroid.testrally.R
import com.eldroid.testrally.data.Bill
import com.eldroid.testrally.ui.components.BillRow
import com.eldroid.testrally.ui.components.StatementBody

/**
 * The Bills screen.
 */
@Composable
fun BillsBody(bills: List<Bill>) {
    StatementBody(
        items = bills,
        amounts = { bill -> bill.amount },
        colors = { bill -> bill.color },
        amountsTotal = bills.map { bill -> bill.amount }.sum(),
        circleLabel = stringResource(R.string.due),
        rows = { bill ->
            BillRow(bill.name, bill.due, bill.amount, bill.color)
        }
    )
}
