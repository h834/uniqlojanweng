package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.transition.Transition;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.c1;
import androidx.fragment.app.w;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import v0.e0;
import w.g;

/* compiled from: DefaultSpecialEffectsController.java */
/* loaded from: classes.dex */
public final class d extends c1 {

    /* compiled from: DefaultSpecialEffectsController.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3386a;

        static {
            int[] iArr = new int[c1.e.c.values().length];
            f3386a = iArr;
            try {
                iArr[c1.e.c.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3386a[c1.e.c.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3386a[c1.e.c.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3386a[c1.e.c.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: DefaultSpecialEffectsController.java */
    /* loaded from: classes.dex */
    public static class b extends c {

        /* renamed from: c, reason: collision with root package name */
        public final boolean f3387c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f3388d;

        /* renamed from: e, reason: collision with root package name */
        public w.a f3389e;

        public b(@NonNull c1.e eVar, @NonNull r0.e eVar2, boolean z10) {
            super(eVar, eVar2);
            this.f3388d = false;
            this.f3387c = z10;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0062 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00b2  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x00be  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final w.a c(@NonNull Context context) {
            boolean z10;
            int i10;
            int i11;
            ViewGroup viewGroup;
            ViewGroup viewGroup2;
            int i12;
            if (this.f3388d) {
                return this.f3389e;
            }
            c1.e eVar = this.f3390a;
            Fragment fragment = eVar.f3380c;
            boolean z11 = false;
            if (eVar.f3378a == c1.e.c.VISIBLE) {
                z10 = true;
            } else {
                z10 = false;
            }
            Fragment.d dVar = fragment.R;
            if (dVar == null) {
                i10 = 0;
            } else {
                i10 = dVar.f3321f;
            }
            if (this.f3387c) {
                if (z10) {
                    if (dVar != null) {
                        i11 = dVar.f3319d;
                        fragment.j0(0, 0, 0, 0);
                        viewGroup = fragment.N;
                        w.a aVar = null;
                        if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
                            fragment.N.setTag(R.id.visible_removing_fragment_view_tag, null);
                        }
                        viewGroup2 = fragment.N;
                        if (viewGroup2 != null || viewGroup2.getLayoutTransition() == null) {
                            if (i11 == 0 && i10 != 0) {
                                if (i10 == 4097) {
                                    if (i10 != 8194) {
                                        if (i10 != 8197) {
                                            if (i10 != 4099) {
                                                if (i10 != 4100) {
                                                    i12 = -1;
                                                } else if (z10) {
                                                    i12 = w.a(context, android.R.attr.activityOpenEnterAnimation);
                                                } else {
                                                    i12 = w.a(context, android.R.attr.activityOpenExitAnimation);
                                                }
                                            } else if (z10) {
                                                i12 = R.animator.fragment_fade_enter;
                                            } else {
                                                i12 = R.animator.fragment_fade_exit;
                                            }
                                        } else if (z10) {
                                            i12 = w.a(context, android.R.attr.activityCloseEnterAnimation);
                                        } else {
                                            i12 = w.a(context, android.R.attr.activityCloseExitAnimation);
                                        }
                                    } else if (z10) {
                                        i12 = R.animator.fragment_close_enter;
                                    } else {
                                        i12 = R.animator.fragment_close_exit;
                                    }
                                } else if (z10) {
                                    i12 = R.animator.fragment_open_enter;
                                } else {
                                    i12 = R.animator.fragment_open_exit;
                                }
                                i11 = i12;
                            }
                            if (i11 != 0) {
                                boolean equals = "anim".equals(context.getResources().getResourceTypeName(i11));
                                if (equals) {
                                    try {
                                        Animation loadAnimation = AnimationUtils.loadAnimation(context, i11);
                                        if (loadAnimation != null) {
                                            aVar = new w.a(loadAnimation);
                                        } else {
                                            z11 = true;
                                        }
                                    } catch (Resources.NotFoundException e10) {
                                        throw e10;
                                    } catch (RuntimeException unused) {
                                    }
                                }
                                if (!z11) {
                                    try {
                                        Animator loadAnimator = AnimatorInflater.loadAnimator(context, i11);
                                        if (loadAnimator != null) {
                                            aVar = new w.a(loadAnimator);
                                        }
                                    } catch (RuntimeException e11) {
                                        if (!equals) {
                                            Animation loadAnimation2 = AnimationUtils.loadAnimation(context, i11);
                                            if (loadAnimation2 != null) {
                                                aVar = new w.a(loadAnimation2);
                                            }
                                        } else {
                                            throw e11;
                                        }
                                    }
                                }
                            }
                        }
                        this.f3389e = aVar;
                        this.f3388d = true;
                        return aVar;
                    }
                    i11 = 0;
                    fragment.j0(0, 0, 0, 0);
                    viewGroup = fragment.N;
                    w.a aVar2 = null;
                    if (viewGroup != null) {
                        fragment.N.setTag(R.id.visible_removing_fragment_view_tag, null);
                    }
                    viewGroup2 = fragment.N;
                    if (viewGroup2 != null) {
                    }
                    if (i11 == 0) {
                        if (i10 == 4097) {
                        }
                        i11 = i12;
                    }
                    if (i11 != 0) {
                    }
                    this.f3389e = aVar2;
                    this.f3388d = true;
                    return aVar2;
                }
                if (dVar != null) {
                    i11 = dVar.f3320e;
                    fragment.j0(0, 0, 0, 0);
                    viewGroup = fragment.N;
                    w.a aVar22 = null;
                    if (viewGroup != null) {
                    }
                    viewGroup2 = fragment.N;
                    if (viewGroup2 != null) {
                    }
                    if (i11 == 0) {
                    }
                    if (i11 != 0) {
                    }
                    this.f3389e = aVar22;
                    this.f3388d = true;
                    return aVar22;
                }
                i11 = 0;
                fragment.j0(0, 0, 0, 0);
                viewGroup = fragment.N;
                w.a aVar222 = null;
                if (viewGroup != null) {
                }
                viewGroup2 = fragment.N;
                if (viewGroup2 != null) {
                }
                if (i11 == 0) {
                }
                if (i11 != 0) {
                }
                this.f3389e = aVar222;
                this.f3388d = true;
                return aVar222;
            }
            if (z10) {
                if (dVar != null) {
                    i11 = dVar.f3317b;
                    fragment.j0(0, 0, 0, 0);
                    viewGroup = fragment.N;
                    w.a aVar2222 = null;
                    if (viewGroup != null) {
                    }
                    viewGroup2 = fragment.N;
                    if (viewGroup2 != null) {
                    }
                    if (i11 == 0) {
                    }
                    if (i11 != 0) {
                    }
                    this.f3389e = aVar2222;
                    this.f3388d = true;
                    return aVar2222;
                }
                i11 = 0;
                fragment.j0(0, 0, 0, 0);
                viewGroup = fragment.N;
                w.a aVar22222 = null;
                if (viewGroup != null) {
                }
                viewGroup2 = fragment.N;
                if (viewGroup2 != null) {
                }
                if (i11 == 0) {
                }
                if (i11 != 0) {
                }
                this.f3389e = aVar22222;
                this.f3388d = true;
                return aVar22222;
            }
            if (dVar != null) {
                i11 = dVar.f3318c;
                fragment.j0(0, 0, 0, 0);
                viewGroup = fragment.N;
                w.a aVar222222 = null;
                if (viewGroup != null) {
                }
                viewGroup2 = fragment.N;
                if (viewGroup2 != null) {
                }
                if (i11 == 0) {
                }
                if (i11 != 0) {
                }
                this.f3389e = aVar222222;
                this.f3388d = true;
                return aVar222222;
            }
            i11 = 0;
            fragment.j0(0, 0, 0, 0);
            viewGroup = fragment.N;
            w.a aVar2222222 = null;
            if (viewGroup != null) {
            }
            viewGroup2 = fragment.N;
            if (viewGroup2 != null) {
            }
            if (i11 == 0) {
            }
            if (i11 != 0) {
            }
            this.f3389e = aVar2222222;
            this.f3388d = true;
            return aVar2222222;
        }
    }

    /* compiled from: DefaultSpecialEffectsController.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final c1.e f3390a;

        /* renamed from: b, reason: collision with root package name */
        @NonNull
        public final r0.e f3391b;

        public c(@NonNull c1.e eVar, @NonNull r0.e eVar2) {
            this.f3390a = eVar;
            this.f3391b = eVar2;
        }

        public final void a() {
            c1.e eVar = this.f3390a;
            HashSet<r0.e> hashSet = eVar.f3382e;
            if (hashSet.remove(this.f3391b) && hashSet.isEmpty()) {
                eVar.b();
            }
        }

        public final boolean b() {
            c1.e.c cVar;
            c1.e eVar = this.f3390a;
            c1.e.c from = c1.e.c.from(eVar.f3380c.O);
            c1.e.c cVar2 = eVar.f3378a;
            if (from != cVar2 && (from == (cVar = c1.e.c.VISIBLE) || cVar2 == cVar)) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: DefaultSpecialEffectsController.java */
    /* renamed from: androidx.fragment.app.d$d, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0032d extends c {

        /* renamed from: c, reason: collision with root package name */
        public final Object f3392c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f3393d;

        /* renamed from: e, reason: collision with root package name */
        public final Object f3394e;

        /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
        
            if (r6 == androidx.fragment.app.Fragment.e0) goto L10;
         */
        /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x002a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C0032d(@NonNull c1.e eVar, @NonNull r0.e eVar2, boolean z10, boolean z11) {
            super(eVar, eVar2);
            Object obj;
            Object obj2;
            c1.e.c cVar = eVar.f3378a;
            c1.e.c cVar2 = c1.e.c.VISIBLE;
            Fragment fragment = eVar.f3380c;
            if (cVar == cVar2) {
                if (z10) {
                    Fragment.d dVar = fragment.R;
                    if (dVar != null) {
                        obj2 = dVar.f3325k;
                    }
                    obj2 = null;
                    this.f3392c = obj2;
                    if (z10) {
                        Fragment.d dVar2 = fragment.R;
                    } else {
                        Fragment.d dVar3 = fragment.R;
                    }
                    this.f3393d = true;
                } else {
                    Fragment.d dVar4 = fragment.R;
                    if (dVar4 != null) {
                        obj2 = dVar4.f3323i;
                        this.f3392c = obj2;
                        if (z10) {
                        }
                        this.f3393d = true;
                    }
                    obj2 = null;
                    this.f3392c = obj2;
                    if (z10) {
                    }
                    this.f3393d = true;
                }
            } else {
                if (z10) {
                    Fragment.d dVar5 = fragment.R;
                    if (dVar5 != null) {
                        obj = dVar5.f3324j;
                        if (obj == Fragment.e0) {
                            if (dVar5 != null) {
                                obj = dVar5.f3323i;
                            }
                        }
                        this.f3392c = obj;
                        this.f3393d = true;
                    }
                } else {
                    fragment.getClass();
                }
                obj = null;
                this.f3392c = obj;
                this.f3393d = true;
            }
            if (z11) {
                if (z10) {
                    Fragment.d dVar6 = fragment.R;
                    if (dVar6 != null) {
                        Object obj3 = dVar6.f3327m;
                        if (obj3 == Fragment.e0) {
                            if (dVar6 != null) {
                                r2 = dVar6.f3326l;
                            }
                        } else {
                            r2 = obj3;
                        }
                    }
                    this.f3394e = r2;
                    return;
                }
                Fragment.d dVar7 = fragment.R;
                this.f3394e = dVar7 != null ? dVar7.f3326l : null;
                return;
            }
            this.f3394e = null;
        }

        public final z0 c(Object obj) {
            if (obj == null) {
                return null;
            }
            v0 v0Var = t0.f3581a;
            if (v0Var != null && (obj instanceof Transition)) {
                return v0Var;
            }
            z0 z0Var = t0.f3582b;
            if (z0Var != null && z0Var.e(obj)) {
                return z0Var;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f3390a.f3380c + " is not a valid framework Transition or AndroidX Transition");
        }
    }

    public d(@NonNull ViewGroup viewGroup) {
        super(viewGroup);
    }

    public static void i(View view, ArrayList arrayList) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (v0.j0.b(viewGroup)) {
                if (!arrayList.contains(view)) {
                    arrayList.add(viewGroup);
                    return;
                }
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    i(childAt, arrayList);
                }
            }
            return;
        }
        if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    public static void j(w.b bVar, @NonNull View view) {
        WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
        String k10 = e0.i.k(view);
        if (k10 != null) {
            bVar.put(k10, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    j(bVar, childAt);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void k(@NonNull w.b bVar, @NonNull Collection collection) {
        Iterator it = ((g.b) bVar.entrySet()).iterator();
        while (true) {
            g.d dVar = (g.d) it;
            if (dVar.hasNext()) {
                dVar.next();
                View view = (View) dVar.getValue();
                WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
                if (!collection.contains(e0.i.k(view))) {
                    dVar.remove();
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:320:0x0540, code lost:
    
        if (r10 == r5) goto L196;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0845 A[LOOP:7: B:167:0x083f->B:169:0x0845, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x085f  */
    /* JADX WARN: Removed duplicated region for block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x06e0  */
    @Override // androidx.fragment.app.c1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(@NonNull ArrayList arrayList, boolean z10) {
        HashMap hashMap;
        c1.e eVar;
        c1.e eVar2;
        c1.e eVar3;
        ArrayList arrayList2;
        boolean z11;
        c1.e eVar4;
        ArrayList arrayList3;
        c1.e eVar5;
        boolean z12;
        String str;
        boolean z13;
        Object obj;
        ArrayList arrayList4;
        c1.e eVar6;
        View view;
        View view2;
        boolean z14;
        ArrayList arrayList5;
        z0 z0Var;
        HashMap hashMap2;
        View view3;
        Rect rect;
        ArrayList<String> arrayList6;
        ArrayList<String> arrayList7;
        ArrayList<String> arrayList8;
        ArrayList<String> arrayList9;
        int i10;
        boolean z15;
        View view4;
        Iterator it;
        Iterator it2;
        Iterator it3;
        boolean z16;
        Iterator it4;
        String str2;
        ArrayList arrayList10;
        boolean z17;
        Iterator it5 = arrayList.iterator();
        c1.e eVar7 = null;
        c1.e eVar8 = null;
        while (it5.hasNext()) {
            c1.e eVar9 = (c1.e) it5.next();
            c1.e.c from = c1.e.c.from(eVar9.f3380c.O);
            int i11 = a.f3386a[eVar9.f3378a.ordinal()];
            if (i11 != 1 && i11 != 2 && i11 != 3) {
                if (i11 == 4 && from != c1.e.c.VISIBLE) {
                    eVar8 = eVar9;
                }
            } else if (from == c1.e.c.VISIBLE && eVar7 == null) {
                eVar7 = eVar9;
            }
        }
        String str3 = " to ";
        String str4 = "FragmentManager";
        if (h0.H(2)) {
            Log.v("FragmentManager", "Executing operations from " + eVar7 + " to " + eVar8);
        }
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList(arrayList);
        Fragment fragment = ((c1.e) arrayList.get(arrayList.size() - 1)).f3380c;
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            Fragment.d dVar = ((c1.e) it6.next()).f3380c.R;
            Fragment.d dVar2 = fragment.R;
            dVar.f3317b = dVar2.f3317b;
            dVar.f3318c = dVar2.f3318c;
            dVar.f3319d = dVar2.f3319d;
            dVar.f3320e = dVar2.f3320e;
        }
        Iterator it7 = arrayList.iterator();
        while (it7.hasNext()) {
            c1.e eVar10 = (c1.e) it7.next();
            r0.e eVar11 = new r0.e();
            eVar10.d();
            eVar10.f3382e.add(eVar11);
            arrayList11.add(new b(eVar10, eVar11, z10));
            r0.e eVar12 = new r0.e();
            eVar10.d();
            eVar10.f3382e.add(eVar12);
            if (!z10 ? eVar10 == eVar8 : eVar10 == eVar7) {
                z17 = true;
            } else {
                z17 = false;
            }
            arrayList12.add(new C0032d(eVar10, eVar12, z10, z17));
            eVar10.f3381d.add(new e(this, arrayList13, eVar10));
        }
        HashMap hashMap3 = new HashMap();
        Iterator it8 = arrayList12.iterator();
        z0 z0Var2 = null;
        while (it8.hasNext()) {
            C0032d c0032d = (C0032d) it8.next();
            if (c0032d.b()) {
                arrayList10 = arrayList11;
                it4 = it8;
                str2 = str3;
            } else {
                Object obj2 = c0032d.f3392c;
                z0 c10 = c0032d.c(obj2);
                Object obj3 = c0032d.f3394e;
                it4 = it8;
                z0 c11 = c0032d.c(obj3);
                str2 = str3;
                arrayList10 = arrayList11;
                c1.e eVar13 = c0032d.f3390a;
                if (c10 != null && c11 != null && c10 != c11) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + eVar13.f3380c + " returned Transition " + obj2 + " which uses a different Transition  type than its shared element transition " + obj3);
                }
                if (c10 == null) {
                    c10 = c11;
                }
                if (z0Var2 == null) {
                    z0Var2 = c10;
                } else if (c10 != null && z0Var2 != c10) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + eVar13.f3380c + " returned Transition " + obj2 + " which uses a different Transition  type than other Fragments.");
                }
            }
            it8 = it4;
            str3 = str2;
            arrayList11 = arrayList10;
        }
        ArrayList arrayList14 = arrayList11;
        String str5 = str3;
        ViewGroup viewGroup = this.f3367a;
        if (z0Var2 == null) {
            Iterator it9 = arrayList12.iterator();
            while (it9.hasNext()) {
                C0032d c0032d2 = (C0032d) it9.next();
                hashMap3.put(c0032d2.f3390a, Boolean.FALSE);
                c0032d2.a();
            }
            hashMap = hashMap3;
            eVar = eVar7;
            eVar2 = eVar8;
        } else {
            View view5 = new View(viewGroup.getContext());
            Rect rect2 = new Rect();
            ArrayList<View> arrayList15 = new ArrayList<>();
            ArrayList<View> arrayList16 = new ArrayList<>();
            w.b bVar = new w.b();
            Iterator it10 = arrayList12.iterator();
            c1.e eVar14 = eVar7;
            ArrayList arrayList17 = arrayList13;
            View view6 = null;
            boolean z18 = false;
            Object obj4 = null;
            c1.e eVar15 = eVar8;
            while (it10.hasNext()) {
                Iterator it11 = it10;
                Object obj5 = ((C0032d) it10.next()).f3394e;
                if (obj5 != null) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (z14 && eVar14 != null && eVar15 != null) {
                    Object r10 = z0Var2.r(z0Var2.f(obj5));
                    Fragment fragment2 = eVar15.f3380c;
                    arrayList5 = arrayList12;
                    Fragment.d dVar3 = fragment2.R;
                    if (dVar3 == null || (arrayList6 = dVar3.f3322g) == null) {
                        arrayList6 = new ArrayList<>();
                    }
                    Fragment fragment3 = eVar14.f3380c;
                    HashMap hashMap4 = hashMap3;
                    Fragment.d dVar4 = fragment3.R;
                    if (dVar4 == null || (arrayList7 = dVar4.f3322g) == null) {
                        arrayList7 = new ArrayList<>();
                    }
                    View view7 = view5;
                    Fragment.d dVar5 = fragment3.R;
                    if (dVar5 == null || (arrayList8 = dVar5.h) == null) {
                        arrayList8 = new ArrayList<>();
                    }
                    Rect rect3 = rect2;
                    z0 z0Var3 = z0Var2;
                    int i12 = 0;
                    while (i12 < arrayList8.size()) {
                        int indexOf = arrayList6.indexOf(arrayList8.get(i12));
                        ArrayList<String> arrayList18 = arrayList8;
                        if (indexOf != -1) {
                            arrayList6.set(indexOf, arrayList7.get(i12));
                        }
                        i12++;
                        arrayList8 = arrayList18;
                    }
                    Fragment.d dVar6 = fragment2.R;
                    if (dVar6 == null || (arrayList9 = dVar6.h) == null) {
                        arrayList9 = new ArrayList<>();
                    }
                    int i13 = 0;
                    for (int size = arrayList6.size(); i13 < size; size = size) {
                        bVar.put(arrayList6.get(i13), arrayList9.get(i13));
                        i13++;
                    }
                    if (h0.H(2)) {
                        Log.v("FragmentManager", ">>> entering view names <<<");
                        for (Iterator<String> it12 = arrayList9.iterator(); it12.hasNext(); it12 = it12) {
                            Log.v("FragmentManager", "Name: " + it12.next());
                        }
                        Log.v("FragmentManager", ">>> exiting view names <<<");
                        for (Iterator<String> it13 = arrayList6.iterator(); it13.hasNext(); it13 = it13) {
                            Log.v("FragmentManager", "Name: " + it13.next());
                        }
                    }
                    w.b bVar2 = new w.b();
                    j(bVar2, fragment3.O);
                    w.g.k(arrayList6, bVar2);
                    w.g.k(bVar2.keySet(), bVar);
                    w.b bVar3 = new w.b();
                    j(bVar3, fragment2.O);
                    w.g.k(arrayList9, bVar3);
                    w.g.k(bVar.values(), bVar3);
                    v0 v0Var = t0.f3581a;
                    for (int i14 = bVar.f33700c - 1; i14 >= 0; i14--) {
                        if (!bVar3.containsKey((String) bVar.o(i14))) {
                            bVar.m(i14);
                        }
                    }
                    k(bVar2, bVar.keySet());
                    k(bVar3, bVar.values());
                    if (bVar.isEmpty()) {
                        arrayList15.clear();
                        arrayList16.clear();
                        eVar14 = eVar7;
                        eVar15 = eVar8;
                        view3 = view7;
                        rect = rect3;
                        hashMap2 = hashMap4;
                        z0Var = z0Var3;
                        obj4 = null;
                    } else {
                        v0.x.a(viewGroup, new j(eVar8, eVar7, z10, bVar3));
                        arrayList15.addAll(bVar2.values());
                        if (!arrayList6.isEmpty()) {
                            i10 = 0;
                            z15 = false;
                            View view8 = (View) bVar2.getOrDefault(arrayList6.get(0), null);
                            z0Var = z0Var3;
                            z0Var.m(view8, r10);
                            view6 = view8;
                        } else {
                            z0Var = z0Var3;
                            i10 = 0;
                            z15 = false;
                        }
                        arrayList16.addAll(bVar3.values());
                        if (!arrayList9.isEmpty() && (view4 = (View) bVar3.getOrDefault(arrayList9.get(i10), z15)) != null) {
                            rect = rect3;
                            v0.x.a(viewGroup, new k(z0Var, view4, rect));
                            view3 = view7;
                            z18 = true;
                        } else {
                            rect = rect3;
                            view3 = view7;
                        }
                        z0Var.p(r10, view3, arrayList15);
                        z0Var.l(r10, null, null, r10, arrayList16);
                        Boolean bool = Boolean.TRUE;
                        hashMap2 = hashMap4;
                        hashMap2.put(eVar7, bool);
                        hashMap2.put(eVar8, bool);
                        eVar14 = eVar7;
                        eVar15 = eVar8;
                        obj4 = r10;
                    }
                } else {
                    arrayList5 = arrayList12;
                    z0Var = z0Var2;
                    Rect rect4 = rect2;
                    hashMap2 = hashMap3;
                    view3 = view5;
                    rect = rect4;
                }
                z0Var2 = z0Var;
                it10 = it11;
                arrayList12 = arrayList5;
                Rect rect5 = rect;
                view5 = view3;
                hashMap3 = hashMap2;
                rect2 = rect5;
            }
            ArrayList arrayList19 = arrayList12;
            z0 z0Var4 = z0Var2;
            Rect rect6 = rect2;
            hashMap = hashMap3;
            View view9 = view5;
            ArrayList arrayList20 = new ArrayList();
            Iterator it14 = arrayList19.iterator();
            eVar = eVar7;
            Object obj6 = null;
            Object obj7 = null;
            while (it14.hasNext()) {
                Iterator it15 = it14;
                C0032d c0032d3 = (C0032d) it14.next();
                boolean b9 = c0032d3.b();
                w.b bVar4 = bVar;
                c1.e eVar16 = c0032d3.f3390a;
                if (b9) {
                    hashMap.put(eVar16, Boolean.FALSE);
                    c0032d3.a();
                    it14 = it15;
                    bVar = bVar4;
                    str4 = str4;
                } else {
                    String str6 = str4;
                    Object f10 = z0Var4.f(c0032d3.f3392c);
                    c1.e eVar17 = eVar8;
                    Object obj8 = obj4;
                    if (obj8 != null && (eVar16 == eVar14 || eVar16 == eVar15)) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (f10 == null) {
                        if (!z13) {
                            hashMap.put(eVar16, Boolean.FALSE);
                            c0032d3.a();
                        }
                        eVar6 = eVar14;
                        view = view9;
                        obj = obj8;
                        view2 = view6;
                        arrayList4 = arrayList17;
                    } else {
                        obj = obj8;
                        ArrayList arrayList21 = new ArrayList();
                        Object obj9 = obj7;
                        i(eVar16.f3380c.O, arrayList21);
                        if (z13) {
                            if (eVar16 == eVar14) {
                                arrayList21.removeAll(arrayList15);
                            } else {
                                arrayList21.removeAll(arrayList16);
                            }
                        }
                        if (arrayList21.isEmpty()) {
                            z0Var4.a(view9, f10);
                        } else {
                            z0Var4.b(arrayList21, f10);
                            z0Var4.l(f10, f10, arrayList21, null, null);
                            if (eVar16.f3378a == c1.e.c.GONE) {
                                arrayList4 = arrayList17;
                                arrayList4.remove(eVar16);
                                ArrayList<View> arrayList22 = new ArrayList<>(arrayList21);
                                eVar6 = eVar14;
                                Fragment fragment4 = eVar16.f3380c;
                                view = view9;
                                arrayList22.remove(fragment4.O);
                                z0Var4.k(f10, fragment4.O, arrayList22);
                                v0.x.a(viewGroup, new l(arrayList21));
                                if (eVar16.f3378a != c1.e.c.VISIBLE) {
                                    arrayList20.addAll(arrayList21);
                                    if (z18) {
                                        z0Var4.n(f10, rect6);
                                    }
                                    view2 = view6;
                                } else {
                                    view2 = view6;
                                    z0Var4.m(view2, f10);
                                }
                                hashMap.put(eVar16, Boolean.TRUE);
                                if (!c0032d3.f3393d) {
                                    obj6 = z0Var4.j(obj6, f10);
                                    obj7 = obj9;
                                } else {
                                    obj7 = z0Var4.j(obj9, f10);
                                }
                            }
                        }
                        eVar6 = eVar14;
                        view = view9;
                        arrayList4 = arrayList17;
                        if (eVar16.f3378a != c1.e.c.VISIBLE) {
                        }
                        hashMap.put(eVar16, Boolean.TRUE);
                        if (!c0032d3.f3393d) {
                        }
                    }
                    it14 = it15;
                    view6 = view2;
                    arrayList17 = arrayList4;
                    eVar14 = eVar6;
                    view9 = view;
                    bVar = bVar4;
                    obj4 = obj;
                    str4 = str6;
                    eVar8 = eVar17;
                    eVar15 = eVar8;
                }
            }
            c1.e eVar18 = eVar14;
            c1.e eVar19 = eVar8;
            String str7 = str4;
            w.b bVar5 = bVar;
            arrayList13 = arrayList17;
            Object obj10 = obj4;
            Object i15 = z0Var4.i(obj6, obj7, obj10);
            if (i15 == null) {
                str4 = str7;
                eVar2 = eVar19;
            } else {
                Iterator it16 = arrayList19.iterator();
                c1.e eVar20 = eVar18;
                while (it16.hasNext()) {
                    C0032d c0032d4 = (C0032d) it16.next();
                    if (!c0032d4.b()) {
                        c1.e eVar21 = c0032d4.f3390a;
                        if (obj10 != null) {
                            if (eVar21 != eVar20) {
                                eVar5 = eVar19;
                            } else {
                                eVar5 = eVar19;
                            }
                            z12 = true;
                            if (c0032d4.f3392c != null && !z12) {
                                str = str7;
                            } else {
                                WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
                                if (e0.g.c(viewGroup)) {
                                    if (h0.H(2)) {
                                        str = str7;
                                        Log.v(str, "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Completing operation " + eVar21);
                                    } else {
                                        str = str7;
                                    }
                                    c0032d4.a();
                                } else {
                                    str = str7;
                                    Fragment fragment5 = eVar21.f3380c;
                                    z0Var4.o(i15, c0032d4.f3391b, new m(c0032d4, eVar21));
                                }
                            }
                            eVar19 = eVar5;
                            str7 = str;
                            eVar20 = eVar;
                        } else {
                            eVar5 = eVar19;
                        }
                        z12 = false;
                        if (c0032d4.f3392c != null) {
                        }
                        WeakHashMap<View, v0.p0> weakHashMap2 = v0.e0.f32846a;
                        if (e0.g.c(viewGroup)) {
                        }
                        eVar19 = eVar5;
                        str7 = str;
                        eVar20 = eVar;
                    }
                }
                str4 = str7;
                eVar2 = eVar19;
                WeakHashMap<View, v0.p0> weakHashMap3 = v0.e0.f32846a;
                if (e0.g.c(viewGroup)) {
                    t0.a(4, arrayList20);
                    ArrayList arrayList23 = new ArrayList();
                    int size2 = arrayList16.size();
                    for (int i16 = 0; i16 < size2; i16++) {
                        View view10 = arrayList16.get(i16);
                        WeakHashMap<View, v0.p0> weakHashMap4 = v0.e0.f32846a;
                        arrayList23.add(e0.i.k(view10));
                        e0.i.v(view10, null);
                    }
                    if (h0.H(2)) {
                        Log.v(str4, ">>>>> Beginning transition <<<<<");
                        Log.v(str4, ">>>>> SharedElementFirstOutViews <<<<<");
                        for (Iterator<View> it17 = arrayList15.iterator(); it17.hasNext(); it17 = it17) {
                            View next = it17.next();
                            Log.v(str4, "View: " + next + " Name: " + e0.i.k(next));
                        }
                        Log.v(str4, ">>>>> SharedElementLastInViews <<<<<");
                        for (Iterator<View> it18 = arrayList16.iterator(); it18.hasNext(); it18 = it18) {
                            View next2 = it18.next();
                            Log.v(str4, "View: " + next2 + " Name: " + e0.i.k(next2));
                        }
                    }
                    z0Var4.c(viewGroup, i15);
                    int size3 = arrayList16.size();
                    ArrayList arrayList24 = new ArrayList();
                    int i17 = 0;
                    while (i17 < size3) {
                        View view11 = arrayList15.get(i17);
                        WeakHashMap<View, v0.p0> weakHashMap5 = v0.e0.f32846a;
                        String k10 = e0.i.k(view11);
                        arrayList24.add(k10);
                        if (k10 == null) {
                            eVar4 = eVar2;
                            arrayList3 = arrayList13;
                        } else {
                            eVar4 = eVar2;
                            e0.i.v(view11, null);
                            w.b bVar6 = bVar5;
                            String str8 = (String) bVar6.getOrDefault(k10, null);
                            bVar5 = bVar6;
                            int i18 = 0;
                            while (true) {
                                arrayList3 = arrayList13;
                                if (i18 >= size3) {
                                    break;
                                }
                                if (str8.equals(arrayList23.get(i18))) {
                                    e0.i.v(arrayList16.get(i18), k10);
                                    break;
                                } else {
                                    i18++;
                                    arrayList13 = arrayList3;
                                }
                            }
                        }
                        i17++;
                        arrayList13 = arrayList3;
                        eVar2 = eVar4;
                    }
                    eVar3 = eVar2;
                    arrayList2 = arrayList13;
                    v0.x.a(viewGroup, new y0(size3, arrayList16, arrayList23, arrayList15, arrayList24));
                    z11 = false;
                    t0.a(0, arrayList20);
                    z0Var4.q(obj10, arrayList15, arrayList16);
                    boolean containsValue = hashMap.containsValue(Boolean.TRUE);
                    Context context = viewGroup.getContext();
                    ArrayList arrayList25 = new ArrayList();
                    it = arrayList14.iterator();
                    boolean z19 = z11;
                    while (it.hasNext()) {
                        b bVar7 = (b) it.next();
                        if (bVar7.b()) {
                            bVar7.a();
                        } else {
                            w.a c12 = bVar7.c(context);
                            if (c12 == null) {
                                bVar7.a();
                            } else {
                                Animator animator = c12.f3590b;
                                if (animator == null) {
                                    arrayList25.add(bVar7);
                                } else {
                                    c1.e eVar22 = bVar7.f3390a;
                                    Fragment fragment6 = eVar22.f3380c;
                                    if (Boolean.TRUE.equals(hashMap.get(eVar22))) {
                                        if (h0.H(2)) {
                                            Log.v(str4, "Ignoring Animator set on " + fragment6 + " as this Fragment was involved in a Transition.");
                                        }
                                        bVar7.a();
                                    } else {
                                        if (eVar22.f3378a == c1.e.c.GONE) {
                                            z16 = true;
                                        } else {
                                            z16 = z11;
                                        }
                                        ArrayList arrayList26 = arrayList2;
                                        if (z16) {
                                            arrayList26.remove(eVar22);
                                        }
                                        View view12 = fragment6.O;
                                        viewGroup.startViewTransition(view12);
                                        animator.addListener(new f(viewGroup, view12, z16, eVar22, bVar7));
                                        animator.setTarget(view12);
                                        animator.start();
                                        if (h0.H(2)) {
                                            Log.v(str4, "Animator from operation " + eVar22 + " has started.");
                                        }
                                        bVar7.f3391b.b(new g(animator, eVar22));
                                        arrayList2 = arrayList26;
                                        z19 = true;
                                    }
                                }
                            }
                        }
                    }
                    ArrayList arrayList27 = arrayList2;
                    it2 = arrayList25.iterator();
                    while (it2.hasNext()) {
                        b bVar8 = (b) it2.next();
                        c1.e eVar23 = bVar8.f3390a;
                        Fragment fragment7 = eVar23.f3380c;
                        if (containsValue) {
                            if (h0.H(2)) {
                                Log.v(str4, "Ignoring Animation set on " + fragment7 + " as Animations cannot run alongside Transitions.");
                            }
                            bVar8.a();
                        } else if (z19) {
                            if (h0.H(2)) {
                                Log.v(str4, "Ignoring Animation set on " + fragment7 + " as Animations cannot run alongside Animators.");
                            }
                            bVar8.a();
                        } else {
                            View view13 = fragment7.O;
                            w.a c13 = bVar8.c(context);
                            c13.getClass();
                            Animation animation = c13.f3589a;
                            animation.getClass();
                            if (eVar23.f3378a != c1.e.c.REMOVED) {
                                view13.startAnimation(animation);
                                bVar8.a();
                            } else {
                                viewGroup.startViewTransition(view13);
                                w.b bVar9 = new w.b(animation, viewGroup, view13);
                                bVar9.setAnimationListener(new h(view13, viewGroup, bVar8, eVar23));
                                view13.startAnimation(bVar9);
                                if (h0.H(2)) {
                                    Log.v(str4, "Animation from operation " + eVar23 + " has started.");
                                }
                            }
                            bVar8.f3391b.b(new i(view13, viewGroup, bVar8, eVar23));
                        }
                    }
                    it3 = arrayList27.iterator();
                    while (it3.hasNext()) {
                        c1.e eVar24 = (c1.e) it3.next();
                        eVar24.f3378a.applyState(eVar24.f3380c.O);
                    }
                    arrayList27.clear();
                    if (!h0.H(2)) {
                        Log.v(str4, "Completed executing operations from " + eVar + str5 + eVar3);
                        return;
                    }
                    return;
                }
            }
        }
        eVar3 = eVar2;
        arrayList2 = arrayList13;
        z11 = false;
        boolean containsValue2 = hashMap.containsValue(Boolean.TRUE);
        Context context2 = viewGroup.getContext();
        ArrayList arrayList252 = new ArrayList();
        it = arrayList14.iterator();
        boolean z192 = z11;
        while (it.hasNext()) {
        }
        ArrayList arrayList272 = arrayList2;
        it2 = arrayList252.iterator();
        while (it2.hasNext()) {
        }
        it3 = arrayList272.iterator();
        while (it3.hasNext()) {
        }
        arrayList272.clear();
        if (!h0.H(2)) {
        }
    }
}
