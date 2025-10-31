package q8;

import com.fastretailing.data.preferences.entity.IqChatSetting;
import com.fastretailing.data.preferences.entity.VideoSetting;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommonPreferencesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class t0 implements w {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final v f28267a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final tr.a<Integer> f28268b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final tr.a<Boolean> f28269c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final tr.a<String> f28270d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final tr.a<Integer> f28271e;

    public t0(@NotNull v commonPreferences) {
        Intrinsics.checkNotNullParameter(commonPreferences, "commonPreferences");
        this.f28267a = commonPreferences;
        tr.a<Integer> E = tr.a.E(Integer.valueOf(commonPreferences.n0()));
        Intrinsics.checkNotNullExpressionValue(E, "createDefault(...)");
        this.f28268b = E;
        tr.a<Boolean> E2 = tr.a.E(Boolean.valueOf(commonPreferences.P()));
        Intrinsics.checkNotNullExpressionValue(E2, "createDefault(...)");
        this.f28269c = E2;
        tr.a<String> E3 = tr.a.E(commonPreferences.J());
        Intrinsics.checkNotNullExpressionValue(E3, "createDefault(...)");
        this.f28270d = E3;
        tr.a<Integer> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f28271e = D;
    }

    @Override // q8.w
    @NotNull
    public final ir.k A() {
        ir.k kVar = new ir.k(new m0(this, 5));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h B(long j10) {
        dr.h hVar = new dr.h(new o0(this, j10, 0));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final ir.k C() {
        ir.k kVar = new ir.k(new m0(this, 6));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h D(boolean z10) {
        dr.h hVar = new dr.h(new z(this, z10, 2));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h D0() {
        dr.h hVar = new dr.h(new z(this, false, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    public final boolean E() {
        return this.f28267a.E();
    }

    @Override // q8.w
    @NotNull
    public final dr.h E0() {
        dr.h hVar = new dr.h(new c0(this, false, 0));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final String F(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f28267a.F(key);
    }

    @Override // q8.w
    @NotNull
    public final dr.h F0(final int i10, final boolean z10) {
        dr.h hVar = new dr.h(new yq.a() { // from class: q8.d0
            @Override // yq.a
            public final void run() {
                boolean z11;
                t0 this$0 = t0.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (this$0.f28267a.b() < 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11 || z10) {
                    v vVar = this$0.f28267a;
                    int i11 = i10;
                    vVar.g(i11);
                    this$0.f28271e.c(Integer.valueOf(i11));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h G(@NotNull String selectedData) {
        Intrinsics.checkNotNullParameter(selectedData, "selectedData");
        dr.h hVar = new dr.h(new j0(this, selectedData, 0));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h G0(final long j10, @NotNull final String storeId, @NotNull final String storeName) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        dr.h hVar = new dr.h(new yq.a() { // from class: q8.s0
            @Override // yq.a
            public final void run() {
                t0 this$0 = t0.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String storeId2 = storeId;
                Intrinsics.checkNotNullParameter(storeId2, "$storeId");
                String storeName2 = storeName;
                Intrinsics.checkNotNullParameter(storeName2, "$storeName");
                this$0.f28267a.u0(j10, storeId2, storeName2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final ir.k H() {
        ir.k kVar = new ir.k(new m0(this, 3));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // q8.w
    @NotNull
    public final ir.k H0() {
        ir.k kVar = new ir.k(new l0(this, 3));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h I(@NotNull String campaignNames) {
        Intrinsics.checkNotNullParameter(campaignNames, "campaignNames");
        dr.h hVar = new dr.h(new b0(this, campaignNames, 0));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h I0() {
        dr.h hVar = new dr.h(new yq.a() { // from class: q8.q0

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ boolean f28257b = true;

            @Override // yq.a
            public final void run() {
                t0 this$0 = t0.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28267a.r0(this.f28257b);
            }
        });
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final hr.a0 J() {
        tr.a<String> aVar = this.f28270d;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // q8.w
    @NotNull
    public final dr.h J0() {
        dr.h hVar = new dr.h(new y(this, true, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final ir.k K() {
        ir.k kVar = new ir.k(new x(this, 0));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h L(boolean z10) {
        dr.h hVar = new dr.h(new a0(this, z10, 2));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final ir.k M() {
        ir.k kVar = new ir.k(new m0(this, 2));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h N(long j10) {
        dr.h hVar = new dr.h(new e0(this, 0, j10));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h O() {
        dr.h hVar = new dr.h(new y(this, false, 0));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final hr.a0 P() {
        tr.a<Boolean> aVar = this.f28269c;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // q8.w
    @NotNull
    public final hr.z Q() {
        hr.z zVar = new hr.z(new n0(this, 1));
        Intrinsics.checkNotNullExpressionValue(zVar, "fromCallable(...)");
        return zVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h R(@NotNull VideoSetting value) {
        Intrinsics.checkNotNullParameter(value, "value");
        dr.h hVar = new dr.h(new l7.r(5, this, value));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h S(@NotNull IqChatSetting value) {
        Intrinsics.checkNotNullParameter(value, "value");
        dr.h hVar = new dr.h(new o7.c(2, this, value));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h T(long j10) {
        dr.h hVar = new dr.h(new f0(this, j10, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final ir.k U() {
        ir.k kVar = new ir.k(new k0(this, 1));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h V() {
        dr.h hVar = new dr.h(new c0(this, true, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h W(long j10) {
        dr.h hVar = new dr.h(new o0(this, j10, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h X(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        dr.h hVar = new dr.h(new p0(this, message, 2));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h Y(long j10) {
        dr.h hVar = new dr.h(new f0(this, j10, 0));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h Z(long j10) {
        dr.h hVar = new dr.h(new d8.b(this, 1, j10));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final String a() {
        return this.f28267a.a();
    }

    @Override // q8.w
    @NotNull
    public final dr.h a0(@NotNull x0 status) {
        Intrinsics.checkNotNullParameter(status, "status");
        dr.h hVar = new dr.h(new i0(0, this, status));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final hr.k b() {
        hr.k j10 = this.f28271e.t(Integer.valueOf(this.f28267a.b())).j();
        Intrinsics.checkNotNullExpressionValue(j10, "distinctUntilChanged(...)");
        return j10;
    }

    @Override // q8.w
    public final void b0(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f28267a.b0(key, value);
    }

    @Override // q8.w
    @NotNull
    public final dr.h c0(@NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        dr.h hVar = new dr.h(new r0(this, sessionId, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.q d0(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        dr.q f10 = new dr.h(new l7.r(6, this, id2)).f(new r0(this, id2, 0));
        Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
        return f10;
    }

    @Override // q8.w
    @NotNull
    public final String e() {
        return this.f28267a.e();
    }

    @Override // q8.w
    @NotNull
    public final ir.k e0() {
        ir.k kVar = new ir.k(new x(this, 3));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h f0(@NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        dr.h hVar = new dr.h(new p0(this, imageRatio, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.q g0(final int i10) {
        dr.q f10 = new dr.h(new g0(this, i10, 0)).f(new yq.a() { // from class: q8.h0
            @Override // yq.a
            public final void run() {
                t0 this$0 = t0.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28268b.c(Integer.valueOf(i10));
            }
        });
        Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
        return f10;
    }

    @Override // q8.w
    @NotNull
    public final hr.z h() {
        hr.z zVar = new hr.z(new l0(this, 2));
        Intrinsics.checkNotNullExpressionValue(zVar, "fromCallable(...)");
        return zVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h h0(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        dr.h hVar = new dr.h(new j0(this, id2, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final hr.z i() {
        hr.z zVar = new hr.z(new n0(this, 0));
        Intrinsics.checkNotNullExpressionValue(zVar, "fromCallable(...)");
        return zVar;
    }

    @Override // q8.w
    @NotNull
    public final hr.z i0() {
        hr.z zVar = new hr.z(new m0(this, 1));
        Intrinsics.checkNotNullExpressionValue(zVar, "fromCallable(...)");
        return zVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.h j0(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        dr.h hVar = new dr.h(new p0(this, id2, 0));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final dr.q k(boolean z10) {
        dr.q f10 = new dr.h(new z(this, z10, 0)).f(new a0(this, z10, 0));
        Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
        return f10;
    }

    @Override // q8.w
    @NotNull
    public final ir.k k0() {
        ir.k kVar = new ir.k(new l0(this, 0));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // q8.w
    @NotNull
    public final ir.k l0() {
        ir.k kVar = new ir.k(new m0(this, 0));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // q8.w
    @NotNull
    public final ir.k m0() {
        ir.k kVar = new ir.k(new n0(this, 3));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // q8.w
    @NotNull
    public final hr.z n() {
        hr.z zVar = new hr.z(new x(this, 2));
        Intrinsics.checkNotNullExpressionValue(zVar, "fromCallable(...)");
        return zVar;
    }

    @Override // q8.w
    @NotNull
    public final hr.a0 n0() {
        tr.a<Integer> aVar = this.f28268b;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // q8.w
    @NotNull
    public final dr.h o(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        dr.h hVar = new dr.h(new b0(this, token, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    @NotNull
    public final ir.k o0() {
        ir.k kVar = new ir.k(new l0(this, 1));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // q8.w
    @NotNull
    public final ir.k p0() {
        ir.k kVar = new ir.k(new x(this, 1));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // q8.w
    @NotNull
    public final hr.z q() {
        hr.z zVar = new hr.z(new m0(this, 4));
        Intrinsics.checkNotNullExpressionValue(zVar, "fromCallable(...)");
        return zVar;
    }

    @Override // q8.w
    @NotNull
    public final ir.k q0() {
        ir.k kVar = new ir.k(new k0(this, 0));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // q8.w
    public final void r(boolean z10) {
        this.f28267a.r(z10);
    }

    @Override // q8.w
    @NotNull
    public final dr.h s(boolean z10) {
        dr.h hVar = new dr.h(new a0(this, z10, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.w
    public final boolean t() {
        return this.f28267a.t();
    }

    @Override // q8.w
    public final boolean w() {
        return this.f28267a.w();
    }

    @Override // q8.w
    @NotNull
    public final hr.z y() {
        hr.z zVar = new hr.z(new n0(this, 4));
        Intrinsics.checkNotNullExpressionValue(zVar, "fromCallable(...)");
        return zVar;
    }

    @Override // q8.w
    @NotNull
    public final ir.k z() {
        ir.k kVar = new ir.k(new n0(this, 2));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }
}
