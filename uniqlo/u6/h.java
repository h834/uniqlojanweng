package u6;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* compiled from: CenterInside.java */
/* loaded from: classes.dex */
public final class h extends e {

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f32175b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(k6.e.f20601a);

    @Override // k6.e
    public final void a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f32175b);
    }

    @Override // u6.e
    public final Bitmap c(@NonNull o6.d dVar, @NonNull Bitmap bitmap, int i10, int i11) {
        Paint paint = w.f32225a;
        if (bitmap.getWidth() <= i10 && bitmap.getHeight() <= i11) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
                return bitmap;
            }
            return bitmap;
        }
        if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
        }
        return w.b(dVar, bitmap, i10, i11);
    }

    @Override // k6.e
    public final boolean equals(Object obj) {
        return obj instanceof h;
    }

    @Override // k6.e
    public final int hashCode() {
        return -670243078;
    }
}
