package c8;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FavoritesDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class z<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t<Object, Object> f7301a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7302b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7303c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f7304d;

    public z(t<Object, Object> tVar, int i10, int i11, boolean z10) {
        this.f7301a = tVar;
        this.f7302b = i10;
        this.f7303c = i11;
        this.f7304d = z10;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        List localList = (List) obj;
        Intrinsics.checkNotNullParameter(localList, "localList");
        v7.b bVar = this.f7301a.f7275b;
        Integer valueOf = Integer.valueOf(this.f7302b);
        Integer valueOf2 = Integer.valueOf(this.f7303c);
        w7.b bVar2 = bVar.f33049b;
        return new ir.i(w7.s.f(bVar.f33048a.b(bVar2.B0(), bVar2.getLocale(), valueOf, valueOf2), bVar.f33050c), new y(this.f7301a, this.f7303c, this.f7302b, localList, this.f7304d));
    }
}
