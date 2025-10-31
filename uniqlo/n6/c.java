package n6;

import androidx.annotation.NonNull;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import n6.q;

/* compiled from: ActiveResources.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f24110a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f24111b;

    /* renamed from: c, reason: collision with root package name */
    public final ReferenceQueue<q<?>> f24112c;

    /* renamed from: d, reason: collision with root package name */
    public q.a f24113d;

    /* compiled from: ActiveResources.java */
    /* loaded from: classes.dex */
    public static final class a extends WeakReference<q<?>> {

        /* renamed from: a, reason: collision with root package name */
        public final k6.e f24114a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f24115b;

        /* renamed from: c, reason: collision with root package name */
        public v<?> f24116c;

        public a(@NonNull k6.e eVar, @NonNull q<?> qVar, @NonNull ReferenceQueue<? super q<?>> referenceQueue, boolean z10) {
            super(qVar, referenceQueue);
            v<?> vVar;
            h7.j.b(eVar);
            this.f24114a = eVar;
            if (qVar.f24241a && z10) {
                vVar = qVar.f24243c;
                h7.j.b(vVar);
            } else {
                vVar = null;
            }
            this.f24116c = vVar;
            this.f24115b = qVar.f24241a;
        }
    }

    public c() {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new n6.a());
        this.f24111b = new HashMap();
        this.f24112c = new ReferenceQueue<>();
        this.f24110a = false;
        newSingleThreadExecutor.execute(new b(this));
    }

    public final synchronized void a(k6.e eVar, q<?> qVar) {
        a aVar = (a) this.f24111b.put(eVar, new a(eVar, qVar, this.f24112c, this.f24110a));
        if (aVar != null) {
            aVar.f24116c = null;
            aVar.clear();
        }
    }

    public final void b(@NonNull a aVar) {
        v<?> vVar;
        synchronized (this) {
            this.f24111b.remove(aVar.f24114a);
            if (aVar.f24115b && (vVar = aVar.f24116c) != null) {
                this.f24113d.a(aVar.f24114a, new q<>(vVar, true, false, aVar.f24114a, this.f24113d));
            }
        }
    }
}
