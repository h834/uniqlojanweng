package vn;

import ag.x;
import an.a0;
import an.i1;
import an.o1;
import an.r;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a1;
import androidx.fragment.app.h0;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ar.a;
import com.fastretailing.uqpay.screens.paycard.PaymentCardFragment;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.c0;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.sg.catalogue.R;
import g9.h;
import gl.j;
import gl.p;
import hr.s;
import i.q;
import ij.mm;
import il.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import n9.i;
import org.jetbrains.annotations.NotNull;
import q8.w;
import s9.z;

/* compiled from: MemberFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class b extends wn.a {
    public static final /* synthetic */ ts.h<Object>[] H0;
    public float A0;
    public ObjectAnimator B0;
    public int C0;
    public long D0;
    public boolean E0;

    @NotNull
    public AtomicReference G0;

    /* renamed from: s0, reason: collision with root package name */
    public PaymentCardFragment f33567s0;

    /* renamed from: t0, reason: collision with root package name */
    public a0 f33568t0;

    /* renamed from: u0, reason: collision with root package name */
    public i1 f33569u0;

    /* renamed from: v0, reason: collision with root package name */
    public r f33570v0;

    /* renamed from: w0, reason: collision with root package name */
    public g9.h f33571w0;

    /* renamed from: x0, reason: collision with root package name */
    public w f33572x0;

    /* renamed from: y0, reason: collision with root package name */
    public gl.j f33573y0;

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final an.i f33574z0 = an.j.a(this);

    @NotNull
    public final xq.a F0 = new xq.a();

    /* compiled from: MemberFragment.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33575a;

        static {
            int[] iArr = new int[gl.c.values().length];
            try {
                iArr[gl.c.PAYMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[gl.c.COUPON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[gl.c.STORE_LOCATOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[gl.c.IQ_CHAT_CONTACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[gl.c.FUN_CONTENTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[gl.c.QUESTIONNAIRE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[gl.c.IQ_CHAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[gl.c.PURCHASE_HISTORY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[gl.c.ORDER_HISTORY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[gl.c.ORDER_HISTORY_PLST.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[gl.c.INFORMATION_SETTING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[gl.c.UQ_WALLET_SETTING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[gl.c.APP_SETTING.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[gl.c.CONTACT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[gl.c.HOW_TO_USE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[gl.c.SHOPPING_GUIDE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[gl.c.FAQ.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[gl.c.OPINION_REQUEST.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[gl.c.TERMS_AND_CONDITIONS.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[gl.c.PRIVACY_POLICY.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[gl.c.SPECIFIED_COMMERCIAL_TRANSACTION.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[gl.c.PRIVACY_SETTINGS.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[gl.c.OSS_LICENSES.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[gl.c.VERSION.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[gl.c.TICKER.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[gl.c.PERSONALIZED_STORE_BANNER.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[gl.c.BANNER.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            f33575a = iArr;
        }
    }

    /* compiled from: MemberFragment.kt */
    /* renamed from: vn.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0484b<T> implements yq.k {

        /* renamed from: a, reason: collision with root package name */
        public static final C0484b<T> f33576a = new C0484b<>();

        @Override // yq.k
        public final boolean test(Object obj) {
            return ((Boolean) obj).booleanValue();
        }
    }

    /* compiled from: MemberFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            ((Boolean) obj).booleanValue();
            g9.h A0 = b.this.A0();
            A0.f14693a.f15694d = true;
            h.c cVar = A0.f14696d;
            if (cVar != null) {
                cVar.M();
            }
        }
    }

    /* compiled from: MemberFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d implements h.c {
        public d() {
        }

        @Override // g9.h.c
        public final void M() {
            gl.j jVar = b.this.f33573y0;
            if (jVar != null) {
                a.C0237a.a(jVar.f14887q, true, true, false, 4);
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }

        @Override // g9.h.c
        public final void N(boolean z10) {
            b bVar = b.this;
            if (z10) {
                bVar.w0().m(bVar, 101);
            } else {
                fn.a.T(bVar.w0(), "uniqloapp://email_verification_done", null, false, null, null, 494);
            }
        }

        @Override // g9.h.c
        public final void O() {
            wi.a b9 = lj.o.b(b.this);
            if (b9 != null) {
                b9.f34280n.d(b9.f34271d);
            }
        }
    }

    /* compiled from: MemberFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<gk.n, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            ts.h<Object>[] hVarArr = b.H0;
            b bVar = b.this;
            View view = bVar.z0().f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            gl.j jVar = bVar.f33573y0;
            if (jVar != null) {
                i1 i1Var = bVar.f33569u0;
                if (i1Var != null) {
                    lj.o.i(bVar, it, view, jVar, i1Var, 0, false, 48);
                    return Unit.f21786a;
                }
                Intrinsics.k("networkStateObserver");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: MemberFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<Throwable, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            b bVar = b.this;
            String string = bVar.x().getString(R.string.text_version, "7.25.700(57)");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            gl.j jVar = bVar.f33573y0;
            if (jVar != null) {
                jVar.G.s(string);
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: MemberFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<String, Unit> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String it = str;
            Intrinsics.checkNotNullParameter(it, "it");
            Object[] objArr = {a0.a.k("7.25.700(57) ", it)};
            b bVar = b.this;
            String string = bVar.x().getString(R.string.text_version, objArr);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            gl.j jVar = bVar.f33573y0;
            if (jVar != null) {
                jVar.G.s(string);
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: MemberFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<Boolean, Unit> {
        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            Boolean bool2 = bool;
            Intrinsics.c(bool2);
            boolean booleanValue = bool2.booleanValue();
            b bVar = b.this;
            if (booleanValue) {
                bVar.B0(bVar.A0);
                ObjectAnimator objectAnimator = bVar.B0;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
            } else {
                ts.h<Object>[] hVarArr = b.H0;
                bVar.A0 = bVar.f0().getWindow().getAttributes().screenBrightness;
                bVar.z0().J.setProgress(0);
                bVar.B0(1.0f);
                ObjectAnimator ofInt = ObjectAnimator.ofInt(bVar.z0().J, "progress", bVar.z0().J.getMax(), 0);
                ofInt.setDuration(10000L);
                ofInt.addListener(new vn.g(bVar));
                ofInt.start();
                bVar.B0 = ofInt;
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: MemberFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function1<gl.c, Unit> {
        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gl.c cVar) {
            FirebaseMessaging firebaseMessaging;
            Task<String> task;
            String str;
            Map<i.b, i.a> map;
            i.a aVar;
            gl.c cVar2 = cVar;
            b bVar = b.this;
            Intrinsics.c(cVar2);
            ts.h<Object>[] hVarArr = b.H0;
            bVar.getClass();
            String str2 = null;
            int i10 = -1;
            int i11 = 1;
            int i12 = 0;
            switch (a.f33575a[cVar2.ordinal()]) {
                case 1:
                    View view = bVar.z0().f15082e;
                    Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter("Payment", "text");
                    Snackbar i13 = Snackbar.i(view, "Payment", -1);
                    Intrinsics.checkNotNullExpressionValue(i13, "make(...)");
                    Intrinsics.checkNotNullParameter(i13, "<this>");
                    ((TextView) i13.f9442i.findViewById(R.id.snackbar_action)).setAllCaps(false);
                    i13.l();
                    break;
                case 2:
                    fn.a.i(bVar.w0(), null, null, 3);
                    break;
                case 3:
                    bVar.w0().M();
                    break;
                case 4:
                    fn.a w02 = bVar.w0();
                    a0 a0Var = bVar.f33568t0;
                    if (a0Var != null) {
                        w02.l(a0Var.q0() + "?pageInfo=membership&appType=native_app");
                        break;
                    } else {
                        Intrinsics.k("featureFlagsConfiguration");
                        throw null;
                    }
                case 5:
                    fn.a w03 = bVar.w0();
                    a0 a0Var2 = bVar.f33568t0;
                    if (a0Var2 != null) {
                        fn.a.S(w03, a0Var2.G(), bVar.y(R.string.text_fun_contents), null, null, null, 124);
                        break;
                    } else {
                        Intrinsics.k("featureFlagsConfiguration");
                        throw null;
                    }
                case 6:
                    fn.a w04 = bVar.w0();
                    fn.a.S(w04, w04.f14020e.r(), w04.f14016a.getString(R.string.text_store_srvice_questionaire), null, null, null, 124);
                    break;
                case 7:
                    boolean z10 = bVar.f0() instanceof HomeActivity;
                    fn.a w05 = bVar.w0();
                    fn.a.S(w05, a0.f.h(w05.f14020e.q0(), "?pageInfo=membership&appType=native_app&gender="), w05.f14016a.getString(R.string.text_iq_chat_inquiry_app), null, null, null, 124);
                    break;
                case 8:
                    bVar.w0().C();
                    break;
                case 9:
                case 10:
                    bVar.w0().r();
                    break;
                case 11:
                    bVar.w0().b(false, false);
                    break;
                case 12:
                    View view2 = bVar.z0().f15082e;
                    Intrinsics.checkNotNullExpressionValue(view2, "getRoot(...)");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter("UQ WALLET", "text");
                    Snackbar i14 = Snackbar.i(view2, "UQ WALLET", -1);
                    Intrinsics.checkNotNullExpressionValue(i14, "make(...)");
                    Intrinsics.checkNotNullParameter(i14, "<this>");
                    ((TextView) i14.f9442i.findViewById(R.id.snackbar_action)).setAllCaps(false);
                    i14.l();
                    break;
                case 13:
                    wi.a a10 = bVar.w0().a();
                    if (a10 != null) {
                        in.a.f17095o0.getClass();
                        a10.n(new in.a(), a10.f34271d);
                        break;
                    }
                    break;
                case 14:
                    View view3 = bVar.z0().f15082e;
                    Intrinsics.checkNotNullExpressionValue(view3, "getRoot(...)");
                    Intrinsics.checkNotNullParameter(view3, "view");
                    Intrinsics.checkNotNullParameter("Contact", "text");
                    Snackbar i15 = Snackbar.i(view3, "Contact", -1);
                    Intrinsics.checkNotNullExpressionValue(i15, "make(...)");
                    Intrinsics.checkNotNullParameter(i15, "<this>");
                    ((TextView) i15.f9442i.findViewById(R.id.snackbar_action)).setAllCaps(false);
                    i15.l();
                    break;
                case 15:
                    bVar.w0().q(1, true);
                    break;
                case 16:
                    fn.a w06 = bVar.w0();
                    fn.a.S(w06, w06.f14020e.q(), w06.f14016a.getString(R.string.text_shopping_guide), null, null, null, 124);
                    break;
                case 17:
                    fn.a w07 = bVar.w0();
                    fn.a.S(w07, w07.f14020e.i(), w07.f14016a.getString(R.string.text_faq), null, null, null, 124);
                    break;
                case 18:
                    View view4 = bVar.z0().f15082e;
                    Intrinsics.checkNotNullExpressionValue(view4, "getRoot(...)");
                    Intrinsics.checkNotNullParameter(view4, "view");
                    Intrinsics.checkNotNullParameter("OpinionRequest", "text");
                    Snackbar i16 = Snackbar.i(view4, "OpinionRequest", -1);
                    Intrinsics.checkNotNullExpressionValue(i16, "make(...)");
                    Intrinsics.checkNotNullParameter(i16, "<this>");
                    ((TextView) i16.f9442i.findViewById(R.id.snackbar_action)).setAllCaps(false);
                    i16.l();
                    break;
                case 19:
                    fn.a w08 = bVar.w0();
                    fn.a.S(w08, w08.f14020e.t(), w08.f14016a.getString(R.string.text_termsof_conditions), null, null, null, 124);
                    break;
                case 20:
                    bVar.w0().y();
                    break;
                case 21:
                    fn.a w09 = bVar.w0();
                    fn.a.S(w09, w09.f14020e.L0(), w09.f14016a.getString(R.string.text_displayed_based_on_act_of_specified_commecial_transaction), null, null, null, 124);
                    break;
                case 22:
                    fn.a w010 = bVar.w0();
                    fn.a.S(w010, w010.f14020e.m(), w010.f14016a.getString(R.string.text_privacy_settings), null, null, null, 124);
                    break;
                case 23:
                    fn.a w011 = bVar.w0();
                    fn.a.S(w011, "file:///android_asset/licenses.html", w011.f14016a.getString(R.string.text_app_oss_licenses), null, null, null, 124);
                    break;
                case 24:
                    long currentTimeMillis = System.currentTimeMillis();
                    if (bVar.C0 > 0 && currentTimeMillis - bVar.D0 > 3000) {
                        bVar.C0 = 0;
                        bVar.E0 = false;
                    }
                    int i17 = bVar.C0 + 1;
                    bVar.C0 = i17;
                    if (!bVar.E0 && i17 == 5) {
                        bVar.E0 = true;
                        if (bVar.f33573y0 != null) {
                            tr.c cVar3 = new tr.c();
                            Intrinsics.checkNotNullExpressionValue(cVar3, "create(...)");
                            c0 c0Var = FirebaseMessaging.f9928l;
                            synchronized (FirebaseMessaging.class) {
                                firebaseMessaging = FirebaseMessaging.getInstance(fe.f.d());
                            }
                            pf.a aVar2 = firebaseMessaging.f9932b;
                            if (aVar2 != null) {
                                task = aVar2.b();
                            } else {
                                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                                firebaseMessaging.f9937g.execute(new q(15, firebaseMessaging, taskCompletionSource));
                                task = taskCompletionSource.getTask();
                            }
                            task.addOnCompleteListener(new gl.i(cVar3, i12));
                            cr.g h = cVar3.h(new vn.c(bVar), vn.d.f33593a);
                            Intrinsics.checkNotNullExpressionValue(h, "subscribe(...)");
                            or.a.a(h, bVar.F0);
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    }
                    if (bVar.E0 && bVar.C0 == 10) {
                        bVar.C0 = 0;
                        bVar.E0 = false;
                        if (bVar.f33573y0 != null) {
                            tr.c cVar4 = new tr.c();
                            Intrinsics.checkNotNullExpressionValue(cVar4, "create(...)");
                            Object obj = com.google.firebase.installations.a.f9908m;
                            ((com.google.firebase.installations.a) fe.f.d().b(gg.c.class)).getId().addOnCompleteListener(new a1.c(cVar4, i11));
                            cr.g h10 = cVar4.h(new vn.e(bVar), vn.f.f33595a);
                            Intrinsics.checkNotNullExpressionValue(h10, "subscribe(...)");
                            or.a.a(h10, bVar.F0);
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    }
                    bVar.D0 = currentTimeMillis;
                    break;
                case 25:
                    gl.j jVar = bVar.f33573y0;
                    if (jVar != null) {
                        String str3 = jVar.J.f15070b;
                        if (str3 != null) {
                            if (str3.length() <= 0) {
                                i11 = 0;
                            }
                            if (i11 != 0) {
                                fn.a.S(bVar.w0(), str3, null, null, null, null, 126);
                                break;
                            }
                        }
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    break;
                case 26:
                    fn.a w012 = bVar.w0();
                    gl.j jVar2 = bVar.f33573y0;
                    if (jVar2 != null) {
                        w012.v(new vl.a(jVar2.N, jVar2.X, jVar2.W));
                        break;
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                case 27:
                    gl.j jVar3 = bVar.f33573y0;
                    if (jVar3 != null) {
                        i.b bVar2 = jVar3.P;
                        if (bVar2 != null) {
                            i10 = j.a.f14897b[bVar2.ordinal()];
                        }
                        if (i10 != 1) {
                            if (i10 != 2) {
                                str = "uniqlo_linkaged_banner";
                            } else {
                                str = "uniqlo_pay-registered_banner";
                            }
                        } else {
                            str = "uniqlo_no-linkage_banner";
                        }
                        hj.j.t(jVar3.f14889s, "membership", "uniqlo_pay_registration", str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                        gl.j jVar4 = bVar.f33573y0;
                        if (jVar4 != null) {
                            n9.i iVar = jVar4.O;
                            if (iVar != null && (map = iVar.f24331a) != null && (aVar = map.get(jVar4.P)) != null) {
                                str2 = aVar.f24332a;
                            }
                            String url = str2;
                            if (url != null) {
                                if (url.length() <= 0) {
                                    i11 = 0;
                                }
                                if (i11 != 0) {
                                    fn.a w013 = bVar.w0();
                                    Intrinsics.checkNotNullParameter(url, "url");
                                    fn.a.S(w013, url, null, null, null, null, 126);
                                    break;
                                }
                            }
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    break;
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: MemberFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j extends ms.j implements Function1<o1, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ vn.i f33584a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b f33585b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(vn.i iVar, b bVar) {
            super(1);
            this.f33584a = iVar;
            this.f33585b = bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            gl.j jVar = this.f33585b.f33573y0;
            if (jVar != null) {
                vn.i iVar = this.f33584a;
                iVar.getClass();
                List<gl.c> iconList = jVar.V;
                Intrinsics.checkNotNullParameter(iconList, "iconList");
                iVar.f33599a.q(iconList.indexOf(gl.c.COUPON));
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: MemberFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k extends ms.j implements Function1<Boolean, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ vn.i f33586a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b f33587b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(vn.i iVar, b bVar) {
            super(1);
            this.f33586a = iVar;
            this.f33587b = bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            gl.j jVar = this.f33587b.f33573y0;
            if (jVar != null) {
                vn.i iVar = this.f33586a;
                iVar.getClass();
                List<gl.c> iconList = jVar.V;
                Intrinsics.checkNotNullParameter(iconList, "iconList");
                iVar.f33599a.q(iconList.indexOf(gl.c.COUPON));
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: MemberFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l<T> implements yq.k {
        public l() {
        }

        @Override // yq.k
        public final boolean test(Object obj) {
            if (b.this.w().z("tag_pay_completion") == null) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: MemberFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m extends ms.j implements Function1<String, Unit> {
        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            b bVar = b.this;
            bVar.A0().d("UqpayCompletePurchase");
            PaymentCardFragment paymentCardFragment = bVar.f33567s0;
            if (paymentCardFragment != null) {
                s9.k kVar = paymentCardFragment.f8290i0;
                if (kVar != null) {
                    kVar.H(true);
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
            int i10 = z.f30635z0;
            Intrinsics.c(str2);
            z a10 = z.a.a(str2);
            h0 w10 = bVar.w();
            Intrinsics.checkNotNullExpressionValue(w10, "getParentFragmentManager(...)");
            a10.z0(w10, "tag_pay_completion");
            return Unit.f21786a;
        }
    }

    /* compiled from: MemberFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n<T> implements yq.k {

        /* renamed from: a, reason: collision with root package name */
        public static final n<T> f33590a = new n<>();

        @Override // yq.k
        public final boolean test(Object obj) {
            return ((Boolean) obj).booleanValue();
        }
    }

    /* compiled from: MemberFragment.kt */
    /* loaded from: classes2.dex */
    public static final class o extends ms.j implements Function1<Boolean, Unit> {
        public o() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            h0 h0Var;
            a1 a1Var;
            Boolean it = bool;
            Intrinsics.checkNotNullParameter(it, "it");
            b fragment = b.this;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Bundle bundle = new Bundle();
            Object obj = null;
            if (fragment == null || (h0Var = fragment.t()) == null) {
                h0Var = null;
            }
            if (h0Var != null) {
                if (fragment != null) {
                    a1Var = fragment.A();
                } else {
                    a1Var = null;
                }
                if (a1Var != null) {
                    bundle.putInt("title", R.string.text_uqpay_model_change_old_title);
                    bundle.putInt("message", R.string.text_uqpay_change_account_true_description);
                    h0Var.c0("positive_listener", a1Var, new a1.d(obj, 7));
                    bundle.putInt("positive_label", R.string.text_ok);
                    e9.a aVar = new e9.a();
                    aVar.k0(bundle);
                    aVar.z0(fragment.t(), "");
                    return Unit.f21786a;
                }
                throw new IllegalStateException("Required value was null.");
            }
            throw new IllegalStateException("Required value was null.");
        }
    }

    static {
        ms.l lVar = new ms.l(b.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentMemberBinding;");
        ms.z.f23717a.getClass();
        H0 = new ts.h[]{lVar};
    }

    public b() {
        xq.d empty = xq.b.empty();
        Intrinsics.checkNotNullExpressionValue(empty, "empty(...)");
        this.G0 = empty;
    }

    @NotNull
    public final g9.h A0() {
        g9.h hVar = this.f33571w0;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.k("paymentHelper");
        throw null;
    }

    public final void B0(float f10) {
        v s10 = s();
        if (s10 != null) {
            WindowManager.LayoutParams attributes = s10.getWindow().getAttributes();
            attributes.screenBrightness = f10;
            s10.getWindow().setAttributes(attributes);
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [xq.b, java.util.concurrent.atomic.AtomicReference] */
    @Override // androidx.fragment.app.Fragment
    public final void I(int i10, int i11, Intent intent) {
        super.I(i10, i11, intent);
        vt.a.f33658a.a(x.f("onActivityResult : ", i10), new Object[0]);
        if (i11 == -1 && i10 == 101) {
            A0().a();
            this.G0.dispose();
            tr.a<Boolean> aVar = A0().f14693a.f15708s;
            if (aVar != null) {
                hr.a0 a0Var = new hr.a0(aVar);
                Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
                Object v4 = new s(a0Var.r(vq.b.a()), C0484b.f33576a).v(new c(), ar.a.f6230e, ar.a.f6228c);
                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                this.G0 = (AtomicReference) v4;
                return;
            }
            Intrinsics.k("loginSubject");
            throw null;
        }
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        gl.j jVar = (gl.j) new r0(this, x0()).a(gl.j.class);
        this.f33573y0 = jVar;
        if (jVar != null) {
            gl.d dVar = jVar.f14886p;
            hr.h0 r10 = dVar.p().x(jVar.f14893x).r(jVar.f14892w);
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            cr.k h10 = or.c.h(r10, null, null, new gl.k(jVar), 3);
            xq.a aVar = jVar.f29715i;
            or.a.a(h10, aVar);
            or.a.a(or.c.h(dVar.L4(), null, null, new gl.l(jVar), 3), aVar);
            a0 a0Var = jVar.f14894y;
            if (a0Var.b1()) {
                or.a.a(or.c.h(dVar.S(), null, null, new gl.n(jVar), 3), aVar);
            }
            il.a aVar2 = jVar.f14887q;
            wq.j<tj.a> j10 = aVar2.j();
            a.i iVar = ar.a.f6229d;
            a.m mVar = ar.a.f6230e;
            a.h hVar = ar.a.f6228c;
            xq.b v4 = j10.v(iVar, mVar, hVar);
            Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
            or.a.a(v4, aVar);
            if (a0Var.W0()) {
                or.a.a(or.c.h(dVar.t0(), gl.o.f14904a, null, new p(jVar), 2), aVar);
            }
            xq.b v10 = aVar2.c().v(new gl.q(jVar), mVar, hVar);
            Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
            or.a.a(v10, aVar);
            xq.b v11 = jVar.f14888r.W3().v(new gl.r(jVar), mVar, hVar);
            Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
            or.a.a(v11, aVar);
            boolean F = a0Var.F();
            um.a aVar3 = jVar.f14891v;
            if (F) {
                wq.j<T> source1 = aVar2.K().l();
                Intrinsics.checkNotNullExpressionValue(source1, "toObservable(...)");
                hr.g source2 = aVar3.X2().t(aVar3.P());
                Intrinsics.checkNotNullExpressionValue(source2, "startWithItem(...)");
                Intrinsics.checkNotNullParameter(source1, "source1");
                Intrinsics.checkNotNullParameter(source2, "source2");
                wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
                Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
                xq.b v12 = f10.v(new gl.s(jVar), mVar, hVar);
                Intrinsics.checkNotNullExpressionValue(v12, "subscribe(...)");
                or.a.a(v12, aVar);
            }
            if (a0Var.b1()) {
                dVar.T0();
            }
            if (a0Var.W0()) {
                dVar.N4();
            }
            a.C0237a.a(aVar2, false, false, false, 7);
            if (a0Var.F()) {
                aVar3.A2(false);
                return;
            }
            return;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        hr.l a10;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = mm.T;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        mm mmVar = (mm) h1.v.Y(inflater, R.layout.fragment_member, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(mmVar, "inflate(...)");
        this.f33574z0.b(this, H0[0], mmVar);
        mm z02 = z0();
        gl.j jVar = this.f33573y0;
        if (jVar != null) {
            z02.s0(jVar);
            mm z03 = z0();
            a0 a0Var = this.f33568t0;
            if (a0Var != null) {
                z03.p0(Boolean.valueOf(a0Var.e1()));
                z0().r0(gl.c.VERSION);
                z0().q0(gl.c.OSS_LICENSES);
                lj.o.f(this).setSupportActionBar(z0().D);
                r rVar = this.f33570v0;
                if (rVar != null) {
                    cr.k a11 = rVar.a();
                    xq.a aVar = this.F0;
                    or.a.a(a11, aVar);
                    a0 a0Var2 = this.f33568t0;
                    if (a0Var2 != null) {
                        if (a0Var2.e1()) {
                            h0 t7 = t();
                            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
                            t7.getClass();
                            androidx.fragment.app.a aVar2 = new androidx.fragment.app.a(t7);
                            Intrinsics.checkNotNullExpressionValue(aVar2, "beginTransaction(...)");
                            g9.h A0 = A0();
                            d memberCallback = new d();
                            Intrinsics.checkNotNullParameter(memberCallback, "memberCallback");
                            A0.f14696d = memberCallback;
                            PaymentCardFragment paymentCardFragment = new PaymentCardFragment();
                            this.f33567s0 = paymentCardFragment;
                            aVar2.e(R.id.card_view, paymentCardFragment, null);
                            Intrinsics.checkNotNullExpressionValue(aVar2, "replace(...)");
                            aVar2.g();
                        } else {
                            this.A0 = f0().getWindow().getAttributes().screenBrightness;
                            gl.j jVar2 = this.f33573y0;
                            if (jVar2 != null) {
                                hr.h0 r10 = jVar2.E.x(sr.a.f31337c).r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                or.a.a(or.c.h(r10, null, null, new h(), 3), aVar);
                            } else {
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                        }
                        gl.j jVar3 = this.f33573y0;
                        if (jVar3 != null) {
                            r rVar2 = this.f33570v0;
                            if (rVar2 != null) {
                                a10 = an.p.a(jVar3.f14895z, rVar2, an.s.f1595a);
                                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                or.a.a(or.c.h(a0.a.g(a10.y(400L, timeUnit).i(x().getInteger(R.integer.delay_ripple), timeUnit), "observeOn(...)"), null, null, new i(), 3), aVar);
                                gp.e eVar = new gp.e();
                                RecyclerView recyclerView = z0().H;
                                Intrinsics.checkNotNullExpressionValue(recyclerView, "memberItem");
                                gl.j viewModel = this.f33573y0;
                                if (viewModel != null) {
                                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                    Resources resources = recyclerView.getResources();
                                    recyclerView.setAdapter(eVar);
                                    recyclerView.getContext();
                                    GridLayoutManager gridLayoutManager = new GridLayoutManager(resources.getInteger(R.integer.member_item_list_column_num));
                                    recyclerView.setLayoutManager(gridLayoutManager);
                                    gridLayoutManager.S = eVar.f14959i;
                                    List<gl.c> list = viewModel.U;
                                    ArrayList arrayList = new ArrayList(zr.q.i(list));
                                    Iterator<T> it = list.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(new vn.a((gl.c) it.next(), viewModel));
                                    }
                                    eVar.E(arrayList);
                                    vn.i iVar = new vn.i();
                                    RecyclerView recyclerView2 = z0().G;
                                    Intrinsics.checkNotNullExpressionValue(recyclerView2, "memberIcons");
                                    gl.j viewModel2 = this.f33573y0;
                                    if (viewModel2 != null) {
                                        Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                                        Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
                                        gp.e<gp.h> eVar2 = iVar.f33599a;
                                        recyclerView2.setAdapter(eVar2);
                                        recyclerView2.getContext();
                                        recyclerView2.setLayoutManager(new GridLayoutManager(recyclerView2.getResources().getInteger(R.integer.member_icon_item_list_column_num)));
                                        List<gl.c> list2 = viewModel2.V;
                                        ArrayList arrayList2 = new ArrayList(zr.q.i(list2));
                                        Iterator<T> it2 = list2.iterator();
                                        while (it2.hasNext()) {
                                            arrayList2.add(new vn.h((gl.c) it2.next(), viewModel2));
                                        }
                                        eVar2.E(arrayList2);
                                        gl.j jVar4 = this.f33573y0;
                                        if (jVar4 != null) {
                                            hr.h0 r11 = jVar4.B.r(vq.b.a());
                                            Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                            or.a.a(or.c.h(r11, null, null, new j(iVar, this), 3), aVar);
                                            gl.j jVar5 = this.f33573y0;
                                            if (jVar5 != null) {
                                                hr.h0 r12 = jVar5.C.r(vq.b.a());
                                                Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                                or.a.a(or.c.h(r12, null, null, new k(iVar, this), 3), aVar);
                                                gl.j jVar6 = this.f33573y0;
                                                if (jVar6 != null) {
                                                    l lVar = new l();
                                                    tr.b<String> bVar = jVar6.A;
                                                    bVar.getClass();
                                                    hr.h0 r13 = new s(bVar, lVar).r(vq.b.a());
                                                    Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                                    or.a.a(or.c.h(r13, null, null, new m(), 3), aVar);
                                                    gl.j jVar7 = this.f33573y0;
                                                    if (jVar7 != null) {
                                                        wq.j<Boolean> m4 = jVar7.f14887q.m();
                                                        yq.k kVar = n.f33590a;
                                                        m4.getClass();
                                                        hr.h0 r14 = new s(m4, kVar).r(vq.b.a());
                                                        Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                                                        or.a.a(or.c.h(r14, null, null, new o(), 3), aVar);
                                                        gl.j jVar8 = this.f33573y0;
                                                        if (jVar8 != null) {
                                                            or.a.a(or.c.h(a0.a.h(jVar8.s(), "observeOn(...)"), null, null, new e(), 3), aVar);
                                                            if (this.f33573y0 != null) {
                                                                tr.c cVar = new tr.c();
                                                                Intrinsics.checkNotNullExpressionValue(cVar, "create(...)");
                                                                Object obj = com.google.firebase.installations.a.f9908m;
                                                                ((com.google.firebase.installations.a) fe.f.d().b(gg.c.class)).getId().addOnCompleteListener(new a1.c(cVar, 1));
                                                                ir.p g4 = cVar.g(vq.b.a());
                                                                Intrinsics.checkNotNullExpressionValue(g4, "observeOn(...)");
                                                                or.a.a(or.c.d(g4, new f(), new g()), aVar);
                                                                gl.j jVar9 = this.f33573y0;
                                                                if (jVar9 != null) {
                                                                    jVar9.f14886p.J2();
                                                                    return z0().f15082e;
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
                            Intrinsics.k("doubleClickPreventer");
                            throw null;
                        }
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    Intrinsics.k("featureFlagsConfiguration");
                    throw null;
                }
                Intrinsics.k("doubleClickPreventer");
                throw null;
            }
            Intrinsics.k("featureFlagsConfiguration");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [xq.b, java.util.concurrent.atomic.AtomicReference] */
    @Override // wn.a, androidx.fragment.app.Fragment
    public final void O() {
        this.F0.d();
        this.G0.dispose();
        super.O();
    }

    @Override // androidx.fragment.app.Fragment
    public final void R(boolean z10) {
        if (!z10) {
            lj.o.f(this).setSupportActionBar(z0().D);
        }
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void V() {
        super.V();
        gl.j jVar = this.f33573y0;
        if (jVar != null) {
            jVar.x();
            gl.j jVar2 = this.f33573y0;
            if (jVar2 != null) {
                if (jVar2.f14894y.F()) {
                    jVar2.f14891v.A2(false);
                    return;
                }
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullExpressionValue(g0(), "requireContext(...)");
        int d5 = (int) (lj.i.d(r5) * 0.8d);
        z0().o0(Integer.valueOf(d5));
        z0().n0(Integer.valueOf((int) (d5 * 0.2d)));
    }

    @Override // wn.a
    @NotNull
    public final String v0() {
        return "Membership";
    }

    @Override // wn.a
    public final void y0() {
        hj.j.t(u0(), "header_menu", "click_cart", "membership", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }

    public final mm z0() {
        return (mm) this.f33574z0.a(this, H0[0]);
    }
}
