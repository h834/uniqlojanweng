package g6;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import java.io.Closeable;
import mp.t;

/* compiled from: Utils.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final PathMeasure f14642a = new PathMeasure();

    /* renamed from: b, reason: collision with root package name */
    public static final Path f14643b = new Path();

    /* renamed from: c, reason: collision with root package name */
    public static final Path f14644c = new Path();

    /* renamed from: d, reason: collision with root package name */
    public static final float[] f14645d = new float[4];

    /* renamed from: e, reason: collision with root package name */
    public static final float f14646e = (float) (Math.sqrt(2.0d) / 2.0d);

    /* renamed from: f, reason: collision with root package name */
    public static float f14647f = -1.0f;

    public static void a(Path path, float f10, float f11, float f12) {
        PathMeasure pathMeasure = f14642a;
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f10 == 1.0f && f11 == 0.0f) {
            t.p();
            return;
        }
        if (length >= 1.0f && Math.abs((f11 - f10) - 1.0f) >= 0.01d) {
            float f13 = f10 * length;
            float f14 = f11 * length;
            float f15 = f12 * length;
            float min = Math.min(f13, f14) + f15;
            float max = Math.max(f13, f14) + f15;
            if (min >= length && max >= length) {
                min = f.c(min, length);
                max = f.c(max, length);
            }
            if (min < 0.0f) {
                min = f.c(min, length);
            }
            if (max < 0.0f) {
                max = f.c(max, length);
            }
            if (min == max) {
                path.reset();
                t.p();
                return;
            }
            if (min >= max) {
                min -= length;
            }
            Path path2 = f14643b;
            path2.reset();
            pathMeasure.getSegment(min, max, path2, true);
            Path path3 = f14644c;
            if (max > length) {
                path3.reset();
                pathMeasure.getSegment(0.0f, max % length, path3, true);
                path2.addPath(path3);
            } else if (min < 0.0f) {
                path3.reset();
                pathMeasure.getSegment(min + length, length, path3, true);
                path2.addPath(path3);
            }
            path.set(path2);
            t.p();
            return;
        }
        t.p();
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    public static float c() {
        if (f14647f == -1.0f) {
            f14647f = Resources.getSystem().getDisplayMetrics().density;
        }
        return f14647f;
    }

    public static float d(Matrix matrix) {
        float[] fArr = f14645d;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f10 = f14646e;
        fArr[2] = f10;
        fArr[3] = f10;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }
}
