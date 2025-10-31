package cl;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NewWebLoginUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class e<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f7503a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7504b;

    public e(b bVar, String str) {
        this.f7503a = bVar;
        this.f7504b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        Boolean bool = (Boolean) pair.f21784a;
        String str = (String) pair.f21785b;
        vt.a.f33658a.a(a0.a.k("Login with basketId = ", str), new Object[0]);
        b bVar = this.f7503a;
        l7.a<hl.b, tj.a> aVar = bVar.f7473g;
        String str2 = this.f7504b;
        String str3 = bVar.f7486v;
        Intrinsics.c(str3);
        return aVar.b(str2, str3, str, bVar.f7481p.f14693a.o(), true, bool, bVar.f7483r.e1());
    }
}
