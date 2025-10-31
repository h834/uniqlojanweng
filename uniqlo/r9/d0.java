package r9;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: SMSAuthViewModel.kt */
/* loaded from: classes.dex */
public final class d0<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f29509a;

    public d0(w wVar) {
        this.f29509a = wVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        x9.a it = (x9.a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it.f35210a;
        w wVar = this.f29509a;
        wVar.F = str;
        if ((!kotlin.text.n.k(str)) && !Intrinsics.a(wVar.F, wVar.f29580p.o())) {
            wVar.E.c(Boolean.TRUE);
        }
    }
}
