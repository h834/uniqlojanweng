package no;

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import ek.c0;
import ek.n0;
import ek.o;
import gp.i;
import ij.ms;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ms.x;
import org.jetbrains.annotations.NotNull;
import t2.m;
import zr.p;
import zr.u;
import zr.z;

/* compiled from: LineUpImagePlusTextList.kt */
/* loaded from: classes2.dex */
public final class b extends hp.a<ms> {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f24587o = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final c0 f24588d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final zl.c f24589e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final ArrayList f24590f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f24591g;
    public ms h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f24592i;

    /* renamed from: j, reason: collision with root package name */
    public int f24593j;

    /* renamed from: k, reason: collision with root package name */
    public int f24594k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final ArrayList<Integer> f24595l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f24596m;

    /* renamed from: n, reason: collision with root package name */
    public List<? extends o> f24597n;

    public b(@NotNull c0 imagePlusTextCollectionData, @NotNull zl.c viewModel) {
        Intrinsics.checkNotNullParameter(imagePlusTextCollectionData, "imagePlusTextCollectionData");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f24588d = imagePlusTextCollectionData;
        this.f24589e = viewModel;
        this.f24590f = new ArrayList();
        this.f24591g = true;
        this.f24595l = p.c(0, 1, 2, 3, 4, 5);
        this.f24596m = true;
    }

    public final void A(List<? extends o> list, int i10, int i11, RecyclerView recyclerView) {
        int i12;
        boolean z10;
        boolean z11;
        ArrayList arrayList = this.f24590f;
        arrayList.clear();
        int i13 = this.f24593j;
        if (list.size() <= 7) {
            int d5 = p.d(list);
            if (!this.f24592i && i11 == p.d(list)) {
                i10 = p.d(list);
            }
            if (d5 >= 0) {
                int i14 = 0;
                while (true) {
                    if (i14 == i10) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    arrayList.add(new d(z11, this.f24591g));
                    if (i14 == d5) {
                        break;
                    } else {
                        i14++;
                    }
                }
            }
            RecyclerView.f adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.p();
                return;
            }
            return;
        }
        if (!this.f24596m && !this.f24592i) {
            i12 = i11;
        } else {
            i12 = i10;
        }
        boolean z12 = this.f24592i;
        ArrayList<Integer> arrayList2 = this.f24595l;
        if ((!z12 && i11 == p.d(list)) || (this.f24592i && i12 == p.d(list))) {
            i13 = p.d(list);
            arrayList2.clear();
            this.f24596m = false;
            u.l(kotlin.ranges.f.c(list.size() - 6, list.size()), arrayList2);
        } else {
            boolean z13 = this.f24592i;
            if ((!z13 && i10 == 0) || (z13 && i12 == 0)) {
                arrayList2.clear();
                this.f24596m = true;
                u.l(kotlin.ranges.f.c(0, 6), arrayList2);
                i13 = 0;
            } else if (i12 != this.f24594k) {
                if (!this.f24591g) {
                    if (i12 == ((Number) z.A(arrayList2)).intValue() && i12 < p.d(list)) {
                        if (arrayList2.size() == 7 && i12 < p.d(list)) {
                            if (Build.VERSION.SDK_INT >= 35) {
                                arrayList2.removeFirst();
                            } else {
                                arrayList2.remove((Object) 0);
                            }
                            arrayList2.add(Integer.valueOf(((Number) z.A(arrayList2)).intValue() + 1));
                        } else if (arrayList2.size() < 7 && i12 == ((Number) z.A(arrayList2)).intValue()) {
                            arrayList2.add(Integer.valueOf(((Number) z.A(arrayList2)).intValue() + 1));
                        }
                    }
                } else if (i12 == ((Number) z.t(arrayList2)).intValue() && ((Number) z.t(arrayList2)).intValue() >= 1) {
                    if (arrayList2.size() == 7 && i12 > 0) {
                        if (Build.VERSION.SDK_INT >= 35) {
                            arrayList2.removeLast();
                        } else {
                            arrayList2.remove(Integer.valueOf(arrayList2.size() - 1));
                        }
                        arrayList2.add(0, Integer.valueOf(((Number) z.t(arrayList2)).intValue() - 1));
                    } else if (arrayList2.size() < 7 && i12 == ((Number) z.t(arrayList2)).intValue()) {
                        arrayList2.add(0, Integer.valueOf(((Number) z.t(arrayList2)).intValue() - 1));
                    }
                }
                i13 = i12;
            }
        }
        this.f24594k = i12;
        int size = list.size();
        if (size >= 0) {
            int i15 = 0;
            while (true) {
                if (arrayList2.contains(Integer.valueOf(i15))) {
                    if (i15 == i13) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    arrayList.add(new d(z10, this.f24591g));
                }
                if (i15 == size) {
                    break;
                } else {
                    i15++;
                }
            }
        }
        RecyclerView.f adapter2 = recyclerView.getAdapter();
        if (adapter2 != null) {
            adapter2.p();
        }
        this.f24593j = i13;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.line_up_image_plus_text_collection;
    }

    @Override // gp.i
    public final boolean s(@NotNull i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof b;
    }

    @Override // hp.a
    public final void w(ms msVar, int i10) {
        int i11;
        int i12;
        o oVar;
        ms viewBinding = msVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        Intrinsics.checkNotNullParameter(viewBinding, "<set-?>");
        this.h = viewBinding;
        c0 c0Var = this.f24588d;
        List<o> list = c0Var.f13030a;
        this.f24597n = list;
        if (list != null) {
            i11 = list.size();
        } else {
            i11 = 0;
        }
        if (i11 > 3) {
            this.f24592i = Intrinsics.a(c0Var.f13032c, Boolean.TRUE);
        }
        ArrayList arrayList = this.f24590f;
        List<? extends o> list2 = this.f24597n;
        if (list2 != null) {
            i12 = list2.size();
        } else {
            i12 = 0;
        }
        viewBinding.D.setAdapter(new c(i12, arrayList));
        RecyclerView recyclerView = viewBinding.C;
        recyclerView.getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setHasFixedSize(false);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setOnFlingListener(null);
        List<? extends o> list3 = this.f24597n;
        zl.c cVar = this.f24589e;
        if (list3 != null) {
            recyclerView.setAdapter(new f(list3, cVar, this.f24592i));
        }
        x xVar = new x();
        x xVar2 = new x();
        recyclerView.post(new m(this, xVar, xVar2, viewBinding, 2));
        recyclerView.i(new a(this, linearLayoutManager, viewBinding, xVar, xVar2));
        List<? extends o> list4 = this.f24597n;
        if (list4 != null && (oVar = (o) z.v(list4)) != null && lj.g.a(cVar.f38766j1) == null) {
            lj.g.d(cVar.f38766j1, (n0) oVar);
        }
    }

    public final int y(List<? extends o> list) {
        ms msVar = this.h;
        if (msVar != null) {
            RecyclerView.n layoutManager = msVar.C.getLayoutManager();
            Intrinsics.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int W0 = ((LinearLayoutManager) layoutManager).W0();
            if (this.f24592i) {
                return W0 % list.size();
            }
            return W0;
        }
        Intrinsics.k("viewBinding");
        throw null;
    }

    public final int z(List<? extends o> list) {
        ms msVar = this.h;
        if (msVar != null) {
            RecyclerView.n layoutManager = msVar.C.getLayoutManager();
            Intrinsics.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int i10 = -1;
            View c12 = linearLayoutManager.c1(linearLayoutManager.H() - 1, -1, true, false);
            if (c12 != null) {
                i10 = RecyclerView.n.O(c12);
            }
            if (this.f24592i) {
                return i10 % list.size();
            }
            return i10;
        }
        Intrinsics.k("viewBinding");
        throw null;
    }
}
