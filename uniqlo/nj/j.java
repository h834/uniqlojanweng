package nj;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class j<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f24446a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f24447b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f24448c;

    public j(String str, o oVar, String str2) {
        this.f24446a = str;
        this.f24447b = oVar;
        this.f24448c = str2;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = this.f24446a;
        boolean a10 = Intrinsics.a(str, it);
        if (!a10) {
            o oVar = this.f24447b;
            xq.b m4 = new ir.i(oVar.h.n0().l().g(oVar.f14801b).k(oVar.f14800a), new l(oVar, str)).l().m();
            Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
            or.a.a(m4, oVar.f14805f);
        }
        return new oj.b(str, this.f24448c, a10);
    }
}
