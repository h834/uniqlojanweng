package y4;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.z0;
import java.util.ArrayList;
import y4.w;

/* compiled from: FragmentTransitionSupport.java */
/* loaded from: classes.dex */
public class k extends z0 {

    /* compiled from: FragmentTransitionSupport.java */
    /* loaded from: classes.dex */
    public class b extends w.c {
    }

    @Override // androidx.fragment.app.z0
    public final void a(View view, Object obj) {
        ((w) obj).c(view);
    }

    @Override // androidx.fragment.app.z0
    public final void b(ArrayList arrayList, Object obj) {
        boolean z10;
        w wVar;
        w wVar2 = (w) obj;
        if (wVar2 == null) {
            return;
        }
        int i10 = 0;
        if (wVar2 instanceof b0) {
            b0 b0Var = (b0) wVar2;
            int size = b0Var.H.size();
            while (i10 < size) {
                if (i10 >= 0 && i10 < b0Var.H.size()) {
                    wVar = b0Var.H.get(i10);
                } else {
                    wVar = null;
                }
                b(arrayList, wVar);
                i10++;
            }
            return;
        }
        if (z0.h(wVar2.f36632e) && z0.h(null) && z0.h(null)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 && z0.h(wVar2.f36633f)) {
            int size2 = arrayList.size();
            while (i10 < size2) {
                wVar2.c((View) arrayList.get(i10));
                i10++;
            }
        }
    }

    @Override // androidx.fragment.app.z0
    public final void c(ViewGroup viewGroup, Object obj) {
        a0.a(viewGroup, (w) obj);
    }

    @Override // androidx.fragment.app.z0
    public final boolean e(Object obj) {
        return obj instanceof w;
    }

    @Override // androidx.fragment.app.z0
    public final Object f(Object obj) {
        if (obj != null) {
            return ((w) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.z0
    public final Object i(Object obj, Object obj2, Object obj3) {
        w wVar = (w) obj;
        w wVar2 = (w) obj2;
        w wVar3 = (w) obj3;
        if (wVar != null && wVar2 != null) {
            b0 b0Var = new b0();
            b0Var.L(wVar);
            b0Var.L(wVar2);
            b0Var.I = false;
            wVar = b0Var;
        } else if (wVar == null) {
            if (wVar2 != null) {
                wVar = wVar2;
            } else {
                wVar = null;
            }
        }
        if (wVar3 != null) {
            b0 b0Var2 = new b0();
            if (wVar != null) {
                b0Var2.L(wVar);
            }
            b0Var2.L(wVar3);
            return b0Var2;
        }
        return wVar;
    }

    @Override // androidx.fragment.app.z0
    public final Object j(Object obj, Object obj2) {
        b0 b0Var = new b0();
        if (obj != null) {
            b0Var.L((w) obj);
        }
        b0Var.L((w) obj2);
        return b0Var;
    }

    @Override // androidx.fragment.app.z0
    public final void k(Object obj, View view, ArrayList<View> arrayList) {
        ((w) obj).b(new a(view, arrayList));
    }

    @Override // androidx.fragment.app.z0
    public final void l(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((w) obj).b(new l(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // androidx.fragment.app.z0
    public final void m(View view, Object obj) {
        if (view != null) {
            z0.g(view, new Rect());
            ((w) obj).E(new j());
        }
    }

    @Override // androidx.fragment.app.z0
    public final void n(Object obj, Rect rect) {
        ((w) obj).E(new b());
    }

    @Override // androidx.fragment.app.z0
    public final void o(@NonNull Object obj, @NonNull r0.e eVar, @NonNull androidx.fragment.app.m mVar) {
        w wVar = (w) obj;
        eVar.b(new m(wVar));
        wVar.b(new n(mVar));
    }

    @Override // androidx.fragment.app.z0
    public final void p(Object obj, View view, ArrayList<View> arrayList) {
        b0 b0Var = (b0) obj;
        ArrayList<View> arrayList2 = b0Var.f36633f;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            z0.d(arrayList.get(i10), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(arrayList, b0Var);
    }

    @Override // androidx.fragment.app.z0
    public final void q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        b0 b0Var = (b0) obj;
        if (b0Var != null) {
            ArrayList<View> arrayList3 = b0Var.f36633f;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            s(b0Var, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.z0
    public final Object r(Object obj) {
        if (obj == null) {
            return null;
        }
        b0 b0Var = new b0();
        b0Var.L((w) obj);
        return b0Var;
    }

    public final void s(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        boolean z10;
        int size;
        w wVar;
        w wVar2 = (w) obj;
        int i10 = 0;
        if (wVar2 instanceof b0) {
            b0 b0Var = (b0) wVar2;
            int size2 = b0Var.H.size();
            while (i10 < size2) {
                if (i10 >= 0 && i10 < b0Var.H.size()) {
                    wVar = b0Var.H.get(i10);
                } else {
                    wVar = null;
                }
                s(wVar, arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (z0.h(wVar2.f36632e) && z0.h(null) && z0.h(null)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            ArrayList<View> arrayList3 = wVar2.f36633f;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                if (arrayList2 == null) {
                    size = 0;
                } else {
                    size = arrayList2.size();
                }
                while (i10 < size) {
                    wVar2.c(arrayList2.get(i10));
                    i10++;
                }
                int size3 = arrayList.size();
                while (true) {
                    size3--;
                    if (size3 >= 0) {
                        wVar2.z(arrayList.get(size3));
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* compiled from: FragmentTransitionSupport.java */
    /* loaded from: classes.dex */
    public class a implements w.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f36578a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f36579b;

        public a(View view, ArrayList arrayList) {
            this.f36578a = view;
            this.f36579b = arrayList;
        }

        @Override // y4.w.d
        public final void c(@NonNull w wVar) {
            wVar.y(this);
            this.f36578a.setVisibility(8);
            ArrayList arrayList = this.f36579b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) arrayList.get(i10)).setVisibility(0);
            }
        }

        @Override // y4.w.d
        public final void d(@NonNull w wVar) {
            wVar.y(this);
            wVar.b(this);
        }

        @Override // y4.w.d
        public final void a() {
        }

        @Override // y4.w.d
        public final void b() {
        }

        @Override // y4.w.d
        public final void e() {
        }
    }
}
