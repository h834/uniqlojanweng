package a8;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import l7.i0;
import org.jetbrains.annotations.NotNull;
import q8.b;

/* compiled from: LocalDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class a0 implements z {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final q8.b f385a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final y7.a f386b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final r8.g0 f387c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final o7.a f388d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final p7.h f389e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final z7.u f390f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final d8.e f391g;

    @NotNull
    public final x8.j h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final s7.i f392i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final i0 f393j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final File f394k;

    public a0(@NotNull q8.b accountPreferencesDataManager, @NotNull y7.a cookieDataManager, @NotNull r8.g0 productLocal, @NotNull o7.a barcodeReaderLocal, @NotNull p7.h basketLocal, @NotNull z7.u couponLocal, @NotNull d8.e searchLocal, @NotNull x8.j storeLocal, @NotNull s7.i cmsLocal, @NotNull i0 linkageLocal, @NotNull File cacheDir) {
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
        this.f385a = accountPreferencesDataManager;
        this.f386b = cookieDataManager;
        this.f387c = productLocal;
        this.f388d = barcodeReaderLocal;
        this.f389e = basketLocal;
        this.f390f = couponLocal;
        this.f391g = searchLocal;
        this.h = storeLocal;
        this.f392i = cmsLocal;
        this.f393j = linkageLocal;
        this.f394k = cacheDir;
    }

    @Override // a8.z
    public final void k0() {
        b.a.a(this.f385a, true, 1);
        this.f387c.a();
        this.f390f.f38134b.m();
        this.f393j.f22281a = null;
        this.f386b.a();
    }

    @Override // a8.z
    public final void l0() {
        b.a.a(this.f385a, false, 3);
        this.f388d.c();
        this.f387c.a();
        this.f389e.f27191a.edit().putInt("basket_item_count", 0).apply();
        this.f390f.f38134b.m();
        this.f391g.a();
        this.h.a();
        this.f392i.f30561a.delete();
        this.f393j.f22281a = null;
        js.g.d(this.f394k);
        this.f386b.a().l().m();
    }
}
