package kl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessageHistoryViewModel.kt */
/* loaded from: classes2.dex */
public final class f extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final a f21440p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final hj.j f21441q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final tr.b<d9.h> f21442r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<ll.d> f21443s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final h1.n f21444t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@NotNull a useCase, @NotNull hj.a analyticsManager, @NotNull hj.j firebaseAnalyticsManager) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        this.f21440p = useCase;
        this.f21441q = firebaseAnalyticsManager;
        this.f21442r = androidx.activity.b.l("create(...)");
        this.f21443s = androidx.activity.b.l("create(...)");
        this.f21444t = new h1.n();
    }
}
