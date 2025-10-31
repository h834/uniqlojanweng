package u6;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* compiled from: CenterCrop.java */
/* loaded from: classes.dex */
public final class g extends e {

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f32174b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(k6.e.f20601a);

    @Override // k6.e
    public final void a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f32174b);
    }

    @Override // u6.e
    public final Bitmap c(@NonNull o6.d dVar, @NonNull Bitmap bitmap, int i10, int i11) {
        float width;
        float height;
        Bitmap.Config config;
        Paint paint = w.f32225a;
        if (bitmap.getWidth() != i10 || bitmap.getHeight() != i11) {
            Matrix matrix = new Matrix();
            float f10 = 0.0f;
            if (bitmap.getWidth() * i11 > bitmap.getHeight() * i10) {
                width = i11 / bitmap.getHeight();
                f10 = (i10 - (bitmap.getWidth() * width)) * 0.5f;
                height = 0.0f;
            } else {
                width = i10 / bitmap.getWidth();
                height = (i11 - (bitmap.getHeight() * width)) * 0.5f;
            }
            matrix.setScale(width, width);
            matrix.postTranslate((int) (f10 + 0.5f), (int) (height + 0.5f));
            if (bitmap.getConfig() != null) {
                config = bitmap.getConfig();
            } else {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap e10 = dVar.e(i10, i11, config);
            e10.setHasAlpha(bitmap.hasAlpha());
            w.a(bitmap, e10, matrix);
            return e10;
        }
        return bitmap;
    }

    @Override // k6.e
    public final boolean equals(Object obj) {
        return obj instanceof g;
    }

    @Override // k6.e
    public final int hashCode() {
        return -599754482;
    }
}
