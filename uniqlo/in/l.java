package in;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.b;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ar.a;
import com.uniqlo.sg.catalogue.R;
import gk.o;
import hr.a0;
import hr.f0;
import hr.h0;
import hr.i0;
import ij.cn;
import in.l;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import ms.z;
import org.jetbrains.annotations.NotNull;
import p9.j0;

/* compiled from: NotificationSettingFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public class l extends Fragment implements ie0, je0 {

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public static final a f17127l0;

    /* renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f17128m0;

    /* renamed from: f0, reason: collision with root package name */
    public r0.b f17129f0;
    public uj.i g0;

    /* renamed from: h0, reason: collision with root package name */
    @NotNull
    public final an.i f17130h0 = an.j.a(this);

    /* renamed from: i0, reason: collision with root package name */
    @NotNull
    public final xq.a f17131i0 = new xq.a();

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f17132j0 = new gp.e<>();

    /* renamed from: k0, reason: collision with root package name */
    public gp.l f17133k0;

    /* compiled from: NotificationSettingFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    static {
        ms.l lVar = new ms.l(l.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentNotificationSettingBinding;");
        z.f23717a.getClass();
        f17128m0 = new ts.h[]{lVar};
        f17127l0 = new a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        r0.b bVar = this.f17129f0;
        if (bVar != null) {
            uj.i iVar = (uj.i) new r0(this, bVar).a(uj.i.class);
            Intrinsics.checkNotNullParameter(iVar, "<set-?>");
            this.g0 = iVar;
            uj.i u02 = u0();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            hr.s sVar = new hr.s(u02.f32650s.y(400L, timeUnit).i(x().getInteger(R.integer.delay_ripple), timeUnit).r(vq.b.a()), new m(this));
            Intrinsics.checkNotNullExpressionValue(sVar, "filter(...)");
            cr.k h = or.c.h(sVar, null, null, new n(this), 3);
            xq.a aVar = this.f17131i0;
            or.a.a(h, aVar);
            h0 r10 = u0().f32651t.r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            or.a.a(or.c.h(r10, null, null, new o(this), 3), aVar);
            hr.s sVar2 = new hr.s(u0().s().r(vq.b.a()), p.f17137a);
            Intrinsics.checkNotNullExpressionValue(sVar2, "filter(...)");
            or.a.a(or.c.h(sVar2, null, null, new q(this), 3), aVar);
            f0 source1 = u0().s();
            a0 source2 = u0().f32648q.H0();
            Intrinsics.checkNotNullParameter(source1, "source1");
            Intrinsics.checkNotNullParameter(source2, "source2");
            a7.g gVar = a7.g.f358y;
            Objects.requireNonNull(source2, "source2 is null");
            wq.j C = wq.j.C(new a.C0063a(gVar), wq.e.f34873a, source1, source2);
            Intrinsics.checkNotNullExpressionValue(C, "Observable.zip(source1, …> { t1, t2 -> t1 to t2 })");
            hr.s sVar3 = new hr.s(C.r(vq.b.a()), r.f17139a);
            Intrinsics.checkNotNullExpressionValue(sVar3, "filter(...)");
            or.a.a(or.c.h(sVar3, null, null, new s(this), 3), aVar);
            int i10 = cn.G;
            DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
            cn cnVar = (cn) h1.v.Y(inflater, R.layout.fragment_notification_setting, viewGroup, false, null);
            Intrinsics.checkNotNullExpressionValue(cnVar, "inflate(...)");
            this.f17130h0.b(this, f17128m0[0], cnVar);
            t0().C.setOnClickListener(new f4.d(this, 6));
            lj.o.f(this).setSupportActionBar(t0().F);
            t0().F.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
            return t0().f15082e;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f17131i0.d();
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
    public final void V() {
        int i10;
        float b9;
        this.M = true;
        boolean a10 = new h0.r(g0()).a();
        u0().f32649r.s(a10);
        if (!a10) {
            for (uj.f fVar : uj.f.values()) {
                u0().u.put(Integer.valueOf(fVar.getDeliverySegmentId()), Boolean.TRUE);
            }
        }
        ConstraintLayout notificationPermissionLayout = t0().D;
        Intrinsics.checkNotNullExpressionValue(notificationPermissionLayout, "notificationPermissionLayout");
        if (!u0().f32649r.f15069b) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        notificationPermissionLayout.setVisibility(i10);
        RecyclerView recyclerView = t0().E;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        if (u0().f32649r.f15069b) {
            b9 = 0.0f;
        } else {
            b9 = lj.k.b(16);
        }
        lj.b.r(recyclerView, b9);
        RecyclerView recyclerView2 = t0().E;
        Intrinsics.checkNotNullExpressionValue(recyclerView2, "recyclerView");
        gp.e<gp.h> eVar = this.f17132j0;
        recyclerView2.setAdapter(eVar);
        recyclerView2.getContext();
        recyclerView2.setLayoutManager(new LinearLayoutManager(1));
        eVar.F();
        gp.l lVar = new gp.l();
        this.f17133k0 = lVar;
        uj.i u02 = u0();
        a0 I4 = u02.f32648q.I4();
        uj.h hVar = new uj.h(u02);
        I4.getClass();
        f0 f0Var = new f0(I4, hVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        h0 r10 = new i0(f0Var).r(vq.b.a());
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        or.a.a(or.c.h(r10, null, null, new t(lVar, u02), 3), this.f17131i0);
        gp.l lVar2 = this.f17133k0;
        if (lVar2 != null) {
            eVar.D(lVar2);
            if (u0().f32649r.f15069b) {
                u0().f32648q.m1();
                return;
            }
            for (uj.f fVar2 : uj.f.values()) {
                gp.l lVar3 = this.f17133k0;
                if (lVar3 != null) {
                    lVar3.q(new u(u0(), fVar2));
                } else {
                    Intrinsics.k("section");
                    throw null;
                }
            }
            return;
        }
        Intrinsics.k("section");
        throw null;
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

    public final androidx.appcompat.app.b s0(final gk.n nVar, final Integer num) {
        String str;
        b.a aVar = new b.a(g0(), R.style.CustomDialog);
        aVar.b(R.string.text_system_error);
        Resources resources = x();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        nVar.getClass();
        Intrinsics.checkNotNullParameter(resources, "resources");
        Integer num2 = nVar.f14836b;
        if (num2 != null) {
            num2.intValue();
            StringBuilder sb2 = new StringBuilder();
            int intValue = num2.intValue();
            String str2 = nVar.f14837c;
            sb2.append(resources.getString(intValue, str2));
            if (o0.f(str2)) {
                sb2.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
                sb2.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
                sb2.append("HTTP: " + str2);
            }
            str = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        } else {
            str = null;
        }
        aVar.f2134a.f2115f = str;
        b.a negativeButton = aVar.setNegativeButton(R.string.text_ok, new DialogInterface.OnClickListener() { // from class: in.j
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                l.a aVar2 = l.f17127l0;
                gk.n errorData = nVar;
                Intrinsics.checkNotNullParameter(errorData, "$errorData");
                l this$0 = this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Integer num3 = num;
                boolean z10 = false;
                if (num3 != null && errorData.h == o.a.NOTIFICATION_SETTING_UPDATE) {
                    uj.i u02 = this$0.u0();
                    int intValue2 = num3.intValue();
                    Integer valueOf = Integer.valueOf(intValue2);
                    h1.m<Integer, Boolean> mVar = u02.u;
                    Boolean orDefault = mVar.getOrDefault(valueOf, null);
                    Integer valueOf2 = Integer.valueOf(intValue2);
                    if (orDefault == null || !orDefault.booleanValue()) {
                        z10 = true;
                    }
                    mVar.put(valueOf2, Boolean.valueOf(z10));
                } else if (errorData.h == o.a.NOTIFICATION_SETTING_GET) {
                    for (uj.f fVar : uj.f.values()) {
                        gp.l lVar = this$0.f17133k0;
                        if (lVar != null) {
                            lVar.q(new u(this$0.u0(), fVar));
                        } else {
                            Intrinsics.k("section");
                            throw null;
                        }
                    }
                    this$0.u0().f32649r.s(false);
                }
                dialogInterface.dismiss();
            }
        });
        if (nVar.h == o.a.NOTIFICATION_SETTING_GET) {
            androidx.appcompat.app.b create = negativeButton.setPositiveButton(R.string.text_retry, new j0(this, 2)).create();
            create.setOnShowListener(new k(0));
            return create;
        }
        return negativeButton.create();
    }

    public final cn t0() {
        return (cn) this.f17130h0.a(this, f17128m0[0]);
    }

    @NotNull
    public final uj.i u0() {
        uj.i iVar = this.g0;
        if (iVar != null) {
            return iVar;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
