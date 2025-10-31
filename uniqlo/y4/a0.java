package y4;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import y4.w;

/* compiled from: TransitionManager.java */
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public static final y4.a f36512a = new y4.a();

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadLocal<WeakReference<w.b<ViewGroup, ArrayList<w>>>> f36513b = new ThreadLocal<>();

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList<ViewGroup> f36514c = new ArrayList<>();

    public static void a(@NonNull ViewGroup viewGroup, w wVar) {
        ArrayList<ViewGroup> arrayList = f36514c;
        if (!arrayList.contains(viewGroup)) {
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            if (e0.g.c(viewGroup)) {
                arrayList.add(viewGroup);
                if (wVar == null) {
                    wVar = f36512a;
                }
                w clone = wVar.clone();
                ArrayList<w> orDefault = b().getOrDefault(viewGroup, null);
                if (orDefault != null && orDefault.size() > 0) {
                    Iterator<w> it = orDefault.iterator();
                    while (it.hasNext()) {
                        it.next().x(viewGroup);
                    }
                }
                if (clone != null) {
                    clone.j(viewGroup, true);
                }
                if (((v) viewGroup.getTag(R.id.transition_current_scene)) == null) {
                    viewGroup.setTag(R.id.transition_current_scene, null);
                    if (clone != null) {
                        a aVar = new a(viewGroup, clone);
                        viewGroup.addOnAttachStateChangeListener(aVar);
                        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
                        return;
                    }
                    return;
                }
                throw null;
            }
        }
    }

    public static w.b<ViewGroup, ArrayList<w>> b() {
        w.b<ViewGroup, ArrayList<w>> bVar;
        ThreadLocal<WeakReference<w.b<ViewGroup, ArrayList<w>>>> threadLocal = f36513b;
        WeakReference<w.b<ViewGroup, ArrayList<w>>> weakReference = threadLocal.get();
        if (weakReference != null && (bVar = weakReference.get()) != null) {
            return bVar;
        }
        w.b<ViewGroup, ArrayList<w>> bVar2 = new w.b<>();
        threadLocal.set(new WeakReference<>(bVar2));
        return bVar2;
    }

    /* compiled from: TransitionManager.java */
    /* loaded from: classes.dex */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        public final w f36515a;

        /* renamed from: b, reason: collision with root package name */
        public final ViewGroup f36516b;

        /* compiled from: TransitionManager.java */
        /* renamed from: y4.a0$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0527a extends z {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ w.b f36517a;

            public C0527a(w.b bVar) {
                this.f36517a = bVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // y4.w.d
            public final void c(@NonNull w wVar) {
                ((ArrayList) this.f36517a.getOrDefault(a.this.f36516b, null)).remove(wVar);
                wVar.y(this);
            }
        }

        public a(ViewGroup viewGroup, w wVar) {
            this.f36515a = wVar;
            this.f36516b = viewGroup;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:11:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:122:0x01cf A[EDGE_INSN: B:122:0x01cf->B:123:0x01cf BREAK  A[LOOP:1: B:17:0x0083->B:29:0x01c5], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:126:0x01d5  */
        /* JADX WARN: Removed duplicated region for block: B:136:0x01f6  */
        /* JADX WARN: Removed duplicated region for block: B:145:0x0222  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0088  */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean onPreDraw() {
            ArrayList arrayList;
            w wVar;
            int i10;
            w.b bVar;
            w.b bVar2;
            int i11;
            int[] iArr;
            int i12;
            int i13;
            int i14;
            w.b orDefault;
            View view;
            boolean z10;
            boolean z11;
            ViewGroup viewGroup;
            c0 c0Var;
            View orDefault2;
            View view2;
            ViewGroup viewGroup2;
            ViewGroup viewGroup3 = this.f36516b;
            viewGroup3.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup3.removeOnAttachStateChangeListener(this);
            int i15 = 1;
            if (!a0.f36514c.remove(viewGroup3)) {
                return true;
            }
            w.b<ViewGroup, ArrayList<w>> b9 = a0.b();
            Long l10 = null;
            ArrayList<w> orDefault3 = b9.getOrDefault(viewGroup3, null);
            if (orDefault3 == null) {
                orDefault3 = new ArrayList<>();
                b9.put(viewGroup3, orDefault3);
            } else if (orDefault3.size() > 0) {
                arrayList = new ArrayList(orDefault3);
                wVar = this.f36515a;
                orDefault3.add(wVar);
                wVar.b(new C0527a(b9));
                i10 = 0;
                wVar.j(viewGroup3, false);
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((w) it.next()).A(viewGroup3);
                    }
                }
                wVar.u = new ArrayList<>();
                wVar.f36640v = new ArrayList<>();
                d0 d0Var = wVar.f36636q;
                d0 d0Var2 = wVar.f36637r;
                bVar = new w.b(d0Var.f36538a);
                bVar2 = new w.b(d0Var2.f36538a);
                i11 = 0;
                while (true) {
                    iArr = wVar.f36639t;
                    if (i11 < iArr.length) {
                        break;
                    }
                    int i16 = iArr[i11];
                    if (i16 != i15) {
                        if (i16 != 2) {
                            if (i16 != 3) {
                                if (i16 == 4) {
                                    w.e<View> eVar = d0Var.f36540c;
                                    int j10 = eVar.j();
                                    int i17 = i10;
                                    while (i17 < j10) {
                                        View k10 = eVar.k(i17);
                                        if (k10 != null && wVar.v(k10)) {
                                            viewGroup2 = viewGroup3;
                                            View view3 = (View) d0Var2.f36540c.e(eVar.f(i17), l10);
                                            if (view3 != null && wVar.v(view3)) {
                                                c0 c0Var2 = (c0) bVar.getOrDefault(k10, l10);
                                                c0 c0Var3 = (c0) bVar2.getOrDefault(view3, l10);
                                                if (c0Var2 != null && c0Var3 != null) {
                                                    wVar.u.add(c0Var2);
                                                    wVar.f36640v.add(c0Var3);
                                                    bVar.remove(k10);
                                                    bVar2.remove(view3);
                                                }
                                            }
                                        } else {
                                            viewGroup2 = viewGroup3;
                                        }
                                        i17++;
                                        viewGroup3 = viewGroup2;
                                        l10 = null;
                                    }
                                }
                                viewGroup = viewGroup3;
                            } else {
                                viewGroup = viewGroup3;
                                SparseArray<View> sparseArray = d0Var.f36539b;
                                SparseArray<View> sparseArray2 = d0Var2.f36539b;
                                int size = sparseArray.size();
                                for (int i18 = 0; i18 < size; i18++) {
                                    View valueAt = sparseArray.valueAt(i18);
                                    if (valueAt != null && wVar.v(valueAt) && (view2 = sparseArray2.get(sparseArray.keyAt(i18))) != null && wVar.v(view2)) {
                                        c0 c0Var4 = (c0) bVar.getOrDefault(valueAt, null);
                                        c0 c0Var5 = (c0) bVar2.getOrDefault(view2, null);
                                        if (c0Var4 != null && c0Var5 != null) {
                                            wVar.u.add(c0Var4);
                                            wVar.f36640v.add(c0Var5);
                                            bVar.remove(valueAt);
                                            bVar2.remove(view2);
                                        }
                                    }
                                }
                            }
                        } else {
                            viewGroup = viewGroup3;
                            w.b<String, View> bVar3 = d0Var.f36541d;
                            w.b<String, View> bVar4 = d0Var2.f36541d;
                            int i19 = bVar3.f33700c;
                            for (int i20 = 0; i20 < i19; i20++) {
                                View o10 = bVar3.o(i20);
                                if (o10 != null && wVar.v(o10) && (orDefault2 = bVar4.getOrDefault(bVar3.k(i20), null)) != null && wVar.v(orDefault2)) {
                                    c0 c0Var6 = (c0) bVar.getOrDefault(o10, null);
                                    c0 c0Var7 = (c0) bVar2.getOrDefault(orDefault2, null);
                                    if (c0Var6 != null && c0Var7 != null) {
                                        wVar.u.add(c0Var6);
                                        wVar.f36640v.add(c0Var7);
                                        bVar.remove(o10);
                                        bVar2.remove(orDefault2);
                                    }
                                }
                            }
                        }
                    } else {
                        viewGroup = viewGroup3;
                        int i21 = bVar.f33700c;
                        while (true) {
                            i21--;
                            if (i21 >= 0) {
                                View view4 = (View) bVar.k(i21);
                                if (view4 != null && wVar.v(view4) && (c0Var = (c0) bVar2.remove(view4)) != null && wVar.v(c0Var.f36535b)) {
                                    wVar.u.add((c0) bVar.m(i21));
                                    wVar.f36640v.add(c0Var);
                                }
                            }
                        }
                    }
                    i11++;
                    viewGroup3 = viewGroup;
                    i10 = 0;
                    l10 = null;
                    i15 = 1;
                }
                ViewGroup viewGroup4 = viewGroup3;
                for (i12 = 0; i12 < bVar.f33700c; i12++) {
                    c0 c0Var8 = (c0) bVar.o(i12);
                    if (wVar.v(c0Var8.f36535b)) {
                        wVar.u.add(c0Var8);
                        wVar.f36640v.add(null);
                    }
                }
                for (i13 = 0; i13 < bVar2.f33700c; i13++) {
                    c0 c0Var9 = (c0) bVar2.o(i13);
                    if (wVar.v(c0Var9.f36535b)) {
                        wVar.f36640v.add(c0Var9);
                        wVar.u.add(null);
                    }
                }
                w.b<Animator, w.b> r10 = w.r();
                int i22 = r10.f33700c;
                j0 j0Var = f0.f36566a;
                WindowId windowId = viewGroup4.getWindowId();
                for (i14 = i22 - 1; i14 >= 0; i14--) {
                    Animator k11 = r10.k(i14);
                    if (k11 != null && (orDefault = r10.getOrDefault(k11, null)) != null && (view = orDefault.f36645a) != null) {
                        o0 o0Var = orDefault.f36648d;
                        if ((o0Var instanceof n0) && ((n0) o0Var).f36605a.equals(windowId)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            c0 t7 = wVar.t(view, true);
                            c0 q10 = wVar.q(view, true);
                            if (t7 == null && q10 == null) {
                                q10 = wVar.f36637r.f36538a.getOrDefault(view, null);
                            }
                            if ((t7 != null || q10 != null) && orDefault.f36649e.u(orDefault.f36647c, q10)) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                if (!k11.isRunning() && !k11.isStarted()) {
                                    r10.remove(k11);
                                } else {
                                    k11.cancel();
                                }
                            }
                        }
                    }
                }
                wVar.n(viewGroup4, wVar.f36636q, wVar.f36637r, wVar.u, wVar.f36640v);
                wVar.B();
                return true;
            }
            arrayList = null;
            wVar = this.f36515a;
            orDefault3.add(wVar);
            wVar.b(new C0527a(b9));
            i10 = 0;
            wVar.j(viewGroup3, false);
            if (arrayList != null) {
            }
            wVar.u = new ArrayList<>();
            wVar.f36640v = new ArrayList<>();
            d0 d0Var3 = wVar.f36636q;
            d0 d0Var22 = wVar.f36637r;
            bVar = new w.b(d0Var3.f36538a);
            bVar2 = new w.b(d0Var22.f36538a);
            i11 = 0;
            while (true) {
                iArr = wVar.f36639t;
                if (i11 < iArr.length) {
                }
                i11++;
                viewGroup3 = viewGroup;
                i10 = 0;
                l10 = null;
                i15 = 1;
            }
            ViewGroup viewGroup42 = viewGroup3;
            while (i12 < bVar.f33700c) {
            }
            while (i13 < bVar2.f33700c) {
            }
            w.b<Animator, w.b> r102 = w.r();
            int i222 = r102.f33700c;
            j0 j0Var2 = f0.f36566a;
            WindowId windowId2 = viewGroup42.getWindowId();
            while (i14 >= 0) {
            }
            wVar.n(viewGroup42, wVar.f36636q, wVar.f36637r, wVar.u, wVar.f36640v);
            wVar.B();
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ViewGroup viewGroup = this.f36516b;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            a0.f36514c.remove(viewGroup);
            ArrayList<w> orDefault = a0.b().getOrDefault(viewGroup, null);
            if (orDefault != null && orDefault.size() > 0) {
                Iterator<w> it = orDefault.iterator();
                while (it.hasNext()) {
                    it.next().A(viewGroup);
                }
            }
            this.f36515a.k(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }
    }
}
