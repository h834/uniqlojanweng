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
import ij.gm;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ms.z;
import org.jetbrains.annotations.NotNull;

/* compiled from: IqChatSettingFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public class f extends Fragment implements ie0, je0 {

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public static final a f17111l0;

    /* renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f17112m0;

    /* renamed from: f0, reason: collision with root package name */
    public r0.b f17113f0;
    public q8.w g0;

    /* renamed from: h0, reason: collision with root package name */
    public uj.e f17114h0;

    /* renamed from: i0, reason: collision with root package name */
    @NotNull
    public final an.i f17115i0 = an.j.a(this);

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final xq.a f17116j0 = new xq.a();

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final gp.e<gp.h> f17117k0 = new gp.e<>();

    /* compiled from: IqChatSettingFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    static {
        ms.l lVar = new ms.l(f.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentIqChatSettingBinding;");
        z.f23717a.getClass();
        f17112m0 = new ts.h[]{lVar};
        f17111l0 = new a();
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
        r0.b bVar = this.f17113f0;
        if (bVar != null) {
            uj.e eVar = (uj.e) new r0(this, bVar).a(uj.e.class);
            Intrinsics.checkNotNullParameter(eVar, "<set-?>");
            this.f17114h0 = eVar;
            if (eVar != null) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                or.a.a(or.c.h(a0.a.g(eVar.f32644e.y(400L, timeUnit).i(x().getInteger(R.integer.delay_ripple), timeUnit), "observeOn(...)"), null, null, new g(this), 3), this.f17116j0);
                int i10 = gm.E;
                DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
                gm gmVar = (gm) h1.v.Y(inflater, R.layout.fragment_iq_chat_setting, viewGroup, false, null);
                Intrinsics.checkNotNullExpressionValue(gmVar, "inflate(...)");
                this.f17115i0.b(this, f17112m0[0], gmVar);
                lj.o.f(this).setSupportActionBar(s0().D);
                s0().D.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
                RecyclerView recyclerView = s0().C;
                Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
                gp.e<gp.h> eVar2 = this.f17117k0;
                recyclerView.setAdapter(eVar2);
                recyclerView.getContext();
                recyclerView.setLayoutManager(new LinearLayoutManager(1));
                if (eVar2.m() == 0) {
                    gp.l lVar = new gp.l();
                    uj.e eVar3 = this.f17114h0;
                    if (eVar3 != null) {
                        q8.w wVar = this.g0;
                        if (wVar != null) {
                            or.c.h(wVar.y(), null, null, new h(lVar, eVar3), 3);
                            eVar2.D(lVar);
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

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f17116j0.d();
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

    public final gm s0() {
        return (gm) this.f17115i0.a(this, f17112m0[0]);
    }
}
