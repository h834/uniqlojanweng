package nj;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class m<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f24453a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24454b;

    public m(o oVar, String str) {
        this.f24453a = oVar;
        this.f24454b = str;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.a(a0.a.k("12 issue: notificationUseCase postMessageToken ", it), new Object[0]);
        o oVar = this.f24453a;
        ir.k b9 = oVar.f24459i.b();
        k kVar = new k(oVar, this.f24454b);
        b9.getClass();
        ir.i iVar = new ir.i(b9, kVar);
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        return iVar;
    }
}
