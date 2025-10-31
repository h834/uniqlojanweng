package com.journeyapps.barcodescanner;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import ui.k;
import vi.c;
import vi.e;
import xh.f;
import xh.g;
import xh.i;

/* loaded from: classes2.dex */
public class CaptureActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    public b f10507a;

    /* renamed from: b, reason: collision with root package name */
    public DecoratedBarcodeView f10508b;

    /* JADX WARN: Removed duplicated region for block: B:44:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0192  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        List list;
        Set set;
        Bundle extras;
        e eVar;
        String stringExtra;
        int intExtra;
        int i10;
        super.onCreate(bundle);
        setContentView(R.layout.zxing_capture);
        this.f10508b = (DecoratedBarcodeView) findViewById(R.id.zxing_barcode_scanner);
        DecoratedBarcodeView decoratedBarcodeView = this.f10508b;
        b bVar = new b(this, decoratedBarcodeView);
        this.f10507a = bVar;
        Intent intent = getIntent();
        getWindow().addFlags(128);
        if (bundle != null) {
            bVar.f10551c = bundle.getInt("SAVED_ORIENTATION_LOCK", -1);
        }
        if (intent != null) {
            if (intent.getBooleanExtra("SCAN_ORIENTATION_LOCKED", true)) {
                if (bVar.f10551c == -1) {
                    int rotation = getWindowManager().getDefaultDisplay().getRotation();
                    int i11 = getResources().getConfiguration().orientation;
                    if (i11 == 2) {
                        if (rotation != 0 && rotation != 1) {
                            i10 = 8;
                            bVar.f10551c = i10;
                        }
                        i10 = 0;
                        bVar.f10551c = i10;
                    } else {
                        if (i11 == 1) {
                            if (rotation != 0 && rotation != 3) {
                                i10 = 9;
                            } else {
                                i10 = 1;
                            }
                            bVar.f10551c = i10;
                        }
                        i10 = 0;
                        bVar.f10551c = i10;
                    }
                }
                setRequestedOrientation(bVar.f10551c);
            }
            if ("com.google.zxing.client.android.SCAN".equals(intent.getAction())) {
                Pattern pattern = f.f35733a;
                String stringExtra2 = intent.getStringExtra("SCAN_FORMATS");
                EnumMap enumMap = null;
                if (stringExtra2 != null) {
                    list = Arrays.asList(f.f35733a.split(stringExtra2));
                } else {
                    list = null;
                }
                String stringExtra3 = intent.getStringExtra("SCAN_MODE");
                if (list != null) {
                    set = EnumSet.noneOf(sh.a.class);
                    try {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            set.add(sh.a.valueOf((String) it.next()));
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                    int i12 = g.f35735a;
                    extras = intent.getExtras();
                    if (extras != null && !extras.isEmpty()) {
                        enumMap = new EnumMap(sh.b.class);
                        for (sh.b bVar2 : sh.b.values()) {
                            if (bVar2 != sh.b.CHARACTER_SET && bVar2 != sh.b.NEED_RESULT_POINT_CALLBACK && bVar2 != sh.b.POSSIBLE_FORMATS) {
                                String name = bVar2.name();
                                if (extras.containsKey(name)) {
                                    if (bVar2.getValueType().equals(Void.class)) {
                                        enumMap.put((EnumMap) bVar2, (sh.b) Boolean.TRUE);
                                    } else {
                                        Object obj = extras.get(name);
                                        if (bVar2.getValueType().isInstance(obj)) {
                                            enumMap.put((EnumMap) bVar2, (sh.b) obj);
                                        } else {
                                            Log.w("g", "Ignoring hint " + bVar2 + " because it is not assignable from " + obj);
                                        }
                                    }
                                }
                            }
                        }
                        Log.i("g", "Hints from the Intent: " + enumMap);
                    }
                    eVar = new e();
                    if (intent.hasExtra("SCAN_CAMERA_ID") && (intExtra = intent.getIntExtra("SCAN_CAMERA_ID", -1)) >= 0) {
                        eVar.f33484a = intExtra;
                    }
                    if (intent.hasExtra("TORCH_ENABLED") && intent.getBooleanExtra("TORCH_ENABLED", false)) {
                        decoratedBarcodeView.f10509a.setTorch(true);
                    }
                    stringExtra = intent.getStringExtra("PROMPT_MESSAGE");
                    if (stringExtra != null) {
                        decoratedBarcodeView.setStatusText(stringExtra);
                    }
                    int intExtra2 = intent.getIntExtra("SCAN_TYPE", 0);
                    String stringExtra4 = intent.getStringExtra("CHARACTER_SET");
                    new sh.g().d(enumMap);
                    decoratedBarcodeView.f10509a.setCameraSettings(eVar);
                    decoratedBarcodeView.f10509a.setDecoderFactory(new k(set, enumMap, stringExtra4, intExtra2));
                }
                if (stringExtra3 != null) {
                    set = (Set) f.f35734b.get(stringExtra3);
                } else {
                    set = null;
                }
                int i122 = g.f35735a;
                extras = intent.getExtras();
                if (extras != null) {
                    enumMap = new EnumMap(sh.b.class);
                    while (r12 < r11) {
                    }
                    Log.i("g", "Hints from the Intent: " + enumMap);
                }
                eVar = new e();
                if (intent.hasExtra("SCAN_CAMERA_ID")) {
                    eVar.f33484a = intExtra;
                }
                if (intent.hasExtra("TORCH_ENABLED")) {
                    decoratedBarcodeView.f10509a.setTorch(true);
                }
                stringExtra = intent.getStringExtra("PROMPT_MESSAGE");
                if (stringExtra != null) {
                }
                int intExtra22 = intent.getIntExtra("SCAN_TYPE", 0);
                String stringExtra42 = intent.getStringExtra("CHARACTER_SET");
                new sh.g().d(enumMap);
                decoratedBarcodeView.f10509a.setCameraSettings(eVar);
                decoratedBarcodeView.f10509a.setDecoderFactory(new k(set, enumMap, stringExtra42, intExtra22));
            }
            if (!intent.getBooleanExtra("BEEP_ENABLED", true)) {
                bVar.f10556i.f35732b = false;
            }
            if (intent.hasExtra("SHOW_MISSING_CAMERA_PERMISSION_DIALOG")) {
                boolean booleanExtra = intent.getBooleanExtra("SHOW_MISSING_CAMERA_PERMISSION_DIALOG", true);
                String stringExtra5 = intent.getStringExtra("MISSING_CAMERA_PERMISSION_DIALOG_MESSAGE");
                bVar.f10553e = booleanExtra;
                if (stringExtra5 == null) {
                    stringExtra5 = "";
                }
                bVar.f10554f = stringExtra5;
            }
            if (intent.hasExtra("TIMEOUT")) {
                bVar.f10557j.postDelayed(new androidx.activity.e(bVar, 18), intent.getLongExtra("TIMEOUT", 0L));
            }
            if (intent.getBooleanExtra("BARCODE_IMAGE_ENABLED", false)) {
                bVar.f10552d = true;
            }
        }
        b bVar3 = this.f10507a;
        bVar3.f10550b.a(bVar3.f10559l);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        b bVar = this.f10507a;
        bVar.f10555g = true;
        bVar.h.a();
        bVar.f10557j.removeCallbacksAndMessages(null);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (!this.f10508b.onKeyDown(i10, keyEvent) && !super.onKeyDown(i10, keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        b bVar = this.f10507a;
        bVar.h.a();
        BarcodeView barcodeView = bVar.f10550b.f10509a;
        c cameraInstance = barcodeView.getCameraInstance();
        barcodeView.c();
        long nanoTime = System.nanoTime();
        while (cameraInstance != null && !cameraInstance.f33458g && System.nanoTime() - nanoTime <= 2000000000) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        b bVar = this.f10507a;
        bVar.getClass();
        if (i10 == 250) {
            if (iArr.length > 0 && iArr[0] == 0) {
                bVar.f10550b.f10509a.e();
                return;
            }
            Intent intent = new Intent("com.google.zxing.client.android.SCAN");
            intent.putExtra("MISSING_CAMERA_PERMISSION", true);
            bVar.f10549a.setResult(0, intent);
            if (bVar.f10553e) {
                bVar.b(bVar.f10554f);
            } else {
                bVar.a();
            }
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        b bVar = this.f10507a;
        Activity activity = bVar.f10549a;
        if (j0.a.checkSelfPermission(activity, "android.permission.CAMERA") == 0) {
            bVar.f10550b.f10509a.e();
        } else if (!bVar.f10560m) {
            h0.a.a(activity, new String[]{"android.permission.CAMERA"}, 250);
            bVar.f10560m = true;
        }
        i iVar = bVar.h;
        if (!iVar.f35740c) {
            iVar.f35738a.registerReceiver(iVar.f35739b, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            iVar.f35740c = true;
        }
        Handler handler = iVar.f35741d;
        handler.removeCallbacksAndMessages(null);
        if (iVar.f35743f) {
            handler.postDelayed(iVar.f35742e, 300000L);
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("SAVED_ORIENTATION_LOCK", this.f10507a.f10551c);
    }
}
