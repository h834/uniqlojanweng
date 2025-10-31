package u6;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* compiled from: CircleCrop.java */
/* loaded from: classes.dex */
public final class i extends e {

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f32176b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(k6.e.f20601a);

    @Override // k6.e
    public final void a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f32176b);
    }

    @Override // u6.e
    public final Bitmap c(@NonNull o6.d dVar, @NonNull Bitmap bitmap, int i10, int i11) {
        Bitmap.Config config;
        Bitmap e10;
        Bitmap.Config config2;
        Paint paint = w.f32225a;
        int min = Math.min(i10, i11);
        float f10 = min;
        float f11 = f10 / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float max = Math.max(f10 / width, f10 / height);
        float f12 = width * max;
        float f13 = max * height;
        float f14 = (f10 - f12) / 2.0f;
        float f15 = (f10 - f13) / 2.0f;
        RectF rectF = new RectF(f14, f15, f12 + f14, f13 + f15);
        if (Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) {
            config = Bitmap.Config.RGBA_F16;
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        if (config.equals(bitmap.getConfig())) {
            e10 = bitmap;
        } else {
            e10 = dVar.e(bitmap.getWidth(), bitmap.getHeight(), config);
            new Canvas(e10).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        if (Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) {
            config2 = Bitmap.Config.RGBA_F16;
        } else {
            config2 = Bitmap.Config.ARGB_8888;
        }
        Bitmap e11 = dVar.e(min, min, config2);
        e11.setHasAlpha(true);
        Lock lock = w.f32228d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(e11);
            canvas.drawCircle(f11, f11, f11, w.f32226b);
            canvas.drawBitmap(e10, (Rect) null, rectF, w.f32227c);
            canvas.setBitmap(null);
            lock.unlock();
            if (!e10.equals(bitmap)) {
                dVar.d(e10);
            }
            return e11;
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    @Override // k6.e
    public final boolean equals(Object obj) {
        return obj instanceof i;
    }

    @Override // k6.e
    public final int hashCode() {
        return 1101716364;
    }
}
