package wj;

import an.o1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BarcodeInputViewModel.kt */
/* loaded from: classes2.dex */
public final class e extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final f f34305p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final hj.j f34306q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final wq.o f34307r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final wq.o f34308s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f34309t;

    @NotNull
    public final tr.b<a> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final h1.n f34310v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f34311w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public String f34312x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull f useCase, @NotNull hj.j firebaseAnalyticsManager, @NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        this.f34305p = useCase;
        this.f34306q = firebaseAnalyticsManager;
        this.f34307r = subscribeOnScheduler;
        this.f34308s = observeOnScheduler;
        this.f34309t = androidx.activity.b.l("create(...)");
        this.u = androidx.activity.b.l("create(...)");
        this.f34310v = new h1.n(false);
        this.f34311w = new h1.o<>("");
        this.f34312x = "";
    }
}
