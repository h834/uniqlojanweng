package gm;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.o;

/* compiled from: ReviewViewModel.kt */
/* loaded from: classes2.dex */
public final class l extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final e f14928p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final o f14929q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final o f14930r;

    /* renamed from: s, reason: collision with root package name */
    public String f14931s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<d9.h> f14932t;

    @NotNull
    public final tr.b<String> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.a<List<hm.g>> f14933v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final h1.o<hm.j> f14934w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(@NotNull e useCase, @NotNull o observeOnScheduler, @NotNull o subscribeOnScheduler) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f14928p = useCase;
        this.f14929q = observeOnScheduler;
        this.f14930r = subscribeOnScheduler;
        this.f14932t = androidx.activity.b.l("create(...)");
        this.u = androidx.activity.b.l("create(...)");
        tr.a<List<hm.g>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f14933v = D;
        this.f14934w = new h1.o<>();
    }
}
