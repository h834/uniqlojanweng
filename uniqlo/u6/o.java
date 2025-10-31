package u6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* compiled from: FitCenter.java */
/* loaded from: classes.dex */
public final class o extends e {

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f32197b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(k6.e.f20601a);

    @Override // k6.e
    public final void a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f32197b);
    }

    @Override // u6.e
    public final Bitmap c(@NonNull o6.d dVar, @NonNull Bitmap bitmap, int i10, int i11) {
        return w.b(dVar, bitmap, i10, i11);
    }

    @Override // k6.e
    public final boolean equals(Object obj) {
        return obj instanceof o;
    }

    @Override // k6.e
    public final int hashCode() {
        return 1572326941;
    }
}
