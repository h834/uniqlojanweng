package ol;

import an.a0;
import an.o1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ol.m;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnboardingViewModel.kt */
/* loaded from: classes2.dex */
public final class s extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final o f26674p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final a0 f26675q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f26676r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f26677s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<List<m>> f26678t;

    @NotNull
    public final tr.b<o1> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final h1.n f26679v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final h1.n f26680w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(@NotNull o useCase, @NotNull a0 featureFlagsConfiguration) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        this.f26674p = useCase;
        this.f26675q = featureFlagsConfiguration;
        this.f26676r = androidx.activity.b.l("create(...)");
        this.f26677s = androidx.activity.b.l("create(...)");
        this.f26678t = androidx.activity.b.l("create(...)");
        this.u = androidx.activity.b.l("create(...)");
        this.f26679v = new h1.n(false);
        this.f26680w = new h1.n(false);
        m.a aVar = m.Companion;
    }
}
