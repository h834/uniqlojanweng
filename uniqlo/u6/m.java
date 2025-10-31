package u6;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* compiled from: DrawableTransformation.java */
/* loaded from: classes.dex */
public final class m implements k6.k<Drawable> {

    /* renamed from: b, reason: collision with root package name */
    public final k6.k<Bitmap> f32195b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f32196c;

    public m(k6.k<Bitmap> kVar, boolean z10) {
        this.f32195b = kVar;
        this.f32196c = z10;
    }

    @Override // k6.e
    public final void a(@NonNull MessageDigest messageDigest) {
        this.f32195b.a(messageDigest);
    }

    @Override // k6.k
    @NonNull
    public final n6.v b(@NonNull com.bumptech.glide.f fVar, @NonNull n6.v vVar, int i10, int i11) {
        o6.d dVar = com.bumptech.glide.c.b(fVar).f7864a;
        Drawable drawable = (Drawable) vVar.get();
        d a10 = l.a(dVar, drawable, i10, i11);
        if (a10 == null) {
            if (!this.f32196c) {
                return vVar;
            }
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
        n6.v b9 = this.f32195b.b(fVar, a10, i10, i11);
        if (b9.equals(a10)) {
            b9.b();
            return vVar;
        }
        return new r(fVar.getResources(), b9);
    }

    @Override // k6.e
    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.f32195b.equals(((m) obj).f32195b);
        }
        return false;
    }

    @Override // k6.e
    public final int hashCode() {
        return this.f32195b.hashCode();
    }
}
