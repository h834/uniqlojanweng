package w6;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import h7.j;
import n6.r;
import n6.v;

/* compiled from: DrawableResource.java */
/* loaded from: classes.dex */
public abstract class b<T extends Drawable> implements v<T>, r {

    /* renamed from: a, reason: collision with root package name */
    public final T f34062a;

    public b(T t7) {
        j.b(t7);
        this.f34062a = t7;
    }

    @Override // n6.r
    public void a() {
        T t7 = this.f34062a;
        if (t7 instanceof BitmapDrawable) {
            ((BitmapDrawable) t7).getBitmap().prepareToDraw();
        } else if (t7 instanceof y6.c) {
            ((y6.c) t7).f36672a.f36682a.f36694l.prepareToDraw();
        }
    }

    @Override // n6.v
    @NonNull
    public final Object get() {
        T t7 = this.f34062a;
        Drawable.ConstantState constantState = t7.getConstantState();
        if (constantState != null) {
            return constantState.newDrawable();
        }
        return t7;
    }
}
