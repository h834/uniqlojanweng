package q9;

import k9.a0;
import k9.b0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DPayRegistrationWebViewModel.kt */
/* loaded from: classes.dex */
public final class f<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f28296a;

    public f(g gVar) {
        this.f28296a = gVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        String str;
        a0 it = (a0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        b0 a10 = it.a();
        if (a10 == null || (str = a10.a()) == null) {
            str = "";
        }
        g gVar = this.f28296a;
        gVar.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        gVar.u = str;
        gVar.f28302v.c(str);
        gVar.f14665e.u();
    }
}
