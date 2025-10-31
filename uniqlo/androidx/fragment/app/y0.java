package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;
import v0.e0;

/* compiled from: FragmentTransitionImpl.java */
/* loaded from: classes.dex */
public final class y0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3605a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3606b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3607c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3609e;

    public y0(int i10, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f3605a = i10;
        this.f3606b = arrayList;
        this.f3607c = arrayList2;
        this.f3608d = arrayList3;
        this.f3609e = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i10 = 0; i10 < this.f3605a; i10++) {
            View view = (View) this.f3606b.get(i10);
            String str = (String) this.f3607c.get(i10);
            WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
            e0.i.v(view, str);
            e0.i.v((View) this.f3608d.get(i10), (String) this.f3609e.get(i10));
        }
    }
}
