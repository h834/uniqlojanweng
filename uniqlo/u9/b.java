package u9;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import i9.e1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BankAgreementFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class b extends g9.a implements j9.c, j9.d {
    public g9.h g0;

    /* renamed from: h0, reason: collision with root package name */
    public e1 f32355h0;

    /* renamed from: i0, reason: collision with root package name */
    public c f32356i0;

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final xq.a f32357j0 = new xq.a();

    /* compiled from: BankAgreementFragment.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function1<y9.g, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            String url;
            o9.s sVar;
            b bVar = b.this;
            String title = bVar.x().getString(R.string.text_uqpay_bankpay_bank_terms_of_use, bVar.t0());
            Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
            Bundle bundle = bVar.f3302i;
            if (bundle != null) {
                url = bundle.getString("termsUrl");
            } else {
                url = null;
            }
            if (url == null) {
                url = "";
            }
            v0.h f02 = bVar.f0();
            if (f02 instanceof o9.s) {
                sVar = (o9.s) f02;
            } else {
                sVar = null;
            }
            if (sVar != null) {
                int j10 = sVar.j();
                androidx.fragment.app.h0 supportFragmentManager = bVar.f0().getSupportFragmentManager();
                supportFragmentManager.getClass();
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(title, "title");
                o9.u uVar = new o9.u();
                Bundle bundle2 = new Bundle(3);
                bundle2.putString("url", url);
                bundle2.putString("title", title);
                bundle2.putBoolean("show_onboarding_start_button", false);
                uVar.k0(bundle2);
                aVar.e(j10, uVar, null);
                aVar.c(null);
                aVar.g();
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: BankAgreementFragment.kt */
    /* renamed from: u9.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0455b extends ms.j implements Function1<y9.g, Unit> {
        public C0455b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            String bankCode;
            o9.s sVar;
            b bVar = b.this;
            g9.h hVar = bVar.g0;
            if (hVar != null) {
                hVar.c("UqpayAddBank3");
                Bundle bundle = bVar.f3302i;
                if (bundle != null) {
                    bankCode = bundle.getString("bankCode");
                } else {
                    bankCode = null;
                }
                if (bankCode == null) {
                    bankCode = "";
                }
                String bankName = bVar.t0();
                v0.h f02 = bVar.f0();
                if (f02 instanceof o9.s) {
                    sVar = (o9.s) f02;
                } else {
                    sVar = null;
                }
                if (sVar != null) {
                    int j10 = sVar.j();
                    androidx.fragment.app.h0 supportFragmentManager = bVar.f0().getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
                    Intrinsics.checkNotNullParameter(bankCode, "bankCode");
                    Intrinsics.checkNotNullParameter(bankName, "bankName");
                    e eVar = new e();
                    Bundle bundle2 = new Bundle(2);
                    bundle2.putString("bankCode", bankCode);
                    bundle2.putString("bankName", bankName);
                    eVar.k0(bundle2);
                    aVar.e(j10, eVar, "BankInputForm");
                    aVar.c(null);
                    aVar.g();
                }
                return Unit.f21786a;
            }
            Intrinsics.k("paymentHelper");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        boolean z10;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        c cVar = (c) new androidx.lifecycle.r0(this).a(c.class);
        this.f32356i0 = cVar;
        String str = null;
        if (cVar != null) {
            String bankName = t0();
            Bundle bundle = this.f3302i;
            if (bundle != null) {
                str = bundle.getString("termsUrl");
            }
            if (str == null) {
                str = "";
            }
            if (str.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            Intrinsics.checkNotNullParameter(bankName, "bankName");
            cVar.f32363p.s(bankName);
            cVar.f32364q.s(z10);
            return;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = e1.G;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        e1 e1Var = (e1) h1.v.Y(inflater, R.layout.lib_payment_fragment_bank_agreement, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(e1Var, "inflate(...)");
        c cVar = this.f32356i0;
        if (cVar != null) {
            e1Var.n0(cVar);
            this.f32355h0 = e1Var;
            i.c cVar2 = (i.c) f0();
            e1 e1Var2 = this.f32355h0;
            if (e1Var2 != null) {
                cVar2.setSupportActionBar(e1Var2.E);
                i.a supportActionBar = cVar2.getSupportActionBar();
                if (supportActionBar != null) {
                    supportActionBar.m(true);
                }
                e1 e1Var3 = this.f32355h0;
                if (e1Var3 != null) {
                    return e1Var3.f15082e;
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
        this.f32357j0.d();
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
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        c cVar = this.f32356i0;
        if (cVar != null) {
            Resources x10 = x();
            Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
            cr.k h = or.c.h(l9.a.b(cVar.f32365r, x10), null, null, new a(), 3);
            xq.a aVar = this.f32357j0;
            or.a.a(h, aVar);
            c cVar2 = this.f32356i0;
            if (cVar2 != null) {
                Resources x11 = x();
                Intrinsics.checkNotNullExpressionValue(x11, "getResources(...)");
                or.a.a(or.c.h(l9.a.b(cVar2.f32366s, x11), null, null, new C0455b(), 3), aVar);
                return;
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

    public final String t0() {
        String str;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            str = bundle.getString("bankName");
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }
}
