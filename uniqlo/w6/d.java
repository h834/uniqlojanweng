package w6;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* compiled from: NonOwnedDrawableResource.java */
/* loaded from: classes.dex */
public final class d extends b<Drawable> {
    public d(Drawable drawable) {
        super(drawable);
    }

    @Override // n6.v
    public final int c() {
        T t7 = this.f34062a;
        return Math.max(1, t7.getIntrinsicHeight() * t7.getIntrinsicWidth() * 4);
    }

    @Override // n6.v
    @NonNull
    public final Class<Drawable> d() {
        return this.f34062a.getClass();
    }

    @Override // n6.v
    public final void b() {
    }
}
