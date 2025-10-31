package r9;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import ar.a;
import com.fastretailing.uqpay.screens.cardlist.CardListActivity;
import com.fastretailing.uqpay.screens.onboarding.OnboardingActivity;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.uniqlo.sg.catalogue.R;
import g9.h;
import i9.g2;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import l7.a;
import org.jetbrains.annotations.NotNull;
import pe.p;
import vt.a;

/* compiled from: SMSAuthFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class s extends Fragment implements j9.c, j9.d {

    /* renamed from: k0, reason: collision with root package name */
    public static final /* synthetic */ int f29554k0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public g9.h f29555f0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public w f29556h0;

    /* renamed from: i0, reason: collision with root package name */
    public g2 f29557i0;

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final xq.a f29558j0 = new xq.a();

    /* compiled from: SMSAuthFragment.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function1<y9.g, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            s sVar = s.this;
            String y10 = sVar.y(R.string.lib_payment_sms_authentication_send_faq_web_url);
            Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
            String y11 = sVar.y(R.string.text_uqpay_help_faq);
            Intrinsics.checkNotNullExpressionValue(y11, "getString(...)");
            s.s0(sVar, y10, y11);
            return Unit.f21786a;
        }
    }

    /* compiled from: SMSAuthFragment.kt */
    /* loaded from: classes.dex */
    public static final class b extends ms.j implements Function1<y9.g, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            s sVar = s.this;
            String y10 = sVar.y(R.string.lib_payment_sms_authentication_code_ask_web_url);
            Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
            String y11 = sVar.y(R.string.text_uqpay_help_unsend_sms_title);
            Intrinsics.checkNotNullExpressionValue(y11, "getString(...)");
            s.s0(sVar, y10, y11);
            return Unit.f21786a;
        }
    }

    /* compiled from: SMSAuthFragment.kt */
    /* loaded from: classes.dex */
    public static final class c extends ms.j implements Function1<y9.g, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            s sVar = s.this;
            h.a aVar = sVar.t0().f14694b;
            if (aVar != null) {
                aVar.a("uniqlo_pay", "uniqlo_pay_registration", "issue_device_id");
            }
            if (sVar.f0() instanceof OnboardingActivity) {
                sVar.q0(new Intent(sVar.f0(), (Class<?>) CardListActivity.class));
                sVar.f0().finish();
            } else {
                h.c cVar = sVar.t0().f14696d;
                if (cVar != null) {
                    cVar.O();
                }
                sVar.q0(new Intent(sVar.f0(), (Class<?>) CardListActivity.class));
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: SMSAuthFragment.kt */
    /* loaded from: classes.dex */
    public static final class d<T> implements yq.e {
        public d() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            s sVar = s.this;
            sVar.t0().c("UqpayAuthSms");
            Toast.makeText(sVar.g0(), R.string.text_uqpay_sms_authentication_complete, 0).show();
        }
    }

    /* compiled from: SMSAuthFragment.kt */
    /* loaded from: classes.dex */
    public static final class e extends ms.j implements Function1<y9.g, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            androidx.fragment.app.v f02 = s.this.f0();
            Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
            l9.a.a(f02);
            return Unit.f21786a;
        }
    }

    /* compiled from: SMSAuthFragment.kt */
    /* loaded from: classes.dex */
    public static final class f extends ms.j implements Function1<y9.g, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            Toast.makeText(s.this.g0(), R.string.text_uqpay_error_mobile_phone_number, 0).show();
            return Unit.f21786a;
        }
    }

    /* compiled from: SMSAuthFragment.kt */
    /* loaded from: classes.dex */
    public static final class g extends ms.j implements Function1<y9.g, Unit> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            s.this.t0().c("UqpayResendSms");
            return Unit.f21786a;
        }
    }

    /* compiled from: SMSAuthFragment.kt */
    /* loaded from: classes.dex */
    public static final class h<T> implements yq.e {
        public h() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            a.C0488a c0488a = vt.a.f33658a;
            StringBuilder sb2 = new StringBuilder("PhoneAuthProvider : ");
            fe.f d5 = fe.f.d();
            d5.a();
            sb2.append(d5.f13784c.f13800g);
            c0488a.a(sb2.toString(), new Object[0]);
            p.a aVar = new p.a(FirebaseAuth.getInstance());
            aVar.f27433b = (String) obj;
            Long l10 = 60L;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            aVar.f27434c = Long.valueOf(timeUnit.convert(l10.longValue(), timeUnit));
            s sVar = s.this;
            aVar.f27437f = sVar.f0();
            w wVar = sVar.f29556h0;
            if (wVar != null) {
                aVar.f27435d = wVar.U;
                Intrinsics.checkNotNullExpressionValue(aVar, "setCallbacks(...)");
                w wVar2 = sVar.f29556h0;
                if (wVar2 != null) {
                    pe.q qVar = wVar2.H;
                    if (qVar != null) {
                        aVar.f27438g = qVar;
                    }
                    FirebaseAuth firebaseAuth = aVar.f27432a;
                    com.google.android.gms.common.internal.r.k(firebaseAuth, "FirebaseAuth instance cannot be null");
                    com.google.android.gms.common.internal.r.k(aVar.f27434c, "You must specify an auto-retrieval timeout; please call #setTimeout()");
                    com.google.android.gms.common.internal.r.k(aVar.f27435d, "You must specify callbacks on your PhoneAuthOptions. Please call #setCallbacks()");
                    aVar.f27436e = firebaseAuth.f9851x;
                    if (aVar.f27434c.longValue() >= 0 && aVar.f27434c.longValue() <= 120) {
                        com.google.android.gms.common.internal.r.g("The given phoneNumber is empty. Please set a non-empty phone number with #setPhoneNumber()", aVar.f27433b);
                        FirebaseAuth.f(new pe.p(aVar.f27432a, aVar.f27434c, aVar.f27435d, aVar.f27436e, aVar.f27433b, aVar.f27437f, aVar.f27438g));
                        return;
                    }
                    throw new IllegalArgumentException("We only support 0-120 seconds for sms-auto-retrieval timeout");
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: SMSAuthFragment.kt */
    /* loaded from: classes.dex */
    public static final class i extends ms.j implements Function1<y9.g, Unit> {
        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            s sVar = s.this;
            sVar.t0().c("UqpaySendSms");
            h.a aVar = sVar.t0().f14694b;
            if (aVar != null) {
                aVar.c(false, true);
            }
            Toast.makeText(sVar.g0(), R.string.text_uqpay_send_sms_complete, 0).show();
            return Unit.f21786a;
        }
    }

    /* compiled from: SMSAuthFragment.kt */
    /* loaded from: classes.dex */
    public static final class j extends ms.j implements Function1<Pair<? extends r9.a, ? extends Exception>, Unit> {
        public j() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends r9.a, ? extends Exception> pair) {
            Pair<? extends r9.a, ? extends Exception> pair2 = pair;
            r9.a exceptions = (r9.a) pair2.f21784a;
            Exception exc = (Exception) pair2.f21785b;
            s sVar = s.this;
            sVar.t0().e("API: PhoneAuthProvider.verifyPhoneNumber" + exc.getMessage(), exc);
            int i10 = v.f29579x0;
            Intrinsics.checkNotNullParameter(exceptions, "exceptions");
            v vVar = new v();
            Bundle bundle = new Bundle();
            bundle.putInt("code", exceptions.getCode());
            vVar.k0(bundle);
            androidx.fragment.app.h0 t7 = sVar.t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            vVar.z0(t7, "");
            return Unit.f21786a;
        }
    }

    /* compiled from: SMSAuthFragment.kt */
    /* loaded from: classes.dex */
    public static final class k extends ms.j implements Function1<Exception, Unit> {
        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Exception exc) {
            Exception exc2 = exc;
            s.this.t0().e("API: FirebaseAuth.signInWithCredential" + exc2.getMessage(), exc2);
            return Unit.f21786a;
        }
    }

    /* compiled from: SMSAuthFragment.kt */
    /* loaded from: classes.dex */
    public static final class l extends ms.j implements Function1<y9.g, Unit> {
        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            u uVar = new u();
            androidx.fragment.app.h0 t7 = s.this.t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            uVar.z0(t7, "");
            return Unit.f21786a;
        }
    }

    /* compiled from: SMSAuthFragment.kt */
    /* loaded from: classes.dex */
    public static final class m<T> implements yq.e {
        public m() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Toast.makeText(s.this.g0(), R.string.text_uqpay_error_sms_authentication_code_disagreement, 0).show();
        }
    }

    /* compiled from: SMSAuthFragment.kt */
    /* loaded from: classes.dex */
    public static final class n<T> implements yq.e {
        public n() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            r rVar = new r();
            androidx.fragment.app.h0 t7 = s.this.t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            rVar.z0(t7, "");
        }
    }

    /* compiled from: SMSAuthFragment.kt */
    /* loaded from: classes.dex */
    public static final class o<T> implements yq.e {
        public o() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            s sVar = s.this;
            w wVar = sVar.f29556h0;
            if (wVar != null) {
                wVar.f29584t.s("");
                r9.q qVar = new r9.q();
                androidx.fragment.app.h0 t7 = sVar.t();
                Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
                qVar.z0(t7, "");
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: SMSAuthFragment.kt */
    /* loaded from: classes.dex */
    public static final class p<T> implements yq.e {
        public p() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            r9.p pVar = new r9.p();
            androidx.fragment.app.h0 t7 = s.this.t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            pVar.z0(t7, "");
        }
    }

    /* compiled from: SMSAuthFragment.kt */
    /* loaded from: classes.dex */
    public static final class q<T> implements yq.e {
        public q() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Boolean bool = (Boolean) obj;
            Intrinsics.c(bool);
            if (bool.booleanValue()) {
                s sVar = s.this;
                sVar.t0().c("UqpayChangeDevice");
                int i10 = s9.c0.B0;
                t onClickNoAction = new t(sVar);
                Intrinsics.checkNotNullParameter(onClickNoAction, "onClickNoAction");
                s9.c0 c0Var = new s9.c0(onClickNoAction, false);
                androidx.fragment.app.h0 t7 = sVar.t();
                Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
                c0Var.z0(t7, "");
                w wVar = sVar.f29556h0;
                if (wVar != null) {
                    wVar.E.c(Boolean.FALSE);
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
        }
    }

    public static final void s0(s sVar, String url, String title) {
        o9.s sVar2;
        v0.h f02 = sVar.f0();
        if (f02 instanceof o9.s) {
            sVar2 = (o9.s) f02;
        } else {
            sVar2 = null;
        }
        if (sVar2 != null) {
            int j10 = sVar2.j();
            androidx.fragment.app.h0 supportFragmentManager = sVar.f0().getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(title, "title");
            o9.u uVar = new o9.u();
            Bundle bundle = new Bundle(3);
            bundle.putString("url", url);
            bundle.putString("title", title);
            bundle.putBoolean("show_onboarding_start_button", false);
            uVar.k0(bundle);
            aVar.e(j10, uVar, null);
            aVar.c(null);
            aVar.g();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.g0;
        if (bVar != null) {
            w wVar = (w) new r0(this, bVar).a(w.class);
            this.f29556h0 = wVar;
            if (wVar != null) {
                h1.o<String> oVar = wVar.u;
                oVar.h(new c0(oVar, wVar));
                xq.b v4 = wVar.f29582r.j().v(new d0(wVar), ar.a.f6230e, ar.a.f6228c);
                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                xq.a aVar = wVar.f14664d;
                or.a.a(v4, aVar);
                or.a.a(or.c.j(a.C0288a.a(wVar.f29582r, false, false, true, false, 11), null, e0.f29513a, 1), aVar);
                h9.q qVar = wVar.f29580p;
                tr.b<y9.g> bVar2 = qVar.N;
                or.a.a(or.c.h(a2.p.h(androidx.activity.b.b(bVar2, bVar2, "hide(...)"), "observeOn(...)"), null, null, new f0(wVar), 3), aVar);
                tr.b<Exception> bVar3 = qVar.O;
                or.a.a(or.c.h(a2.p.h(androidx.activity.b.b(bVar3, bVar3, "hide(...)"), "observeOn(...)"), null, null, new g0(wVar), 3), aVar);
                tr.b<y9.g> bVar4 = qVar.P;
                or.a.a(or.c.h(a2.p.h(androidx.activity.b.b(bVar4, bVar4, "hide(...)"), "observeOn(...)"), null, null, new h0(wVar), 3), aVar);
                tr.b<Exception> bVar5 = qVar.Q;
                or.c.h(a2.p.h(androidx.activity.b.b(bVar5, bVar5, "hide(...)"), "observeOn(...)"), null, null, new i0(wVar), 3);
                wVar.B();
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        w wVar = this.f29556h0;
        if (wVar != null) {
            Resources x10 = x();
            Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
            hr.h0 r10 = l9.a.b(wVar.f29583s, x10).r(vq.b.a());
            h hVar = new h();
            a.m mVar = ar.a.f6230e;
            a.h hVar2 = ar.a.f6228c;
            xq.b v4 = r10.v(hVar, mVar, hVar2);
            Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
            xq.a aVar = this.f29558j0;
            or.a.a(v4, aVar);
            w wVar2 = this.f29556h0;
            if (wVar2 != null) {
                hr.h0 r11 = wVar2.L.r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                or.a.a(or.c.h(r11, null, null, new i(), 3), aVar);
                w wVar3 = this.f29556h0;
                if (wVar3 != null) {
                    hr.h0 r12 = wVar3.M.r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                    or.a.a(or.c.h(r12, null, null, new j(), 3), aVar);
                    w wVar4 = this.f29556h0;
                    if (wVar4 != null) {
                        hr.h0 r13 = wVar4.O.r(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                        or.a.a(or.c.h(r13, null, null, new k(), 3), aVar);
                        w wVar5 = this.f29556h0;
                        if (wVar5 != null) {
                            hr.h0 r14 = wVar5.N.r(vq.b.a());
                            Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                            or.a.a(or.c.h(r14, null, null, new l(), 3), aVar);
                            w wVar6 = this.f29556h0;
                            if (wVar6 != null) {
                                xq.b v10 = wVar6.Q.r(vq.b.a()).v(new m(), mVar, hVar2);
                                Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                                or.a.a(v10, aVar);
                                w wVar7 = this.f29556h0;
                                if (wVar7 != null) {
                                    xq.b v11 = wVar7.S.r(vq.b.a()).v(new n(), mVar, hVar2);
                                    Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
                                    or.a.a(v11, aVar);
                                    w wVar8 = this.f29556h0;
                                    if (wVar8 != null) {
                                        xq.b v12 = wVar8.R.r(vq.b.a()).v(new o(), mVar, hVar2);
                                        Intrinsics.checkNotNullExpressionValue(v12, "subscribe(...)");
                                        or.a.a(v12, aVar);
                                        w wVar9 = this.f29556h0;
                                        if (wVar9 != null) {
                                            xq.b v13 = wVar9.T.r(vq.b.a()).v(new p(), mVar, hVar2);
                                            Intrinsics.checkNotNullExpressionValue(v13, "subscribe(...)");
                                            or.a.a(v13, aVar);
                                            w wVar10 = this.f29556h0;
                                            if (wVar10 != null) {
                                                Resources x11 = x();
                                                Intrinsics.checkNotNullExpressionValue(x11, "getResources(...)");
                                                or.a.a(or.c.h(l9.a.b(wVar10.I, x11), null, null, new a(), 3), aVar);
                                                w wVar11 = this.f29556h0;
                                                if (wVar11 != null) {
                                                    Resources x12 = x();
                                                    Intrinsics.checkNotNullExpressionValue(x12, "getResources(...)");
                                                    or.a.a(or.c.h(l9.a.b(wVar11.J, x12), null, null, new b(), 3), aVar);
                                                    w wVar12 = this.f29556h0;
                                                    if (wVar12 != null) {
                                                        Resources x13 = x();
                                                        Intrinsics.checkNotNullExpressionValue(x13, "getResources(...)");
                                                        or.a.a(or.c.h(l9.a.b(wVar12.K, x13), null, null, new c(), 3), aVar);
                                                        w wVar13 = this.f29556h0;
                                                        if (wVar13 != null) {
                                                            tr.b<y9.g> source1 = wVar13.P;
                                                            Intrinsics.checkNotNullParameter(source1, "source1");
                                                            tr.b<y9.g> source2 = wVar13.K;
                                                            Intrinsics.checkNotNullParameter(source2, "source2");
                                                            a7.g gVar = a7.g.f358y;
                                                            Objects.requireNonNull(source1, "source1 is null");
                                                            Objects.requireNonNull(source2, "source2 is null");
                                                            wq.j C = wq.j.C(new a.C0063a(gVar), wq.e.f34873a, source1, source2);
                                                            Intrinsics.checkNotNullExpressionValue(C, "Observable.zip(source1, …> { t1, t2 -> t1 to t2 })");
                                                            C.getClass();
                                                            xq.b d5 = new hr.o(C).c(vq.b.a()).d(new d(), mVar, hVar2);
                                                            Intrinsics.checkNotNullExpressionValue(d5, "subscribe(...)");
                                                            or.a.a(d5, aVar);
                                                            w wVar14 = this.f29556h0;
                                                            if (wVar14 != null) {
                                                                hr.h0 r15 = wVar14.A.r(vq.b.a());
                                                                Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
                                                                or.a.a(or.c.h(r15, null, null, new e(), 3), aVar);
                                                                w wVar15 = this.f29556h0;
                                                                if (wVar15 != null) {
                                                                    hr.h0 r16 = wVar15.B.r(vq.b.a());
                                                                    Intrinsics.checkNotNullExpressionValue(r16, "observeOn(...)");
                                                                    or.a.a(or.c.h(r16, null, null, new f(), 3), aVar);
                                                                    w wVar16 = this.f29556h0;
                                                                    if (wVar16 != null) {
                                                                        hr.h0 r17 = wVar16.C.r(vq.b.a());
                                                                        Intrinsics.checkNotNullExpressionValue(r17, "observeOn(...)");
                                                                        or.a.a(or.c.h(r17, null, null, new g(), 3), aVar);
                                                                        return;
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

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LayoutInflater from = LayoutInflater.from(u());
        int i10 = g2.G;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        g2 g2Var = (g2) h1.v.Y(from, R.layout.lib_payment_fragment_sms_authentication, viewGroup, false, null);
        Intrinsics.c(g2Var);
        Intrinsics.checkNotNullParameter(g2Var, "<set-?>");
        this.f29557i0 = g2Var;
        w wVar = this.f29556h0;
        if (wVar != null) {
            g2Var.n0(wVar);
            return g2Var.f15082e;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.M = true;
        this.f29558j0.d();
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        h.a aVar = t0().f14694b;
        if (aVar != null) {
            aVar.c(true, false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        i.c cVar = (i.c) f0();
        g2 g2Var = this.f29557i0;
        if (g2Var != null) {
            cVar.setSupportActionBar(g2Var.E);
            i.a supportActionBar = cVar.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.m(true);
            }
            g2 g2Var2 = this.f29557i0;
            if (g2Var2 != null) {
                g2Var2.E.setNavigationOnClickListener(new f4.d(this, 3));
                w wVar = this.f29556h0;
                if (wVar != null) {
                    if (!wVar.f29589z.f15069b) {
                        g2 g2Var3 = this.f29557i0;
                        if (g2Var3 != null) {
                            g2Var3.D.D.requestFocus();
                            androidx.fragment.app.v f02 = f0();
                            Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
                            g2 g2Var4 = this.f29557i0;
                            if (g2Var4 != null) {
                                TextInputEditText view2 = g2Var4.D.D;
                                Intrinsics.checkNotNullExpressionValue(view2, "textPhone");
                                Intrinsics.checkNotNullParameter(f02, "<this>");
                                Intrinsics.checkNotNullParameter(view2, "view");
                                View currentFocus = f02.getCurrentFocus();
                                if (currentFocus != null && currentFocus.getWindowToken() != null) {
                                    Object systemService = f02.getSystemService("input_method");
                                    Intrinsics.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                                    if (!((InputMethodManager) systemService).showSoftInput(view2, 1)) {
                                        f02.getWindow().setSoftInputMode(4);
                                    }
                                }
                            } else {
                                Intrinsics.k("binding");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("binding");
                            throw null;
                        }
                    }
                    w wVar2 = this.f29556h0;
                    if (wVar2 != null) {
                        wVar2.E.j().r(vq.b.a()).v(new q(), ar.a.f6230e, ar.a.f6228c);
                        return;
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // j9.d
    public final boolean b() {
        return false;
    }

    @NotNull
    public final g9.h t0() {
        g9.h hVar = this.f29555f0;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.k("paymentHelper");
        throw null;
    }
}
