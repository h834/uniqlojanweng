package jk;

import java.util.Date;
import java.util.List;
import jk.c;
import kk.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CouponListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class h<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kk.a f20343a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f20344b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f20345c;

    public h(kk.a aVar, j jVar, boolean z10) {
        this.f20343a = aVar;
        this.f20344b = jVar;
        this.f20345c = z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0045  */
    @Override // yq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        boolean z10;
        boolean z11;
        long longValue = ((Number) obj).longValue();
        kk.a aVar = this.f20343a;
        List<a.b> list = aVar.f21417b;
        if (longValue != 0) {
            Date date = new Date(longValue);
            int i10 = lj.j.f22521a;
            Intrinsics.checkNotNullParameter(date, "<this>");
            if (!new Date().after(new Date(date.getTime() + 86400000))) {
                z10 = false;
                c a10 = c.a.a(list, z10);
                z11 = a10.f20339d;
                String str = aVar.f21416a;
                boolean z12 = this.f20345c;
                if (!z11) {
                    return this.f20344b.f20351k.B(System.currentTimeMillis()).d(wq.p.f(new yr.l(str, a10, Boolean.valueOf(z12))));
                }
                return wq.p.f(new yr.l(str, a10, Boolean.valueOf(z12)));
            }
        }
        z10 = true;
        c a102 = c.a.a(list, z10);
        z11 = a102.f20339d;
        String str2 = aVar.f21416a;
        boolean z122 = this.f20345c;
        if (!z11) {
        }
    }
}
