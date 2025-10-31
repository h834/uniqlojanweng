package zm;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: StartupUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class u<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f39116a;

    public u(e eVar) {
        this.f39116a = eVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        boolean z10;
        String token = (String) obj;
        Intrinsics.checkNotNullParameter(token, "token");
        if (token.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return dr.f.f12276a;
        }
        return new dr.h(new l7.r(8, this.f39116a, token));
    }
}
