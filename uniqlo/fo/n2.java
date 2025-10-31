package fo;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.uniqlo.sg.catalogue.R;
import ij.xb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class n2 extends hp.a<xb> {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f14169g = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14170d;

    /* renamed from: e, reason: collision with root package name */
    public xb f14171e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public ArrayList f14172f;

    public n2(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14170d = viewModel;
        this.f14172f = new ArrayList();
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_sizes;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof n2;
    }

    @Override // hp.a
    public final void w(xb xbVar, int i10) {
        xb viewBinding = xbVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14170d);
        gp.e eVar = new gp.e();
        eVar.f14956e = new a1.b(this, 14);
        RecyclerView recyclerView = viewBinding.G;
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setAdapter(eVar);
        this.f14171e = viewBinding;
        y(this.f14172f);
    }

    public final void y(@NotNull List<xl.x0> items) {
        String str;
        boolean z10;
        boolean z11;
        RecyclerView.f fVar;
        gp.e eVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView.n nVar;
        RecyclerView recyclerView3;
        xl.j jVar;
        Collection<xl.i> collection;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        Boolean bool;
        Boolean bool2;
        Map<String, xl.i> map;
        Map<String, xl.j> map2;
        RecyclerView recyclerView4;
        Intrinsics.checkNotNullParameter(items, "items");
        List<xl.x0> list = items;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (true ^ ((xl.x0) obj).f36170e) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        wl.i1 i1Var = this.f14170d;
        LinkedHashMap linkedHashMap = i1Var.C4;
        xl.e0 e0Var = i1Var.f34565j1.f15070b;
        Context context = null;
        if (e0Var != null) {
            str = e0Var.f35858b;
        } else {
            str = null;
        }
        xl.h hVar = (xl.h) linkedHashMap.get(str);
        this.f14172f = zr.z.O(items);
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String str2 = ((xl.x0) it.next()).f36167b;
                if (str2 == null) {
                    str2 = "";
                }
                if (str2.length() > 3) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    z11 = true;
                    break;
                }
            }
        }
        z11 = false;
        xb xbVar = this.f14171e;
        if (xbVar != null && (recyclerView4 = xbVar.G) != null) {
            fVar = recyclerView4.getAdapter();
        } else {
            fVar = null;
        }
        if (fVar instanceof gp.e) {
            eVar = (gp.e) fVar;
        } else {
            eVar = null;
        }
        if (eVar != null) {
            ArrayList arrayList2 = new ArrayList(zr.q.i(list));
            for (xl.x0 x0Var : list) {
                if (hVar != null && (map2 = hVar.f35905c) != null) {
                    jVar = map2.get(x0Var.f36168c);
                } else {
                    jVar = null;
                }
                if (jVar != null && (map = jVar.f35929c) != null) {
                    collection = map.values();
                } else {
                    collection = null;
                }
                if (hVar != null && (bool2 = hVar.f35904b) != null) {
                    z12 = bool2.booleanValue();
                } else {
                    z12 = false;
                }
                if (jVar != null && (bool = jVar.f35928b) != null) {
                    z13 = bool.booleanValue();
                } else {
                    z13 = false;
                }
                if (collection != null) {
                    Collection<xl.i> collection2 = collection;
                    if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                        Iterator it2 = collection2.iterator();
                        while (it2.hasNext()) {
                            if (((xl.i) it2.next()).f35910b) {
                                z14 = true;
                                break;
                            }
                        }
                    }
                }
                z14 = false;
                if (!z12 && !z13 && !z14) {
                    z15 = false;
                } else {
                    z15 = true;
                }
                arrayList2.add(new f3(x0Var, z11, i1Var, Boolean.valueOf(z15)));
            }
            eVar.L(arrayList2);
        }
        xb xbVar2 = this.f14171e;
        if (xbVar2 != null) {
            recyclerView = xbVar2.G;
        } else {
            recyclerView = null;
        }
        if (recyclerView != null) {
            if (z11) {
                if (xbVar2 != null && (recyclerView3 = xbVar2.G) != null) {
                    recyclerView3.getContext();
                }
                nVar = new GridLayoutManager(3);
            } else {
                xb xbVar3 = this.f14171e;
                if (xbVar3 != null && (recyclerView2 = xbVar3.G) != null) {
                    context = recyclerView2.getContext();
                }
                FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(context);
                flexboxLayoutManager.f1(0);
                nVar = flexboxLayoutManager;
            }
            recyclerView.setLayoutManager(nVar);
        }
    }
}
