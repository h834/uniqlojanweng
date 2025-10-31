package vm;

import an.a0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.c1;
import xl.d1;

/* compiled from: StylingListViewModel.kt */
/* loaded from: classes2.dex */
public final class v extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final l f33561p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final a0 f33562q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final tr.a<d1> f33563r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<c1> f33564s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(@NotNull l usecase, @NotNull a0 featureFlagsConfiguration) {
        super(usecase);
        Intrinsics.checkNotNullParameter(usecase, "usecase");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        this.f33561p = usecase;
        this.f33562q = featureFlagsConfiguration;
        tr.a<d1> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f33563r = D;
        this.f33564s = androidx.activity.b.l("create(...)");
    }
}
