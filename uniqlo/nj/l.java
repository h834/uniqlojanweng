package nj;

import q8.w;

/* compiled from: NotificationUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class l<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f24451a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24452b;

    public l(o oVar, String str) {
        this.f24451a = oVar;
        this.f24452b = str;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Integer num = (Integer) obj;
        o oVar = this.f24451a;
        w wVar = oVar.h;
        int i10 = 1;
        if (num != null) {
            num.intValue();
            i10 = 1 + num.intValue();
        }
        wVar.g0(i10);
        return oVar.h.d0(this.f24452b);
    }
}
