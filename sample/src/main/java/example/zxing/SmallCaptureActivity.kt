package example.zxing

import com.journeyapps.barcodescanner.CaptureActivity
import com.journeyapps.barcodescanner.DecoratedBarcodeView

/**
 * This activity has a margin.
 */
class SmallCaptureActivity : CaptureActivity() {
    override fun initializeContent(): DecoratedBarcodeView? {
        setContentView(R.layout.capture_small)
        return findViewById(R.id.zxing_barcode_scanner)
    }
}
