package q8;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountPreferencesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class o implements b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f28243a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final tr.a<Boolean> f28244b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final tr.b<Integer> f28245c;

    public o(@NotNull a accountPreferences) {
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        this.f28243a = accountPreferences;
        tr.a<Boolean> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f28244b = D;
        this.f28245c = androidx.activity.b.l("create(...)");
    }

    @Override // q8.b
    @NotNull
    public final dr.h A() {
        dr.h hVar = new dr.h(new g(this, 0));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.b
    @NotNull
    public final dr.h a() {
        dr.h hVar = new dr.h(new m(this, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.b
    @NotNull
    public final dr.h b() {
        dr.h hVar = new dr.h(new m(this, 0));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.b
    @NotNull
    public final hr.g c() {
        hr.g t7 = this.f28244b.t(Boolean.valueOf(this.f28243a.c()));
        Intrinsics.checkNotNullExpressionValue(t7, "startWithItem(...)");
        return t7;
    }

    @Override // q8.b
    @NotNull
    public final dr.h d() {
        dr.h hVar = new dr.h(new s7.c(this, 3));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.b
    @NotNull
    public final ir.k e() {
        ir.k kVar = new ir.k(new h(this, 0));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // q8.b
    @NotNull
    public final ir.k f() {
        ir.k kVar = new ir.k(new d(this, 0));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // q8.b
    @NotNull
    public final dr.h g(@NotNull String basketId) {
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        dr.h hVar = new dr.h(new i(this, basketId, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.b
    @NotNull
    public final dr.h h(@NotNull String sub) {
        Intrinsics.checkNotNullParameter(sub, "sub");
        dr.h hVar = new dr.h(new z7.t(3, this, sub));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.b
    @NotNull
    public final dr.h i(@NotNull String memberId) {
        Intrinsics.checkNotNullParameter(memberId, "memberId");
        dr.h hVar = new dr.h(new k(this, memberId, 0));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.b
    @NotNull
    public final ir.k j() {
        ir.k kVar = new ir.k(new d(this, 1));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // q8.b
    @NotNull
    public final ir.k k() {
        ir.k kVar = new ir.k(new h(this, 1));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // q8.b
    @NotNull
    public final dr.h l(boolean z10) {
        dr.h hVar = new dr.h(new f(0, this, z10));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.b
    @NotNull
    public final hr.z m() {
        hr.z zVar = new hr.z(new l(this, 0));
        Intrinsics.checkNotNullExpressionValue(zVar, "fromCallable(...)");
        return zVar;
    }

    @Override // q8.b
    @NotNull
    public final dr.i n() {
        dr.i iVar = new dr.i(new j(this, 0));
        Intrinsics.checkNotNullExpressionValue(iVar, "fromCallable(...)");
        return iVar;
    }

    @Override // q8.b
    @NotNull
    public final dr.h o(@NotNull String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        dr.h hVar = new dr.h(new i(this, email, 0));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.b
    public final void p(boolean z10) {
        this.f28243a.p(z10);
    }

    @Override // q8.b
    @NotNull
    public final dr.h q(String str) {
        dr.h hVar = new dr.h(new k(this, str, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.b
    @NotNull
    public final dr.h r(boolean z10) {
        dr.h hVar = new dr.h(new c(this, z10));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.b
    @NotNull
    public final dr.i s() {
        dr.i iVar = new dr.i(new l(this, 1));
        Intrinsics.checkNotNullExpressionValue(iVar, "fromCallable(...)");
        return iVar;
    }

    @Override // q8.b
    @NotNull
    public final dr.h t(final int i10) {
        dr.h hVar = new dr.h(new yq.a() { // from class: q8.e
            @Override // yq.a
            public final void run() {
                o this$0 = o.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                a aVar = this$0.f28243a;
                int i11 = i10;
                aVar.t(i11);
                this$0.f28245c.c(Integer.valueOf(i11));
            }
        });
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.b
    @NotNull
    public final hr.a0 u() {
        tr.b<Integer> bVar = this.f28245c;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // q8.b
    @NotNull
    public final dr.h v() {
        dr.h hVar = new dr.h(new l7.q(this, 3));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.b
    @NotNull
    public final dr.h w(final boolean z10, final boolean z11) {
        dr.h hVar = new dr.h(new yq.a() { // from class: q8.n
            @Override // yq.a
            public final void run() {
                o this$0 = o.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28243a.w(z10, z11);
                this$0.f28244b.c(Boolean.FALSE);
            }
        });
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.b
    @NotNull
    public final dr.i x() {
        dr.i iVar = new dr.i(new j(this, 1));
        Intrinsics.checkNotNullExpressionValue(iVar, "fromCallable(...)");
        return iVar;
    }

    @Override // q8.b
    @NotNull
    public final dr.h y() {
        dr.h hVar = new dr.h(new g(this, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // q8.b
    @NotNull
    public final dr.h z() {
        Intrinsics.checkNotNullParameter("", "eTag");
        dr.h hVar = new dr.h(new l7.c(4, this, ""));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }
}
