package y6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;
import k6.k;
import n6.v;

/* compiled from: GifDrawableTransformation.java */
/* loaded from: classes.dex */
public final class f implements k<c> {

    /* renamed from: b, reason: collision with root package name */
    public final k<Bitmap> f36683b;

    public f(k<Bitmap> kVar) {
        h7.j.b(kVar);
        this.f36683b = kVar;
    }

    @Override // k6.e
    public final void a(@NonNull MessageDigest messageDigest) {
        this.f36683b.a(messageDigest);
    }

    @Override // k6.k
    @NonNull
    public final v b(@NonNull com.bumptech.glide.f fVar, @NonNull v vVar, int i10, int i11) {
        c cVar = (c) vVar.get();
        u6.d dVar = new u6.d(cVar.f36672a.f36682a.f36694l, com.bumptech.glide.c.b(fVar).f7864a);
        k<Bitmap> kVar = this.f36683b;
        v b9 = kVar.b(fVar, dVar, i10, i11);
        if (!dVar.equals(b9)) {
            dVar.b();
        }
        cVar.f36672a.f36682a.c(kVar, (Bitmap) b9.get());
        return vVar;
    }

    @Override // k6.e
    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f36683b.equals(((f) obj).f36683b);
        }
        return false;
    }

    @Override // k6.e
    public final int hashCode() {
        return this.f36683b.hashCode();
    }
}
