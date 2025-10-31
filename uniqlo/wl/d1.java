package wl;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class d1<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f34397a;

    public d1(e0 e0Var) {
        this.f34397a = e0Var;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        xl.b1 it = (xl.b1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!this.f34397a.f34417v.H0()) {
            xl.d1 stylingBook = xl.d1.a(it.f35835a, zr.b0.f39229a);
            Intrinsics.checkNotNullParameter(stylingBook, "stylingBook");
            xl.d1 stylingHint = it.f35836b;
            Intrinsics.checkNotNullParameter(stylingHint, "stylingHint");
            return new xl.b1(stylingBook, stylingHint);
        }
        return it;
    }
}
