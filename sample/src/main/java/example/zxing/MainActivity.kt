package example.zxing

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.result.ActivityResultCallback
import androidx.appcompat.app.AppCompatActivity
import com.google.gson.Gson
import com.journeyapps.barcodescanner.zxing.client.Intents
import com.journeyapps.barcodescanner.CustomDataModel
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanIntentResult
import com.journeyapps.barcodescanner.ScanOptions
import com.journeyapps.barcodescanner.Util

class MainActivity : AppCompatActivity() {
    private val barcodeLauncher = registerForActivityResult<ScanOptions, ScanIntentResult>(
        ScanContract(),
        ActivityResultCallback { result: ScanIntentResult ->
            if (result.contents == null) {
                val originalIntent = result.originalIntent
                if (originalIntent == null) {
                    Log.d("MainActivity", "Cancelled scan")
                    Toast.makeText(this@MainActivity, "Cancelled", Toast.LENGTH_LONG).show()
                } else if (originalIntent.hasExtra(Intents.Scan.MISSING_CAMERA_PERMISSION)) {
                    Log.d("MainActivity", "Cancelled scan due to missing camera permission")
                    Toast.makeText(
                        this@MainActivity,
                        "Cancelled due to missing camera permission",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } else {
                Log.d("MainActivity", "Scanned")
                Toast.makeText(this@MainActivity, "Scanned: " + result.contents, Toast.LENGTH_LONG)
                    .show()
            }
        })


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    fun scanBarcode(view: View?) {
        val aaa = CustomDataModel()
        //        aaa.productImage= R.drawable.icon
        aaa.toolbarTitle = "Title App"
        aaa.productName = "jshdsjjks"
        aaa.productQuantity = "10 Unit"
        aaa.bsMessage1 = "message 1"
        aaa.bsMessage2 = "message222"
        aaa.buttonText = "Button Text"
        aaa.buttonColor = null
        aaa.buttonTextColor = "#FFFFFF"

        val options = ScanOptions()
            .addExtra(Util.dataTransfer_Key, Gson().toJson(aaa))
        options.setOrientationLocked(true)

        barcodeLauncher.launch(options)
    } //    public void scanBarcodeInverted(View view) {
    //        ScanOptions options = new ScanOptions();
    //        options.addExtra(Intents.Scan.SCAN_TYPE, Intents.Scan.INVERTED_SCAN);
    //        barcodeLauncher.launch(options);
    //    }
    //
    //    public void scanMixedBarcodes(View view) {
    //        ScanOptions options = new ScanOptions();
    //        options.addExtra(Intents.Scan.SCAN_TYPE, Intents.Scan.MIXED_SCAN);
    //        barcodeLauncher.launch(options);
    //    }
    //
    //    public void scanBarcodeCustomLayout(View view) {
    //        ScanOptions options = new ScanOptions();
    //        options.setCaptureActivity(AnyOrientationCaptureActivity.class);
    //        options.setDesiredBarcodeFormats(ScanOptions.ONE_D_CODE_TYPES);
    //        options.setPrompt("Scan something");
    //        options.setOrientationLocked(false);
    //        options.setBeepEnabled(false);
    //        barcodeLauncher.launch(options);
    //    }
    //
    //    public void scanPDF417(View view) {
    //        ScanOptions options = new ScanOptions();
    //        options.setDesiredBarcodeFormats(ScanOptions.PDF_417);
    //        options.setPrompt("Scan something");
    //        options.setOrientationLocked(false);
    //        options.setBeepEnabled(false);
    //        barcodeLauncher.launch(options);
    //    }
    //
    //
    //    public void scanBarcodeFrontCamera(View view) {
    //        ScanOptions options = new ScanOptions();
    //        options.setCameraId(Camera.CameraInfo.CAMERA_FACING_FRONT);
    //        barcodeLauncher.launch(options);
    //    }
    //
    //    public void scanContinuous(View view) {
    //        Intent intent = new Intent(this, ContinuousCaptureActivity.class);
    //        startActivity(intent);
    //    }
    //
    //    public void scanToolbar(View view) {
    //        ScanOptions options = new ScanOptions().setCaptureActivity(ToolbarCaptureActivity.class);
    //        barcodeLauncher.launch(options);
    //    }
    //
    //    public void scanCustomScanner(View view) {
    //        ScanOptions options = new ScanOptions().setOrientationLocked(false).setCaptureActivity(CustomScannerActivity.class);
    //        barcodeLauncher.launch(options);
    //    }
    //
    //    public void scanMarginScanner(View view) {
    //        ScanOptions options = new ScanOptions();
    //        options.setOrientationLocked(false);
    //        options.setCaptureActivity(SmallCaptureActivity.class);
    //        barcodeLauncher.launch(options);
    //    }
    //
    //    public void scanWithTimeout(View view) {
    //        ScanOptions options = new ScanOptions();
    //        options.setTimeout(8000);
    //        barcodeLauncher.launch(options);
    //    }
    //
    //    public void tabs(View view) {
    //        Intent intent = new Intent(this, TabbedScanning.class);
    //        startActivity(intent);
    //    }
    //    public void about(View view) {
    //        new LibsBuilder().start(this);
    //    }
    /**
     * Sample of scanning from a Fragment
     */
    //    public static class ScanFragment extends Fragment {
    //        private final ActivityResultLauncher<ScanOptions> fragmentLauncher = registerForActivityResult(new ScanContract(), result -> {
    //            if (result.getContents() == null) {
    //                Toast.makeText(getContext(), "Cancelled from fragment", Toast.LENGTH_LONG).show();
    //            } else {
    //                Toast.makeText(getContext(), "Scanned from fragment: " + result.getContents(), Toast.LENGTH_LONG).show();
    //            }
    //        });
    //
    //        public ScanFragment() {
    //        }
    //
    //        @Override
    //        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
    //            View view = inflater.inflate(R.layout.fragment_scan, container, false);
    //            Button scan = view.findViewById(R.id.scan_from_fragment);
    //            scan.setOnClickListener(v -> scanFromFragment());
    //            return view;
    //        }
    //
    //        public void scanFromFragment() {
    //            fragmentLauncher.launch(new ScanOptions());
    //        }
    //    }
}
