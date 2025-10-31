package an;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DoubleClickPreventer.kt */
/* loaded from: classes2.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final tr.a<Boolean> f1593a;

    public r() {
        tr.a<Boolean> E = tr.a.E(Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(E, "createDefault(...)");
        this.f1593a = E;
    }

    @NotNull
    public final cr.k a() {
        a7.g gVar = a7.g.f343a;
        tr.a<Boolean> aVar = this.f1593a;
        aVar.getClass();
        xq.b v4 = new hr.s(aVar, gVar).h(500L, TimeUnit.MILLISECONDS).v(new q(this), ar.a.f6230e, ar.a.f6228c);
        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
        return (cr.k) v4;
    }
}
