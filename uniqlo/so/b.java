package so;

import a0.f;
import an.i;
import an.j;
import an.l1;
import an.s1;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jakewharton.processphoenix.ProcessPhoenix;
import com.uniqlo.sg.catalogue.R;
import fm.d;
import gp.e;
import h1.g;
import h1.v;
import hr.h0;
import ij.co;
import ir.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o;
import ms.l;
import ms.z;
import or.c;
import org.jetbrains.annotations.NotNull;
import ts.h;
import zr.k;
import zr.q;

/* compiled from: RegionSettingFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class b extends Fragment implements ie0 {

    /* renamed from: k0, reason: collision with root package name */
    public static final /* synthetic */ h<Object>[] f31302k0;

    /* renamed from: f0, reason: collision with root package name */
    public r0.b f31303f0;
    public l1 g0;

    /* renamed from: h0, reason: collision with root package name */
    public d f31304h0;

    /* renamed from: i0, reason: collision with root package name */
    @NotNull
    public final i f31305i0 = j.a(this);

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final xq.a f31306j0 = new xq.a();

    /* compiled from: RegionSettingFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<s1, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e<gp.h> f31307a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b f31308b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e<gp.h> eVar, b bVar) {
            super(1);
            this.f31307a = eVar;
            this.f31308b = bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(s1 s1Var) {
            boolean z10;
            s1 current = s1Var;
            Intrinsics.checkNotNullParameter(current, "current");
            b bVar = this.f31308b;
            if (bVar.f31304h0 != null) {
                List<s1> b9 = k.b(s1.values());
                ArrayList arrayList = new ArrayList(q.i(b9));
                for (s1 s1Var2 : b9) {
                    if (s1Var2 == current) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    d dVar = bVar.f31304h0;
                    if (dVar != null) {
                        arrayList.add(new so.a(s1Var2, z10, dVar));
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
                this.f31307a.L(arrayList);
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: RegionSettingFragment.kt */
    /* renamed from: so.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0436b extends ms.j implements Function1<s1, Unit> {
        public C0436b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(s1 s1Var) {
            l1 l1Var = b.this.g0;
            if (l1Var != null) {
                Context context = l1Var.f1579a.get();
                if (context != null) {
                    int i10 = ProcessPhoenix.f10505a;
                    Intent[] intentArr = new Intent[1];
                    Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
                    intent.addFlags(268468224);
                    intent.addCategory("android.intent.category.DEFAULT");
                    String packageName = context.getPackageName();
                    Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent, 0).iterator();
                    while (it.hasNext()) {
                        ActivityInfo activityInfo = it.next().activityInfo;
                        if (activityInfo.packageName.equals(packageName)) {
                            intent.setComponent(new ComponentName(packageName, activityInfo.name));
                            intentArr[0] = intent;
                            Intent intent2 = new Intent(context, (Class<?>) ProcessPhoenix.class);
                            intent2.addFlags(268435456);
                            intent2.putParcelableArrayListExtra("phoenix_restart_intents", new ArrayList<>(Arrays.asList(intentArr)));
                            context.startActivity(intent2);
                            if (context instanceof Activity) {
                                ((Activity) context).finish();
                            }
                            Runtime.getRuntime().exit(0);
                        }
                    }
                    throw new IllegalStateException(f.i("Unable to determine default activity for ", packageName, ". Does an activity specify the DEFAULT category in its intent filter?"));
                }
                return Unit.f21786a;
            }
            Intrinsics.k("processHelper");
            throw null;
        }
    }

    static {
        l lVar = new l(b.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentRegionSettingBinding;");
        z.f23717a.getClass();
        f31302k0 = new h[]{lVar};
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f31303f0;
        if (bVar != null) {
            this.f31304h0 = (d) new r0(this, bVar).a(d.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = co.F;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        co coVar = (co) v.Y(inflater, R.layout.fragment_region_setting, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(coVar, "inflate(...)");
        this.f31305i0.b(this, f31302k0[0], coVar);
        co s02 = s0();
        d dVar = this.f31304h0;
        if (dVar != null) {
            s02.n0(dVar);
            o.f(this).setSupportActionBar(s0().D);
            e eVar = new e();
            RecyclerView recyclerView = s0().C;
            recyclerView.setAdapter(eVar);
            g0();
            recyclerView.setLayoutManager(new LinearLayoutManager(1));
            d dVar2 = this.f31304h0;
            if (dVar2 != null) {
                p g4 = dVar2.f14014p.B0().g(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(g4, "observeOn(...)");
                cr.g d5 = c.d(g4, c.f26909b, new a(eVar, this));
                xq.a aVar = this.f31306j0;
                or.a.a(d5, aVar);
                d dVar3 = this.f31304h0;
                if (dVar3 != null) {
                    h0 r10 = dVar3.f14015q.r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                    or.a.a(c.h(r10, null, null, new C0436b(), 3), aVar);
                    return s0().f15082e;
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
    public final void O() {
        this.f31306j0.d();
        this.M = true;
    }

    public final co s0() {
        return (co) this.f31305i0.a(this, f31302k0[0]);
    }
}
