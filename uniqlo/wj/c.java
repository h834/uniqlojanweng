package wj;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import zr.b0;

/* compiled from: BarcodeInputViewModel.kt */
/* loaded from: classes2.dex */
public final class c<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f34303a;

    public c(e eVar) {
        this.f34303a = eVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        xj.a it = (xj.a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f34303a.getClass();
        String str = it.f35749a;
        String str2 = it.f35750b;
        String str3 = it.f35751c;
        String str4 = it.f35752d;
        String str5 = it.h;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = it.f35756i;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = it.f35757j;
        if (str7 == null) {
            str7 = "";
        }
        List list = it.f35758k;
        if (list == null) {
            list = b0.f39229a;
        }
        List list2 = list;
        List list3 = it.f35759l;
        if (list3 == null) {
            list3 = b0.f39229a;
        }
        List list4 = list3;
        List list5 = it.f35760m;
        if (list5 == null) {
            list5 = b0.f39229a;
        }
        return new a(str, str2, str3, str4, str5, str6, str7, false, list2, list4, list5, it.f35761n, it.f35762o);
    }
}
