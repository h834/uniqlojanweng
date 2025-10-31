package c8;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import v7.a;

/* compiled from: FavoritesDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class o<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k<Object, Object> f7258a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7259b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7260c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f7261d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f7262e;

    public o(k<Object, Object> kVar, int i10, int i11, String str, boolean z10) {
        this.f7258a = kVar;
        this.f7259b = i10;
        this.f7260c = i11;
        this.f7261d = str;
        this.f7262e = z10;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        List localList = (List) obj;
        Intrinsics.checkNotNullParameter(localList, "localList");
        v7.a aVar = this.f7258a.f7241b;
        Integer valueOf = Integer.valueOf(this.f7259b);
        Integer valueOf2 = Integer.valueOf(this.f7260c);
        String imageRatio = this.f7261d;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        a.InterfaceC0471a interfaceC0471a = aVar.f33045a;
        w7.b bVar = aVar.f33046b;
        return new ir.i(w7.s.d(interfaceC0471a.c(bVar.a(), bVar.B0(), bVar.getLocale(), null, valueOf, valueOf2, imageRatio), aVar.f33047c), new n(this.f7258a, this.f7260c, this.f7259b, localList, this.f7262e));
    }
}
