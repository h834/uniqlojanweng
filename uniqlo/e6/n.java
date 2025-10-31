package e6;

import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import f6.c;
import java.lang.ref.WeakReference;

/* compiled from: KeyframeParser.java */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: b, reason: collision with root package name */
    public static w.i<WeakReference<Interpolator>> f12535b;

    /* renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f12534a = new LinearInterpolator();

    /* renamed from: c, reason: collision with root package name */
    public static final c.a f12536c = c.a.a("t", "s", "e", "o", "i", "h", "to", "ti");

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0024. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> h6.a<T> a(f6.c cVar, u5.c cVar2, float f10, d0<T> d0Var, boolean z10) {
        Interpolator interpolator;
        T t7;
        int i10;
        WeakReference weakReference;
        Interpolator linearInterpolator;
        if (z10) {
            cVar.h();
            Interpolator interpolator2 = null;
            PointF pointF = null;
            PointF pointF2 = null;
            T t10 = null;
            PointF pointF3 = null;
            PointF pointF4 = null;
            T t11 = null;
            float f11 = 0.0f;
            while (true) {
                boolean z11 = false;
                float f12 = f11;
                T t12 = t10;
                while (cVar.e0()) {
                    switch (cVar.u0(f12536c)) {
                        case 0:
                            f12 = (float) cVar.i0();
                        case 1:
                            t12 = d0Var.e(cVar, f10);
                        case 2:
                            t11 = d0Var.e(cVar, f10);
                        case 3:
                            pointF3 = m.b(cVar, f10);
                        case 4:
                            pointF4 = m.b(cVar, f10);
                        case 5:
                            z11 = true;
                            if (cVar.m0() == 1) {
                            }
                            break;
                        case 6:
                            pointF2 = m.b(cVar, f10);
                        case 7:
                            pointF = m.b(cVar, f10);
                        default:
                            cVar.B0();
                    }
                    while (cVar.e0()) {
                    }
                }
                cVar.M();
                if (z11) {
                    interpolator = f12534a;
                    t7 = t12;
                } else {
                    if (pointF3 != null && pointF4 != null) {
                        float f13 = -f10;
                        pointF3.x = g6.f.b(pointF3.x, f13, f10);
                        pointF3.y = g6.f.b(pointF3.y, -100.0f, 100.0f);
                        pointF4.x = g6.f.b(pointF4.x, f13, f10);
                        float b9 = g6.f.b(pointF4.y, -100.0f, 100.0f);
                        pointF4.y = b9;
                        float f14 = pointF3.x;
                        float f15 = pointF3.y;
                        float f16 = pointF4.x;
                        PathMeasure pathMeasure = g6.g.f14642a;
                        if (f14 != 0.0f) {
                            i10 = (int) (527 * f14);
                        } else {
                            i10 = 17;
                        }
                        if (f15 != 0.0f) {
                            i10 = (int) (i10 * 31 * f15);
                        }
                        if (f16 != 0.0f) {
                            i10 = (int) (i10 * 31 * f16);
                        }
                        if (b9 != 0.0f) {
                            i10 = (int) (i10 * 31 * b9);
                        }
                        synchronized (n.class) {
                            if (f12535b == null) {
                                f12535b = new w.i<>();
                            }
                            weakReference = (WeakReference) f12535b.d(i10, null);
                        }
                        if (weakReference != null) {
                            interpolator2 = (Interpolator) weakReference.get();
                        }
                        if (weakReference == null || interpolator2 == null) {
                            pointF3.x /= f10;
                            pointF3.y /= f10;
                            float f17 = pointF4.x / f10;
                            pointF4.x = f17;
                            float f18 = pointF4.y / f10;
                            pointF4.y = f18;
                            try {
                                linearInterpolator = x0.a.b(pointF3.x, pointF3.y, f17, f18);
                            } catch (IllegalArgumentException e10) {
                                if (e10.getMessage().equals("The Path cannot loop back on itself.")) {
                                    linearInterpolator = x0.a.b(Math.min(pointF3.x, 1.0f), pointF3.y, Math.max(pointF4.x, 0.0f), pointF4.y);
                                } else {
                                    linearInterpolator = new LinearInterpolator();
                                }
                            }
                            interpolator2 = linearInterpolator;
                            try {
                                WeakReference<Interpolator> weakReference2 = new WeakReference<>(interpolator2);
                                synchronized (n.class) {
                                    f12535b.e(i10, weakReference2);
                                }
                            } catch (ArrayIndexOutOfBoundsException unused) {
                            }
                        }
                    } else {
                        interpolator2 = f12534a;
                    }
                    interpolator = interpolator2;
                    t7 = t11;
                }
                h6.a<T> aVar = new h6.a<>(cVar2, t12, t7, interpolator, f12, null);
                aVar.f15583m = pointF2;
                aVar.f15584n = pointF;
                return aVar;
                t10 = t12;
                f11 = f12;
            }
        } else {
            return new h6.a<>(d0Var.e(cVar, f10));
        }
    }
}
