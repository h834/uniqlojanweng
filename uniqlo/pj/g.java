package pj;

import an.o1;
import h1.n;
import hj.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WithdrawalViewModel.kt */
/* loaded from: classes2.dex */
public final class g extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final a f27535p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final j f27536q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f27537r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f27538s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final n f27539t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull a useCase, @NotNull j firebaseAnalyticsManager) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        this.f27535p = useCase;
        this.f27536q = firebaseAnalyticsManager;
        this.f27537r = androidx.activity.b.l("create(...)");
        this.f27538s = androidx.activity.b.l("create(...)");
        this.f27539t = new n(false);
    }
}
