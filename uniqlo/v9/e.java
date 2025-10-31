package v9;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.h0;
import androidx.lifecycle.r0;
import com.fastretailing.uqpay.exceptions.CspRegisterCardException;
import com.google.android.material.textfield.TextInputEditText;
import com.uniqlo.sg.catalogue.R;
import hr.f0;
import i9.q1;
import java.util.Arrays;
import java.util.List;
import jp.cafis.sppay.sdk.api.account.credit.CSPAccountCreditDelegate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t9.b;
import yr.h;

/* compiled from: CardRegistrationFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class e extends g9.a implements j9.c, j9.d {
    public g9.h g0;

    /* renamed from: h0, reason: collision with root package name */
    public r0.b f33215h0;

    /* renamed from: i0, reason: collision with root package name */
    public d0 f33216i0;

    /* renamed from: j0, reason: collision with root package name */
    public q1 f33217j0;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final xq.a f33218k0 = new xq.a();

    /* renamed from: l0, reason: collision with root package name */
    public boolean f33219l0;

    /* compiled from: CardRegistrationFragment.kt */
    /* loaded from: classes.dex */
    public static final class b extends ms.j implements Function1<Boolean, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            g9.h hVar;
            Boolean bool2 = bool;
            e eVar = e.this;
            try {
                h.a aVar = yr.h.f37737b;
                hVar = eVar.g0;
            } catch (Throwable th2) {
                h.a aVar2 = yr.h.f37737b;
                yr.i.a(th2);
            }
            if (hVar != null) {
                hVar.c("UqpayAddCredit2");
                Intrinsics.c(bool2);
                if (bool2.booleanValue()) {
                    eVar.f14663f0.z0(eVar.w(), null);
                } else {
                    eVar.s0();
                }
                Unit unit = Unit.f21786a;
                return Unit.f21786a;
            }
            Intrinsics.k("paymentHelper");
            throw null;
        }
    }

    /* compiled from: CardRegistrationFragment.kt */
    /* loaded from: classes.dex */
    public static final class c extends ms.j implements Function1<Long, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Long l10) {
            Long it = l10;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.longValue() - System.currentTimeMillis() > 0) {
                e eVar = e.this;
                if (eVar.f33216i0 != null) {
                    g9.h hVar = eVar.g0;
                    if (hVar != null) {
                        new g9.i(it.longValue(), hVar).start();
                    } else {
                        Intrinsics.k("paymentHelper");
                        throw null;
                    }
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: CardRegistrationFragment.kt */
    /* loaded from: classes.dex */
    public static final class d extends ms.j implements Function1<y9.g, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            e eVar = e.this;
            androidx.fragment.app.v s10 = eVar.s();
            if (s10 != null) {
                s10.setResult(-1);
            }
            androidx.fragment.app.v s11 = eVar.s();
            if (s11 != null) {
                s11.finish();
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: CardRegistrationFragment.kt */
    /* renamed from: v9.e$e, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0478e extends ms.j implements Function1<y9.g, Unit> {
        public C0478e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            new v9.b().z0(e.this.t(), "");
            return Unit.f21786a;
        }
    }

    /* compiled from: CardRegistrationFragment.kt */
    /* loaded from: classes.dex */
    public static final class f extends ms.j implements Function1<y9.g, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            e eVar = e.this;
            androidx.fragment.app.v s10 = eVar.s();
            if (s10 != null) {
                l9.a.a(s10);
            }
            if (j0.a.checkSelfPermission(eVar.g0(), "android.permission.CAMERA") != 0) {
                eVar.e0(122, new String[]{"android.permission.CAMERA"});
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: CardRegistrationFragment.kt */
    /* loaded from: classes.dex */
    public static final class g extends ms.j implements Function1<String, Unit> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            e eVar = e.this;
            androidx.fragment.app.v s10 = eVar.s();
            if (s10 != null) {
                s10.setResult(-1);
            }
            androidx.fragment.app.v s11 = eVar.s();
            if (s11 != null) {
                s11.finish();
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: CardRegistrationFragment.kt */
    /* loaded from: classes.dex */
    public static final class h extends ms.j implements Function1<y9.g, Unit> {
        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            v9.d dVar = new v9.d();
            h0 t7 = e.this.t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            dVar.z0(t7, "");
            return Unit.f21786a;
        }
    }

    /* compiled from: CardRegistrationFragment.kt */
    /* loaded from: classes.dex */
    public static final class i extends ms.j implements Function1<y9.g, Unit> {
        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            int i10 = t9.b.f31569x0;
            e eVar = e.this;
            t9.b a10 = b.a.a(eVar.x().getString(R.string.text_uqpay_error_credit_card_ng_description));
            h0 t7 = eVar.t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            a10.z0(t7, "");
            return Unit.f21786a;
        }
    }

    /* compiled from: CardRegistrationFragment.kt */
    /* loaded from: classes.dex */
    public static final class j extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final j f33229a = new j();

        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            it.printStackTrace();
            return Unit.f21786a;
        }
    }

    /* compiled from: CardRegistrationFragment.kt */
    /* loaded from: classes.dex */
    public static final class k extends ms.j implements Function1<CspRegisterCardException, Unit> {
        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(CspRegisterCardException cspRegisterCardException) {
            String message;
            CspRegisterCardException cspRegisterCardException2 = cspRegisterCardException;
            int i10 = t9.b.f31569x0;
            e eVar = e.this;
            Resources res = eVar.x();
            Intrinsics.checkNotNullExpressionValue(res, "getResources(...)");
            cspRegisterCardException2.getClass();
            Intrinsics.checkNotNullParameter(res, "res");
            List<String> list = t9.a.f31564b;
            t9.a aVar = cspRegisterCardException2.f8282a;
            if (zr.z.p(list, aVar.f31568a)) {
                message = res.getString(R.string.text_uqpay_error_credit_card_ng_description);
            } else {
                String str = aVar.f31568a;
                if (str != null) {
                    int hashCode = str.hashCode();
                    if (hashCode != -1737196882) {
                        if (hashCode != -1623603807) {
                            if (hashCode == -1622680281 && str.equals("E510006")) {
                                message = res.getString(R.string.text_uqpay_error_3d_secure_required);
                            }
                        } else if (str.equals("E500001")) {
                            message = res.getString(R.string.text_uqpay_error_credit_card_registered_description);
                        }
                    } else if (str.equals("E110009")) {
                        message = res.getString(R.string.text_uqpay_error_credit_card_reasons_description);
                    }
                }
                message = cspRegisterCardException2.getMessage();
            }
            t9.b a10 = b.a.a(message);
            h0 t7 = eVar.t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            a10.z0(t7, "");
            return Unit.f21786a;
        }
    }

    /* compiled from: CardRegistrationFragment.kt */
    /* loaded from: classes.dex */
    public static final class l extends ms.j implements Function1<y9.g, Unit> {
        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            androidx.fragment.app.v s10 = e.this.s();
            if (s10 != null) {
                l9.a.a(s10);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: CardRegistrationFragment.kt */
    /* loaded from: classes.dex */
    public static final class m extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final m f33232a = new m();

        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            it.printStackTrace();
            return Unit.f21786a;
        }
    }

    /* compiled from: CardRegistrationFragment.kt */
    /* loaded from: classes.dex */
    public static final class n extends ms.j implements Function1<y9.b, Unit> {
        public n() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.b bVar) {
            y9.b it = bVar;
            Intrinsics.checkNotNullParameter(it, "it");
            e eVar = e.this;
            q1 q1Var = eVar.f33217j0;
            if (q1Var != null) {
                y9.c.d(eVar, it, q1Var.f15082e);
                return Unit.f21786a;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.f33215h0;
        if (bVar != null) {
            d0 d0Var = (d0) new r0(this, bVar).a(d0.class);
            this.f33216i0 = d0Var;
            if (d0Var != null) {
                a creditDelegate = new a();
                Intrinsics.checkNotNullParameter(creditDelegate, "creditDelegate");
                d0Var.W = creditDelegate;
                h1.o<String> oVar = d0Var.f33208s;
                oVar.h(new x(oVar, d0Var));
                h1.o<String> oVar2 = d0Var.u;
                oVar2.h(new y(oVar2, d0Var));
                h1.o<String> oVar3 = d0Var.f33210v;
                oVar3.h(new z(oVar3, d0Var));
                h1.o<String> oVar4 = d0Var.f33211w;
                oVar4.h(new a0(oVar4, d0Var));
                f0 j10 = d0Var.f33206q.j();
                b0 b0Var = new b0(d0Var);
                j10.getClass();
                xq.b v4 = new hr.s(j10, b0Var).v(new c0(d0Var), ar.a.f6230e, ar.a.f6228c);
                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                or.a.a(v4, d0Var.f14664d);
                d0Var.B();
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = q1.P;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        q1 q1Var = (q1) h1.v.Y(inflater, R.layout.lib_payment_fragment_card_registration, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(q1Var, "inflate(...)");
        d0 d0Var = this.f33216i0;
        if (d0Var != null) {
            q1Var.n0(d0Var);
            TextInputEditText textInputEditText = q1Var.D;
            InputFilter[] filters = textInputEditText.getFilters();
            Intrinsics.checkNotNullExpressionValue(filters, "getFilters(...)");
            InputFilter.AllCaps allCaps = new InputFilter.AllCaps();
            Intrinsics.checkNotNullParameter(filters, "<this>");
            int length = filters.length;
            Object[] copyOf = Arrays.copyOf(filters, length + 1);
            copyOf[length] = allCaps;
            textInputEditText.setFilters((InputFilter[]) copyOf);
            this.f33217j0 = q1Var;
            i.c cVar = (i.c) f0();
            q1 q1Var2 = this.f33217j0;
            if (q1Var2 != null) {
                cVar.setSupportActionBar(q1Var2.N);
                i.a supportActionBar = cVar.getSupportActionBar();
                if (supportActionBar != null) {
                    supportActionBar.m(true);
                }
                this.f33219l0 = !p0("android.permission.CAMERA");
                q1 q1Var3 = this.f33217j0;
                if (q1Var3 != null) {
                    return q1Var3.f15082e;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f33218k0.d();
        androidx.fragment.app.v s10 = s();
        if (s10 != null) {
            l9.a.a(s10);
        }
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return false;
        }
        androidx.fragment.app.v s10 = s();
        if (s10 != null) {
            l9.a.a(s10);
        }
        androidx.fragment.app.v s11 = s();
        if (s11 != null) {
            s11.setResult(0);
        }
        androidx.fragment.app.v s12 = s();
        if (s12 != null) {
            s12.finish();
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void U(int i10, @NotNull String[] permissions, @NotNull int[] grantResults) {
        boolean z10;
        boolean z11;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (grantResults.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (permissions.length == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((!z11) && grantResults[0] != 0) {
                if (p0(permissions[0])) {
                    this.f33219l0 = false;
                } else {
                    if (this.f33219l0) {
                        String packageName = f0().getPackageName();
                        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                        f0().startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", packageName, null)));
                        return;
                    }
                    this.f33219l0 = true;
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        d0 d0Var = this.f33216i0;
        if (d0Var != null) {
            hr.h0 r10 = d0Var.D.r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            cr.k h10 = or.c.h(r10, null, null, new v9.i(this), 3);
            xq.a aVar = this.f33218k0;
            or.a.a(h10, aVar);
            d0 d0Var2 = this.f33216i0;
            if (d0Var2 != null) {
                hr.h0 r11 = d0Var2.F.r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                or.a.a(or.c.h(r11, null, null, new v9.j(this), 3), aVar);
                d0 d0Var3 = this.f33216i0;
                if (d0Var3 != null) {
                    hr.h0 r12 = d0Var3.E.r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                    or.a.a(or.c.h(r12, null, null, new v9.k(this), 3), aVar);
                    d0 d0Var4 = this.f33216i0;
                    if (d0Var4 != null) {
                        hr.h0 r13 = d0Var4.G.r(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                        or.a.a(or.c.h(r13, null, null, new v9.l(this), 3), aVar);
                        d0 d0Var5 = this.f33216i0;
                        if (d0Var5 != null) {
                            hr.h0 r14 = d0Var5.H.r(vq.b.a());
                            Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                            or.a.a(or.c.h(r14, null, null, new v9.f(this), 3), aVar);
                            d0 d0Var6 = this.f33216i0;
                            if (d0Var6 != null) {
                                hr.h0 r15 = d0Var6.I.r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
                                or.a.a(or.c.h(r15, null, null, new v9.g(this), 3), aVar);
                                d0 d0Var7 = this.f33216i0;
                                if (d0Var7 != null) {
                                    hr.h0 r16 = d0Var7.J.r(vq.b.a());
                                    Intrinsics.checkNotNullExpressionValue(r16, "observeOn(...)");
                                    or.a.a(or.c.h(r16, null, null, new v9.h(this), 3), aVar);
                                    d0 d0Var8 = this.f33216i0;
                                    if (d0Var8 != null) {
                                        hr.h0 r17 = d0Var8.M.r(vq.b.a());
                                        Intrinsics.checkNotNullExpressionValue(r17, "observeOn(...)");
                                        or.a.a(or.c.h(r17, null, null, new f(), 3), aVar);
                                        d0 d0Var9 = this.f33216i0;
                                        if (d0Var9 != null) {
                                            hr.h0 r18 = d0Var9.O.r(vq.b.a());
                                            Intrinsics.checkNotNullExpressionValue(r18, "observeOn(...)");
                                            or.a.a(or.c.h(r18, null, null, new g(), 3), aVar);
                                            d0 d0Var10 = this.f33216i0;
                                            if (d0Var10 != null) {
                                                hr.h0 r19 = d0Var10.R.r(vq.b.a());
                                                Intrinsics.checkNotNullExpressionValue(r19, "observeOn(...)");
                                                or.a.a(or.c.h(r19, null, null, new h(), 3), aVar);
                                                d0 d0Var11 = this.f33216i0;
                                                if (d0Var11 != null) {
                                                    hr.h0 r20 = d0Var11.S.r(vq.b.a());
                                                    Intrinsics.checkNotNullExpressionValue(r20, "observeOn(...)");
                                                    or.a.a(or.c.h(r20, null, null, new i(), 3), aVar);
                                                    d0 d0Var12 = this.f33216i0;
                                                    if (d0Var12 != null) {
                                                        hr.h0 r21 = d0Var12.U.r(vq.b.a());
                                                        Intrinsics.checkNotNullExpressionValue(r21, "observeOn(...)");
                                                        or.a.a(or.c.h(r21, j.f33229a, null, new k(), 2), aVar);
                                                        d0 d0Var13 = this.f33216i0;
                                                        if (d0Var13 != null) {
                                                            hr.h0 r22 = d0Var13.N.r(vq.b.a());
                                                            Intrinsics.checkNotNullExpressionValue(r22, "observeOn(...)");
                                                            or.a.a(or.c.h(r22, null, null, new l(), 3), aVar);
                                                            d0 d0Var14 = this.f33216i0;
                                                            if (d0Var14 != null) {
                                                                or.a.a(or.c.h(a2.p.h(d0Var14.v(), "observeOn(...)"), m.f33232a, null, new n(), 2), aVar);
                                                                d0 d0Var15 = this.f33216i0;
                                                                if (d0Var15 != null) {
                                                                    hr.h0 r23 = d0Var15.P.r(vq.b.a());
                                                                    Intrinsics.checkNotNullExpressionValue(r23, "observeOn(...)");
                                                                    or.a.a(or.c.h(r23, null, null, new b(), 3), aVar);
                                                                    d0 d0Var16 = this.f33216i0;
                                                                    if (d0Var16 != null) {
                                                                        tr.a<Long> aVar2 = d0Var16.f33205p.f15711w;
                                                                        if (aVar2 != null) {
                                                                            hr.a0 a0Var = new hr.a0(aVar2);
                                                                            Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
                                                                            or.a.a(or.c.h(a2.p.h(a0Var, "observeOn(...)"), null, null, new c(), 3), aVar);
                                                                            d0 d0Var17 = this.f33216i0;
                                                                            if (d0Var17 != null) {
                                                                                hr.h0 r24 = d0Var17.T.r(vq.b.a());
                                                                                Intrinsics.checkNotNullExpressionValue(r24, "observeOn(...)");
                                                                                or.a.a(or.c.h(r24, null, null, new d(), 3), aVar);
                                                                                d0 d0Var18 = this.f33216i0;
                                                                                if (d0Var18 != null) {
                                                                                    hr.h0 r25 = d0Var18.Q.r(vq.b.a());
                                                                                    Intrinsics.checkNotNullExpressionValue(r25, "observeOn(...)");
                                                                                    or.a.a(or.c.h(r25, null, null, new C0478e(), 3), aVar);
                                                                                    return;
                                                                                }
                                                                                Intrinsics.k("viewModel");
                                                                                throw null;
                                                                            }
                                                                            Intrinsics.k("viewModel");
                                                                            throw null;
                                                                        }
                                                                        Intrinsics.k("blockRegistrationSubject");
                                                                        throw null;
                                                                    }
                                                                    Intrinsics.k("viewModel");
                                                                    throw null;
                                                                }
                                                                Intrinsics.k("viewModel");
                                                                throw null;
                                                            }
                                                            Intrinsics.k("viewModel");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("viewModel");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("viewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("viewModel");
                                                throw null;
                                            }
                                            Intrinsics.k("viewModel");
                                            throw null;
                                        }
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // j9.d
    public final boolean b() {
        return true;
    }

    /* compiled from: CardRegistrationFragment.kt */
    /* loaded from: classes.dex */
    public static final class a implements CSPAccountCreditDelegate {
        public a() {
        }

        @Override // jp.cafis.sppay.sdk.api.account.credit.CSPAccountCreditDelegate
        public final void showWebPage(Intent intent) {
            if (intent == null) {
                return;
            }
            e.this.q0(intent);
        }

        @Override // jp.cafis.sppay.sdk.api.account.credit.CSPAccountCreditDelegate
        public final void dismissWebPage(Intent intent) {
        }
    }
}
