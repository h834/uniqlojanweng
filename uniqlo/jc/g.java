package jc;

import android.view.View;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import v0.u0;
import v0.v0;

/* compiled from: InsetsAnimationCallback.java */
/* loaded from: classes2.dex */
public final class g extends u0.b {

    /* renamed from: c, reason: collision with root package name */
    public final View f17904c;

    /* renamed from: d, reason: collision with root package name */
    public int f17905d;

    /* renamed from: e, reason: collision with root package name */
    public int f17906e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f17907f = new int[2];

    public g(View view) {
        this.f17904c = view;
    }

    @Override // v0.u0.b
    @NonNull
    public final v0 a(@NonNull v0 v0Var, @NonNull List<u0> list) {
        Iterator<u0> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if ((it.next().f32885a.c() & 8) != 0) {
                this.f17904c.setTranslationY(ec.a.b(r0.f32885a.b(), this.f17906e, 0));
                break;
            }
        }
        return v0Var;
    }
}
