package wl;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class g0<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f34487a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34488b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gm.a f34489c;

    public g0(e0 e0Var, int i10, gm.a aVar) {
        this.f34487a = e0Var;
        this.f34488b = i10;
        this.f34489c = aVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        xq.b it = (xq.b) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f34487a.S.c(new hm.e(this.f34488b, this.f34489c, true));
    }
}
