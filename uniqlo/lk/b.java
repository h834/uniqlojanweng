package lk;

import an.i1;
import android.net.Uri;
import com.fastretailing.data.common.entity.SPAResponseT;
import hr.a0;
import ir.f;
import ir.i;
import ir.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.w;
import wq.o;
import wq.p;
import yq.j;

/* compiled from: DeeplinkUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class b extends gk.a implements lk.a {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final w f22547g;

    @NotNull
    public final s8.a<zm.a> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final n7.a f22548i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final tr.b<zm.a> f22549j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final tr.b<Uri> f22550k;

    /* compiled from: DeeplinkUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a<T, R> implements j {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f22551a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b f22552b;

        public a(String str, b bVar) {
            this.f22551a = str;
            this.f22552b = bVar;
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            int intValue = ((Number) obj).intValue();
            b bVar = this.f22552b;
            String str = this.f22551a;
            if (str != null) {
                bVar.f22547g.d0(str);
            }
            return bVar.f22547g.g0(Math.max(0, intValue - 1));
        }
    }

    /* compiled from: DeeplinkUseCaseImpl.kt */
    /* renamed from: lk.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0296b<T> implements yq.e {
        public C0296b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Uri uri;
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            tr.b<Uri> bVar = b.this.f22550k;
            String str = (String) it.getResult();
            if (str != null) {
                uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            } else {
                uri = null;
            }
            bVar.c(uri);
        }
    }

    /* compiled from: DeeplinkUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            b.this.f22550k.onError(it);
        }
    }

    /* compiled from: DeeplinkUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class d<T> implements yq.e {
        public d() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            zm.a it = (zm.a) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            b.this.f22549j.c(it);
        }
    }

    /* compiled from: DeeplinkUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<Exception, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Exception exc) {
            Exception it = exc;
            Intrinsics.checkNotNullParameter(it, "it");
            b.this.f22549j.onError(it);
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull w commonPreferencesDataManager, @NotNull s8.a<zm.a> remoteConfigDataManager, @NotNull n7.a affiliateDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(remoteConfigDataManager, "remoteConfigDataManager");
        Intrinsics.checkNotNullParameter(affiliateDataManager, "affiliateDataManager");
        this.f22547g = commonPreferencesDataManager;
        this.h = remoteConfigDataManager;
        this.f22548i = affiliateDataManager;
        this.f22549j = androidx.activity.b.l("create(...)");
        this.f22550k = androidx.activity.b.l("create(...)");
    }

    @Override // lk.a
    @NotNull
    public final a0 I2() {
        tr.b<Uri> bVar = this.f22550k;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // lk.a
    public final void S1() {
        s8.a<zm.a> aVar = this.h;
        n x10 = aVar.x();
        d dVar = new d();
        x10.getClass();
        dr.j jVar = new dr.j(new f(x10, dVar));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        gk.a.G5(this, jVar, null, 3);
        or.a.a(or.c.h(aVar.a(), null, null, new e(), 3), this.f14805f);
    }

    @Override // lk.a
    public final void Z(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        p<SPAResponseT<String>> Z = this.f22548i.Z(uri);
        C0296b c0296b = new C0296b();
        Z.getClass();
        dr.j jVar = new dr.j(new ir.d(new f(Z, c0296b), new c()));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        gk.a.G5(this, jVar, null, 3);
    }

    @Override // lk.a
    @NotNull
    public final a0 h3() {
        tr.b<zm.a> bVar = this.f22549j;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // lk.a
    public final void v3(String str) {
        xq.b m4 = new i(this.f22547g.n0().l().g(this.f14801b).k(this.f14800a), new a(str, this)).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }
}
