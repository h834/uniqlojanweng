package u9;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.b;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.r0;
import com.fastretailing.uqpay.exceptions.CspRegisterBankException;
import com.google.android.material.textfield.TextInputEditText;
import com.uniqlo.sg.catalogue.R;
import i9.g1;
import jp.cafis.sppay.sdk.api.account.bankpay.CSPAccountBankPayDelegate;
import jp.cafis.sppay.sdk.dto.account.instant.CSPAccountInstantInputInformationQueryResultDto;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t9.b;
import yr.h;

/* compiled from: BankInputFormFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class e extends g9.a implements j9.c, j9.d {

    /* renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ int f32377m0 = 0;
    public g9.h g0;

    /* renamed from: h0, reason: collision with root package name */
    public r0.b f32378h0;

    /* renamed from: i0, reason: collision with root package name */
    public i0 f32379i0;

    /* renamed from: j0, reason: collision with root package name */
    public g1 f32380j0;

    /* renamed from: k0, reason: collision with root package name */
    public d1 f32381k0;

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final xq.a f32382l0 = new xq.a();

    /* compiled from: BankInputFormFragment.kt */
    /* loaded from: classes.dex */
    public static final class b extends ms.j implements Function1<a1, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(a1 a1Var) {
            a1 depositType = a1Var;
            i0 i0Var = e.this.f32379i0;
            if (i0Var != null) {
                Intrinsics.c(depositType);
                Intrinsics.checkNotNullParameter(depositType, "depositType");
                i0Var.f32410w.s(depositType);
                i0Var.C();
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: BankInputFormFragment.kt */
    /* loaded from: classes.dex */
    public static final class c extends ms.j implements Function1<a1, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(a1 a1Var) {
            a1 depositType = a1Var;
            int i10 = c1.f32369y0;
            Intrinsics.c(depositType);
            Intrinsics.checkNotNullParameter(depositType, "depositType");
            c1 c1Var = new c1();
            Bundle bundle = new Bundle(1);
            bundle.putSerializable("depositType", depositType);
            c1Var.k0(bundle);
            c1Var.z0(e.this.w(), null);
            return Unit.f21786a;
        }
    }

    /* compiled from: BankInputFormFragment.kt */
    /* loaded from: classes.dex */
    public static final class d extends ms.j implements Function1<y9.g, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            androidx.fragment.app.v f02 = e.this.f0();
            Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
            l9.a.a(f02);
            return Unit.f21786a;
        }
    }

    /* compiled from: BankInputFormFragment.kt */
    /* renamed from: u9.e$e, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0456e extends ms.j implements Function1<Boolean, Unit> {
        public C0456e() {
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
                hVar.c("UqpayAddBank4");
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

    /* compiled from: BankInputFormFragment.kt */
    /* loaded from: classes.dex */
    public static final class f extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final f f32388a = new f();

        public f() {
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

    /* compiled from: BankInputFormFragment.kt */
    /* loaded from: classes.dex */
    public static final class g extends ms.j implements Function1<y9.b, Unit> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.b bVar) {
            y9.b it = bVar;
            Intrinsics.checkNotNullParameter(it, "it");
            e eVar = e.this;
            g1 g1Var = eVar.f32380j0;
            if (g1Var != null) {
                y9.c.d(eVar, it, g1Var.f15082e);
                return Unit.f21786a;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: BankInputFormFragment.kt */
    /* loaded from: classes.dex */
    public static final class h extends ms.j implements Function1<y9.g, Unit> {
        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            b.a aVar = new b.a(e.this.g0());
            aVar.a(R.string.lib_payment_bank_input_form_register_blocked);
            aVar.setPositiveButton(R.string.text_ok, new u9.f(0)).create().show();
            return Unit.f21786a;
        }
    }

    /* compiled from: BankInputFormFragment.kt */
    /* loaded from: classes.dex */
    public static final class i extends ms.j implements Function1<y9.g, Unit> {
        public i() {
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

    /* compiled from: BankInputFormFragment.kt */
    /* loaded from: classes.dex */
    public static final class j extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final j f32392a = new j();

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

    /* compiled from: BankInputFormFragment.kt */
    /* loaded from: classes.dex */
    public static final class k extends ms.j implements Function1<CspRegisterBankException, Unit> {
        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(CspRegisterBankException cspRegisterBankException) {
            String message;
            CspRegisterBankException cspRegisterBankException2 = cspRegisterBankException;
            int i10 = t9.b.f31569x0;
            e eVar = e.this;
            Resources res = eVar.x();
            Intrinsics.checkNotNullExpressionValue(res, "getResources(...)");
            cspRegisterBankException2.getClass();
            Intrinsics.checkNotNullParameter(res, "res");
            if (Intrinsics.a(cspRegisterBankException2.f8280a.f31568a, "E500001")) {
                message = res.getString(R.string.text_uqpay_error_duplicate_registration_description);
            } else {
                message = cspRegisterBankException2.getMessage();
            }
            t9.b a10 = b.a.a(message);
            androidx.fragment.app.h0 t7 = eVar.t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            a10.z0(t7, "");
            return Unit.f21786a;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        String bankName;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.f32378h0;
        if (bVar != null) {
            i0 i0Var = (i0) new androidx.lifecycle.r0(this, bVar).a(i0.class);
            this.f32379i0 = i0Var;
            if (i0Var != null) {
                Bundle bundle = this.f3302i;
                if (bundle != null) {
                    bankName = bundle.getString("bankName");
                } else {
                    bankName = null;
                }
                String bankCode = "";
                if (bankName == null) {
                    bankName = "";
                }
                Bundle bundle2 = this.f3302i;
                if (bundle2 != null) {
                    str = bundle2.getString("bankCode");
                } else {
                    str = null;
                }
                if (str != null) {
                    bankCode = str;
                }
                a bankPayDelegate = new a();
                Intrinsics.checkNotNullParameter(bankName, "bankName");
                Intrinsics.checkNotNullParameter(bankCode, "bankCode");
                Intrinsics.checkNotNullParameter(bankPayDelegate, "bankPayDelegate");
                i0Var.f32407s.s(bankName);
                i0Var.M = bankCode;
                i0Var.O = bankPayDelegate;
                CSPAccountInstantInputInformationQueryResultDto cSPAccountInstantInputInformationQueryResultDto = new CSPAccountInstantInputInformationQueryResultDto();
                cSPAccountInstantInputInformationQueryResultDto.setBankCode(bankCode);
                Boolean bool = Boolean.FALSE;
                cSPAccountInstantInputInformationQueryResultDto.setAccountNameFlag(bool);
                cSPAccountInstantInputInformationQueryResultDto.setDepositTypeFlag(bool);
                cSPAccountInstantInputInformationQueryResultDto.setBranchCodeFlag(bool);
                cSPAccountInstantInputInformationQueryResultDto.setAccountNumFlag(bool);
                i0Var.f32408t.s(cSPAccountInstantInputInformationQueryResultDto);
                tr.b<Boolean> bVar2 = i0Var.f32404p.G;
                cr.k h10 = or.c.h(a2.p.h(androidx.activity.b.b(bVar2, bVar2, "hide(...)"), "observeOn(...)"), null, null, new g0(i0Var), 3);
                xq.a aVar = i0Var.f14664d;
                or.a.a(h10, aVar);
                h1.o<String> oVar = i0Var.u;
                oVar.h(new c0(oVar, i0Var));
                h1.o<String> oVar2 = i0Var.f32409v;
                oVar2.h(new d0(oVar2, i0Var));
                h1.o<String> oVar3 = i0Var.f32411x;
                oVar3.h(new e0(oVar3, i0Var));
                h1.o<String> oVar4 = i0Var.f32412y;
                oVar4.h(new f0(oVar4, i0Var));
                hr.f0 j10 = i0Var.f32406r.j();
                y yVar = new y(i0Var);
                j10.getClass();
                xq.b v4 = new hr.s(j10, yVar).v(new h0(i0Var), ar.a.f6230e, ar.a.f6228c);
                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                or.a.a(v4, aVar);
                i0Var.C();
                androidx.fragment.app.v f02 = f0();
                Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
                this.f32381k0 = (d1) new androidx.lifecycle.r0(f02).a(d1.class);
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
        int i10 = g1.X;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        g1 g1Var = (g1) h1.v.Y(inflater, R.layout.lib_payment_fragment_bank_input_form, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(g1Var, "inflate(...)");
        i0 i0Var = this.f32379i0;
        if (i0Var != null) {
            g1Var.n0(i0Var);
            this.f32380j0 = g1Var;
            i.c cVar = (i.c) f0();
            g1 g1Var2 = this.f32380j0;
            if (g1Var2 != null) {
                cVar.setSupportActionBar(g1Var2.V);
                i.a supportActionBar = cVar.getSupportActionBar();
                if (supportActionBar != null) {
                    supportActionBar.m(true);
                }
                g1 g1Var3 = this.f32380j0;
                if (g1Var3 != null) {
                    TextInputEditText formDepositType = g1Var3.Q;
                    Intrinsics.checkNotNullExpressionValue(formDepositType, "formDepositType");
                    formDepositType.setKeyListener(null);
                    formDepositType.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: u9.d
                        @Override // android.view.View.OnFocusChangeListener
                        public final void onFocusChange(View view, boolean z10) {
                            int i11 = e.f32377m0;
                            e this$0 = e.this;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            if (z10) {
                                i0 i0Var2 = this$0.f32379i0;
                                if (i0Var2 != null) {
                                    i0Var2.H.c(y9.g.f36739a);
                                    a1 a1Var = i0Var2.f32410w.f15070b;
                                    if (a1Var == null) {
                                        a1Var = a1.NONE;
                                    }
                                    i0Var2.G.c(a1Var);
                                    return;
                                }
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                        }
                    });
                    g1 g1Var4 = this.f32380j0;
                    if (g1Var4 != null) {
                        return g1Var4.f15082e;
                    }
                    Intrinsics.k("binding");
                    throw null;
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
        this.f32382l0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        androidx.fragment.app.h0 supportFragmentManager;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            androidx.fragment.app.v s10 = s();
            if (s10 != null && (supportFragmentManager = s10.getSupportFragmentManager()) != null) {
                supportFragmentManager.P();
            }
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        g1 g1Var = this.f32380j0;
        if (g1Var != null) {
            g1Var.D.requestFocus();
        } else {
            Intrinsics.k("binding");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        i0 i0Var = this.f32379i0;
        if (i0Var != null) {
            hr.h0 r10 = i0Var.G.r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            cr.k h10 = or.c.h(r10, null, null, new c(), 3);
            xq.a aVar = this.f32382l0;
            or.a.a(h10, aVar);
            i0 i0Var2 = this.f32379i0;
            if (i0Var2 != null) {
                hr.h0 r11 = i0Var2.H.r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                or.a.a(or.c.h(r11, null, null, new d(), 3), aVar);
                i0 i0Var3 = this.f32379i0;
                if (i0Var3 != null) {
                    hr.h0 r12 = i0Var3.I.r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                    or.a.a(or.c.h(r12, null, null, new C0456e(), 3), aVar);
                    i0 i0Var4 = this.f32379i0;
                    if (i0Var4 != null) {
                        or.a.a(or.c.h(a2.p.h(i0Var4.v(), "observeOn(...)"), f.f32388a, null, new g(), 2), aVar);
                        i0 i0Var5 = this.f32379i0;
                        if (i0Var5 != null) {
                            hr.h0 r13 = i0Var5.K.r(vq.b.a());
                            Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                            or.a.a(or.c.h(r13, null, null, new h(), 3), aVar);
                            i0 i0Var6 = this.f32379i0;
                            if (i0Var6 != null) {
                                hr.h0 r14 = i0Var6.J.r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                                or.a.a(or.c.h(r14, null, null, new i(), 3), aVar);
                                i0 i0Var7 = this.f32379i0;
                                if (i0Var7 != null) {
                                    hr.h0 r15 = i0Var7.D.r(vq.b.a());
                                    Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
                                    or.a.a(or.c.h(r15, j.f32392a, null, new k(), 2), aVar);
                                    d1 d1Var = this.f32381k0;
                                    if (d1Var != null) {
                                        or.a.a(or.c.h(d1Var.f32376p, null, null, new b(), 3), aVar);
                                        i0 i0Var8 = this.f32379i0;
                                        if (i0Var8 != null) {
                                            i0Var8.x();
                                            return;
                                        } else {
                                            Intrinsics.k("viewModel");
                                            throw null;
                                        }
                                    }
                                    Intrinsics.k("dialogViewModel");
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

    /* compiled from: BankInputFormFragment.kt */
    /* loaded from: classes.dex */
    public static final class a implements CSPAccountBankPayDelegate {
        public a() {
        }

        @Override // jp.cafis.sppay.sdk.api.account.bankpay.CSPAccountBankPayDelegate
        public final void showWebPage(Intent intent) {
            if (intent == null) {
                return;
            }
            e.this.q0(intent);
        }

        @Override // jp.cafis.sppay.sdk.api.account.bankpay.CSPAccountBankPayDelegate
        public final void dismissWebPage(Intent intent) {
        }
    }
}
