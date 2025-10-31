package com.fastretailing.uqpay.screens.paycard;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a1;
import androidx.fragment.app.h0;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import ar.a;
import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.uqpay.screens.cardlist.CardListActivity;
import com.fastretailing.uqpay.screens.onboarding.OnboardingActivity;
import com.uniqlo.sg.catalogue.R;
import g9.h;
import h9.s0;
import hr.g0;
import hr.k0;
import hr.v0;
import i9.e2;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import jj.gz;
import k9.x;
import k9.y;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s9.a0;
import s9.b0;
import s9.c0;
import s9.d0;
import s9.e0;
import s9.f0;
import s9.t;
import s9.u;
import s9.w;
import vt.a;
import xr.f;

/* compiled from: PaymentCardFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class PaymentCardFragment extends g9.a implements j9.c {

    /* renamed from: q0, reason: collision with root package name */
    public static final /* synthetic */ int f8288q0 = 0;
    public g9.h g0;

    /* renamed from: h0, reason: collision with root package name */
    public r0.b f8289h0;

    /* renamed from: i0, reason: collision with root package name */
    public s9.k f8290i0;

    /* renamed from: j0, reason: collision with root package name */
    public e2 f8291j0;

    /* renamed from: n0, reason: collision with root package name */
    public float f8295n0;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f8297p0;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final xq.a f8292k0 = new xq.a();

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final xq.a f8293l0 = new xq.a();

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public final xq.a f8294m0 = new xq.a();

    /* renamed from: o0, reason: collision with root package name */
    @NotNull
    public s9.a f8296o0 = s9.a.MODE_LOADING;

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8298a;

        static {
            int[] iArr = new int[s9.a.values().length];
            try {
                iArr[s9.a.MODE_LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s9.a.MODE_PAYMENT_NOT_SET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s9.a.MODE_PAYMENT_FEATURE_DISABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[s9.a.MODE_PAY_UNREGISTERED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[s9.a.MODE_PAY_UNREGISTERED_MAINTENANCE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[s9.a.MODE_MAINTENANCE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[s9.a.MODE_QR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[s9.a.MODE_PAYMENT_CARD_EXPIRED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[s9.a.MODE_PAYMENT_ERROR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[s9.a.MODE_PAYMENT_NETWORK_ERROR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[s9.a.MODE_PAYMENT_REGISTRATION_BLOCKED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[s9.a.MODE_SYSTEM_ERROR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            f8298a = iArr;
        }
    }

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public static final class b<T> implements yq.e {
        public b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            boolean booleanValue = ((Boolean) obj).booleanValue();
            a.C0488a c0488a = vt.a.f33658a;
            StringBuilder sb2 = new StringBuilder("qrCodeUnlockedStream : ");
            sb2.append(booleanValue);
            sb2.append(", blurEffectState : ");
            PaymentCardFragment paymentCardFragment = PaymentCardFragment.this;
            s9.k kVar = paymentCardFragment.f8290i0;
            if (kVar != null) {
                sb2.append(kVar.N.f15069b);
                c0488a.a(sb2.toString(), new Object[0]);
                if (!booleanValue) {
                    s9.k kVar2 = paymentCardFragment.f8290i0;
                    if (kVar2 != null) {
                        if (kVar2.M.f15069b) {
                            e2 e2Var = paymentCardFragment.f8291j0;
                            if (e2Var != null) {
                                ConstraintLayout cardPayContainer = e2Var.I.F;
                                Intrinsics.checkNotNullExpressionValue(cardPayContainer, "cardPayContainer");
                                s9.k kVar3 = paymentCardFragment.f8290i0;
                                if (kVar3 != null) {
                                    h1.n nVar = kVar3.N;
                                    if (!nVar.f15069b) {
                                        nVar.s(true);
                                        Context u = paymentCardFragment.u();
                                        int i10 = xr.f.f36381a;
                                        f.a aVar = new f.a(u);
                                        aVar.f36385d = true;
                                        int argb = Color.argb(204, 255, 255, 255);
                                        xr.b bVar = aVar.f36384c;
                                        bVar.f36370e = argb;
                                        bVar.f36368c = 1;
                                        bVar.f36369d = 10;
                                        bVar.f36366a = cardPayContainer.getMeasuredWidth();
                                        bVar.f36367b = cardPayContainer.getMeasuredHeight();
                                        if (aVar.f36385d) {
                                            xr.d.f36374e.execute(new xr.c(new xr.d(cardPayContainer, bVar, new xr.e(aVar, cardPayContainer))));
                                            return;
                                        }
                                        Resources resources = u.getResources();
                                        cardPayContainer.setDrawingCacheEnabled(true);
                                        cardPayContainer.destroyDrawingCache();
                                        cardPayContainer.setDrawingCacheQuality(524288);
                                        Bitmap drawingCache = cardPayContainer.getDrawingCache();
                                        Bitmap a10 = xr.a.a(cardPayContainer.getContext(), drawingCache, bVar);
                                        drawingCache.recycle();
                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, a10);
                                        View view = aVar.f36382a;
                                        view.setBackground(bitmapDrawable);
                                        cardPayContainer.addView(view);
                                        return;
                                    }
                                    return;
                                }
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                            Intrinsics.k("binding");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
                e2 e2Var2 = paymentCardFragment.f8291j0;
                if (e2Var2 != null) {
                    ConstraintLayout cardPayContainer2 = e2Var2.I.F;
                    Intrinsics.checkNotNullExpressionValue(cardPayContainer2, "cardPayContainer");
                    s9.k kVar4 = paymentCardFragment.f8290i0;
                    if (kVar4 != null) {
                        h1.n nVar2 = kVar4.N;
                        if (nVar2.f15069b) {
                            nVar2.s(false);
                            int i11 = xr.f.f36381a;
                            View findViewWithTag = cardPayContainer2.findViewWithTag("f");
                            if (findViewWithTag != null) {
                                cardPayContainer2.removeView(findViewWithTag);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            PaymentCardFragment paymentCardFragment = PaymentCardFragment.this;
            s9.k kVar = paymentCardFragment.f8290i0;
            if (kVar != null) {
                if (!kVar.Z) {
                    kVar.Z = true;
                    paymentCardFragment.u0().d("UqpayExpiredDevice");
                    d0 d0Var = new d0();
                    h0 t7 = paymentCardFragment.t();
                    Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
                    d0Var.z0(t7, "");
                    return;
                }
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public static final class d<T> implements yq.e {
        public d() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            a0 a0Var = new a0();
            h0 t7 = PaymentCardFragment.this.t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            a0Var.z0(t7, "");
        }
    }

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public static final class e<T> implements yq.e {
        public e() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            int i10 = PaymentCardFragment.f8288q0;
            PaymentCardFragment paymentCardFragment = PaymentCardFragment.this;
            paymentCardFragment.getClass();
            int i11 = OnboardingActivity.f8285c;
            Context context = paymentCardFragment.g0();
            Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) OnboardingActivity.class);
            intent.putExtra("isOnboardingPage", true);
            paymentCardFragment.q0(intent);
        }
    }

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public static final class f<T> implements yq.e {
        public f() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            int i10 = PaymentCardFragment.f8288q0;
            PaymentCardFragment paymentCardFragment = PaymentCardFragment.this;
            paymentCardFragment.getClass();
            int i11 = OnboardingActivity.f8285c;
            Context context = paymentCardFragment.g0();
            Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) OnboardingActivity.class);
            intent.putExtra("isLandingPage", true);
            paymentCardFragment.q0(intent);
        }
    }

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public static final class g extends ms.j implements Function0<Unit> {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            PaymentCardFragment paymentCardFragment = PaymentCardFragment.this;
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(paymentCardFragment.w());
            aVar.e(paymentCardFragment.E, new PaymentCardFragment(), null);
            aVar.h();
            return Unit.f21786a;
        }
    }

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public static final class h<T> implements yq.e {
        public h() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            x image = (x) obj;
            int i10 = s9.c.f30579z0;
            Intrinsics.c(image);
            Intrinsics.checkNotNullParameter(image, "image");
            s9.c cVar = new s9.c();
            Bundle bundle = new Bundle();
            bundle.putString("image", image.a());
            cVar.k0(bundle);
            h0 w10 = PaymentCardFragment.this.w();
            Intrinsics.checkNotNullExpressionValue(w10, "getParentFragmentManager(...)");
            cVar.z0(w10, "coupon_dialog");
        }
    }

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public static final class i<T> implements yq.e {
        public i() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            PaymentCardFragment paymentCardFragment = PaymentCardFragment.this;
            s9.k kVar = paymentCardFragment.f8290i0;
            if (kVar != null) {
                if (!kVar.Y) {
                    kVar.Y = true;
                    e0 e0Var = new e0();
                    h0 w10 = paymentCardFragment.w();
                    Intrinsics.checkNotNullExpressionValue(w10, "getParentFragmentManager(...)");
                    l9.e.a(e0Var, w10, "");
                    return;
                }
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public static final class j extends ms.j implements Function1<y9.g, Unit> {
        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            f0 f0Var = new f0();
            h0 t7 = PaymentCardFragment.this.t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            f0Var.z0(t7, "");
            return Unit.f21786a;
        }
    }

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public static final class k extends ms.j implements Function1<y9.b, Unit> {
        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.b bVar) {
            y9.b it = bVar;
            Intrinsics.checkNotNullParameter(it, "it");
            PaymentCardFragment paymentCardFragment = PaymentCardFragment.this;
            e2 e2Var = paymentCardFragment.f8291j0;
            if (e2Var != null) {
                y9.c.d(paymentCardFragment, it, e2Var.f15082e);
                PaymentCardFragment.t0(paymentCardFragment, s9.a.MODE_PAYMENT_ERROR, null);
                return Unit.f21786a;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public static final class l extends ms.j implements Function1<y9.g, Unit> {

        /* compiled from: PaymentCardFragment.kt */
        /* loaded from: classes.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f8310a;

            static {
                int[] iArr = new int[s9.a.values().length];
                try {
                    iArr[s9.a.MODE_PAYMENT_NOT_SET.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[s9.a.MODE_PAY_UNREGISTERED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[s9.a.MODE_LOADING.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[s9.a.MODE_PAY_UNREGISTERED_MAINTENANCE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[s9.a.MODE_MAINTENANCE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[s9.a.MODE_PAYMENT_ERROR.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[s9.a.MODE_PAYMENT_REGISTRATION_BLOCKED.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f8310a = iArr;
            }
        }

        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            int i10;
            PaymentCardFragment paymentCardFragment = PaymentCardFragment.this;
            s9.k kVar = paymentCardFragment.f8290i0;
            if (kVar != null) {
                s9.a aVar = kVar.f30605b0.f15070b;
                if (aVar == null) {
                    i10 = -1;
                } else {
                    i10 = a.f8310a[aVar.ordinal()];
                }
                switch (i10) {
                    case 1:
                        paymentCardFragment.f0().startActivity(new Intent(paymentCardFragment.u(), (Class<?>) CardListActivity.class));
                        break;
                    case 2:
                        g9.h u02 = paymentCardFragment.u0();
                        Intrinsics.checkNotNullParameter("Click_Registaration", "action");
                        Intrinsics.checkNotNullParameter("BelowQRCode", "label");
                        h.a aVar2 = u02.f14694b;
                        if (aVar2 != null) {
                            aVar2.f("UniqloPay", "Click_Registaration", "BelowQRCode");
                        }
                        h.a aVar3 = paymentCardFragment.u0().f14694b;
                        if (aVar3 != null) {
                            aVar3.a("membership", "uniqlo_pay_registration", "uniqlo_pay_button");
                        }
                        s9.k kVar2 = paymentCardFragment.f8290i0;
                        if (kVar2 != null) {
                            g9.h hVar = kVar2.f30607q;
                            h.a aVar4 = hVar.f14694b;
                            if (aVar4 != null) {
                                aVar4.a("membership", "uniqlo_pay_registration", "uniqlo_pay_button");
                            }
                            kVar2.f30606p.f15695e = false;
                            h9.q qVar = hVar.f14693a;
                            qVar.J.c(Boolean.valueOf(qVar.f15695e));
                            break;
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    case 3:
                        break;
                    case 4:
                    case 5:
                        paymentCardFragment.u0().d("UqpayMaintenance");
                        b0 b0Var = new b0();
                        h0 t7 = paymentCardFragment.t();
                        Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
                        b0Var.z0(t7, "");
                        break;
                    case 6:
                    case 7:
                        paymentCardFragment.u0().d("UqpayRestricted");
                        f0 f0Var = new f0();
                        h0 t10 = paymentCardFragment.t();
                        Intrinsics.checkNotNullExpressionValue(t10, "getChildFragmentManager(...)");
                        f0Var.z0(t10, "");
                        break;
                    default:
                        paymentCardFragment.f0().startActivity(new Intent(paymentCardFragment.u(), (Class<?>) CardListActivity.class));
                        break;
                }
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public static final class m extends ms.j implements Function1<y9.g, Unit> {
        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            PaymentCardFragment paymentCardFragment = PaymentCardFragment.this;
            v f02 = paymentCardFragment.f0();
            int i10 = OnboardingActivity.f8285c;
            Context context = paymentCardFragment.g0();
            Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) OnboardingActivity.class);
            intent.putExtra("isSmsAuthPage", true);
            f02.startActivity(intent);
            return Unit.f21786a;
        }
    }

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public static final class n extends ms.j implements Function1<y9.g, Unit> {
        public n() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            PaymentCardFragment paymentCardFragment = PaymentCardFragment.this;
            paymentCardFragment.u0().c("UqpayChangeDevice");
            c0 c0Var = new c0(0);
            h0 t7 = paymentCardFragment.t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            c0Var.z0(t7, "");
            return Unit.f21786a;
        }
    }

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public static final class o extends ms.j implements Function1<Boolean, Unit> {
        public o() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            Boolean bool2 = bool;
            PaymentCardFragment paymentCardFragment = PaymentCardFragment.this;
            g9.h u02 = paymentCardFragment.u0();
            Intrinsics.checkNotNullParameter("BrightnessButton", "label");
            h.a aVar = u02.f14694b;
            if (aVar != null) {
                aVar.f("Membership", "Click", "BrightnessButton");
            }
            h.a aVar2 = u02.f14694b;
            if (aVar2 != null) {
                aVar2.a("membership", "click_menu", "brightness_button");
            }
            s9.k kVar = paymentCardFragment.f8290i0;
            if (kVar != null) {
                kVar.G.s(!bool2.booleanValue());
                boolean booleanValue = bool2.booleanValue();
                xq.a aVar3 = paymentCardFragment.f8293l0;
                if (booleanValue) {
                    paymentCardFragment.f8295n0 = paymentCardFragment.f0().getWindow().getAttributes().screenBrightness;
                    v f02 = paymentCardFragment.f0();
                    WindowManager.LayoutParams attributes = f02.getWindow().getAttributes();
                    attributes.screenBrightness = 1.0f;
                    f02.getWindow().setAttributes(attributes);
                    e2 e2Var = paymentCardFragment.f8291j0;
                    if (e2Var != null) {
                        e2Var.D.setVisibility(0);
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        kr.b bVar = sr.a.f31336b;
                        Objects.requireNonNull(timeUnit, "unit is null");
                        Objects.requireNonNull(bVar, "scheduler is null");
                        hr.h0 r10 = new v0(new hr.d0(Math.max(0L, 0L), Math.max(0L, 125L), timeUnit, bVar), qo.b0.f28638b).r(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                        or.a.a(or.c.h(r10, null, null, new s9.i(paymentCardFragment), 3), aVar3);
                    } else {
                        Intrinsics.k("binding");
                        throw null;
                    }
                } else {
                    float f10 = paymentCardFragment.f8295n0;
                    v f03 = paymentCardFragment.f0();
                    WindowManager.LayoutParams attributes2 = f03.getWindow().getAttributes();
                    attributes2.screenBrightness = f10;
                    f03.getWindow().setAttributes(attributes2);
                    paymentCardFragment.v0();
                    aVar3.d();
                }
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public static final class p extends ms.j implements Function1<Pair<? extends s9.a, ? extends Integer>, Unit> {
        public p() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends s9.a, ? extends Integer> pair) {
            Pair<? extends s9.a, ? extends Integer> viewMode = pair;
            Intrinsics.checkNotNullParameter(viewMode, "viewMode");
            vt.a.f33658a.a("[PayCardFragment] cardViewUpdateStream mode = " + viewMode, new Object[0]);
            PaymentCardFragment.t0(PaymentCardFragment.this, (s9.a) viewMode.f21784a, (Integer) viewMode.f21785b);
            return Unit.f21786a;
        }
    }

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public static final class q extends ms.j implements Function1<yr.l<? extends Boolean, ? extends String, ? extends n9.c>, Unit> {

        /* compiled from: PaymentCardFragment.kt */
        /* loaded from: classes.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f8316a;

            static {
                int[] iArr = new int[n9.c.values().length];
                try {
                    iArr[n9.c.CREDIT_CARD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[n9.c.BANK_ACCOUNT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[n9.c.D_PAY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f8316a = iArr;
            }
        }

        public q() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(yr.l<? extends Boolean, ? extends String, ? extends n9.c> lVar) {
            h.a aVar;
            yr.l<? extends Boolean, ? extends String, ? extends n9.c> it = lVar;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.a("[PayCardFragment] registeredPaymentCard, registered id = " + it, new Object[0]);
            PaymentCardFragment fragment = PaymentCardFragment.this;
            s9.k kVar = fragment.f8290i0;
            h0 h0Var = null;
            if (kVar != null) {
                kVar.z();
                fragment.u0().d("UqpaySuccessAddpayment");
                int i10 = a.f8316a[((n9.c) it.f37749c).ordinal()];
                int i11 = 2;
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3 && (aVar = fragment.u0().f14694b) != null) {
                            aVar.a("uniqlo_pay", "uniqlo_pay_registration", "dpayaccount_registration_completed");
                        }
                    } else {
                        h.a aVar2 = fragment.u0().f14694b;
                        if (aVar2 != null) {
                            aVar2.a("uniqlo_pay", "uniqlo_pay_registration", "bankaccount_registration_completed");
                        }
                    }
                } else {
                    h.a aVar3 = fragment.u0().f14694b;
                    if (aVar3 != null) {
                        aVar3.a("uniqlo_pay", "uniqlo_pay_registration", "creditcard_registration_completed");
                    }
                }
                boolean booleanValue = ((Boolean) it.f37747a).booleanValue();
                int i12 = 7;
                B b9 = it.f37748b;
                if (booleanValue) {
                    String str = (String) b9;
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    Bundle bundle = new Bundle();
                    h0 t7 = fragment.t();
                    if (t7 != null) {
                        h0Var = t7;
                    }
                    if (h0Var != null) {
                        a1 A = fragment.A();
                        bundle.putInt("title", R.string.text_uqpay_regist_payment_complete_title);
                        bundle.putInt("message", R.string.text_uqpay_regist_payment_complete_description_02);
                        h0Var.c0("positive_listener", A, new a1.d(new s9.e(fragment, str), i12));
                        bundle.putInt("positive_label", R.string.text_yes);
                        h0Var.c0("negative_listener", A, new a1.g(new s9.f(fragment, str), 5));
                        bundle.putInt("negative_label", R.string.text_no);
                        e9.a aVar4 = new e9.a();
                        aVar4.k0(bundle);
                        h0 t10 = fragment.t();
                        Intrinsics.checkNotNullExpressionValue(t10, "getChildFragmentManager(...)");
                        l9.e.a(aVar4, t10, "");
                    } else {
                        throw new IllegalStateException("Required value was null.");
                    }
                } else {
                    String str2 = (String) b9;
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    Bundle bundle2 = new Bundle();
                    h0 t11 = fragment.t();
                    if (t11 != null) {
                        h0Var = t11;
                    }
                    if (h0Var != null) {
                        a1 A2 = fragment.A();
                        bundle2.putInt("title", R.string.text_uqpay_regist_payment_complete_title);
                        bundle2.putInt("message", R.string.text_uqpay_regist_payment_complete_description_01);
                        h0Var.c0("positive_listener", A2, new a1.d(new s9.g(fragment, str2), i12));
                        bundle2.putInt("positive_label", android.R.string.ok);
                        h0Var.c0("dismiss_listener", A2, new gl.i(new s9.h(fragment), i11));
                        e9.a aVar5 = new e9.a();
                        aVar5.k0(bundle2);
                        h0 t12 = fragment.t();
                        Intrinsics.checkNotNullExpressionValue(t12, "getChildFragmentManager(...)");
                        l9.e.a(aVar5, t12, "");
                    } else {
                        throw new IllegalStateException("Required value was null.");
                    }
                }
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public static final class r<T> implements yq.e {
        public r() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            PaymentCardFragment paymentCardFragment = PaymentCardFragment.this;
            xq.a aVar = paymentCardFragment.f8294m0;
            aVar.d();
            hr.h0 r10 = wq.j.z(300L, TimeUnit.SECONDS).r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            or.a.a(or.c.h(r10, null, null, new s9.j(paymentCardFragment), 3), aVar);
        }
    }

    /* compiled from: PaymentCardFragment.kt */
    /* loaded from: classes.dex */
    public static final class s<T> implements yq.e {
        public s() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            int i10 = PaymentCardFragment.f8288q0;
            PaymentCardFragment paymentCardFragment = PaymentCardFragment.this;
            paymentCardFragment.getClass();
            o9.r.a(paymentCardFragment, new s9.d(paymentCardFragment));
        }
    }

    public static final void t0(PaymentCardFragment paymentCardFragment, s9.a aVar, Integer num) {
        paymentCardFragment.getClass();
        vt.a.f33658a.a("CardViewMode = " + aVar, new Object[0]);
        if (paymentCardFragment.f8296o0 != aVar && aVar != s9.a.MODE_LOADING && !paymentCardFragment.f8297p0) {
            s9.k kVar = paymentCardFragment.f8290i0;
            if (kVar != null) {
                kVar.A();
                s9.k kVar2 = paymentCardFragment.f8290i0;
                if (kVar2 != null) {
                    kVar2.H(false);
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }
        paymentCardFragment.f8296o0 = aVar;
        switch (a.f8298a[aVar.ordinal()]) {
            case 1:
                s9.k kVar3 = paymentCardFragment.f8290i0;
                if (kVar3 != null) {
                    s9.k.G(kVar3, false, false, true, 10);
                    return;
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            case 2:
                s9.k kVar4 = paymentCardFragment.f8290i0;
                if (kVar4 != null) {
                    s9.k.G(kVar4, true, false, false, 14);
                    s9.k kVar5 = paymentCardFragment.f8290i0;
                    if (kVar5 != null) {
                        String y10 = paymentCardFragment.y(R.string.text_uqpay_error_not_payment);
                        Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
                        kVar5.x(y10);
                        return;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            case 3:
                s9.k kVar6 = paymentCardFragment.f8290i0;
                if (kVar6 != null) {
                    s9.k.G(kVar6, true, false, false, 14);
                    s9.k kVar7 = paymentCardFragment.f8290i0;
                    if (kVar7 != null) {
                        String y11 = paymentCardFragment.y(R.string.text_uqpay_error_pause);
                        Intrinsics.checkNotNullExpressionValue(y11, "getString(...)");
                        kVar7.x(y11);
                        return;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            case 4:
                s9.k kVar8 = paymentCardFragment.f8290i0;
                if (kVar8 != null) {
                    s9.k.G(kVar8, true, true, false, 12);
                    s9.k kVar9 = paymentCardFragment.f8290i0;
                    if (kVar9 != null) {
                        kVar9.R.s(true);
                        kVar9.x("");
                        return;
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
                Intrinsics.k("viewModel");
                throw null;
            case 5:
                s9.k kVar10 = paymentCardFragment.f8290i0;
                if (kVar10 != null) {
                    s9.k.G(kVar10, false, false, false, 6);
                    return;
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            case 6:
                s9.k kVar11 = paymentCardFragment.f8290i0;
                if (kVar11 != null) {
                    s9.k.G(kVar11, true, false, false, 14);
                    s9.k kVar12 = paymentCardFragment.f8290i0;
                    if (kVar12 != null) {
                        String y12 = paymentCardFragment.y(R.string.text_uqpay_maintenance_title);
                        Intrinsics.checkNotNullExpressionValue(y12, "getString(...)");
                        kVar12.x(y12);
                        return;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            case 7:
                s9.k kVar13 = paymentCardFragment.f8290i0;
                if (kVar13 != null) {
                    s9.k.G(kVar13, true, false, false, 14);
                    s9.k kVar14 = paymentCardFragment.f8290i0;
                    if (kVar14 != null) {
                        kVar14.R.s(true);
                        kVar14.x("");
                        return;
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
                Intrinsics.k("viewModel");
                throw null;
            case 8:
            case 9:
                s9.k kVar15 = paymentCardFragment.f8290i0;
                if (kVar15 != null) {
                    s9.k.G(kVar15, true, false, false, 14);
                    s9.k kVar16 = paymentCardFragment.f8290i0;
                    if (kVar16 != null) {
                        String y13 = paymentCardFragment.y(R.string.text_uqpay_error_not_available);
                        Intrinsics.checkNotNullExpressionValue(y13, "getString(...)");
                        kVar16.x(y13);
                        return;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            case 10:
                s9.k kVar17 = paymentCardFragment.f8290i0;
                if (kVar17 != null) {
                    s9.k.G(kVar17, false, false, false, 14);
                    s9.k kVar18 = paymentCardFragment.f8290i0;
                    if (kVar18 != null) {
                        String y14 = paymentCardFragment.y(R.string.text_no_internet_connection);
                        Intrinsics.checkNotNullExpressionValue(y14, "getString(...)");
                        kVar18.x(y14);
                        return;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            case 11:
                s9.k kVar19 = paymentCardFragment.f8290i0;
                if (kVar19 != null) {
                    s9.k.G(kVar19, true, false, false, 14);
                    s9.k kVar20 = paymentCardFragment.f8290i0;
                    if (kVar20 != null) {
                        String y15 = paymentCardFragment.y(R.string.text_uqpay_error_usage_restrictions);
                        Intrinsics.checkNotNullExpressionValue(y15, "getString(...)");
                        kVar20.x(y15);
                        return;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            case 12:
                s9.k kVar21 = paymentCardFragment.f8290i0;
                if (kVar21 != null) {
                    s9.k.G(kVar21, false, false, false, 14);
                    s9.k kVar22 = paymentCardFragment.f8290i0;
                    if (kVar22 != null) {
                        String string = paymentCardFragment.x().getString(R.string.text_app_error_occurred_with_code, String.valueOf(num));
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        kVar22.x(string);
                        return;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            default:
                return;
        }
    }

    public static final void w0(@NotNull TextView textView, @NotNull String barcode) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        int i11 = 0;
        while (i10 < barcode.length()) {
            int i12 = i11 + 1;
            sb2.append(barcode.charAt(i10));
            if (i11 % 4 == 3 && i11 != 11) {
                sb2.append(" ");
            }
            i10++;
            i11 = i12;
        }
        textView.setText(sb2.toString());
    }

    public static final void x0(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(null, "data");
        vt.a.f33658a.a("1data : null , width : 0 , height : 0", new Object[0]);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x014e, code lost:
    
        if (r3.getBoolean("registration_promotion_coupon_issued", false) == false) goto L24;
     */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f8289h0;
        if (bVar != null) {
            s9.k kVar = (s9.k) new r0(this, bVar).a(s9.k.class);
            this.f8290i0 = kVar;
            if (kVar != null) {
                Context applicationContext = f0().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
                y9.f fVar = new y9.f(applicationContext);
                Intrinsics.checkNotNullParameter(fVar, "<set-?>");
                kVar.f30609s = fVar;
                h9.q qVar = kVar.f30606p;
                xq.b m4 = qVar.f().k(vq.b.a()).m();
                Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
                xq.a aVar = kVar.f14664d;
                or.a.a(m4, aVar);
                tr.b<Boolean> bVar2 = qVar.K;
                hr.h0 r10 = androidx.activity.b.b(bVar2, bVar2, "hide(...)").r(vq.b.a());
                s9.p pVar = new s9.p(kVar);
                a.m mVar = ar.a.f6230e;
                a.h hVar = ar.a.f6228c;
                xq.b v4 = r10.v(pVar, mVar, hVar);
                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                or.a.a(v4, aVar);
                tr.b<y9.g> bVar3 = qVar.L;
                androidx.activity.b.b(bVar3, bVar3, "hide(...)").r(vq.b.a()).v(new s9.q(kVar), mVar, hVar);
                xq.b v10 = kVar.H.r(vq.b.a()).v(new s9.r(kVar), mVar, hVar);
                Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                or.a.a(v10, aVar);
                tr.b<y9.g> bVar4 = qVar.I;
                xq.b v11 = androidx.activity.b.b(bVar4, bVar4, "hide(...)").r(vq.b.a()).v(new s9.s(kVar), mVar, hVar);
                Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
                or.a.a(v11, aVar);
                tr.b<Boolean> bVar5 = qVar.J;
                xq.b v12 = androidx.activity.b.b(bVar5, bVar5, "hide(...)").r(vq.b.a()).v(new t(kVar), mVar, hVar);
                Intrinsics.checkNotNullExpressionValue(v12, "subscribe(...)");
                or.a.a(v12, aVar);
                boolean z10 = true;
                xq.b i10 = new ir.r(h9.q.n(qVar, true, 2).g(vq.b.a()).k(sr.a.f31337c), new ag.l(0), null).i();
                Intrinsics.checkNotNullExpressionValue(i10, "subscribe(...)");
                or.a.a(i10, aVar);
                tr.b<SPAResponseT<y>> bVar6 = qVar.f15712x;
                xq.b v13 = androidx.activity.b.b(bVar6, bVar6, "hide(...)").r(vq.b.a()).v(new u(kVar), mVar, hVar);
                Intrinsics.checkNotNullExpressionValue(v13, "subscribe(...)");
                or.a.a(v13, aVar);
                s0 s0Var = qVar.f15698i;
                if (s0Var != null) {
                    SharedPreferences sharedPreferences = s0Var.f15730a;
                    if (sharedPreferences != null) {
                        if (sharedPreferences.getBoolean("registration_coupon_requested", false)) {
                            s0 s0Var2 = qVar.f15698i;
                            if (s0Var2 != null) {
                                SharedPreferences sharedPreferences2 = s0Var2.f15730a;
                                if (sharedPreferences2 == null) {
                                    Intrinsics.k("sharedPreferences");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("local");
                                throw null;
                            }
                        }
                        z10 = false;
                        if (z10) {
                            kVar.y();
                        }
                        tr.b<y9.g> bVar7 = qVar.f15707r;
                        or.a.a(or.c.h(androidx.activity.b.b(bVar7, bVar7, "hide(...)"), null, null, new s9.v(kVar), 3), aVar);
                        g9.g gVar = qVar.f15699j;
                        if (gVar != null) {
                            tr.b<Exception> bVar8 = gVar.f14692a;
                            or.a.a(or.c.h(a2.p.h(androidx.activity.b.b(bVar8, bVar8, "hide(...)"), "observeOn(...)"), null, null, new w(kVar), 3), aVar);
                            tr.b<Boolean> bVar9 = qVar.G;
                            or.a.a(or.c.h(a2.p.h(androidx.activity.b.b(bVar9, bVar9, "hide(...)"), "observeOn(...)"), null, null, new s9.x(kVar), 3), aVar);
                            s9.k kVar2 = this.f8290i0;
                            if (kVar2 != null) {
                                tr.b<String> bVar10 = kVar2.f30606p.f15714z;
                                if (bVar10 != null) {
                                    hr.a0 a0Var = new hr.a0(bVar10);
                                    Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
                                    hr.h0 r11 = new hr.s(a0Var, gz.f18688b).r(vq.b.a());
                                    Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                    or.a.a(or.c.h(r11, null, null, new s9.n(kVar2), 3), kVar2.f14664d);
                                    return;
                                }
                                Intrinsics.k("memberIdSubject");
                                throw null;
                            }
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                        Intrinsics.k("cspHelper");
                        throw null;
                    }
                    Intrinsics.k("sharedPreferences");
                    throw null;
                }
                Intrinsics.k("local");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = e2.K;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        e2 e2Var = (e2) h1.v.Y(inflater, R.layout.lib_payment_fragment_paycard, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(e2Var, "inflate(...)");
        this.f8291j0 = e2Var;
        if (e2Var != null) {
            s9.k kVar = this.f8290i0;
            if (kVar != null) {
                e2Var.p0(kVar);
                Context g0 = g0();
                Intrinsics.checkNotNullExpressionValue(g0, "requireContext(...)");
                y9.c.c(g0);
                e2 e2Var2 = this.f8291j0;
                if (e2Var2 != null) {
                    e2Var2.o0();
                    e2 e2Var3 = this.f8291j0;
                    if (e2Var3 != null) {
                        e2Var3.n0();
                        a1 A = A();
                        A.b();
                        androidx.lifecycle.t tVar = A.f3345d;
                        s9.k kVar2 = this.f8290i0;
                        if (kVar2 != null) {
                            y9.f fVar = kVar2.f30609s;
                            if (fVar != null) {
                                tVar.a(fVar);
                                e2 e2Var4 = this.f8291j0;
                                if (e2Var4 != null) {
                                    View view = e2Var4.f15082e;
                                    Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                                    return view;
                                }
                                Intrinsics.k("binding");
                                throw null;
                            }
                            Intrinsics.k("networkObserver");
                            throw null;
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
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f8292k0.d();
        float f10 = this.f8295n0;
        v f02 = f0();
        WindowManager.LayoutParams attributes = f02.getWindow().getAttributes();
        attributes.screenBrightness = f10;
        f02.getWindow().setAttributes(attributes);
        v0();
        this.f8293l0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        float f10 = this.f8295n0;
        v f02 = f0();
        WindowManager.LayoutParams attributes = f02.getWindow().getAttributes();
        attributes.screenBrightness = f10;
        f02.getWindow().setAttributes(attributes);
        v0();
        this.f8293l0.d();
        this.f8297p0 = false;
        vt.a.f33658a.a("onPause : " + this.f8296o0.name(), new Object[0]);
        this.M = true;
        this.f8294m0.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V() {
        KeyguardManager keyguardManager;
        boolean z10;
        boolean z11;
        boolean z12;
        h9.q qVar;
        boolean u;
        s9.k kVar;
        boolean z13;
        this.M = true;
        s9.k kVar2 = this.f8290i0;
        if (kVar2 != null) {
            Context context = g0();
            Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService("keyguard");
            if (systemService instanceof KeyguardManager) {
                keyguardManager = (KeyguardManager) systemService;
            } else {
                keyguardManager = null;
            }
            boolean z14 = false;
            if (keyguardManager != null) {
                z10 = keyguardManager.isDeviceSecure();
            } else {
                z10 = false;
            }
            if (!z10) {
                Intrinsics.checkNotNullParameter(context, "context");
                r.p c10 = r.p.c(context);
                Intrinsics.checkNotNullExpressionValue(c10, "from(...)");
                if (c10.a() == 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (!z13) {
                    z11 = false;
                    z12 = this.f8297p0;
                    h1.n nVar = kVar2.M;
                    boolean z15 = nVar.f15069b;
                    nVar.s(z11);
                    qVar = kVar2.f30606p;
                    u = qVar.u();
                    if (!z12 && (z15 != z11 || kVar2.f30611v.f15069b == u)) {
                        qVar.z(!u);
                    }
                    if (!z11) {
                        qVar.B(false);
                    }
                    kVar = this.f8290i0;
                    if (kVar == null) {
                        Context context2 = g0();
                        Intrinsics.checkNotNullExpressionValue(context2, "requireContext(...)");
                        Intrinsics.checkNotNullParameter(context2, "context");
                        r.p c11 = r.p.c(context2);
                        Intrinsics.checkNotNullExpressionValue(c11, "from(...)");
                        if (c11.a() == 0) {
                            z14 = true;
                        }
                        kVar.f30606p.v(z14);
                        s9.k kVar3 = this.f8290i0;
                        if (kVar3 != null) {
                            kVar3.H(true);
                            s9.k kVar4 = this.f8290i0;
                            if (kVar4 != null) {
                                kVar4.z();
                                return;
                            } else {
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                        }
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
            z11 = true;
            z12 = this.f8297p0;
            h1.n nVar2 = kVar2.M;
            boolean z152 = nVar2.f15069b;
            nVar2.s(z11);
            qVar = kVar2.f30606p;
            u = qVar.u();
            if (!z12) {
                qVar.z(!u);
            }
            if (!z11) {
            }
            kVar = this.f8290i0;
            if (kVar == null) {
            }
        } else {
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        wq.j r10;
        Intrinsics.checkNotNullParameter(view, "view");
        s9.k kVar = this.f8290i0;
        if (kVar != null) {
            cr.k h10 = or.c.h(a2.p.h(kVar.v(), "observeOn(...)"), null, null, new k(), 3);
            xq.a aVar = this.f8292k0;
            or.a.a(h10, aVar);
            s9.k kVar2 = this.f8290i0;
            if (kVar2 != null) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                hr.h0 r11 = kVar2.f30610t.y(200L, timeUnit).r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                or.a.a(or.c.h(r11, null, null, new l(), 3), aVar);
                s9.k kVar3 = this.f8290i0;
                if (kVar3 != null) {
                    hr.h0 r12 = kVar3.D.y(200L, timeUnit).r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                    or.a.a(or.c.h(r12, null, null, new m(), 3), aVar);
                    s9.k kVar4 = this.f8290i0;
                    if (kVar4 != null) {
                        hr.h0 r13 = kVar4.J.y(200L, timeUnit).r(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                        or.a.a(or.c.h(r13, null, null, new n(), 3), aVar);
                        s9.k kVar5 = this.f8290i0;
                        if (kVar5 != null) {
                            hr.h0 r14 = kVar5.L.y(200L, timeUnit).r(vq.b.a());
                            Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                            or.a.a(or.c.h(r14, null, null, new o(), 3), aVar);
                            s9.k kVar6 = this.f8290i0;
                            if (kVar6 != null) {
                                h9.q qVar = kVar6.f30606p;
                                hr.f0 f0Var = new hr.f0(qVar.k(false), new s9.l(kVar6));
                                s9.m mVar = new s9.m(kVar6);
                                a.i iVar = ar.a.f6229d;
                                a.h hVar = ar.a.f6228c;
                                hr.l lVar = new hr.l(f0Var, iVar, mVar, hVar);
                                Intrinsics.checkNotNullExpressionValue(lVar, "doOnError(...)");
                                tr.b<Boolean> bVar = kVar6.f14666f;
                                hr.g t7 = androidx.activity.b.b(bVar, bVar, "hide(...)").t(Boolean.FALSE);
                                hr.a0 r15 = qVar.r();
                                tr.a<Boolean> aVar2 = qVar.f15709t;
                                if (aVar2 != null) {
                                    hr.a0 a0Var = new hr.a0(aVar2);
                                    Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
                                    y9.f fVar = kVar6.f30609s;
                                    if (fVar != null) {
                                        tr.a<Boolean> aVar3 = fVar.f36736b;
                                        if (aVar3 != null) {
                                            hr.a0 a0Var2 = new hr.a0(aVar3);
                                            Intrinsics.checkNotNullExpressionValue(a0Var2, "hide(...)");
                                            tr.b<y9.d> bVar2 = qVar.F;
                                            hr.g t10 = androidx.activity.b.b(bVar2, bVar2, "hide(...)").t(y9.d.DEFAULT);
                                            tr.b<Throwable> bVar3 = qVar.f15705p;
                                            wq.j g4 = wq.j.g(new wq.m[]{lVar, t7, r15, a0Var, a0Var2, t10, androidx.activity.b.b(bVar3, bVar3, "hide(...)").t(new Throwable(""))}, new a.e(new gl.i(kVar6, 4)), wq.e.f34873a);
                                            Intrinsics.checkNotNullExpressionValue(g4, "combineLatest(...)");
                                            k0 k0Var = new k0(g4.r(vq.b.a()), new a.l(new Pair(s9.a.MODE_PAYMENT_ERROR, null)));
                                            Intrinsics.checkNotNullExpressionValue(k0Var, "onErrorReturnItem(...)");
                                            or.a.a(or.c.h(k0Var, null, null, new p(), 3), aVar);
                                            s9.k kVar7 = this.f8290i0;
                                            if (kVar7 != null) {
                                                tr.b<yr.l<Boolean, String, n9.c>> bVar4 = kVar7.f30606p.A;
                                                hr.s sVar = new hr.s(androidx.activity.b.b(bVar4, bVar4, "hide(...)"), nm.e.f24521b);
                                                Intrinsics.checkNotNullExpressionValue(sVar, "filter(...)");
                                                hr.h0 r16 = sVar.y(500L, timeUnit).r(vq.b.a());
                                                Intrinsics.checkNotNullExpressionValue(r16, "observeOn(...)");
                                                or.a.a(or.c.h(r16, null, null, new q(), 3), aVar);
                                                s9.k kVar8 = this.f8290i0;
                                                if (kVar8 != null) {
                                                    hr.h0 r17 = kVar8.f30612w.r(vq.b.a());
                                                    r rVar = new r();
                                                    a.m mVar2 = ar.a.f6230e;
                                                    xq.b v4 = r17.v(rVar, mVar2, hVar);
                                                    Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                                                    or.a.a(v4, aVar);
                                                    s9.k kVar9 = this.f8290i0;
                                                    if (kVar9 != null) {
                                                        xq.b v10 = kVar9.u.r(vq.b.a()).v(new s(), mVar2, hVar);
                                                        Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                                                        or.a.a(v10, aVar);
                                                        s9.k kVar10 = this.f8290i0;
                                                        if (kVar10 != null) {
                                                            tr.b<Boolean> bVar5 = kVar10.f30606p.f15713y;
                                                            hr.l lVar2 = new hr.l(androidx.activity.b.b(bVar5, bVar5, "hide(...)"), new s9.o(kVar10), iVar, hVar);
                                                            Intrinsics.checkNotNullExpressionValue(lVar2, "doOnNext(...)");
                                                            xq.b v11 = lVar2.r(vq.b.a()).v(new b(), mVar2, hVar);
                                                            Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
                                                            or.a.a(v11, aVar);
                                                            s9.k kVar11 = this.f8290i0;
                                                            if (kVar11 != null) {
                                                                xq.b v12 = kVar11.I.y(500L, timeUnit).r(vq.b.a()).v(new c(), mVar2, hVar);
                                                                Intrinsics.checkNotNullExpressionValue(v12, "subscribe(...)");
                                                                or.a.a(v12, aVar);
                                                                s9.k kVar12 = this.f8290i0;
                                                                if (kVar12 != null) {
                                                                    xq.b v13 = kVar12.V.y(500L, timeUnit).r(vq.b.a()).v(new d(), mVar2, hVar);
                                                                    Intrinsics.checkNotNullExpressionValue(v13, "subscribe(...)");
                                                                    or.a.a(v13, aVar);
                                                                    s9.k kVar13 = this.f8290i0;
                                                                    if (kVar13 != null) {
                                                                        Resources x10 = x();
                                                                        Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                                                                        xq.b v14 = l9.a.b(kVar13.B, x10).r(vq.b.a()).v(new e(), mVar2, hVar);
                                                                        Intrinsics.checkNotNullExpressionValue(v14, "subscribe(...)");
                                                                        or.a.a(v14, aVar);
                                                                        s9.k kVar14 = this.f8290i0;
                                                                        if (kVar14 != null) {
                                                                            Resources x11 = x();
                                                                            Intrinsics.checkNotNullExpressionValue(x11, "getResources(...)");
                                                                            xq.b v15 = l9.a.b(kVar14.C, x11).r(vq.b.a()).v(new f(), mVar2, hVar);
                                                                            Intrinsics.checkNotNullExpressionValue(v15, "subscribe(...)");
                                                                            or.a.a(v15, aVar);
                                                                            s9.k kVar15 = this.f8290i0;
                                                                            if (kVar15 != null) {
                                                                                y9.f fVar2 = kVar15.f30609s;
                                                                                if (fVar2 != null) {
                                                                                    if (l9.f.b(fVar2.f36735a)) {
                                                                                        r10 = g0.f16278a;
                                                                                        Intrinsics.checkNotNullExpressionValue(r10, "never(...)");
                                                                                    } else {
                                                                                        y9.f fVar3 = kVar15.f30609s;
                                                                                        if (fVar3 != null) {
                                                                                            tr.a<Boolean> aVar4 = fVar3.f36736b;
                                                                                            if (aVar4 != null) {
                                                                                                hr.a0 a0Var3 = new hr.a0(aVar4);
                                                                                                Intrinsics.checkNotNullExpressionValue(a0Var3, "hide(...)");
                                                                                                r10 = new v0(a0Var3, r8.u.f29455b).r(vq.b.a());
                                                                                                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                                                                            } else {
                                                                                                Intrinsics.k("networkStream");
                                                                                                throw null;
                                                                                            }
                                                                                        } else {
                                                                                            Intrinsics.k("networkObserver");
                                                                                            throw null;
                                                                                        }
                                                                                    }
                                                                                    or.a.a(or.c.h(r10, null, new g(), null, 5), aVar);
                                                                                    s9.k kVar16 = this.f8290i0;
                                                                                    if (kVar16 != null) {
                                                                                        xq.b v16 = kVar16.U.r(vq.b.a()).v(new h(), mVar2, hVar);
                                                                                        Intrinsics.checkNotNullExpressionValue(v16, "subscribe(...)");
                                                                                        or.a.a(v16, aVar);
                                                                                        s9.k kVar17 = this.f8290i0;
                                                                                        if (kVar17 != null) {
                                                                                            xq.b v17 = kVar17.W.y(500L, timeUnit).r(vq.b.a()).v(new i(), mVar2, hVar);
                                                                                            Intrinsics.checkNotNullExpressionValue(v17, "subscribe(...)");
                                                                                            or.a.a(v17, aVar);
                                                                                            s9.k kVar18 = this.f8290i0;
                                                                                            if (kVar18 != null) {
                                                                                                hr.h0 r18 = kVar18.X.r(vq.b.a());
                                                                                                Intrinsics.checkNotNullExpressionValue(r18, "observeOn(...)");
                                                                                                or.a.a(or.c.h(r18, null, null, new j(), 3), aVar);
                                                                                                s9.k kVar19 = this.f8290i0;
                                                                                                if (kVar19 != null) {
                                                                                                    kVar19.A();
                                                                                                    this.f8295n0 = f0().getWindow().getAttributes().screenBrightness;
                                                                                                    return;
                                                                                                } else {
                                                                                                    Intrinsics.k("viewModel");
                                                                                                    throw null;
                                                                                                }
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
                                                                                Intrinsics.k("networkObserver");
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
                                        Intrinsics.k("networkStream");
                                        throw null;
                                    }
                                    Intrinsics.k("networkObserver");
                                    throw null;
                                }
                                Intrinsics.k("smsAuthSubject");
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

    @NotNull
    public final g9.h u0() {
        g9.h hVar = this.g0;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.k("paymentHelper");
        throw null;
    }

    public final void v0() {
        e2 e2Var = this.f8291j0;
        if (e2Var != null) {
            ViewGroup.LayoutParams layoutParams = e2Var.D.getLayoutParams();
            Intrinsics.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = 0;
            e2 e2Var2 = this.f8291j0;
            if (e2Var2 != null) {
                e2Var2.D.setLayoutParams(layoutParams2);
                e2 e2Var3 = this.f8291j0;
                if (e2Var3 != null) {
                    e2Var3.D.setVisibility(8);
                    e2 e2Var4 = this.f8291j0;
                    if (e2Var4 != null) {
                        e2Var4.D.invalidate();
                        return;
                    } else {
                        Intrinsics.k("binding");
                        throw null;
                    }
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
}
