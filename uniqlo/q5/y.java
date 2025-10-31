package q5;

import androidx.annotation.NonNull;
import androidx.work.impl.WorkDatabase;

/* compiled from: WorkForegroundUpdater.java */
/* loaded from: classes.dex */
public final class y implements g5.g {

    /* renamed from: a, reason: collision with root package name */
    public final s5.b f28156a;

    /* renamed from: b, reason: collision with root package name */
    public final o5.a f28157b;

    /* renamed from: c, reason: collision with root package name */
    public final p5.t f28158c;

    static {
        g5.l.f("WMFgUpdater");
    }

    public y(@NonNull WorkDatabase workDatabase, @NonNull o5.a aVar, @NonNull s5.b bVar) {
        this.f28157b = aVar;
        this.f28156a = bVar;
        this.f28158c = workDatabase.u();
    }
}
