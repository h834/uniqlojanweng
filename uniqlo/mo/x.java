package mo;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.viewpager2.widget.ViewPager2;
import com.uniqlo.ja.catalogue.util.shiftindicator.HorizontalDotsIndicator;
import com.uniqlo.sg.catalogue.R;
import ek.u0;
import ij.ct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: MediaCarouselPagerList.kt */
/* loaded from: classes2.dex */
public final class x extends ip.a<ct> implements sn.o {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f23457k = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final u0 f23458d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final Context f23459e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final zl.c f23460f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final OkHttpClient f23461g;
    public w h;

    /* renamed from: i, reason: collision with root package name */
    public gp.e<?> f23462i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f23463j;

    public x(@NotNull u0 data, @NotNull Context context, @NotNull zl.c viewModel, @NotNull OkHttpClient videoOkHttpClient) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        this.f23458d = data;
        this.f23459e = context;
        this.f23460f = viewModel;
        this.f23461g = videoOkHttpClient;
    }

    @Override // sn.o
    public final void a() {
        v vVar;
        gp.e<?> eVar = this.f23462i;
        if (eVar != null) {
            int m4 = eVar.m();
            for (int i10 = 0; i10 < m4; i10++) {
                gp.i I = eVar.I(i10);
                if (I instanceof v) {
                    vVar = (v) I;
                } else {
                    vVar = null;
                }
                if (vVar != null) {
                    dn.b bVar = vVar.f23449i;
                    if (bVar != null) {
                        bVar.b();
                    }
                    vVar.f23449i = null;
                }
            }
        }
    }

    @Override // sn.o
    public final void b() {
        y(false);
    }

    @Override // sn.o
    public final void c(boolean z10) {
        v vVar;
        gp.e<?> eVar = this.f23462i;
        if (eVar != null) {
            int m4 = eVar.m();
            for (int i10 = 0; i10 < m4; i10++) {
                gp.i I = eVar.I(i10);
                if (I instanceof v) {
                    vVar = (v) I;
                } else {
                    vVar = null;
                }
                if (vVar != null) {
                    vVar.f23451k = z10;
                    vVar.f23450j = z10;
                    vVar.z();
                }
            }
            eVar.p();
        }
    }

    @Override // gp.i
    public final int e() {
        return R.layout.plp_media_carousel_list;
    }

    @Override // sn.o
    public final void f() {
        if (this.f23463j) {
            y(true);
        }
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (super.s(other) && (other instanceof x)) {
            if (Intrinsics.a(this.f23458d, ((x) other).f23458d)) {
                return true;
            }
        }
        return false;
    }

    @Override // gp.i
    public final void t(gp.h hVar) {
        ip.b viewHolder = (ip.b) hVar;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.f23463j = true;
        y(true);
        w wVar = this.h;
        if (wVar != null) {
            T t7 = viewHolder.f17451x;
            ((ct) t7).I.e(wVar);
            ((ct) t7).I.a(wVar);
        }
    }

    @Override // gp.i
    public final void u(gp.h hVar) {
        ip.b viewHolder = (ip.b) hVar;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.f23463j = false;
        y(false);
        w wVar = this.h;
        if (wVar != null) {
            ((ct) viewHolder.f17451x).I.e(wVar);
        }
    }

    @Override // gp.i
    public final void v(gp.h hVar) {
        ip.b viewHolder = (ip.b) hVar;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.v(viewHolder);
        a();
    }

    @Override // ip.a
    public final void w(ct ctVar, int i10) {
        int i11;
        String str;
        boolean z10;
        boolean z11;
        gp.e<?> eVar;
        gp.e<?> eVar2;
        ct viewBinding = ctVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        if (viewBinding != null) {
            u0 u0Var = this.f23458d;
            viewBinding.n0(u0Var.f13234c);
            this.f23462i = new gp.e<>();
            boolean z12 = u0Var.f13233b;
            List<ek.o> list = u0Var.f13239p;
            if (list != null) {
                i11 = list.size();
            } else {
                i11 = 0;
            }
            ViewPager2 viewPager = viewBinding.I;
            Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
            if (z12) {
                str = "h,1:1";
            } else {
                str = "h,3:4";
            }
            ViewGroup.LayoutParams layoutParams = viewPager.getLayoutParams();
            Intrinsics.d(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            bVar.G = str;
            viewPager.setLayoutParams(bVar);
            viewBinding.p0(Boolean.valueOf(z12));
            viewBinding.G.setOnClickListener(new s9.b(viewBinding, 5));
            viewBinding.D.setOnClickListener(new f4.d(viewBinding, 12));
            fk.d dVar = u0Var.f13234c;
            if (dVar != null) {
                Context context = this.f23459e;
                ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(context.getResources().getDimensionPixelSize(dVar.getIconWidth()), context.getResources().getDimensionPixelSize(dVar.getIconHeight()));
                viewBinding.F.setLayoutParams(layoutParams2);
                viewBinding.C.setLayoutParams(layoutParams2);
            }
            viewPager.setAdapter(this.f23462i);
            int i12 = 1;
            viewPager.setNestedScrollingEnabled(true);
            Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
            HorizontalDotsIndicator dotsIndicator = viewBinding.E;
            dotsIndicator.setViewPager2(viewPager);
            w wVar = new w(viewPager, viewBinding, this);
            this.h = wVar;
            viewPager.a(wVar);
            List<ek.o> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10 && list.size() != 1) {
                Intrinsics.checkNotNullExpressionValue(dotsIndicator, "dotsIndicator");
                s0.i(dotsIndicator);
            } else {
                Intrinsics.checkNotNullExpressionValue(dotsIndicator, "dotsIndicator");
                s0.g(dotsIndicator);
            }
            if (list != null) {
                if (i11 == 1) {
                    ek.o oVar = (ek.o) zr.z.v(list);
                    if (oVar != null && (eVar2 = this.f23462i) != null) {
                        eVar2.D(new v(oVar, this.f23459e, this.f23461g, this.f23460f, z12));
                    }
                } else if (i11 > 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(zr.z.A(list));
                    Iterator<ek.o> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next());
                    }
                    arrayList.add(zr.z.t(list));
                    int size = arrayList.size();
                    for (int i13 = 0; i13 < size; i13++) {
                        ek.o oVar2 = (ek.o) zr.z.w(i13, arrayList);
                        if (oVar2 != null && (eVar = this.f23462i) != null) {
                            eVar.D(new v(oVar2, this.f23459e, this.f23461g, this.f23460f, z12));
                        }
                    }
                }
                z11 = false;
                if (i11 <= 1) {
                    i12 = 0;
                }
                viewPager.c(i12, false);
            } else {
                z11 = false;
            }
            this.f23463j = z11;
            return;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // ip.a
    public final ct x(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i10 = ct.N;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        ct ctVar = (ct) h1.v.s(R.layout.plp_media_carousel_list, view, null);
        Intrinsics.checkNotNullExpressionValue(ctVar, "bind(...)");
        return ctVar;
    }

    public final void y(boolean z10) {
        v vVar;
        gp.e<?> eVar = this.f23462i;
        if (eVar != null) {
            int m4 = eVar.m();
            for (int i10 = 0; i10 < m4; i10++) {
                gp.i I = eVar.I(i10);
                if (I instanceof v) {
                    vVar = (v) I;
                } else {
                    vVar = null;
                }
                if (vVar != null) {
                    vVar.f23450j = z10;
                    vVar.z();
                }
            }
        }
    }
}
