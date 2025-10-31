package vi;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Handler;
import android.util.Log;
import android.view.SurfaceHolder;
import com.uniqlo.sg.catalogue.R;
import eb.a0;
import ui.r;

/* compiled from: CameraInstance.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f33451n = 0;

    /* renamed from: a, reason: collision with root package name */
    public final f f33452a;

    /* renamed from: b, reason: collision with root package name */
    public a0 f33453b;

    /* renamed from: c, reason: collision with root package name */
    public final vi.d f33454c;

    /* renamed from: d, reason: collision with root package name */
    public Handler f33455d;

    /* renamed from: e, reason: collision with root package name */
    public h f33456e;
    public final Handler h;

    /* renamed from: f, reason: collision with root package name */
    public boolean f33457f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f33458g = true;

    /* renamed from: i, reason: collision with root package name */
    public e f33459i = new e();

    /* renamed from: j, reason: collision with root package name */
    public final a f33460j = new a();

    /* renamed from: k, reason: collision with root package name */
    public final b f33461k = new b();

    /* renamed from: l, reason: collision with root package name */
    public final RunnableC0482c f33462l = new RunnableC0482c();

    /* renamed from: m, reason: collision with root package name */
    public final d f33463m = new d();

    /* compiled from: CameraInstance.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = c.this;
            try {
                int i10 = c.f33451n;
                Log.d("c", "Opening camera");
                cVar.f33454c.c();
            } catch (Exception e10) {
                Handler handler = cVar.f33455d;
                if (handler != null) {
                    handler.obtainMessage(R.id.zxing_camera_error, e10).sendToTarget();
                }
                Log.e("c", "Failed to open camera", e10);
            }
        }
    }

    /* compiled from: CameraInstance.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z10;
            c cVar = c.this;
            try {
                int i10 = c.f33451n;
                Log.d("c", "Configuring camera");
                cVar.f33454c.b();
                Handler handler = cVar.f33455d;
                if (handler != null) {
                    vi.d dVar = cVar.f33454c;
                    r rVar = dVar.f33477j;
                    if (rVar == null) {
                        rVar = null;
                    } else {
                        int i11 = dVar.f33478k;
                        if (i11 != -1) {
                            if (i11 % 180 != 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                rVar = new r(rVar.f32633b, rVar.f32632a);
                            }
                        } else {
                            throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
                        }
                    }
                    handler.obtainMessage(R.id.zxing_prewiew_size_ready, rVar).sendToTarget();
                }
            } catch (Exception e10) {
                Handler handler2 = cVar.f33455d;
                if (handler2 != null) {
                    handler2.obtainMessage(R.id.zxing_camera_error, e10).sendToTarget();
                }
                Log.e("c", "Failed to configure camera", e10);
            }
        }
    }

    /* compiled from: CameraInstance.java */
    /* renamed from: vi.c$c, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class RunnableC0482c implements Runnable {
        public RunnableC0482c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = c.this;
            try {
                int i10 = c.f33451n;
                Log.d("c", "Starting preview");
                vi.d dVar = cVar.f33454c;
                a0 a0Var = cVar.f33453b;
                Camera camera = dVar.f33469a;
                SurfaceHolder surfaceHolder = (SurfaceHolder) a0Var.f12707b;
                if (surfaceHolder != null) {
                    camera.setPreviewDisplay(surfaceHolder);
                } else {
                    camera.setPreviewTexture((SurfaceTexture) a0Var.f12708c);
                }
                cVar.f33454c.f();
            } catch (Exception e10) {
                Handler handler = cVar.f33455d;
                if (handler != null) {
                    handler.obtainMessage(R.id.zxing_camera_error, e10).sendToTarget();
                }
                Log.e("c", "Failed to start preview", e10);
            }
        }
    }

    /* compiled from: CameraInstance.java */
    /* loaded from: classes2.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                int i10 = c.f33451n;
                Log.d("c", "Closing camera");
                vi.d dVar = c.this.f33454c;
                vi.a aVar = dVar.f33471c;
                if (aVar != null) {
                    aVar.c();
                    dVar.f33471c = null;
                }
                if (dVar.f33472d != null) {
                    dVar.f33472d = null;
                }
                Camera camera = dVar.f33469a;
                if (camera != null && dVar.f33473e) {
                    camera.stopPreview();
                    dVar.f33480m.f33481a = null;
                    dVar.f33473e = false;
                }
                vi.d dVar2 = c.this.f33454c;
                Camera camera2 = dVar2.f33469a;
                if (camera2 != null) {
                    camera2.release();
                    dVar2.f33469a = null;
                }
            } catch (Exception e10) {
                int i11 = c.f33451n;
                Log.e("c", "Failed to close camera", e10);
            }
            c cVar = c.this;
            cVar.f33458g = true;
            cVar.f33455d.sendEmptyMessage(R.id.zxing_camera_closed);
            f fVar = c.this.f33452a;
            synchronized (fVar.f33490d) {
                int i12 = fVar.f33489c - 1;
                fVar.f33489c = i12;
                if (i12 == 0) {
                    synchronized (fVar.f33490d) {
                        fVar.f33488b.quit();
                        fVar.f33488b = null;
                        fVar.f33487a = null;
                    }
                }
            }
        }
    }

    public c(Context context) {
        ac.g.F();
        if (f.f33486e == null) {
            f.f33486e = new f();
        }
        this.f33452a = f.f33486e;
        vi.d dVar = new vi.d(context);
        this.f33454c = dVar;
        dVar.f33475g = this.f33459i;
        this.h = new Handler();
    }
}
