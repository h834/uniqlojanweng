package g8;

import a8.f;
import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.liveStation.entity.LiveStationResult;
import hr.a0;
import ir.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.s;
import w7.x;
import w7.y;
import yq.e;
import yq.j;

/* compiled from: LiveStationBannerDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class b<LiveStationBannerT> implements g8.a<LiveStationBannerT> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final f f14653a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final g8.c f14654b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final x<LiveStationBannerT, LiveStationResult> f14655c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final y<LiveStationBannerT> f14656d;

    /* compiled from: LiveStationBannerDataManagerImpl.kt */
    /* loaded from: classes.dex */
    public static final class a<T, R> implements j {

        /* renamed from: a, reason: collision with root package name */
        public static final a<T, R> f14657a = new a<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            SPAResponseT response = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(response, "response");
            LiveStationResult liveStationResult = (LiveStationResult) response.getResult();
            if (liveStationResult == null) {
                return new LiveStationResult();
            }
            return liveStationResult;
        }
    }

    /* compiled from: LiveStationBannerDataManagerImpl.kt */
    /* renamed from: g8.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0195b<T> implements e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<LiveStationBannerT> f14658a;

        public C0195b(b<LiveStationBannerT> bVar) {
            this.f14658a = bVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            LiveStationResult liveStationResult = (LiveStationResult) obj;
            Intrinsics.checkNotNullParameter(liveStationResult, "liveStationResult");
            b<LiveStationBannerT> bVar = this.f14658a;
            bVar.f14656d.b(bVar.f14655c.a(liveStationResult), "LIVE_STATION_CACHE");
        }
    }

    /* compiled from: LiveStationBannerDataManagerImpl.kt */
    /* loaded from: classes.dex */
    public static final class c extends ms.j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<LiveStationBannerT> f14659a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b<LiveStationBannerT> bVar) {
            super(0);
            this.f14659a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f14659a.f0();
        }
    }

    public b(@NotNull f devicesDataManager, @NotNull g8.c liveStationBannerRemote, @NotNull x<LiveStationBannerT, LiveStationResult> liveStationBannerMapper) {
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(liveStationBannerRemote, "liveStationBannerRemote");
        Intrinsics.checkNotNullParameter(liveStationBannerMapper, "liveStationBannerMapper");
        this.f14653a = devicesDataManager;
        this.f14654b = liveStationBannerRemote;
        this.f14655c = liveStationBannerMapper;
        this.f14656d = new y<>(0);
    }

    @Override // g8.a
    @NotNull
    public final a0 E0() {
        a0 a0Var = new a0(this.f14656d.a("LIVE_STATION_CACHE"));
        Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
        return a0Var;
    }

    @Override // g8.a
    @NotNull
    public final wq.b f0() {
        LiveStationBannerT livestationbannert;
        boolean z10;
        y<LiveStationBannerT> yVar = this.f14656d;
        yVar.getClass();
        Intrinsics.checkNotNullParameter("LIVE_STATION_CACHE", "key");
        yVar.c();
        y<LiveStationBannerT>.a aVar = yVar.f34100b.get("LIVE_STATION_CACHE");
        Boolean bool = null;
        if (aVar != null) {
            livestationbannert = aVar.f34102a;
        } else {
            livestationbannert = null;
        }
        if (livestationbannert != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Boolean valueOf = Boolean.valueOf(z10);
        if (valueOf.booleanValue()) {
            bool = valueOf;
        }
        if (bool != null) {
            bool.booleanValue();
            dr.f fVar = dr.f.f12276a;
            Intrinsics.checkNotNullExpressionValue(fVar, "complete(...)");
            return fVar;
        }
        g8.c cVar = this.f14654b;
        w7.b bVar = cVar.f14661b;
        return s.a(ag.x.d(new ir.f(new n(s.f(cVar.f14660a.a(bVar.a(), bVar.B0(), bVar.getLocale(), "liveStation"), cVar.f14662c), a.f14657a), new C0195b(this)), "ignoreElement(...)"), this.f14653a, false, new c(this));
    }
}
