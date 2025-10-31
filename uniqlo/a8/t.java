package a8;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevicesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class t<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q8.s f432a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f433b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f434c;

    public t(i iVar, q8.s sVar, boolean z10) {
        this.f432a = sVar;
        this.f433b = z10;
        this.f434c = iVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        Pair hashes = (Pair) obj;
        Intrinsics.checkNotNullParameter(hashes, "hashes");
        q8.s sVar = this.f432a;
        String b9 = sVar.b();
        Intrinsics.c(b9);
        String str = (String) hashes.f21785b;
        String u = sVar.u();
        Intrinsics.c(u);
        String str2 = (String) hashes.f21784a;
        if (!this.f433b) {
            str = b9;
        }
        i iVar = this.f434c;
        v vVar = iVar.f406a;
        dr.r b10 = vVar.b(b9, str2, u);
        r rVar = new r(iVar, str2, str);
        b10.getClass();
        ir.n nVar = new ir.n(new dr.r(b10, rVar).c(new dr.h(new z7.t(1, iVar, str2))).d(vVar.a(str, str2)), new s(iVar, str));
        Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
        return nVar;
    }
}
