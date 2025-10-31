package vm;

import an.a0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StyleBookListViewModel.kt */
/* loaded from: classes2.dex */
public final class c extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final l f33505p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.a<List<xl.k>> f33506q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final tr.b<xl.k> f33507r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull l useCase, @NotNull a0 featureFlagsConfiguration) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        this.f33505p = useCase;
        tr.a<List<xl.k>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f33506q = D;
        this.f33507r = androidx.activity.b.l("create(...)");
    }
}
