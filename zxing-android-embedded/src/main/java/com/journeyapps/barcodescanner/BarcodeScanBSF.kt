package com.journeyapps.barcodescanner

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.journeyapps.barcodescanner.zxing.client.android.R

class BarcodeScanBSF(private val mCDataModel: CustomDataModel, val mCallBack: BSCallBack) :
    BottomSheetDialogFragment() {
    private var tvBarcodeMessage1: TextView? = null
    private var tvBarcodeMessage2: TextView? = null
    private var btnItemIsCorrect: Button? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val vRef = inflater.inflate(R.layout.zxing_bottom_sheet_scan_product, container, false)
        tvBarcodeMessage1 = vRef.findViewById<TextView>(R.id.tvBarcodeMessage1)
        tvBarcodeMessage2 = vRef.findViewById<TextView>(R.id.tvBarcodeMessage2)
        btnItemIsCorrect = vRef.findViewById<Button>(R.id.btnItemIsCorrect)

        tvBarcodeMessage1!!.setText(mCDataModel.bsMessage1)
        tvBarcodeMessage2!!.setText(mCDataModel.bsMessage2)

        btnItemIsCorrect!!.setText(mCDataModel.buttonText)
        btnItemIsCorrect!!.setTextColor(Color.parseColor(mCDataModel.buttonTextColor))

        if (mCDataModel.buttonColor != null) {
            btnItemIsCorrect!!.setBackgroundColor(Color.parseColor(mCDataModel.buttonColor))
        }

        btnItemIsCorrect!!.setOnClickListener(View.OnClickListener { v: View? ->
            dismiss()
            mCallBack.onCloseScanActivity()
        })

        return vRef
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initView()
    }

    fun initView() {
    }
}

interface BSCallBack {
    fun onCloseScanActivity()
}