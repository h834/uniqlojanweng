package h1;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a1;
import androidx.lifecycle.k;
import androidx.lifecycle.z;
import com.uniqlo.sg.catalogue.R;
import h1.k;
import h1.r;
import h1.s;
import ij.zn;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* compiled from: ViewDataBinding.java */
/* loaded from: classes.dex */
public abstract class v extends h1.a implements b5.a {

    /* renamed from: w, reason: collision with root package name */
    public static final boolean f15075w = true;

    /* renamed from: b, reason: collision with root package name */
    public final e f15079b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f15080c;

    /* renamed from: d, reason: collision with root package name */
    public final y[] f15081d;

    /* renamed from: e, reason: collision with root package name */
    public final View f15082e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f15083f;

    /* renamed from: i, reason: collision with root package name */
    public final Choreographer f15084i;

    /* renamed from: p, reason: collision with root package name */
    public final w f15085p;

    /* renamed from: q, reason: collision with root package name */
    public final Handler f15086q;

    /* renamed from: r, reason: collision with root package name */
    public final h1.f f15087r;

    /* renamed from: s, reason: collision with root package name */
    public v f15088s;

    /* renamed from: t, reason: collision with root package name */
    public androidx.lifecycle.r f15089t;
    public g u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f15074v = Build.VERSION.SDK_INT;

    /* renamed from: x, reason: collision with root package name */
    public static final a f15076x = new a();

    /* renamed from: y, reason: collision with root package name */
    public static final b f15077y = new b();

    /* renamed from: z, reason: collision with root package name */
    public static final c f15078z = new c();
    public static final ReferenceQueue<v> A = new ReferenceQueue<>();
    public static final d B = new d();

    /* compiled from: ViewDataBinding.java */
    /* loaded from: classes.dex */
    public class a implements h1.d {
        @Override // h1.d
        public final y a(v vVar, int i10, ReferenceQueue<v> referenceQueue) {
            return new k(vVar, i10, referenceQueue).f15098a;
        }
    }

    /* compiled from: ViewDataBinding.java */
    /* loaded from: classes.dex */
    public class b implements h1.d {
        @Override // h1.d
        public final y a(v vVar, int i10, ReferenceQueue<v> referenceQueue) {
            return new i(vVar, i10, referenceQueue).f15096a;
        }
    }

    /* compiled from: ViewDataBinding.java */
    /* loaded from: classes.dex */
    public class c implements h1.d {
        @Override // h1.d
        public final y a(v vVar, int i10, ReferenceQueue<v> referenceQueue) {
            return new j(vVar, i10, referenceQueue).f15097a;
        }
    }

    /* compiled from: ViewDataBinding.java */
    /* loaded from: classes.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (this) {
                v.this.f15080c = false;
            }
            while (true) {
                Reference<? extends v> poll = v.A.poll();
                if (poll == null) {
                    break;
                } else if (poll instanceof y) {
                    ((y) poll).a();
                }
            }
            if (!v.this.f15082e.isAttachedToWindow()) {
                View view = v.this.f15082e;
                d dVar = v.B;
                view.removeOnAttachStateChangeListener(dVar);
                v.this.f15082e.addOnAttachStateChangeListener(dVar);
                return;
            }
            v.this.H();
        }
    }

    /* compiled from: ViewDataBinding.java */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a, reason: collision with root package name */
        public final String[][] f15091a;

        /* renamed from: b, reason: collision with root package name */
        public final int[][] f15092b;

        /* renamed from: c, reason: collision with root package name */
        public final int[][] f15093c;

        public f(int i10) {
            this.f15091a = new String[i10];
            this.f15092b = new int[i10];
            this.f15093c = new int[i10];
        }

        public final void a(int i10, int[] iArr, int[] iArr2, String[] strArr) {
            this.f15091a[i10] = strArr;
            this.f15092b[i10] = iArr;
            this.f15093c[i10] = iArr2;
        }
    }

    /* compiled from: ViewDataBinding.java */
    /* loaded from: classes.dex */
    public static class g implements androidx.lifecycle.q {

        /* renamed from: a, reason: collision with root package name */
        public final WeakReference<v> f15094a;

        public g(v vVar) {
            this.f15094a = new WeakReference<>(vVar);
        }

        @z(k.a.ON_START)
        public void onStart() {
            v vVar = this.f15094a.get();
            if (vVar != null) {
                vVar.H();
            }
        }
    }

    /* compiled from: ViewDataBinding.java */
    /* loaded from: classes.dex */
    public static abstract class h extends k.a implements h1.h {

        /* renamed from: a, reason: collision with root package name */
        public final int f15095a = 152;

        @Override // h1.k.a
        public final void e(int i10, h1.k kVar) {
            if (i10 == this.f15095a || i10 == 0) {
                ((zn.a) this).a();
            }
        }
    }

    public v(int i10, View view, Object obj) {
        h1.f u = u(obj);
        this.f15079b = new e();
        this.f15080c = false;
        this.f15087r = u;
        this.f15081d = new y[i10];
        this.f15082e = view;
        if (Looper.myLooper() != null) {
            if (f15075w) {
                this.f15084i = Choreographer.getInstance();
                this.f15085p = new w(this);
                return;
            } else {
                this.f15085p = null;
                this.f15086q = new Handler(Looper.myLooper());
                return;
            }
        }
        throw new IllegalStateException("DataBinding must be created in view's UI Thread");
    }

    public static int I(View view, int i10) {
        return view.getContext().getColor(i10);
    }

    public static <T extends v> T Y(@NonNull LayoutInflater layoutInflater, int i10, ViewGroup viewGroup, boolean z10, Object obj) {
        boolean z11;
        h1.f u = u(obj);
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        int i11 = 0;
        if (viewGroup != null && z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            i11 = viewGroup.getChildCount();
        }
        View inflate = layoutInflater.inflate(i10, viewGroup, z10);
        if (z11) {
            return (T) h1.g.b(u, viewGroup, i11, i10);
        }
        return (T) h1.g.a(u, inflate, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a0(h1.f fVar, View view, Object[] objArr, f fVar2, SparseIntArray sparseIntArray, boolean z10) {
        v vVar;
        String str;
        int i10;
        boolean z11;
        int i11;
        int i12;
        int i13;
        boolean z12;
        int i14;
        String str2;
        int i15;
        boolean z13;
        int id2;
        int i16;
        int i17;
        boolean z14;
        f fVar3 = fVar2;
        if (view != null) {
            vVar = (v) view.getTag(R.id.dataBinding);
        } else {
            vVar = null;
        }
        if (vVar != null) {
            return;
        }
        Object tag = view.getTag();
        if (tag instanceof String) {
            str = (String) tag;
        } else {
            str = null;
        }
        int i18 = -1;
        int i19 = 1;
        if (z10 && str != null && str.startsWith("layout")) {
            int lastIndexOf = str.lastIndexOf(95);
            if (lastIndexOf > 0) {
                int i20 = lastIndexOf + 1;
                int length = str.length();
                if (length != i20) {
                    for (int i21 = i20; i21 < length; i21++) {
                        if (Character.isDigit(str.charAt(i21))) {
                        }
                    }
                    z14 = true;
                    if (z14) {
                        i17 = 0;
                        while (i20 < str.length()) {
                            i17 = (i17 * 10) + (str.charAt(i20) - '0');
                            i20++;
                        }
                        if (objArr[i17] == null) {
                            objArr[i17] = view;
                        }
                        if (fVar3 == null) {
                            i17 = -1;
                        }
                        z11 = true;
                        i10 = i17;
                    }
                }
                z14 = false;
                if (z14) {
                }
            }
            i17 = -1;
            z11 = false;
            i10 = i17;
        } else if (str != null && str.startsWith("binding_")) {
            int i22 = 0;
            for (int i23 = 8; i23 < str.length(); i23++) {
                i22 = (i22 * 10) + (str.charAt(i23) - '0');
            }
            if (objArr[i22] == null) {
                objArr[i22] = view;
            }
            if (fVar3 == null) {
                i22 = -1;
            }
            i10 = i22;
            z11 = true;
        } else {
            i10 = -1;
            z11 = false;
        }
        if (!z11 && (id2 = view.getId()) > 0 && sparseIntArray != null && (i16 = sparseIntArray.get(id2, -1)) >= 0 && objArr[i16] == null) {
            objArr[i16] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            int i24 = 0;
            int i25 = 0;
            while (i24 < childCount) {
                View childAt = viewGroup.getChildAt(i24);
                if (i10 >= 0 && (childAt.getTag() instanceof String)) {
                    String str3 = (String) childAt.getTag();
                    if (str3.endsWith("_0") && str3.startsWith("layout") && str3.indexOf(47) > 0) {
                        CharSequence subSequence = str3.subSequence(str3.indexOf(47) + i19, str3.length() - 2);
                        String[] strArr = fVar3.f15091a[i10];
                        int length2 = strArr.length;
                        int i26 = i25;
                        while (true) {
                            if (i26 < length2) {
                                if (TextUtils.equals(subSequence, strArr[i26])) {
                                    break;
                                } else {
                                    i26++;
                                }
                            } else {
                                i26 = i18;
                                break;
                            }
                        }
                        if (i26 >= 0) {
                            int i27 = i26 + 1;
                            int i28 = fVar3.f15092b[i10][i26];
                            int i29 = fVar3.f15093c[i10][i26];
                            String str4 = (String) viewGroup.getChildAt(i24).getTag();
                            String substring = str4.substring(0, str4.length() + i18);
                            int length3 = substring.length();
                            int childCount2 = viewGroup.getChildCount();
                            i11 = childCount;
                            int i30 = i24 + 1;
                            int i31 = i24;
                            while (i30 < childCount2) {
                                View childAt2 = viewGroup.getChildAt(i30);
                                if (childAt2.getTag() instanceof String) {
                                    str2 = (String) childAt2.getTag();
                                } else {
                                    str2 = null;
                                }
                                if (str2 != null && str2.startsWith(substring)) {
                                    i15 = childCount2;
                                    if (str2.length() == str4.length() && str2.charAt(str2.length() - 1) == '0') {
                                        break;
                                    }
                                    int length4 = str2.length();
                                    if (length4 != length3) {
                                        for (int i32 = length3; i32 < length4; i32++) {
                                            if (Character.isDigit(str2.charAt(i32))) {
                                            }
                                        }
                                        z13 = true;
                                        if (!z13) {
                                            i31 = i30;
                                        }
                                    }
                                    z13 = false;
                                    if (!z13) {
                                    }
                                } else {
                                    i15 = childCount2;
                                }
                                i30++;
                                childCount2 = i15;
                            }
                            if (i31 == i24) {
                                objArr[i28] = h1.g.a(fVar, childAt, i29);
                            } else {
                                int i33 = (i31 - i24) + 1;
                                View[] viewArr = new View[i33];
                                for (int i34 = 0; i34 < i33; i34++) {
                                    viewArr[i34] = viewGroup.getChildAt(i24 + i34);
                                }
                                objArr[i28] = h1.g.f15062a.c(fVar, viewArr, i29);
                                i24 = (i33 - 1) + i24;
                            }
                            i13 = i27;
                            i12 = i24;
                            z12 = true;
                            if (z12) {
                                i14 = i11;
                                a0(fVar, childAt, objArr, fVar2, sparseIntArray, false);
                            } else {
                                i14 = i11;
                            }
                            int i35 = i12 + 1;
                            fVar3 = fVar2;
                            i19 = 1;
                            i24 = i35;
                            i25 = i13;
                            childCount = i14;
                            i18 = -1;
                        }
                    }
                }
                i11 = childCount;
                i12 = i24;
                i13 = i25;
                z12 = false;
                if (z12) {
                }
                int i352 = i12 + 1;
                fVar3 = fVar2;
                i19 = 1;
                i24 = i352;
                i25 = i13;
                childCount = i14;
                i18 = -1;
            }
        }
    }

    public static Object[] b0(h1.f fVar, View view, int i10, f fVar2, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i10];
        a0(fVar, view, objArr, fVar2, sparseIntArray, true);
        return objArr;
    }

    public static Object[] c0(h1.f fVar, View[] viewArr, int i10, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i10];
        for (View view : viewArr) {
            a0(fVar, view, objArr, null, sparseIntArray, true);
        }
        return objArr;
    }

    public static float g0(Float f10) {
        if (f10 == null) {
            return 0.0f;
        }
        return f10.floatValue();
    }

    public static int h0(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static boolean i0(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static v s(int i10, View view, Object obj) {
        return h1.g.a(u(obj), view, i10);
    }

    public static h1.f u(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof h1.f) {
            return (h1.f) obj;
        }
        throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
    }

    public abstract void C();

    public final void D() {
        if (this.f15083f) {
            f0();
        } else {
            if (!X()) {
                return;
            }
            this.f15083f = true;
            C();
            this.f15083f = false;
        }
    }

    public final void H() {
        v vVar = this.f15088s;
        if (vVar == null) {
            D();
        } else {
            vVar.H();
        }
    }

    public abstract boolean X();

    public abstract void Z();

    public abstract boolean d0(Object obj, int i10, int i11);

    /* JADX WARN: Multi-variable type inference failed */
    public final void e0(int i10, Object obj, h1.d dVar) {
        if (obj == 0) {
            return;
        }
        y[] yVarArr = this.f15081d;
        y yVar = yVarArr[i10];
        if (yVar == null) {
            yVar = dVar.a(this, i10, A);
            yVarArr[i10] = yVar;
            androidx.lifecycle.r rVar = this.f15089t;
            if (rVar != null) {
                yVar.f15105a.b(rVar);
            }
        }
        yVar.a();
        yVar.f15107c = obj;
        yVar.f15105a.d(obj);
    }

    public final void f0() {
        v vVar = this.f15088s;
        if (vVar != null) {
            vVar.f0();
            return;
        }
        androidx.lifecycle.r rVar = this.f15089t;
        if (rVar != null && !rVar.getLifecycle().b().isAtLeast(k.b.STARTED)) {
            return;
        }
        synchronized (this) {
            if (this.f15080c) {
                return;
            }
            this.f15080c = true;
            if (f15075w) {
                this.f15084i.postFrameCallback(this.f15085p);
            } else {
                this.f15086q.post(this.f15079b);
            }
        }
    }

    @Override // b5.a
    @NonNull
    public final View getRoot() {
        return this.f15082e;
    }

    public void j0(a1 a1Var) {
        if (a1Var instanceof Fragment) {
            Log.w("DataBinding", "Setting the fragment as the LifecycleOwner might cause memory leaks because views lives shorter than the Fragment. Consider using Fragment's view lifecycle");
        }
        androidx.lifecycle.r rVar = this.f15089t;
        if (rVar == a1Var) {
            return;
        }
        if (rVar != null) {
            rVar.getLifecycle().c(this.u);
        }
        this.f15089t = a1Var;
        if (a1Var != null) {
            if (this.u == null) {
                this.u = new g(this);
            }
            a1Var.b();
            a1Var.f3345d.a(this.u);
        }
        for (y yVar : this.f15081d) {
            if (yVar != null) {
                yVar.f15105a.b(a1Var);
            }
        }
    }

    public final void k0(int i10, h1.k kVar) {
        m0(i10, kVar, f15076x);
    }

    public final void l0(int i10, l lVar) {
        m0(i10, lVar, f15077y);
    }

    public final boolean m0(int i10, Object obj, h1.d dVar) {
        y[] yVarArr = this.f15081d;
        if (obj == null) {
            y yVar = yVarArr[i10];
            if (yVar == null) {
                return false;
            }
            return yVar.a();
        }
        y yVar2 = yVarArr[i10];
        if (yVar2 == null) {
            e0(i10, obj, dVar);
            return true;
        }
        if (yVar2.f15107c == obj) {
            return false;
        }
        if (yVar2 != null) {
            yVar2.a();
        }
        e0(i10, obj, dVar);
        return true;
    }

    /* compiled from: ViewDataBinding.java */
    /* loaded from: classes.dex */
    public class d implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            v vVar;
            if (view != null) {
                vVar = (v) view.getTag(R.id.dataBinding);
            } else {
                vVar = null;
            }
            vVar.f15079b.run();
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    /* compiled from: ViewDataBinding.java */
    /* loaded from: classes.dex */
    public static class i extends r.a implements t<r> {

        /* renamed from: a, reason: collision with root package name */
        public final y<r> f15096a;

        public i(v vVar, int i10, ReferenceQueue<v> referenceQueue) {
            this.f15096a = new y<>(vVar, i10, this, referenceQueue);
        }

        @Override // h1.r.a
        public final void a(r rVar) {
            r rVar2;
            y<r> yVar = this.f15096a;
            v vVar = (v) yVar.get();
            if (vVar == null) {
                yVar.a();
            }
            if (vVar != null && (rVar2 = yVar.f15107c) == rVar && vVar.d0(rVar2, yVar.f15106b, 0)) {
                vVar.f0();
            }
        }

        @Override // h1.t
        public final void c(r rVar) {
            rVar.I(this);
        }

        @Override // h1.t
        public final void d(r rVar) {
            rVar.u(this);
        }

        @Override // h1.r.a
        public final void e(r rVar) {
            a(rVar);
        }

        @Override // h1.r.a
        public final void f(r rVar) {
            a(rVar);
        }

        @Override // h1.r.a
        public final void g(r rVar) {
            a(rVar);
        }

        @Override // h1.r.a
        public final void h(r rVar) {
            a(rVar);
        }

        @Override // h1.t
        public final void b(androidx.lifecycle.r rVar) {
        }
    }

    /* compiled from: ViewDataBinding.java */
    /* loaded from: classes.dex */
    public static class j extends s.a implements t<s> {

        /* renamed from: a, reason: collision with root package name */
        public final y<s> f15097a;

        public j(v vVar, int i10, ReferenceQueue<v> referenceQueue) {
            this.f15097a = new y<>(vVar, i10, this, referenceQueue);
        }

        @Override // h1.s.a
        public final void a(s sVar) {
            y<s> yVar = this.f15097a;
            v vVar = (v) yVar.get();
            if (vVar == null) {
                yVar.a();
            }
            if (vVar != null && sVar == yVar.f15107c && vVar.d0(sVar, yVar.f15106b, 0)) {
                vVar.f0();
            }
        }

        @Override // h1.t
        public final void c(s sVar) {
            sVar.b(this);
        }

        @Override // h1.t
        public final void d(s sVar) {
            sVar.c(this);
        }

        @Override // h1.t
        public final void b(androidx.lifecycle.r rVar) {
        }
    }

    /* compiled from: ViewDataBinding.java */
    /* loaded from: classes.dex */
    public static class k extends k.a implements t<h1.k> {

        /* renamed from: a, reason: collision with root package name */
        public final y<h1.k> f15098a;

        public k(v vVar, int i10, ReferenceQueue<v> referenceQueue) {
            this.f15098a = new y<>(vVar, i10, this, referenceQueue);
        }

        @Override // h1.t
        public final void c(h1.k kVar) {
            kVar.c(this);
        }

        @Override // h1.t
        public final void d(h1.k kVar) {
            kVar.h(this);
        }

        @Override // h1.k.a
        public final void e(int i10, h1.k kVar) {
            y<h1.k> yVar = this.f15098a;
            v vVar = (v) yVar.get();
            if (vVar == null) {
                yVar.a();
            }
            if (vVar != null && yVar.f15107c == kVar && vVar.d0(kVar, yVar.f15106b, i10)) {
                vVar.f0();
            }
        }

        @Override // h1.t
        public final void b(androidx.lifecycle.r rVar) {
        }
    }
}
