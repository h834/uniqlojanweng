package w6;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import k6.g;
import k6.i;
import n6.v;

/* compiled from: UnitDrawableDecoder.java */
/* loaded from: classes.dex */
public final class f implements i<Drawable, Drawable> {
    @Override // k6.i
    public final /* bridge */ /* synthetic */ boolean a(@NonNull Drawable drawable, @NonNull g gVar) {
        return true;
    }

    @Override // k6.i
    public final v<Drawable> b(@NonNull Drawable drawable, int i10, int i11, @NonNull g gVar) {
        Drawable drawable2 = drawable;
        if (drawable2 != null) {
            return new d(drawable2);
        }
        return null;
    }
}
