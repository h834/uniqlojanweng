package in;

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
import ij.op;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ms.z;
import org.jetbrains.annotations.NotNull;

/* compiled from: VideoSettingFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public class v extends Fragment implements ie0, je0 {

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public static final a f17145m0;

    /* renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f17146n0;

    /* renamed from: f0, reason: collision with root package name */
    public r0.b f17147f0;
    public q8.w g0;

    /* renamed from: h0, reason: collision with root package name */
    public uj.q f17148h0;

    /* renamed from: i0, reason: collision with root package name */
    @NotNull
    public final an.i f17149i0 = an.j.a(this);

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final xq.a f17150j0 = new xq.a();

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f17151k0 = new gp.e<>();

    /* renamed from: l0, reason: collision with root package name */
    public rk.d f17152l0;

    /* compiled from: VideoSettingFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    static {
        ms.l lVar = new ms.l(v.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentVideoSettingBinding;");
        z.f23717a.getClass();
        f17146n0 = new ts.h[]{lVar};
        f17145m0 = new a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f17147f0;
        if (bVar != null) {
            androidx.fragment.app.v f02 = f0();
            this.f17152l0 = (rk.d) a2.p.e(f02, "requireActivity(...)", f02, bVar, rk.d.class);
            l0();
            return;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        rk.d dVar = this.f17152l0;
        if (dVar != null) {
            dVar.t(1);
            r0.b bVar = this.f17147f0;
            if (bVar != null) {
                uj.q qVar = (uj.q) new r0(this, bVar).a(uj.q.class);
                Intrinsics.checkNotNullParameter(qVar, "<set-?>");
                this.f17148h0 = qVar;
                if (qVar != null) {
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    or.a.a(or.c.h(a0.a.g(qVar.f32662e.y(400L, timeUnit).i(x().getInteger(R.integer.delay_ripple), timeUnit), "observeOn(...)"), null, null, new w(this), 3), this.f17150j0);
                    int i10 = op.E;
                    DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
                    op opVar = (op) h1.v.Y(inflater, R.layout.fragment_video_setting, viewGroup, false, null);
                    Intrinsics.checkNotNullExpressionValue(opVar, "inflate(...)");
                    this.f17149i0.b(this, f17146n0[0], opVar);
                    lj.o.f(this).setSupportActionBar(s0().D);
                    s0().D.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
                    RecyclerView recyclerView = s0().C;
                    Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
                    gp.e<gp.h> eVar = this.f17151k0;
                    recyclerView.setAdapter(eVar);
                    recyclerView.getContext();
                    recyclerView.setLayoutManager(new LinearLayoutManager(1));
                    if (eVar.m() == 0) {
                        gp.l lVar = new gp.l();
                        uj.q qVar2 = this.f17148h0;
                        if (qVar2 != null) {
                            q8.w wVar = this.g0;
                            if (wVar != null) {
                                or.c.h(wVar.i(), null, null, new x(lVar, qVar2), 3);
                                eVar.D(lVar);
                            } else {
                                Intrinsics.k("commonPreferencesDataManager");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    }
                    return s0().f15082e;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
        Intrinsics.k("bottomNavigationViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f17150j0.d();
        rk.d dVar = this.f17152l0;
        if (dVar != null) {
            dVar.t(-1);
            this.M = true;
        } else {
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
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

    public final op s0() {
        return (op) this.f17149i0.a(this, f17146n0[0]);
    }
}
