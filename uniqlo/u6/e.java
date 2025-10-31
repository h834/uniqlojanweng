package u6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* compiled from: BitmapTransformation.java */
/* loaded from: classes.dex */
public abstract class e implements k6.k<Bitmap> {
    @Override // k6.k
    @NonNull
    public final n6.v b(@NonNull com.bumptech.glide.f fVar, @NonNull n6.v vVar, int i10, int i11) {
        if (h7.k.g(i10, i11)) {
            o6.d dVar = com.bumptech.glide.c.b(fVar).f7864a;
            Bitmap bitmap = (Bitmap) vVar.get();
            if (i10 == Integer.MIN_VALUE) {
                i10 = bitmap.getWidth();
            }
            if (i11 == Integer.MIN_VALUE) {
                i11 = bitmap.getHeight();
            }
            Bitmap c10 = c(dVar, bitmap, i10, i11);
            if (!bitmap.equals(c10)) {
                return d.e(c10, dVar);
            }
            return vVar;
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i10 + " or height: " + i11 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }

    public abstract Bitmap c(@NonNull o6.d dVar, @NonNull Bitmap bitmap, int i10, int i11);
}
