package nj;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class k<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f24449a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24450b;

    public k(o oVar, String str) {
        this.f24449a = oVar;
        this.f24450b = str;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        String deviceHash = (String) obj;
        Intrinsics.checkNotNullParameter(deviceHash, "deviceHash");
        vt.a.f33658a.a(a0.a.k("12 issue: ", deviceHash), new Object[0]);
        return this.f24449a.f24458g.E0(deviceHash, this.f24450b, true);
    }
}
