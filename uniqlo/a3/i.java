package a3;

import a3.e;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.GLES20;
import androidx.media3.common.util.GlUtil;
import d2.q;
import d2.u;
import d2.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: SceneRenderer.java */
/* loaded from: classes.dex */
public final class i implements z2.f, a {

    /* renamed from: q, reason: collision with root package name */
    public int f215q;

    /* renamed from: r, reason: collision with root package name */
    public SurfaceTexture f216r;
    public byte[] u;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f207a = new AtomicBoolean();

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f208b = new AtomicBoolean(true);

    /* renamed from: c, reason: collision with root package name */
    public final g f209c = new g();

    /* renamed from: d, reason: collision with root package name */
    public final c f210d = new c();

    /* renamed from: e, reason: collision with root package name */
    public final u f211e = new u();

    /* renamed from: f, reason: collision with root package name */
    public final u f212f = new u();

    /* renamed from: i, reason: collision with root package name */
    public final float[] f213i = new float[16];

    /* renamed from: p, reason: collision with root package name */
    public final float[] f214p = new float[16];

    /* renamed from: s, reason: collision with root package name */
    public volatile int f217s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f218t = -1;

    @Override // a3.a
    public final void a(long j10, float[] fArr) {
        this.f210d.f174c.a(j10, fArr);
    }

    public final SurfaceTexture b() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            GlUtil.b();
            this.f209c.a();
            GlUtil.b();
            GlUtil.c("No current context", !y.a(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT));
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            GlUtil.b();
            int i10 = iArr[0];
            GlUtil.a(36197, i10);
            this.f215q = i10;
        } catch (GlUtil.GlException e10) {
            d2.k.d("SceneRenderer", "Failed to initialize the renderer", e10);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f215q);
        this.f216r = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: a3.h
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                i.this.f207a.set(true);
            }
        });
        return this.f216r;
    }

    @Override // a3.a
    public final void d() {
        this.f211e.b();
        c cVar = this.f210d;
        cVar.f174c.b();
        cVar.f175d = false;
        this.f208b.set(true);
    }

    @Override // z2.f
    public final void e(long j10, long j11, androidx.media3.common.i iVar, MediaFormat mediaFormat) {
        float f10;
        float f11;
        int i10;
        int i11;
        int i12;
        ArrayList<e.a> arrayList;
        boolean z10;
        this.f211e.a(j11, Long.valueOf(j10));
        byte[] bArr = iVar.D;
        int i13 = iVar.E;
        byte[] bArr2 = this.u;
        int i14 = this.f218t;
        this.u = bArr;
        if (i13 == -1) {
            i13 = this.f217s;
        }
        this.f218t = i13;
        if (i14 != i13 || !Arrays.equals(bArr2, this.u)) {
            byte[] bArr3 = this.u;
            e eVar = null;
            if (bArr3 != null) {
                int i15 = this.f218t;
                q qVar = new q(bArr3);
                try {
                    qVar.H(4);
                    int f12 = qVar.f();
                    qVar.G(0);
                    if (f12 == 1886547818) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
                if (z10) {
                    qVar.H(8);
                    int i16 = qVar.f11344b;
                    int i17 = qVar.f11345c;
                    while (i16 < i17) {
                        int f13 = qVar.f() + i16;
                        if (f13 <= i16 || f13 > i17) {
                            break;
                        }
                        int f14 = qVar.f();
                        if (f14 != 2037673328 && f14 != 1836279920) {
                            qVar.G(f13);
                            i16 = f13;
                        }
                        qVar.F(f13);
                        arrayList = f.a(qVar);
                        break;
                    }
                    arrayList = null;
                } else {
                    arrayList = f.a(qVar);
                }
                if (arrayList != null) {
                    int size = arrayList.size();
                    if (size != 1) {
                        if (size == 2) {
                            eVar = new e(arrayList.get(0), arrayList.get(1), i15);
                        }
                    } else {
                        e.a aVar = arrayList.get(0);
                        eVar = new e(aVar, aVar, i15);
                    }
                }
            }
            if (eVar == null || !g.b(eVar)) {
                int i18 = this.f218t;
                float radians = (float) Math.toRadians(180.0f);
                float radians2 = (float) Math.toRadians(360.0f);
                float f15 = radians / 36;
                float f16 = radians2 / 72;
                float[] fArr = new float[15984];
                float[] fArr2 = new float[10656];
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                for (int i22 = 36; i19 < i22; i22 = 36) {
                    float f17 = radians / 2.0f;
                    float f18 = (i19 * f15) - f17;
                    int i23 = i19 + 1;
                    float f19 = (i23 * f15) - f17;
                    int i24 = 0;
                    while (i24 < 73) {
                        int i25 = i23;
                        int i26 = 0;
                        int i27 = 2;
                        while (i26 < i27) {
                            if (i26 == 0) {
                                f11 = f19;
                                f10 = f18;
                            } else {
                                f10 = f19;
                                f11 = f10;
                            }
                            float f20 = i24 * f16;
                            float f21 = f18;
                            int i28 = i20 + 1;
                            float f22 = f16;
                            double d5 = 50.0f;
                            int i29 = i24;
                            double d10 = (f20 + 3.1415927f) - (radians2 / 2.0f);
                            float f23 = f15;
                            double d11 = f10;
                            int i30 = i18;
                            int i31 = i26;
                            fArr[i20] = -((float) (Math.cos(d11) * Math.sin(d10) * d5));
                            int i32 = i28 + 1;
                            fArr[i28] = (float) (Math.sin(d11) * d5);
                            int i33 = i32 + 1;
                            fArr[i32] = (float) (Math.cos(d11) * Math.cos(d10) * d5);
                            int i34 = i21 + 1;
                            fArr2[i21] = f20 / radians2;
                            int i35 = i34 + 1;
                            fArr2[i34] = ((i19 + i31) * f23) / radians;
                            if (i29 == 0 && i31 == 0) {
                                i10 = i29;
                                i11 = i31;
                            } else {
                                i10 = i29;
                                i11 = i31;
                                if (i10 != 72 || i11 != 1) {
                                    i12 = 2;
                                    i21 = i35;
                                    i20 = i33;
                                    i26 = i11 + 1;
                                    i24 = i10;
                                    i27 = i12;
                                    f19 = f11;
                                    f16 = f22;
                                    f18 = f21;
                                    f15 = f23;
                                    i18 = i30;
                                }
                            }
                            System.arraycopy(fArr, i33 - 3, fArr, i33, 3);
                            i33 += 3;
                            i12 = 2;
                            System.arraycopy(fArr2, i35 - 2, fArr2, i35, 2);
                            i35 += 2;
                            i21 = i35;
                            i20 = i33;
                            i26 = i11 + 1;
                            i24 = i10;
                            i27 = i12;
                            f19 = f11;
                            f16 = f22;
                            f18 = f21;
                            f15 = f23;
                            i18 = i30;
                        }
                        i24++;
                        i23 = i25;
                        f18 = f18;
                        i18 = i18;
                    }
                    i19 = i23;
                }
                e.a aVar2 = new e.a(new e.b(0, fArr, fArr2, 1));
                eVar = new e(aVar2, aVar2, i18);
            }
            this.f212f.a(j11, eVar);
        }
    }
}
