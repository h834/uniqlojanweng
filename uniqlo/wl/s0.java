package wl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class s0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f34771a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f34772b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f34773c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<String> f34774d;

    public s0(e0 e0Var, String str, String str2, List<String> list) {
        this.f34771a = e0Var;
        this.f34772b = str;
        this.f34773c = str2;
        this.f34774d = list;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        boolean z10;
        wq.b c10;
        List list = (List) ((Pair) obj).f21784a;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            z10 = true;
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            if (((xl.m1) next).f36002a.length() <= 0) {
                z10 = false;
            }
            if (z10) {
                arrayList.add(next);
            }
        }
        String z11 = zr.z.z(arrayList, ",", null, null, r0.f34763a, 30);
        if (z11.length() != 0) {
            z10 = false;
        }
        if (z10) {
            return dr.f.f12276a;
        }
        e0 e0Var = this.f34771a;
        e8.a<uk.a, uk.d> aVar = e0Var.h;
        String str = this.f34772b;
        String str2 = this.f34773c;
        String str3 = e0Var.C;
        if (str3 != null) {
            String str4 = e0Var.D;
            if (str4 == null) {
                str4 = "";
            }
            c10 = aVar.c(str, str2, str3, str4, z11, this.f34774d, true);
            return c10;
        }
        Intrinsics.k("productId");
        throw null;
    }
}
