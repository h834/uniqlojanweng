package j8;

import dr.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.s;
import w7.x;
import wq.p;

/* compiled from: MappingDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class e<ProductCategoryKeyT> implements b<ProductCategoryKeyT> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final h f17849a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final f f17850b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final x<ProductCategoryKeyT, a> f17851c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final a8.f f17852d;

    public e(@NotNull h mappingRemote, @NotNull f mappingLocal, @NotNull x<ProductCategoryKeyT, a> mappingMapper, @NotNull a8.f devicesDataManager) {
        Intrinsics.checkNotNullParameter(mappingRemote, "mappingRemote");
        Intrinsics.checkNotNullParameter(mappingLocal, "mappingLocal");
        Intrinsics.checkNotNullParameter(mappingMapper, "mappingMapper");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        this.f17849a = mappingRemote;
        this.f17850b = mappingLocal;
        this.f17851c = mappingMapper;
        this.f17852d = devicesDataManager;
    }

    @Override // j8.b
    @NotNull
    public final ir.k a() {
        ir.k kVar = new ir.k(new q5.g(this, 4));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // j8.b
    @NotNull
    public final r b(boolean z10) {
        p<a> a10 = this.f17849a.a();
        c cVar = new c(this);
        a10.getClass();
        return s.a(ag.x.d(new ir.f(a10, cVar), "ignoreElement(...)"), this.f17852d, z10, new d(this, z10));
    }
}
