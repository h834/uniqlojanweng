package in;

import an.a0;
import an.j1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import hr.h0;
import ij.el;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ms.z;
import org.jetbrains.annotations.NotNull;
import wl.h2;

/* compiled from: AppSettingFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public class a extends Fragment implements ie0, je0 {

    /* renamed from: o0, reason: collision with root package name */
    @NotNull
    public static final C0239a f17095o0;

    /* renamed from: p0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f17096p0;

    /* renamed from: f0, reason: collision with root package name */
    public a0 f17097f0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public fn.a f17098h0;

    /* renamed from: i0, reason: collision with root package name */
    public uj.b f17099i0;

    /* renamed from: j0, reason: collision with root package name */
    public h2 f17100j0;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final an.i f17101k0 = an.j.a(this);

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final xq.a f17102l0 = new xq.a();

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f17103m0 = new gp.e<>();

    /* renamed from: n0, reason: collision with root package name */
    public rk.d f17104n0;

    /* compiled from: AppSettingFragment.kt */
    /* renamed from: in.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0239a {
    }

    /* compiled from: AppSettingFragment.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17105a;

        static {
            int[] iArr = new int[uj.a.values().length];
            try {
                iArr[uj.a.NOTIFICATION_SETTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[uj.a.LOCATION_SETTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[uj.a.VIDEO_SETTING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[uj.a.IQ_CHAT_SETTING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[uj.a.PUSH_NOTIFICATIONS_AND_PRIVACY_SETTINGS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f17105a = iArr;
        }
    }

    static {
        ms.l lVar = new ms.l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentAppSettingBinding;");
        z.f23717a.getClass();
        f17096p0 = new ts.h[]{lVar};
        f17095o0 = new C0239a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.g0;
        if (bVar != null) {
            androidx.fragment.app.v f02 = f0();
            this.f17104n0 = (rk.d) a2.p.e(f02, "requireActivity(...)", f02, bVar, rk.d.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        r0.b bVar = this.g0;
        if (bVar != null) {
            uj.b bVar2 = (uj.b) new r0(this, bVar).a(uj.b.class);
            Intrinsics.checkNotNullParameter(bVar2, "<set-?>");
            this.f17099i0 = bVar2;
            r0.b bVar3 = this.g0;
            if (bVar3 != null) {
                this.f17100j0 = (h2) new r0(this, bVar3).a(h2.class);
                uj.b u02 = u0();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                cr.k h = or.c.h(a0.a.g(u02.f32639d.y(400L, timeUnit).i(x().getInteger(R.integer.delay_ripple), timeUnit), "observeOn(...)"), null, null, new in.b(this), 3);
                xq.a aVar = this.f17102l0;
                or.a.a(h, aVar);
                h0 r10 = u0().f32641f.r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                or.a.a(or.c.h(r10, null, null, new c(this), 3), aVar);
                h2 h2Var = this.f17100j0;
                if (h2Var != null) {
                    h0 r11 = h2Var.f34518d.r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                    or.a.a(or.c.h(r11, null, null, new d(this), 3), aVar);
                    int i10 = el.E;
                    DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
                    el elVar = (el) h1.v.Y(inflater, R.layout.fragment_app_setting, viewGroup, false, null);
                    Intrinsics.checkNotNullExpressionValue(elVar, "inflate(...)");
                    this.f17101k0.b(this, f17096p0[0], elVar);
                    lj.o.f(this).setSupportActionBar(s0().D);
                    s0().D.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
                    return s0().f15082e;
                }
                Intrinsics.k("simpleMessageDialogViewModel");
                throw null;
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f17102l0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            lj.o.f(this).onBackPressed();
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        this.M = true;
        rk.d dVar = this.f17104n0;
        if (dVar != null) {
            dVar.t(-1);
        } else {
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0092 A[SYNTHETIC] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V() {
        boolean z10;
        this.M = true;
        u0().f32640e.s(new h0.r(g0()).a());
        RecyclerView recyclerView = s0().C;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        gp.e<gp.h> eVar = this.f17103m0;
        recyclerView.setAdapter(eVar);
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        if (eVar.m() == 0) {
            gp.l lVar = new gp.l();
            uj.b u02 = u0();
            uj.a[] values = uj.a.values();
            ArrayList arrayList = new ArrayList();
            for (uj.a aVar : values) {
                a0 a0Var = this.f17097f0;
                if (a0Var != null) {
                    if (a0Var.V0() || aVar != uj.a.IQ_CHAT_SETTING) {
                        a0 a0Var2 = this.f17097f0;
                        if (a0Var2 != null) {
                            if (!(a0Var2 instanceof j1) || aVar != uj.a.NOTIFICATION_SETTING) {
                                if (a0Var2 != null) {
                                    if (a0Var2.P0() || aVar != uj.a.NOTIFICATION_SETTING) {
                                        a0 a0Var3 = this.f17097f0;
                                        if (a0Var3 != null) {
                                            if (a0Var3.s0() || aVar != uj.a.PUSH_NOTIFICATIONS_AND_PRIVACY_SETTINGS) {
                                                z10 = false;
                                                if (z10) {
                                                    arrayList.add(aVar);
                                                }
                                            }
                                        } else {
                                            Intrinsics.k("featureFlagsConfiguration");
                                            throw null;
                                        }
                                    }
                                } else {
                                    Intrinsics.k("featureFlagsConfiguration");
                                    throw null;
                                }
                            }
                        } else {
                            Intrinsics.k("featureFlagsConfiguration");
                            throw null;
                        }
                    }
                    z10 = true;
                    if (z10) {
                    }
                } else {
                    Intrinsics.k("featureFlagsConfiguration");
                    throw null;
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                lVar.q(new e(u02, (uj.a) it.next()));
            }
            eVar.D(lVar);
        }
        rk.d dVar = this.f17104n0;
        if (dVar != null) {
            dVar.t(1);
        } else {
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    @Override // jj.je0
    public final boolean b() {
        return true;
    }

    @Override // jj.je0
    public final boolean e() {
        return true;
    }

    @Override // jj.je0
    public final String m() {
        return null;
    }

    @Override // jj.je0
    public final String n() {
        return null;
    }

    public final el s0() {
        return (el) this.f17101k0.a(this, f17096p0[0]);
    }

    @NotNull
    public final fn.a t0() {
        fn.a aVar = this.f17098h0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("navigator");
        throw null;
    }

    @NotNull
    public final uj.b u0() {
        uj.b bVar = this.f17099i0;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
