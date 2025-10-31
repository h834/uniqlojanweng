package a8;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevicesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class k<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f419a;

    public k(i iVar) {
        this.f419a = iVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        Pair hashes = (Pair) obj;
        Intrinsics.checkNotNullParameter(hashes, "hashes");
        i iVar = this.f419a;
        iVar.getClass();
        String str = (String) hashes.f21784a;
        ir.h a10 = iVar.f406a.a((String) hashes.f21785b, str);
        q<T, R> qVar = q.f426a;
        a10.getClass();
        ir.n nVar = new ir.n(a10, qVar);
        Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
        return new ir.n(nVar, new j(hashes));
    }
}
