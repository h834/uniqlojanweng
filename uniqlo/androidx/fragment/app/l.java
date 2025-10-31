package androidx.fragment.app;

import java.util.ArrayList;

/* compiled from: DefaultSpecialEffectsController.java */
/* loaded from: classes.dex */
public final class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3487a;

    public l(ArrayList arrayList) {
        this.f3487a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t0.a(4, this.f3487a);
    }
}
