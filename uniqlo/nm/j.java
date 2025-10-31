package nm;

import h1.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.o;

/* compiled from: StoreDetailViewModel.kt */
/* loaded from: classes2.dex */
public final class j extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final b f24527p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final o f24528q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final o f24529r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final h1.o<om.b> f24530s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final n f24531t;

    @NotNull
    public final n u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f24532v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f24533w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull b useCase, @NotNull o observeOnScheduler, @NotNull o subscribeOnScheduler) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f24527p = useCase;
        this.f24528q = observeOnScheduler;
        this.f24529r = subscribeOnScheduler;
        this.f24530s = new h1.o<>();
        this.f24531t = new n(false);
        this.u = new n(false);
        this.f24532v = androidx.activity.b.l("create(...)");
        this.f24533w = androidx.activity.b.l("create(...)");
    }
}
