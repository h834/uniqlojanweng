package x8;

import com.fastretailing.data.store.entity.Store;
import com.fastretailing.data.store.entity.StoreArea;
import com.fastretailing.data.store.entity.StoreAreaResult;
import dr.r;
import hr.a0;
import hr.f0;
import hr.i0;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.s;
import w7.x;
import yr.h;

/* compiled from: StoreDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class i<StoreAreaT, StoreT> implements a<StoreAreaT, StoreT> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final m f35191a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final j f35192b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final x<StoreAreaT, StoreAreaResult> f35193c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final x<StoreT, Store> f35194d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final a8.f f35195e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final tr.a<StoreAreaT> f35196f;

    public i(@NotNull m remote, @NotNull j local, @NotNull x<StoreAreaT, StoreAreaResult> storeAreaMapper, @NotNull x<StoreT, Store> storeDetailMapper, @NotNull a8.f devicesDataManager) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(storeAreaMapper, "storeAreaMapper");
        Intrinsics.checkNotNullParameter(storeDetailMapper, "storeDetailMapper");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        this.f35191a = remote;
        this.f35192b = local;
        this.f35193c = storeAreaMapper;
        this.f35194d = storeDetailMapper;
        this.f35195e = devicesDataManager;
        tr.a<StoreAreaT> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f35196f = D;
        Intrinsics.checkNotNullExpressionValue(new tr.b(), "create(...)");
    }

    @Override // x8.a
    @NotNull
    public final i0 a(@NotNull String g1ImsStoreId6) {
        Intrinsics.checkNotNullParameter(g1ImsStoreId6, "g1ImsStoreId6");
        long j10 = 0;
        try {
            h.a aVar = yr.h.f37737b;
            j10 = Long.parseLong(g1ImsStoreId6);
            Unit unit = Unit.f21786a;
        } catch (Throwable th2) {
            h.a aVar2 = yr.h.f37737b;
            yr.i.a(th2);
        }
        f0 b9 = this.f35192b.b(j10);
        d dVar = new d(this);
        b9.getClass();
        i0 i0Var = new i0(new f0(b9, dVar));
        Intrinsics.checkNotNullExpressionValue(i0Var, "onErrorComplete(...)");
        return i0Var;
    }

    @Override // x8.a
    @NotNull
    public final r b(boolean z10) {
        wq.p<StoreArea> b9 = this.f35191a.b();
        e eVar = new e(this);
        b9.getClass();
        return s.a(ag.x.d(new ir.f(b9, eVar), "ignoreElement(...)"), this.f35195e, z10, new f(this, z10));
    }

    @Override // x8.a
    @NotNull
    public final ir.s c(@NotNull String g1ImsStoreId6, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(g1ImsStoreId6, "g1ImsStoreId6");
        ir.h a10 = this.f35191a.a(g1ImsStoreId6, z10);
        yq.j jVar = b.f35177a;
        a10.getClass();
        ir.n nVar = new ir.n(a10, jVar);
        Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
        return s.b(nVar, this.f35195e, z11, new c(this, g1ImsStoreId6, z10, z11));
    }

    @Override // x8.a
    @NotNull
    public final a0 d() {
        tr.a<StoreAreaT> aVar = this.f35196f;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // x8.a
    @NotNull
    public final r e(@NotNull String g1ImsStoreId6, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(g1ImsStoreId6, "g1ImsStoreId6");
        ir.h a10 = this.f35191a.a(g1ImsStoreId6, z10);
        g gVar = new g(this);
        a10.getClass();
        return s.a(ag.x.d(new ir.f(a10, gVar), "ignoreElement(...)"), this.f35195e, z11, new h(this, g1ImsStoreId6, z10, z11));
    }
}
