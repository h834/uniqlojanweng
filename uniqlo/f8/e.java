package f8;

import a2.p;
import com.fastretailing.data.iq.entity.IqConfig;
import com.fastretailing.data.product.entity.local.j;
import dr.q;
import hr.a0;
import ir.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q5.g;
import w7.s;
import w7.x;

/* compiled from: IqDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class e<IQ_CONFIG_BUSINESS_MODEL> implements a<IQ_CONFIG_BUSINESS_MODEL> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final j f13617a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final f f13618b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final x<IQ_CONFIG_BUSINESS_MODEL, IqConfig> f13619c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final a8.f f13620d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final tr.a<IQ_CONFIG_BUSINESS_MODEL> f13621e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final tr.a<IQ_CONFIG_BUSINESS_MODEL> f13622f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final tr.a<IQ_CONFIG_BUSINESS_MODEL> f13623g;

    @NotNull
    public final tr.a<IQ_CONFIG_BUSINESS_MODEL> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final tr.a<IQ_CONFIG_BUSINESS_MODEL> f13624i;

    public e(@NotNull j productIqSharedPrefLocal, @NotNull f remote, @NotNull x<IQ_CONFIG_BUSINESS_MODEL, IqConfig> iqConfigMapper, @NotNull a8.f devicesDataManager) {
        Intrinsics.checkNotNullParameter(productIqSharedPrefLocal, "productIqSharedPrefLocal");
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(iqConfigMapper, "iqConfigMapper");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        this.f13617a = productIqSharedPrefLocal;
        this.f13618b = remote;
        this.f13619c = iqConfigMapper;
        this.f13620d = devicesDataManager;
        tr.a<IQ_CONFIG_BUSINESS_MODEL> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f13621e = D;
        tr.a<IQ_CONFIG_BUSINESS_MODEL> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.f13622f = D2;
        tr.a<IQ_CONFIG_BUSINESS_MODEL> D3 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D3, "create(...)");
        this.f13623g = D3;
        tr.a<IQ_CONFIG_BUSINESS_MODEL> D4 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D4, "create(...)");
        this.h = D4;
        tr.a<IQ_CONFIG_BUSINESS_MODEL> D5 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D5, "create(...)");
        this.f13624i = D5;
    }

    @Override // f8.a
    @NotNull
    public final k a() {
        k kVar = new k(new g(this, 3));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // f8.a
    public final void b(int i10) {
        this.f13617a.f8120a.edit().putInt("type_iq_speech_bubble_close_counter", i10).apply();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
    
        if (r4.equals("orderhistory") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        r4 = r3.h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
    
        return a2.p.g(r4, r4, "hide(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        if (r4.equals("login") == false) goto L25;
     */
    @Override // f8.a
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a0 c(@NotNull String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        int hashCode = page.hashCode();
        if (hashCode != 103149417) {
            if (hashCode != 152316294) {
                switch (hashCode) {
                    case 3398:
                        if (page.equals("l2")) {
                            tr.a<IQ_CONFIG_BUSINESS_MODEL> aVar = this.f13621e;
                            return p.g(aVar, aVar, "hide(...)");
                        }
                        break;
                    case 3399:
                        if (page.equals("l3")) {
                            tr.a<IQ_CONFIG_BUSINESS_MODEL> aVar2 = this.f13622f;
                            return p.g(aVar2, aVar2, "hide(...)");
                        }
                        break;
                    case 3400:
                        if (page.equals("l4")) {
                            tr.a<IQ_CONFIG_BUSINESS_MODEL> aVar3 = this.f13623g;
                            return p.g(aVar3, aVar3, "hide(...)");
                        }
                        break;
                }
            }
            tr.a<IQ_CONFIG_BUSINESS_MODEL> aVar4 = this.f13624i;
            return p.g(aVar4, aVar4, "hide(...)");
        }
    }

    @Override // f8.a
    @NotNull
    public final q d(@NotNull String page, @NotNull String appType) {
        wq.p<st.d<IqConfig>> a10;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(appType, "appType");
        f fVar = this.f13618b;
        fVar.getClass();
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(appType, "appType");
        w7.b bVar = fVar.f13626b;
        if (Intrinsics.a(bVar.B0(), "us")) {
            a10 = fVar.f13625a.b(bVar.B0(), bVar.B0(), page, appType, "uq");
        } else {
            a10 = fVar.f13625a.a(bVar.B0(), bVar.B0(), page, appType, "uq");
        }
        q g4 = s.a(ag.x.d(new ir.f(s.d(a10, fVar.f13627c), new b(page, this)), "ignoreElement(...)"), this.f13620d, true, new c(this, page, appType)).g(new d(page, this));
        Intrinsics.checkNotNullExpressionValue(g4, "doOnError(...)");
        return g4;
    }
}
