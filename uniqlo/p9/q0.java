package p9;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Toast;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import ar.a;
import com.uniqlo.sg.catalogue.R;
import i9.s1;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardSettingFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class q0 extends Fragment implements j9.c, j9.d {

    /* renamed from: k0, reason: collision with root package name */
    public static final /* synthetic */ int f27311k0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public r0.b f27312f0;
    public g9.h g0;

    /* renamed from: h0, reason: collision with root package name */
    public t0 f27313h0;

    /* renamed from: i0, reason: collision with root package name */
    public s1 f27314i0;

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final xq.a f27315j0 = new xq.a();

    /* compiled from: CardSettingFragment.kt */
    /* loaded from: classes.dex */
    public static final class a<T> implements yq.e {
        public a() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Toast.makeText(q0.this.u(), R.string.text_uqpay_device_authentication_available, 0).show();
        }
    }

    /* compiled from: CardSettingFragment.kt */
    /* loaded from: classes.dex */
    public static final class b<T> implements yq.e {
        public b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            int i10 = q0.f27311k0;
            q0 q0Var = q0.this;
            q0Var.getClass();
            o9.r.a(q0Var, new p0(q0Var));
        }
    }

    /* compiled from: CardSettingFragment.kt */
    /* loaded from: classes.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            q0 q0Var = q0.this;
            String y10 = q0Var.y(R.string.lib_payment_setting_contact_us_web_url);
            Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
            String y11 = q0Var.y(R.string.text_uqpay_inquiry);
            Intrinsics.checkNotNullExpressionValue(y11, "getString(...)");
            q0.s0(q0Var, y10, y11);
        }
    }

    /* compiled from: CardSettingFragment.kt */
    /* loaded from: classes.dex */
    public static final class d<T> implements yq.e {
        public d() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            q0 q0Var = q0.this;
            String y10 = q0Var.y(R.string.lib_payment_setting_how_to_use_web_url);
            Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
            String y11 = q0Var.y(R.string.text_uqpay_how_to_uqpay);
            Intrinsics.checkNotNullExpressionValue(y11, "getString(...)");
            q0.s0(q0Var, y10, y11);
        }
    }

    /* compiled from: CardSettingFragment.kt */
    /* loaded from: classes.dex */
    public static final class e<T> implements yq.e {
        public e() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            o9.s sVar;
            q0 q0Var = q0.this;
            v0.h f02 = q0Var.f0();
            if (f02 instanceof o9.s) {
                sVar = (o9.s) f02;
            } else {
                sVar = null;
            }
            if (sVar != null) {
                int j10 = sVar.j();
                androidx.fragment.app.h0 supportFragmentManager = q0Var.f0().getSupportFragmentManager();
                supportFragmentManager.getClass();
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
                aVar.c("");
                aVar.d(j10, new p9.c(), null, 1);
                aVar.g();
            }
        }
    }

    public static final void s0(q0 q0Var, String url, String title) {
        o9.s sVar;
        v0.h f02 = q0Var.f0();
        if (f02 instanceof o9.s) {
            sVar = (o9.s) f02;
        } else {
            sVar = null;
        }
        if (sVar != null) {
            int j10 = sVar.j();
            androidx.fragment.app.h0 supportFragmentManager = q0Var.f0().getSupportFragmentManager();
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
        r0.b bVar = this.f27312f0;
        if (bVar != null) {
            t0 t0Var = (t0) new androidx.lifecycle.r0(this, bVar).a(t0.class);
            this.f27313h0 = t0Var;
            if (t0Var != null) {
                h9.b0 b0Var = h9.b0.f15634a;
                tr.b<k9.c> bVar2 = t0Var.f27340p.f15704o;
                bVar2.getClass();
                hr.f0 f0Var = new hr.f0(bVar2, b0Var);
                Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
                r0 r0Var = new r0(t0Var);
                a.i iVar = ar.a.f6229d;
                a.h hVar = ar.a.f6228c;
                hr.l lVar = new hr.l(f0Var, r0Var, iVar, hVar);
                Objects.requireNonNull(0, "item is null");
                xq.b v4 = new hr.k0(lVar, new a.l(0)).v(new s0(t0Var), ar.a.f6230e, hVar);
                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                or.a.a(v4, t0Var.f14664d);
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
        t0 t0Var = this.f27313h0;
        if (t0Var != null) {
            hr.h0 r10 = t0Var.f27341q.r(vq.b.a());
            a aVar = new a();
            a.m mVar = ar.a.f6230e;
            a.h hVar = ar.a.f6228c;
            xq.b v4 = r10.v(aVar, mVar, hVar);
            Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
            xq.a aVar2 = this.f27315j0;
            or.a.a(v4, aVar2);
            t0 t0Var2 = this.f27313h0;
            if (t0Var2 != null) {
                xq.b v10 = t0Var2.f27342r.r(vq.b.a()).v(new b(), mVar, hVar);
                Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                or.a.a(v10, aVar2);
                t0 t0Var3 = this.f27313h0;
                if (t0Var3 != null) {
                    Resources x10 = x();
                    Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                    xq.b v11 = l9.a.b(t0Var3.f27343s, x10).v(new c(), mVar, hVar);
                    Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
                    or.a.a(v11, aVar2);
                    t0 t0Var4 = this.f27313h0;
                    if (t0Var4 != null) {
                        Resources x11 = x();
                        Intrinsics.checkNotNullExpressionValue(x11, "getResources(...)");
                        xq.b v12 = l9.a.b(t0Var4.f27344t, x11).v(new d(), mVar, hVar);
                        Intrinsics.checkNotNullExpressionValue(v12, "subscribe(...)");
                        or.a.a(v12, aVar2);
                        t0 t0Var5 = this.f27313h0;
                        if (t0Var5 != null) {
                            Resources x12 = x();
                            Intrinsics.checkNotNullExpressionValue(x12, "getResources(...)");
                            xq.b v13 = l9.a.b(t0Var5.u, x12).v(new e(), mVar, hVar);
                            Intrinsics.checkNotNullExpressionValue(v13, "subscribe(...)");
                            or.a.a(v13, aVar2);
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

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = s1.E;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        s1 s1Var = (s1) h1.v.Y(inflater, R.layout.lib_payment_fragment_card_setting, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(s1Var, "inflate(...)");
        this.f27314i0 = s1Var;
        if (s1Var != null) {
            t0 t0Var = this.f27313h0;
            if (t0Var != null) {
                s1Var.n0(t0Var);
                s1 s1Var2 = this.f27314i0;
                if (s1Var2 != null) {
                    s1Var2.C.C.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: p9.o0
                        /* JADX WARN: Removed duplicated region for block: B:31:0x007e  */
                        /* JADX WARN: Removed duplicated region for block: B:33:0x008f  */
                        /* JADX WARN: Removed duplicated region for block: B:59:0x00f2  */
                        /* JADX WARN: Removed duplicated region for block: B:65:0x0105  */
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                            String str;
                            KeyguardManager keyguardManager;
                            boolean z11;
                            boolean z12;
                            boolean z13;
                            KeyguardManager keyguardManager2;
                            boolean z14;
                            boolean z15;
                            boolean z16;
                            int i11 = q0.f27311k0;
                            q0 this$0 = q0.this;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            g9.h hVar = this$0.g0;
                            if (hVar != null) {
                                if (z10) {
                                    str = "UqpayEnableBioauth";
                                } else {
                                    str = "UqpayDisableBioauth";
                                }
                                hVar.c(str);
                                if (aj.t.U()) {
                                    compoundButton.setChecked(!z10);
                                    return;
                                }
                                t0 t0Var2 = this$0.f27313h0;
                                if (t0Var2 != null) {
                                    h1.n nVar = t0Var2.f27346w;
                                    if (nVar.f15069b) {
                                        nVar.s(false);
                                        return;
                                    }
                                    if (z10) {
                                        Context context = this$0.g0();
                                        Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
                                        Intrinsics.checkNotNullParameter(context, "context");
                                        Object systemService = context.getSystemService("keyguard");
                                        if (systemService instanceof KeyguardManager) {
                                            keyguardManager2 = (KeyguardManager) systemService;
                                        } else {
                                            keyguardManager2 = null;
                                        }
                                        if (keyguardManager2 != null) {
                                            z14 = keyguardManager2.isDeviceSecure();
                                        } else {
                                            z14 = false;
                                        }
                                        if (!z14) {
                                            Intrinsics.checkNotNullParameter(context, "context");
                                            r.p c10 = r.p.c(context);
                                            Intrinsics.checkNotNullExpressionValue(c10, "from(...)");
                                            if (c10.a() == 0) {
                                                z16 = true;
                                            } else {
                                                z16 = false;
                                            }
                                            if (!z16) {
                                                z15 = false;
                                                if (z15) {
                                                    compoundButton.setChecked(false);
                                                    new k0().z0(this$0.t(), "");
                                                    return;
                                                }
                                                t0 t0Var3 = this$0.f27313h0;
                                                if (t0Var3 != null) {
                                                    if (!t0Var3.f27347x.f15069b) {
                                                        compoundButton.setChecked(false);
                                                        j jVar = new j();
                                                        androidx.fragment.app.h0 t7 = this$0.t();
                                                        Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
                                                        jVar.z0(t7, "");
                                                        return;
                                                    }
                                                    t0Var3.x(true);
                                                    return;
                                                }
                                                Intrinsics.k("viewModel");
                                                throw null;
                                            }
                                        }
                                        z15 = true;
                                        if (z15) {
                                        }
                                    } else {
                                        Context context2 = this$0.g0();
                                        Intrinsics.checkNotNullExpressionValue(context2, "requireContext(...)");
                                        Intrinsics.checkNotNullParameter(context2, "context");
                                        Object systemService2 = context2.getSystemService("keyguard");
                                        if (systemService2 instanceof KeyguardManager) {
                                            keyguardManager = (KeyguardManager) systemService2;
                                        } else {
                                            keyguardManager = null;
                                        }
                                        if (keyguardManager != null) {
                                            z11 = keyguardManager.isDeviceSecure();
                                        } else {
                                            z11 = false;
                                        }
                                        if (!z11) {
                                            Intrinsics.checkNotNullParameter(context2, "context");
                                            r.p c11 = r.p.c(context2);
                                            Intrinsics.checkNotNullExpressionValue(c11, "from(...)");
                                            if (c11.a() == 0) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            if (!z13) {
                                                z12 = false;
                                                if (!z12) {
                                                    compoundButton.setChecked(true);
                                                    t0 t0Var4 = this$0.f27313h0;
                                                    if (t0Var4 != null) {
                                                        t0Var4.f27342r.c(y9.g.f36739a);
                                                        return;
                                                    } else {
                                                        Intrinsics.k("viewModel");
                                                        throw null;
                                                    }
                                                }
                                                t0 t0Var5 = this$0.f27313h0;
                                                if (t0Var5 != null) {
                                                    t0Var5.x(false);
                                                    return;
                                                } else {
                                                    Intrinsics.k("viewModel");
                                                    throw null;
                                                }
                                            }
                                        }
                                        z12 = true;
                                        if (!z12) {
                                        }
                                    }
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("paymentHelper");
                                throw null;
                            }
                        }
                    });
                    s1 s1Var3 = this.f27314i0;
                    if (s1Var3 != null) {
                        return s1Var3.f15082e;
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
    public final void N() {
        this.M = true;
        this.f27315j0.d();
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        boolean z10;
        boolean z11;
        boolean z12 = true;
        this.M = true;
        t0 t0Var = this.f27313h0;
        KeyguardManager keyguardManager = null;
        if (t0Var != null) {
            xq.b m4 = h9.q.g(t0Var.f27340p, false, 3).l().o(sr.a.f31337c).m();
            Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
            or.a.a(m4, t0Var.f14664d);
            t0 t0Var2 = this.f27313h0;
            if (t0Var2 != null) {
                Context context = g0();
                Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
                Intrinsics.checkNotNullParameter(context, "context");
                Object systemService = context.getSystemService("keyguard");
                if (systemService instanceof KeyguardManager) {
                    keyguardManager = (KeyguardManager) systemService;
                }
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
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        z12 = false;
                    }
                }
                if (!z12) {
                    t0Var2.x(false);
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

    @Override // j9.d
    public final boolean b() {
        return true;
    }
}
