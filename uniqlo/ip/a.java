package ip;

import android.view.View;
import androidx.annotation.NonNull;
import b5.a;
import gp.h;
import gp.i;

/* compiled from: BindableItem.java */
/* loaded from: classes2.dex */
public abstract class a<T extends b5.a> extends i<b<T>> {
    @Override // gp.i
    public final void k(@NonNull h hVar) {
        throw new RuntimeException("Doesn't get called");
    }

    @Override // gp.i
    public final void l(@NonNull h hVar, int i10) {
        w(((b) hVar).f17451x, i10);
    }

    @Override // gp.i
    @NonNull
    public final h n(@NonNull View view) {
        return new b(x(view));
    }

    public abstract void w(@NonNull T t7, int i10);

    @NonNull
    public abstract T x(@NonNull View view);
}
