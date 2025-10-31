package v0;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: MenuHostHelper.java */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f32866a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList<m> f32867b = new CopyOnWriteArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f32868c = new HashMap();

    /* compiled from: MenuHostHelper.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final androidx.lifecycle.k f32869a;

        /* renamed from: b, reason: collision with root package name */
        public androidx.lifecycle.p f32870b;

        public a(@NonNull androidx.lifecycle.k kVar, @NonNull androidx.lifecycle.p pVar) {
            this.f32869a = kVar;
            this.f32870b = pVar;
            kVar.a(pVar);
        }
    }

    public k(@NonNull androidx.activity.e eVar) {
        this.f32866a = eVar;
    }

    public final void a(@NonNull m mVar) {
        this.f32867b.remove(mVar);
        a aVar = (a) this.f32868c.remove(mVar);
        if (aVar != null) {
            aVar.f32869a.c(aVar.f32870b);
            aVar.f32870b = null;
        }
        this.f32866a.run();
    }
}
