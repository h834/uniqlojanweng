package kj;

import com.uniqlo.ja.catalogue.screen.storelist.StoreListUseCaseImpl;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DataManagerModule_ProvideLocalDataManagerFactory.java */
/* loaded from: classes2.dex */
public final class s2 implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21296a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f21297b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f21298c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f21299d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f21300e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a f21301f;

    /* renamed from: g, reason: collision with root package name */
    public final wr.a f21302g;
    public final wr.a h;

    /* renamed from: i, reason: collision with root package name */
    public final wr.a f21303i;

    /* renamed from: j, reason: collision with root package name */
    public final wr.a f21304j;

    /* renamed from: k, reason: collision with root package name */
    public final wr.a f21305k;

    /* renamed from: l, reason: collision with root package name */
    public final wr.a f21306l;

    public /* synthetic */ s2(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, lp.d dVar6, lp.d dVar7, lp.d dVar8, lp.d dVar9, lp.d dVar10, lp.d dVar11, int i10) {
        this.f21296a = i10;
        this.f21297b = dVar;
        this.f21298c = dVar2;
        this.f21299d = dVar3;
        this.f21300e = dVar4;
        this.f21301f = dVar5;
        this.f21302g = dVar6;
        this.h = dVar7;
        this.f21303i = dVar8;
        this.f21304j = dVar9;
        this.f21305k = dVar10;
        this.f21306l = dVar11;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f21296a;
        wr.a aVar = this.f21306l;
        wr.a aVar2 = this.f21305k;
        wr.a aVar3 = this.f21304j;
        wr.a aVar4 = this.f21303i;
        wr.a aVar5 = this.h;
        wr.a aVar6 = this.f21302g;
        wr.a aVar7 = this.f21301f;
        wr.a aVar8 = this.f21300e;
        wr.a aVar9 = this.f21299d;
        wr.a aVar10 = this.f21298c;
        wr.a aVar11 = this.f21297b;
        switch (i10) {
            case 0:
                q8.b accountPreferencesDataManager = (q8.b) aVar11.get();
                y7.a cookieDataManager = (y7.a) aVar10.get();
                r8.g0 productLocal = (r8.g0) aVar9.get();
                o7.a barcodeReaderLocal = (o7.a) aVar8.get();
                p7.h basketLocal = (p7.h) aVar7.get();
                z7.u couponLocal = (z7.u) aVar6.get();
                d8.e searchLocal = (d8.e) aVar5.get();
                x8.j storeLocal = (x8.j) aVar4.get();
                s7.i cmsLocal = (s7.i) aVar3.get();
                l7.i0 linkageLocal = (l7.i0) aVar2.get();
                File cacheDir = (File) aVar.get();
                Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
                Intrinsics.checkNotNullParameter(cookieDataManager, "cookieDataManager");
                Intrinsics.checkNotNullParameter(productLocal, "productLocal");
                Intrinsics.checkNotNullParameter(barcodeReaderLocal, "barcodeReaderLocal");
                Intrinsics.checkNotNullParameter(basketLocal, "basketLocal");
                Intrinsics.checkNotNullParameter(couponLocal, "couponLocal");
                Intrinsics.checkNotNullParameter(searchLocal, "searchLocal");
                Intrinsics.checkNotNullParameter(storeLocal, "storeLocal");
                Intrinsics.checkNotNullParameter(cmsLocal, "cmsLocal");
                Intrinsics.checkNotNullParameter(linkageLocal, "linkageLocal");
                Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
                return new a8.a0(accountPreferencesDataManager, cookieDataManager, productLocal, barcodeReaderLocal, basketLocal, couponLocal, searchLocal, storeLocal, cmsLocal, linkageLocal, cacheDir);
            default:
                return new StoreListUseCaseImpl((wq.o) aVar11.get(), (wq.o) aVar10.get(), (an.i1) aVar9.get(), (v8.a) aVar8.get(), (x8.a) aVar7.get(), (q8.w) aVar6.get(), (h8.a) aVar5.get(), (e8.a) aVar4.get(), (z8.b) aVar3.get(), (s8.a) aVar2.get(), (an.a0) aVar.get());
        }
    }
}
