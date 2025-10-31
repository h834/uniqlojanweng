package p9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardDeactivateViewModel.kt */
/* loaded from: classes.dex */
public final class h extends g9.b {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final h9.q f27254p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final l7.a<x9.b, x9.a> f27255q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final g9.h f27256r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<y9.g> f27257s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<y9.g> f27258t;

    @NotNull
    public final tr.b<y9.g> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.b<y9.g> f27259v;

    public h(@NotNull l7.a accountDataManager, @NotNull g9.h paymentHelper, @NotNull h9.q manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(accountDataManager, "accountDataManager");
        Intrinsics.checkNotNullParameter(paymentHelper, "paymentHelper");
        this.f27254p = manager;
        this.f27255q = accountDataManager;
        this.f27256r = paymentHelper;
        this.f27257s = androidx.activity.b.l("create(...)");
        this.f27258t = androidx.activity.b.l("create(...)");
        this.u = androidx.activity.b.l("create(...)");
        this.f27259v = androidx.activity.b.l("create(...)");
    }
}
