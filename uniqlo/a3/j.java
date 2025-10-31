package a3;

import a3.d;
import a3.e;
import a3.g;
import a3.k;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import androidx.media3.common.util.GlUtil;
import d2.u;
import d2.y;
import java.nio.Buffer;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: SphericalGLSurfaceView.java */
/* loaded from: classes.dex */
public final class j extends GLSurfaceView {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f219t = 0;

    /* renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList<b> f220a;

    /* renamed from: b, reason: collision with root package name */
    public final SensorManager f221b;

    /* renamed from: c, reason: collision with root package name */
    public final Sensor f222c;

    /* renamed from: d, reason: collision with root package name */
    public final d f223d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f224e;

    /* renamed from: f, reason: collision with root package name */
    public final i f225f;

    /* renamed from: i, reason: collision with root package name */
    public SurfaceTexture f226i;

    /* renamed from: p, reason: collision with root package name */
    public Surface f227p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f228q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f229r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f230s;

    /* compiled from: SphericalGLSurfaceView.java */
    /* loaded from: classes.dex */
    public final class a implements GLSurfaceView.Renderer, k.a, d.a {

        /* renamed from: a, reason: collision with root package name */
        public final i f231a;

        /* renamed from: d, reason: collision with root package name */
        public final float[] f234d;

        /* renamed from: e, reason: collision with root package name */
        public final float[] f235e;

        /* renamed from: f, reason: collision with root package name */
        public final float[] f236f;

        /* renamed from: i, reason: collision with root package name */
        public float f237i;

        /* renamed from: p, reason: collision with root package name */
        public float f238p;

        /* renamed from: b, reason: collision with root package name */
        public final float[] f232b = new float[16];

        /* renamed from: c, reason: collision with root package name */
        public final float[] f233c = new float[16];

        /* renamed from: q, reason: collision with root package name */
        public final float[] f239q = new float[16];

        /* renamed from: r, reason: collision with root package name */
        public final float[] f240r = new float[16];

        public a(i iVar) {
            float[] fArr = new float[16];
            this.f234d = fArr;
            float[] fArr2 = new float[16];
            this.f235e = fArr2;
            float[] fArr3 = new float[16];
            this.f236f = fArr3;
            this.f231a = iVar;
            Matrix.setIdentityM(fArr, 0);
            Matrix.setIdentityM(fArr2, 0);
            Matrix.setIdentityM(fArr3, 0);
            this.f238p = 3.1415927f;
        }

        @Override // a3.d.a
        public final synchronized void a(float f10, float[] fArr) {
            float[] fArr2 = this.f234d;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            float f11 = -f10;
            this.f238p = f11;
            Matrix.setRotateM(this.f235e, 0, -this.f237i, (float) Math.cos(f11), (float) Math.sin(this.f238p), 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onDrawFrame(GL10 gl10) {
            float[] fArr;
            Object e10;
            Object e11;
            Object e12;
            float[] fArr2;
            synchronized (this) {
                Matrix.multiplyMM(this.f240r, 0, this.f234d, 0, this.f236f, 0);
                Matrix.multiplyMM(this.f239q, 0, this.f235e, 0, this.f240r, 0);
            }
            Matrix.multiplyMM(this.f233c, 0, this.f232b, 0, this.f239q, 0);
            i iVar = this.f231a;
            float[] fArr3 = this.f233c;
            iVar.getClass();
            GLES20.glClear(16384);
            try {
                GlUtil.b();
            } catch (GlUtil.GlException e13) {
                d2.k.d("SceneRenderer", "Failed to draw a frame", e13);
            }
            if (iVar.f207a.compareAndSet(true, false)) {
                SurfaceTexture surfaceTexture = iVar.f216r;
                surfaceTexture.getClass();
                surfaceTexture.updateTexImage();
                try {
                    GlUtil.b();
                } catch (GlUtil.GlException e14) {
                    d2.k.d("SceneRenderer", "Failed to draw a frame", e14);
                }
                if (iVar.f208b.compareAndSet(true, false)) {
                    Matrix.setIdentityM(iVar.f213i, 0);
                }
                long timestamp = iVar.f216r.getTimestamp();
                u uVar = iVar.f211e;
                synchronized (uVar) {
                    e10 = uVar.e(timestamp, false);
                }
                Long l10 = (Long) e10;
                if (l10 != null) {
                    c cVar = iVar.f210d;
                    float[] fArr4 = iVar.f213i;
                    long longValue = l10.longValue();
                    u uVar2 = cVar.f174c;
                    synchronized (uVar2) {
                        e12 = uVar2.e(longValue, true);
                    }
                    float[] fArr5 = (float[]) e12;
                    if (fArr5 != null) {
                        float[] fArr6 = cVar.f173b;
                        float f10 = fArr5[0];
                        float f11 = -fArr5[1];
                        float f12 = -fArr5[2];
                        float length = Matrix.length(f10, f11, f12);
                        if (length != 0.0f) {
                            fArr2 = fArr4;
                            Matrix.setRotateM(fArr6, 0, (float) Math.toDegrees(length), f10 / length, f11 / length, f12 / length);
                        } else {
                            fArr2 = fArr4;
                            Matrix.setIdentityM(fArr6, 0);
                        }
                        if (!cVar.f175d) {
                            c.a(cVar.f172a, cVar.f173b);
                            cVar.f175d = true;
                        }
                        Matrix.multiplyMM(fArr2, 0, cVar.f172a, 0, cVar.f173b, 0);
                    }
                }
                u uVar3 = iVar.f212f;
                synchronized (uVar3) {
                    e11 = uVar3.e(timestamp, true);
                }
                e eVar = (e) e11;
                if (eVar != null) {
                    g gVar = iVar.f209c;
                    gVar.getClass();
                    if (g.b(eVar)) {
                        gVar.f195a = eVar.f185c;
                        gVar.f196b = new g.a(eVar.f183a.f187a[0]);
                        if (!eVar.f186d) {
                            e.b bVar = eVar.f184b.f187a[0];
                            float[] fArr7 = bVar.f190c;
                            int length2 = fArr7.length / 3;
                            GlUtil.d(fArr7);
                            GlUtil.d(bVar.f191d);
                            int i10 = bVar.f189b;
                        }
                    }
                }
            }
            Matrix.multiplyMM(iVar.f214p, 0, fArr3, 0, iVar.f213i, 0);
            g gVar2 = iVar.f209c;
            int i11 = iVar.f215q;
            float[] fArr8 = iVar.f214p;
            g.a aVar = gVar2.f196b;
            if (aVar != null) {
                int i12 = gVar2.f195a;
                if (i12 == 1) {
                    fArr = g.f193j;
                } else if (i12 == 2) {
                    fArr = g.f194k;
                } else {
                    fArr = g.f192i;
                }
                GLES20.glUniformMatrix3fv(gVar2.f199e, 1, false, fArr, 0);
                GLES20.glUniformMatrix4fv(gVar2.f198d, 1, false, fArr8, 0);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(36197, i11);
                GLES20.glUniform1i(gVar2.h, 0);
                try {
                    GlUtil.b();
                } catch (GlUtil.GlException e15) {
                    Log.e("ProjectionRenderer", "Failed to bind uniforms", e15);
                }
                GLES20.glVertexAttribPointer(gVar2.f200f, 3, 5126, false, 12, (Buffer) aVar.f203b);
                try {
                    GlUtil.b();
                } catch (GlUtil.GlException e16) {
                    Log.e("ProjectionRenderer", "Failed to load position data", e16);
                }
                GLES20.glVertexAttribPointer(gVar2.f201g, 2, 5126, false, 8, (Buffer) aVar.f204c);
                try {
                    GlUtil.b();
                } catch (GlUtil.GlException e17) {
                    Log.e("ProjectionRenderer", "Failed to load texture data", e17);
                }
                GLES20.glDrawArrays(aVar.f205d, 0, aVar.f202a);
                try {
                    GlUtil.b();
                } catch (GlUtil.GlException e18) {
                    Log.e("ProjectionRenderer", "Failed to render", e18);
                }
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            float f10;
            boolean z10 = false;
            GLES20.glViewport(0, 0, i10, i11);
            float f11 = i10 / i11;
            if (f11 > 1.0f) {
                z10 = true;
            }
            if (z10) {
                f10 = (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / f11)) * 2.0d);
            } else {
                f10 = 90.0f;
            }
            Matrix.perspectiveM(this.f232b, 0, f10, f11, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            j jVar = j.this;
            jVar.f224e.post(new l0.g(6, jVar, this.f231a.b()));
        }
    }

    /* compiled from: SphericalGLSurfaceView.java */
    /* loaded from: classes.dex */
    public interface b {
        void x();

        void y(Surface surface);
    }

    public j(Context context) {
        super(context, null);
        this.f220a = new CopyOnWriteArrayList<>();
        this.f224e = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService("sensor");
        systemService.getClass();
        SensorManager sensorManager = (SensorManager) systemService;
        this.f221b = sensorManager;
        Sensor defaultSensor = y.f11361a >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.f222c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        i iVar = new i();
        this.f225f = iVar;
        a aVar = new a(iVar);
        View.OnTouchListener kVar = new k(context, aVar);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getClass();
        this.f223d = new d(windowManager.getDefaultDisplay(), kVar, aVar);
        this.f228q = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(kVar);
    }

    public final void a() {
        boolean z10;
        if (this.f228q && this.f229r) {
            z10 = true;
        } else {
            z10 = false;
        }
        Sensor sensor = this.f222c;
        if (sensor != null && z10 != this.f230s) {
            d dVar = this.f223d;
            SensorManager sensorManager = this.f221b;
            if (z10) {
                sensorManager.registerListener(dVar, sensor, 0);
            } else {
                sensorManager.unregisterListener(dVar);
            }
            this.f230s = z10;
        }
    }

    public a3.a getCameraMotionListener() {
        return this.f225f;
    }

    public z2.f getVideoFrameMetadataListener() {
        return this.f225f;
    }

    public Surface getVideoSurface() {
        return this.f227p;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f224e.post(new n1.g(this, 2));
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        this.f229r = false;
        a();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        this.f229r = true;
        a();
    }

    public void setDefaultStereoMode(int i10) {
        this.f225f.f217s = i10;
    }

    public void setUseSensorRotation(boolean z10) {
        this.f228q = z10;
        a();
    }
}
