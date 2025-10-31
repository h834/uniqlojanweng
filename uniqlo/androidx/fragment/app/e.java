package androidx.fragment.app;

import androidx.fragment.app.c1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: DefaultSpecialEffectsController.java */
/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f3399a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1.e f3400b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f3401c;

    public e(d dVar, ArrayList arrayList, c1.e eVar) {
        this.f3401c = dVar;
        this.f3399a = arrayList;
        this.f3400b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.f3399a;
        c1.e eVar = this.f3400b;
        if (list.contains(eVar)) {
            list.remove(eVar);
            this.f3401c.getClass();
            eVar.f3378a.applyState(eVar.f3380c.O);
        }
    }
}
