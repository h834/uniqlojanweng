package vi;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.util.Log;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ui.j;
import ui.r;
import ui.s;
import vi.e;

/* compiled from: CameraManager.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f33468n = 0;

    /* renamed from: a, reason: collision with root package name */
    public Camera f33469a;

    /* renamed from: b, reason: collision with root package name */
    public Camera.CameraInfo f33470b;

    /* renamed from: c, reason: collision with root package name */
    public vi.a f33471c;

    /* renamed from: d, reason: collision with root package name */
    public xh.b f33472d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f33473e;

    /* renamed from: f, reason: collision with root package name */
    public String f33474f;
    public h h;

    /* renamed from: i, reason: collision with root package name */
    public r f33476i;

    /* renamed from: j, reason: collision with root package name */
    public r f33477j;

    /* renamed from: l, reason: collision with root package name */
    public final Context f33479l;

    /* renamed from: g, reason: collision with root package name */
    public e f33475g = new e();

    /* renamed from: k, reason: collision with root package name */
    public int f33478k = -1;

    /* renamed from: m, reason: collision with root package name */
    public final a f33480m = new a();

    /* compiled from: CameraManager.java */
    /* loaded from: classes2.dex */
    public final class a implements Camera.PreviewCallback {

        /* renamed from: a, reason: collision with root package name */
        public k f33481a;

        /* renamed from: b, reason: collision with root package name */
        public r f33482b;

        public a() {
        }

        @Override // android.hardware.Camera.PreviewCallback
        public final void onPreviewFrame(byte[] bArr, Camera camera) {
            r rVar = this.f33482b;
            k kVar = this.f33481a;
            if (rVar != null && kVar != null) {
                try {
                    if (bArr != null) {
                        s sVar = new s(bArr, rVar.f32632a, rVar.f32633b, camera.getParameters().getPreviewFormat(), d.this.f33478k);
                        if (d.this.f33470b.facing == 1) {
                            sVar.f32638e = true;
                        }
                        j.b bVar = (j.b) kVar;
                        synchronized (ui.j.this.h) {
                            ui.j jVar = ui.j.this;
                            if (jVar.f32614g) {
                                jVar.f32610c.obtainMessage(R.id.zxing_decode, sVar).sendToTarget();
                            }
                        }
                        return;
                    }
                    throw new NullPointerException("No preview data received");
                } catch (RuntimeException e10) {
                    int i10 = d.f33468n;
                    Log.e("d", "Camera preview failed", e10);
                    j.b bVar2 = (j.b) kVar;
                    synchronized (ui.j.this.h) {
                        ui.j jVar2 = ui.j.this;
                        if (jVar2.f32614g) {
                            jVar2.f32610c.obtainMessage(R.id.zxing_preview_failed).sendToTarget();
                        }
                        return;
                    }
                }
            }
            int i11 = d.f33468n;
            Log.d("d", "Got preview callback, but no handler or resolution available");
            if (kVar != null) {
                new Exception("No resolution available");
                j.b bVar3 = (j.b) kVar;
                synchronized (ui.j.this.h) {
                    ui.j jVar3 = ui.j.this;
                    if (jVar3.f32614g) {
                        jVar3.f32610c.obtainMessage(R.id.zxing_preview_failed).sendToTarget();
                    }
                }
            }
        }
    }

    public d(Context context) {
        this.f33479l = context;
    }

    public final int a() {
        int i10;
        int i11 = this.h.f33492b;
        int i12 = 0;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 == 3) {
                        i12 = 270;
                    }
                } else {
                    i12 = 180;
                }
            } else {
                i12 = 90;
            }
        }
        Camera.CameraInfo cameraInfo = this.f33470b;
        if (cameraInfo.facing == 1) {
            i10 = (360 - ((cameraInfo.orientation + i12) % 360)) % 360;
        } else {
            i10 = ((cameraInfo.orientation - i12) + 360) % 360;
        }
        Log.i("d", "Camera Display Orientation: " + i10);
        return i10;
    }

    public final void b() {
        if (this.f33469a != null) {
            try {
                int a10 = a();
                this.f33478k = a10;
                this.f33469a.setDisplayOrientation(a10);
            } catch (Exception unused) {
                Log.w("d", "Failed to set rotation.");
            }
            try {
                d(false);
            } catch (Exception unused2) {
                try {
                    d(true);
                } catch (Exception unused3) {
                    Log.w("d", "Camera rejected even safe-mode parameters! No configuration");
                }
            }
            Camera.Size previewSize = this.f33469a.getParameters().getPreviewSize();
            if (previewSize == null) {
                this.f33477j = this.f33476i;
            } else {
                this.f33477j = new r(previewSize.width, previewSize.height);
            }
            this.f33480m.f33482b = this.f33477j;
            return;
        }
        throw new RuntimeException("Camera not open");
    }

    public final void c() {
        Camera open;
        int a10 = yh.a.a(this.f33475g.f33484a);
        if (a10 == -1) {
            open = null;
        } else {
            open = Camera.open(a10);
        }
        this.f33469a = open;
        if (open != null) {
            int a11 = yh.a.a(this.f33475g.f33484a);
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            this.f33470b = cameraInfo;
            Camera.getCameraInfo(a11, cameraInfo);
            return;
        }
        throw new RuntimeException("Failed to open camera");
    }

    public final void d(boolean z10) {
        String a10;
        boolean z11;
        String str;
        Camera.Parameters parameters = this.f33469a.getParameters();
        String str2 = this.f33474f;
        if (str2 == null) {
            this.f33474f = parameters.flatten();
        } else {
            parameters.unflatten(str2);
        }
        if (parameters == null) {
            Log.w("d", "Device error: no camera parameters are available. Proceeding without configuration.");
            return;
        }
        Log.i("d", "Initial camera parameters: " + parameters.flatten());
        if (z10) {
            Log.w("d", "In camera config safe mode -- most settings will not be honored");
        }
        e.a aVar = this.f33475g.f33485b;
        int i10 = b.f33450a;
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        int[] iArr = null;
        if (!z10 && aVar != e.a.AUTO) {
            if (aVar == e.a.CONTINUOUS) {
                a10 = b.a("focus mode", supportedFocusModes, "continuous-picture", "continuous-video", "auto");
            } else if (aVar == e.a.INFINITY) {
                a10 = b.a("focus mode", supportedFocusModes, "infinity");
            } else if (aVar == e.a.MACRO) {
                a10 = b.a("focus mode", supportedFocusModes, "macro");
            } else {
                a10 = null;
            }
        } else {
            a10 = b.a("focus mode", supportedFocusModes, "auto");
        }
        if (!z10 && a10 == null) {
            a10 = b.a("focus mode", supportedFocusModes, "macro", "edof");
        }
        if (a10 != null) {
            if (a10.equals(parameters.getFocusMode())) {
                Log.i("CameraConfiguration", "Focus mode already set to ".concat(a10));
            } else {
                parameters.setFocusMode(a10);
            }
        }
        if (!z10) {
            b.b(parameters, false);
            this.f33475g.getClass();
            this.f33475g.getClass();
            this.f33475g.getClass();
        }
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        if (supportedPreviewSizes == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                arrayList.add(new r(previewSize.width, previewSize.height));
            }
        } else {
            for (Camera.Size size : supportedPreviewSizes) {
                arrayList.add(new r(size.width, size.height));
            }
        }
        if (arrayList.size() == 0) {
            this.f33476i = null;
        } else {
            h hVar = this.h;
            int i11 = this.f33478k;
            if (i11 != -1) {
                if (i11 % 180 != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                r rVar = hVar.f33491a;
                if (rVar == null) {
                    rVar = null;
                } else if (z11) {
                    rVar = new r(rVar.f32633b, rVar.f32632a);
                }
                m mVar = hVar.f33493c;
                mVar.getClass();
                if (rVar != null) {
                    Collections.sort(arrayList, new l(mVar, rVar));
                }
                Log.i("m", "Viewfinder size: " + rVar);
                Log.i("m", "Preview in order of preference: " + arrayList);
                r rVar2 = (r) arrayList.get(0);
                this.f33476i = rVar2;
                parameters.setPreviewSize(rVar2.f32632a, rVar2.f32633b);
            } else {
                throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
            }
        }
        if (Build.DEVICE.equals("glass-1")) {
            List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
            StringBuilder sb2 = new StringBuilder("Supported FPS ranges: ");
            if (supportedPreviewFpsRange != null && !supportedPreviewFpsRange.isEmpty()) {
                StringBuilder sb3 = new StringBuilder("[");
                Iterator<int[]> it = supportedPreviewFpsRange.iterator();
                while (it.hasNext()) {
                    sb3.append(Arrays.toString(it.next()));
                    if (it.hasNext()) {
                        sb3.append(", ");
                    }
                }
                sb3.append(']');
                str = sb3.toString();
            } else {
                str = "[]";
            }
            sb2.append(str);
            Log.i("CameraConfiguration", sb2.toString());
            if (supportedPreviewFpsRange != null && !supportedPreviewFpsRange.isEmpty()) {
                Iterator<int[]> it2 = supportedPreviewFpsRange.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    int[] next = it2.next();
                    int i12 = next[0];
                    int i13 = next[1];
                    if (i12 >= 10000 && i13 <= 20000) {
                        iArr = next;
                        break;
                    }
                }
                if (iArr == null) {
                    Log.i("CameraConfiguration", "No suitable FPS range?");
                } else {
                    int[] iArr2 = new int[2];
                    parameters.getPreviewFpsRange(iArr2);
                    if (Arrays.equals(iArr2, iArr)) {
                        Log.i("CameraConfiguration", "FPS range already set to " + Arrays.toString(iArr));
                    } else {
                        Log.i("CameraConfiguration", "Setting FPS range to " + Arrays.toString(iArr));
                        parameters.setPreviewFpsRange(iArr[0], iArr[1]);
                    }
                }
            }
        }
        Log.i("d", "Final camera parameters: " + parameters.flatten());
        this.f33469a.setParameters(parameters);
    }

    public final void e(boolean z10) {
        boolean z11;
        String flashMode;
        Camera camera = this.f33469a;
        if (camera != null) {
            try {
                Camera.Parameters parameters = camera.getParameters();
                if (parameters != null && (flashMode = parameters.getFlashMode()) != null && ("on".equals(flashMode) || "torch".equals(flashMode))) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z10 != z11) {
                    vi.a aVar = this.f33471c;
                    if (aVar != null) {
                        aVar.c();
                    }
                    Camera.Parameters parameters2 = this.f33469a.getParameters();
                    b.b(parameters2, z10);
                    this.f33475g.getClass();
                    this.f33469a.setParameters(parameters2);
                    vi.a aVar2 = this.f33471c;
                    if (aVar2 != null) {
                        aVar2.f33442a = false;
                        aVar2.b();
                    }
                }
            } catch (RuntimeException e10) {
                Log.e("d", "Failed to set torch", e10);
            }
        }
    }

    public final void f() {
        Camera camera = this.f33469a;
        if (camera != null && !this.f33473e) {
            camera.startPreview();
            this.f33473e = true;
            this.f33471c = new vi.a(this.f33469a, this.f33475g);
            e eVar = this.f33475g;
            this.f33472d = new xh.b(this.f33479l, this, eVar);
            eVar.getClass();
        }
    }
}
