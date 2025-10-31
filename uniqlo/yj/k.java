package yj;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.p;

/* compiled from: CartViewModel.kt */
/* loaded from: classes2.dex */
public final class k extends rj.a {

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public static final List<zj.a> f37584s = p.e(new zj.a("1"), new zj.a("2"), new zj.a("3"), new zj.a("4"), new zj.a("5"), new zj.a("6"));

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final c f37585p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.a<List<l>> f37586q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final List<Integer> f37587r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(@NotNull c useCase) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        this.f37585p = useCase;
        tr.a<List<l>> E = tr.a.E(b0.f39229a);
        Intrinsics.checkNotNullExpressionValue(E, "createDefault(...)");
        this.f37586q = E;
        this.f37587r = p.e(1, 2, 3, 4, 5);
    }
}
