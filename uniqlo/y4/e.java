package y4;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeConverter;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.os.Build;
import android.util.Log;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: ChangeTransform.java */
/* loaded from: classes.dex */
public final class e extends w {
    public static final String[] K = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};
    public static final a L = new a();
    public static final b M = new b();
    public static final boolean N = true;
    public final boolean H = true;
    public final boolean I = true;
    public final Matrix J = new Matrix();

    /* compiled from: ChangeTransform.java */
    /* loaded from: classes.dex */
    public class a extends Property<d, float[]> {
        public a() {
            super(float[].class, "nonTranslations");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ float[] get(d dVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(d dVar, float[] fArr) {
            d dVar2 = dVar;
            float[] fArr2 = fArr;
            dVar2.getClass();
            System.arraycopy(fArr2, 0, dVar2.f36546c, 0, fArr2.length);
            dVar2.a();
        }
    }

    /* compiled from: ChangeTransform.java */
    /* loaded from: classes.dex */
    public class b extends Property<d, PointF> {
        public b() {
            super(PointF.class, "translations");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(d dVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(d dVar, PointF pointF) {
            d dVar2 = dVar;
            PointF pointF2 = pointF;
            dVar2.getClass();
            dVar2.f36547d = pointF2.x;
            dVar2.f36548e = pointF2.y;
            dVar2.a();
        }
    }

    /* compiled from: ChangeTransform.java */
    /* loaded from: classes.dex */
    public static class c extends z {

        /* renamed from: a, reason: collision with root package name */
        public final View f36542a;

        /* renamed from: b, reason: collision with root package name */
        public final o f36543b;

        public c(View view, o oVar) {
            this.f36542a = view;
            this.f36543b = oVar;
        }

        @Override // y4.z, y4.w.d
        public final void a() {
            this.f36543b.setVisibility(4);
        }

        @Override // y4.w.d
        public final void c(@NonNull w wVar) {
            wVar.y(this);
            int i10 = Build.VERSION.SDK_INT;
            View view = this.f36542a;
            if (i10 == 28) {
                if (!q.f36614i) {
                    try {
                        if (!q.f36610c) {
                            try {
                                q.f36609b = Class.forName("android.view.GhostView");
                            } catch (ClassNotFoundException e10) {
                                Log.i("GhostViewApi21", "Failed to retrieve GhostView class", e10);
                            }
                            q.f36610c = true;
                        }
                        Method declaredMethod = q.f36609b.getDeclaredMethod("removeGhost", View.class);
                        q.f36613f = declaredMethod;
                        declaredMethod.setAccessible(true);
                    } catch (NoSuchMethodException e11) {
                        Log.i("GhostViewApi21", "Failed to retrieve removeGhost method", e11);
                    }
                    q.f36614i = true;
                }
                Method method = q.f36613f;
                if (method != null) {
                    try {
                        method.invoke(null, view);
                    } catch (IllegalAccessException unused) {
                    } catch (InvocationTargetException e12) {
                        throw new RuntimeException(e12.getCause());
                    }
                }
            } else {
                int i11 = r.f36618i;
                r rVar = (r) view.getTag(R.id.ghost_view);
                if (rVar != null) {
                    int i12 = rVar.f36622d - 1;
                    rVar.f36622d = i12;
                    if (i12 <= 0) {
                        ((p) rVar.getParent()).removeView(rVar);
                    }
                }
            }
            view.setTag(R.id.transition_transform, null);
            view.setTag(R.id.parent_matrix, null);
        }

        @Override // y4.z, y4.w.d
        public final void e() {
            this.f36543b.setVisibility(0);
        }
    }

    /* compiled from: ChangeTransform.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public final Matrix f36544a = new Matrix();

        /* renamed from: b, reason: collision with root package name */
        public final View f36545b;

        /* renamed from: c, reason: collision with root package name */
        public final float[] f36546c;

        /* renamed from: d, reason: collision with root package name */
        public float f36547d;

        /* renamed from: e, reason: collision with root package name */
        public float f36548e;

        public d(View view, float[] fArr) {
            this.f36545b = view;
            float[] fArr2 = (float[]) fArr.clone();
            this.f36546c = fArr2;
            this.f36547d = fArr2[2];
            this.f36548e = fArr2[5];
            a();
        }

        public final void a() {
            float f10 = this.f36547d;
            float[] fArr = this.f36546c;
            fArr[2] = f10;
            fArr[5] = this.f36548e;
            Matrix matrix = this.f36544a;
            matrix.setValues(fArr);
            f0.f36566a.e(this.f36545b, matrix);
        }
    }

    /* compiled from: ChangeTransform.java */
    /* renamed from: y4.e$e, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0529e {

        /* renamed from: a, reason: collision with root package name */
        public final float f36549a;

        /* renamed from: b, reason: collision with root package name */
        public final float f36550b;

        /* renamed from: c, reason: collision with root package name */
        public final float f36551c;

        /* renamed from: d, reason: collision with root package name */
        public final float f36552d;

        /* renamed from: e, reason: collision with root package name */
        public final float f36553e;

        /* renamed from: f, reason: collision with root package name */
        public final float f36554f;

        /* renamed from: g, reason: collision with root package name */
        public final float f36555g;
        public final float h;

        public C0529e(View view) {
            this.f36549a = view.getTranslationX();
            this.f36550b = view.getTranslationY();
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            this.f36551c = e0.i.l(view);
            this.f36552d = view.getScaleX();
            this.f36553e = view.getScaleY();
            this.f36554f = view.getRotationX();
            this.f36555g = view.getRotationY();
            this.h = view.getRotation();
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof C0529e)) {
                return false;
            }
            C0529e c0529e = (C0529e) obj;
            if (c0529e.f36549a != this.f36549a || c0529e.f36550b != this.f36550b || c0529e.f36551c != this.f36551c || c0529e.f36552d != this.f36552d || c0529e.f36553e != this.f36553e || c0529e.f36554f != this.f36554f || c0529e.f36555g != this.f36555g || c0529e.h != this.h) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            int i10;
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            float f10 = this.f36549a;
            int i17 = 0;
            if (f10 != 0.0f) {
                i10 = Float.floatToIntBits(f10);
            } else {
                i10 = 0;
            }
            int i18 = i10 * 31;
            float f11 = this.f36550b;
            if (f11 != 0.0f) {
                i11 = Float.floatToIntBits(f11);
            } else {
                i11 = 0;
            }
            int i19 = (i18 + i11) * 31;
            float f12 = this.f36551c;
            if (f12 != 0.0f) {
                i12 = Float.floatToIntBits(f12);
            } else {
                i12 = 0;
            }
            int i20 = (i19 + i12) * 31;
            float f13 = this.f36552d;
            if (f13 != 0.0f) {
                i13 = Float.floatToIntBits(f13);
            } else {
                i13 = 0;
            }
            int i21 = (i20 + i13) * 31;
            float f14 = this.f36553e;
            if (f14 != 0.0f) {
                i14 = Float.floatToIntBits(f14);
            } else {
                i14 = 0;
            }
            int i22 = (i21 + i14) * 31;
            float f15 = this.f36554f;
            if (f15 != 0.0f) {
                i15 = Float.floatToIntBits(f15);
            } else {
                i15 = 0;
            }
            int i23 = (i22 + i15) * 31;
            float f16 = this.f36555g;
            if (f16 != 0.0f) {
                i16 = Float.floatToIntBits(f16);
            } else {
                i16 = 0;
            }
            int i24 = (i23 + i16) * 31;
            float f17 = this.h;
            if (f17 != 0.0f) {
                i17 = Float.floatToIntBits(f17);
            }
            return i24 + i17;
        }
    }

    public final void L(c0 c0Var) {
        Matrix matrix;
        View view = c0Var.f36535b;
        if (view.getVisibility() == 8) {
            return;
        }
        HashMap hashMap = c0Var.f36534a;
        hashMap.put("android:changeTransform:parent", view.getParent());
        hashMap.put("android:changeTransform:transforms", new C0529e(view));
        Matrix matrix2 = view.getMatrix();
        if (matrix2 != null && !matrix2.isIdentity()) {
            matrix = new Matrix(matrix2);
        } else {
            matrix = null;
        }
        hashMap.put("android:changeTransform:matrix", matrix);
        if (this.I) {
            Matrix matrix3 = new Matrix();
            f0.f36566a.f((ViewGroup) view.getParent(), matrix3);
            matrix3.preTranslate(-r2.getScrollX(), -r2.getScrollY());
            hashMap.put("android:changeTransform:parentMatrix", matrix3);
            hashMap.put("android:changeTransform:intermediateMatrix", view.getTag(R.id.transition_transform));
            hashMap.put("android:changeTransform:intermediateParentMatrix", view.getTag(R.id.parent_matrix));
        }
    }

    @Override // y4.w
    public final void e(@NonNull c0 c0Var) {
        L(c0Var);
    }

    @Override // y4.w
    public final void i(@NonNull c0 c0Var) {
        L(c0Var);
        if (!N) {
            View view = c0Var.f36535b;
            ((ViewGroup) view.getParent()).startViewTransition(view);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:136:0x0301, code lost:
    
        if (r14.getZ() > r3.getZ()) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x03c4, code lost:
    
        r7 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x03c1, code lost:
    
        if (r9.size() == r8) goto L167;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.lang.reflect.AccessibleObject, java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r6v9, types: [y4.q] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // y4.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Animator m(@NonNull ViewGroup viewGroup, c0 c0Var, c0 c0Var2) {
        boolean z10;
        Matrix matrix;
        Matrix matrix2;
        Matrix matrix3;
        Matrix matrix4;
        Matrix matrix5;
        View view;
        ViewGroup viewGroup2;
        HashMap hashMap;
        Object obj;
        Object obj2;
        ?? r13;
        Animator animator;
        boolean z11;
        Animator animator2;
        int i10;
        boolean z12;
        View view2;
        r rVar;
        boolean z13;
        ArrayList arrayList;
        Animator animator3;
        View view3;
        int i11;
        int i12;
        char c10;
        int i13;
        int i14;
        boolean z14;
        int childDrawingOrder;
        p pVar;
        char c11;
        char c12;
        Method method;
        View view4;
        if (c0Var != null && c0Var2 != null) {
            HashMap hashMap2 = c0Var.f36534a;
            if (hashMap2.containsKey("android:changeTransform:parent")) {
                HashMap hashMap3 = c0Var2.f36534a;
                if (hashMap3.containsKey("android:changeTransform:parent")) {
                    ViewGroup viewGroup3 = (ViewGroup) hashMap2.get("android:changeTransform:parent");
                    ViewGroup viewGroup4 = (ViewGroup) hashMap3.get("android:changeTransform:parent");
                    if (this.I) {
                        if (v(viewGroup3)) {
                        }
                        boolean z15 = false;
                        if (!z15) {
                            z10 = true;
                            matrix = (Matrix) hashMap2.get("android:changeTransform:intermediateMatrix");
                            if (matrix != null) {
                                hashMap2.put("android:changeTransform:matrix", matrix);
                            }
                            matrix2 = (Matrix) hashMap2.get("android:changeTransform:intermediateParentMatrix");
                            if (matrix2 != null) {
                                hashMap2.put("android:changeTransform:parentMatrix", matrix2);
                            }
                            View view5 = c0Var2.f36535b;
                            if (z10) {
                                Matrix matrix6 = (Matrix) hashMap3.get("android:changeTransform:parentMatrix");
                                view5.setTag(R.id.parent_matrix, matrix6);
                                Matrix matrix7 = this.J;
                                matrix7.reset();
                                matrix6.invert(matrix7);
                                Matrix matrix8 = (Matrix) hashMap2.get("android:changeTransform:matrix");
                                if (matrix8 == null) {
                                    matrix8 = new Matrix();
                                    hashMap2.put("android:changeTransform:matrix", matrix8);
                                }
                                matrix8.postConcat((Matrix) hashMap2.get("android:changeTransform:parentMatrix"));
                                matrix8.postConcat(matrix7);
                            }
                            matrix3 = (Matrix) hashMap2.get("android:changeTransform:matrix");
                            matrix4 = (Matrix) hashMap3.get("android:changeTransform:matrix");
                            if (matrix3 == null) {
                                matrix3 = s.f36626a;
                            }
                            if (matrix4 == null) {
                                matrix4 = s.f36626a;
                            }
                            matrix5 = matrix4;
                            if (!matrix3.equals(matrix5)) {
                                view = view5;
                                hashMap = hashMap2;
                                obj2 = "android:changeTransform:parent";
                                viewGroup2 = viewGroup3;
                                animator = null;
                                r13 = 1;
                                obj = "android:changeTransform:parentMatrix";
                            } else {
                                C0529e c0529e = (C0529e) hashMap3.get("android:changeTransform:transforms");
                                view5.setTranslationX(0.0f);
                                view5.setTranslationY(0.0f);
                                WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                                e0.i.w(view5, 0.0f);
                                view5.setScaleX(1.0f);
                                view5.setScaleY(1.0f);
                                view5.setRotationX(0.0f);
                                view5.setRotationY(0.0f);
                                view5.setRotation(0.0f);
                                float[] fArr = new float[9];
                                matrix3.getValues(fArr);
                                float[] fArr2 = new float[9];
                                matrix5.getValues(fArr2);
                                d dVar = new d(view5, fArr);
                                view = view5;
                                viewGroup2 = viewGroup3;
                                Animator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(dVar, PropertyValuesHolder.ofObject(L, new i(new float[9]), fArr, fArr2), PropertyValuesHolder.ofObject(M, (TypeConverter) null, this.D.a(fArr[2], fArr[5], fArr2[2], fArr2[5])));
                                hashMap = hashMap2;
                                obj = "android:changeTransform:parentMatrix";
                                obj2 = "android:changeTransform:parent";
                                r13 = 1;
                                f fVar = new f(this, z10, matrix5, view, c0529e, dVar);
                                ofPropertyValuesHolder.addListener(fVar);
                                ofPropertyValuesHolder.addPauseListener(fVar);
                                animator = ofPropertyValuesHolder;
                            }
                            z11 = N;
                            View view6 = c0Var.f36535b;
                            if (!z10 && animator != null && this.H) {
                                Matrix matrix9 = new Matrix((Matrix) hashMap3.get(obj));
                                f0.f36566a.g(viewGroup, matrix9);
                                if (Build.VERSION.SDK_INT == 28) {
                                    if (!q.f36612e) {
                                        try {
                                            if (!q.f36610c) {
                                                try {
                                                    q.f36609b = Class.forName("android.view.GhostView");
                                                } catch (ClassNotFoundException e10) {
                                                    Log.i("GhostViewApi21", "Failed to retrieve GhostView class", e10);
                                                }
                                                q.f36610c = r13;
                                            }
                                            Class cls = q.f36609b;
                                            Class<?>[] clsArr = new Class[3];
                                            c12 = 0;
                                            try {
                                                clsArr[0] = View.class;
                                                clsArr[r13] = ViewGroup.class;
                                                c11 = 2;
                                                try {
                                                    clsArr[2] = Matrix.class;
                                                    ?? declaredMethod = cls.getDeclaredMethod("addGhost", clsArr);
                                                    q.f36611d = declaredMethod;
                                                    declaredMethod.setAccessible(r13);
                                                } catch (NoSuchMethodException e11) {
                                                    e = e11;
                                                    Log.i("GhostViewApi21", "Failed to retrieve addGhost method", e);
                                                    q.f36612e = r13;
                                                    method = q.f36611d;
                                                    if (method != null) {
                                                    }
                                                    view4 = view;
                                                    rVar = null;
                                                    z12 = z11;
                                                    animator2 = animator;
                                                    view2 = view4;
                                                    if (rVar != null) {
                                                    }
                                                    return animator2;
                                                }
                                            } catch (NoSuchMethodException e12) {
                                                e = e12;
                                                c11 = 2;
                                            }
                                        } catch (NoSuchMethodException e13) {
                                            e = e13;
                                            c11 = 2;
                                            c12 = 0;
                                            Log.i("GhostViewApi21", "Failed to retrieve addGhost method", e);
                                            q.f36612e = r13;
                                            method = q.f36611d;
                                            if (method != null) {
                                            }
                                            view4 = view;
                                            rVar = null;
                                            z12 = z11;
                                            animator2 = animator;
                                            view2 = view4;
                                            if (rVar != null) {
                                            }
                                            return animator2;
                                        }
                                        q.f36612e = r13;
                                    } else {
                                        c11 = 2;
                                        c12 = 0;
                                    }
                                    method = q.f36611d;
                                    if (method != null) {
                                        try {
                                            try {
                                                Object[] objArr = new Object[3];
                                                view4 = view;
                                                try {
                                                    objArr[c12] = view4;
                                                    objArr[r13] = viewGroup;
                                                    objArr[c11] = matrix9;
                                                    rVar = new q((View) method.invoke(null, objArr));
                                                } catch (IllegalAccessException unused) {
                                                }
                                            } catch (InvocationTargetException e14) {
                                                throw new RuntimeException(e14.getCause());
                                            }
                                        } catch (IllegalAccessException unused2) {
                                        }
                                        z12 = z11;
                                        animator2 = animator;
                                        view2 = view4;
                                    }
                                    view4 = view;
                                    rVar = null;
                                    z12 = z11;
                                    animator2 = animator;
                                    view2 = view4;
                                } else {
                                    View view7 = view;
                                    int i15 = 0;
                                    int i16 = r.f36618i;
                                    if (view7.getParent() instanceof ViewGroup) {
                                        int i17 = p.f36606c;
                                        p pVar2 = (p) viewGroup.getTag(R.id.ghost_view_holder);
                                        r rVar2 = (r) view7.getTag(R.id.ghost_view);
                                        if (rVar2 != null && (pVar = (p) rVar2.getParent()) != pVar2) {
                                            i10 = rVar2.f36622d;
                                            pVar.removeView(rVar2);
                                            rVar2 = null;
                                        } else {
                                            i10 = 0;
                                        }
                                        if (rVar2 == null) {
                                            rVar2 = new r(view7);
                                            rVar2.f36623e = matrix9;
                                            if (pVar2 == null) {
                                                pVar2 = new p(viewGroup);
                                            } else if (pVar2.f36608b) {
                                                ViewGroup viewGroup5 = pVar2.f36607a;
                                                viewGroup5.getOverlay().remove(pVar2);
                                                viewGroup5.getOverlay().add(pVar2);
                                            } else {
                                                throw new IllegalStateException("This GhostViewHolder is detached!");
                                            }
                                            r.b(viewGroup, pVar2);
                                            r.b(viewGroup, rVar2);
                                            ArrayList arrayList2 = new ArrayList();
                                            p.a(rVar2.f36621c, arrayList2);
                                            ArrayList arrayList3 = new ArrayList();
                                            int childCount = pVar2.getChildCount() - r13;
                                            int i18 = 0;
                                            while (i18 <= childCount) {
                                                int i19 = (i18 + childCount) / 2;
                                                p.a(((r) pVar2.getChildAt(i19)).f36621c, arrayList3);
                                                if (!arrayList2.isEmpty() && !arrayList3.isEmpty() && arrayList2.get(i15) == arrayList3.get(i15)) {
                                                    int min = Math.min(arrayList2.size(), arrayList3.size());
                                                    int i20 = 1;
                                                    while (true) {
                                                        if (i20 < min) {
                                                            View view8 = (View) arrayList2.get(i20);
                                                            arrayList = arrayList2;
                                                            View view9 = (View) arrayList3.get(i20);
                                                            if (view8 != view9) {
                                                                ViewGroup viewGroup6 = (ViewGroup) view8.getParent();
                                                                int childCount2 = viewGroup6.getChildCount();
                                                                if (view8.getZ() != view9.getZ()) {
                                                                    z13 = z11;
                                                                    animator3 = animator;
                                                                    view3 = view7;
                                                                    i12 = childCount;
                                                                    c10 = 2;
                                                                    i11 = 0;
                                                                } else {
                                                                    i12 = childCount;
                                                                    int i21 = 0;
                                                                    while (true) {
                                                                        if (i21 < childCount2) {
                                                                            int i22 = childCount2;
                                                                            animator3 = animator;
                                                                            if (Build.VERSION.SDK_INT >= 29) {
                                                                                childDrawingOrder = viewGroup6.getChildDrawingOrder(i21);
                                                                                z13 = z11;
                                                                                i14 = childDrawingOrder;
                                                                                view3 = view7;
                                                                                c10 = 2;
                                                                                i11 = 0;
                                                                            } else {
                                                                                if (!e0.f36558c) {
                                                                                    z13 = z11;
                                                                                    try {
                                                                                        Class[] clsArr2 = new Class[2];
                                                                                        Class cls2 = Integer.TYPE;
                                                                                        clsArr2[0] = cls2;
                                                                                        view3 = view7;
                                                                                        try {
                                                                                            clsArr2[1] = cls2;
                                                                                            Method declaredMethod2 = ViewGroup.class.getDeclaredMethod("getChildDrawingOrder", clsArr2);
                                                                                            e0.f36557b = declaredMethod2;
                                                                                            declaredMethod2.setAccessible(true);
                                                                                        } catch (NoSuchMethodException unused3) {
                                                                                            z14 = true;
                                                                                        }
                                                                                    } catch (NoSuchMethodException unused4) {
                                                                                        view3 = view7;
                                                                                    }
                                                                                    z14 = true;
                                                                                    e0.f36558c = z14;
                                                                                } else {
                                                                                    z13 = z11;
                                                                                    view3 = view7;
                                                                                }
                                                                                Method method2 = e0.f36557b;
                                                                                if (method2 != null) {
                                                                                    c10 = 2;
                                                                                    try {
                                                                                        Object[] objArr2 = new Object[2];
                                                                                        i11 = 0;
                                                                                        try {
                                                                                            objArr2[0] = Integer.valueOf(viewGroup6.getChildCount());
                                                                                            objArr2[1] = Integer.valueOf(i21);
                                                                                            i14 = ((Integer) method2.invoke(viewGroup6, objArr2)).intValue();
                                                                                        } catch (IllegalAccessException | InvocationTargetException unused5) {
                                                                                        }
                                                                                    } catch (IllegalAccessException | InvocationTargetException unused6) {
                                                                                    }
                                                                                } else {
                                                                                    c10 = 2;
                                                                                }
                                                                                i11 = 0;
                                                                                i14 = i21;
                                                                            }
                                                                            View childAt = viewGroup6.getChildAt(i14);
                                                                            if (childAt == view8) {
                                                                                break;
                                                                            }
                                                                            if (childAt == view9) {
                                                                                break;
                                                                            }
                                                                            i21++;
                                                                            childCount2 = i22;
                                                                            animator = animator3;
                                                                            z11 = z13;
                                                                            view7 = view3;
                                                                        } else {
                                                                            z13 = z11;
                                                                            animator3 = animator;
                                                                            view3 = view7;
                                                                            c10 = 2;
                                                                            i11 = 0;
                                                                            break;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                i20++;
                                                                arrayList2 = arrayList;
                                                                animator = animator;
                                                                i15 = 0;
                                                            }
                                                        } else {
                                                            z13 = z11;
                                                            arrayList = arrayList2;
                                                            animator3 = animator;
                                                            view3 = view7;
                                                            i11 = i15;
                                                            i12 = childCount;
                                                            c10 = 2;
                                                        }
                                                        if (i13 == 0) {
                                                            i18 = i19 + 1;
                                                            childCount = i12;
                                                        } else {
                                                            childCount = i19 - 1;
                                                        }
                                                        arrayList3.clear();
                                                        arrayList2 = arrayList;
                                                        i15 = i11;
                                                        z11 = z13;
                                                        view7 = view3;
                                                        animator = animator3;
                                                    }
                                                } else {
                                                    z13 = z11;
                                                    arrayList = arrayList2;
                                                    animator3 = animator;
                                                    view3 = view7;
                                                    i11 = i15;
                                                    i12 = childCount;
                                                    c10 = 2;
                                                }
                                                i13 = 1;
                                                if (i13 == 0) {
                                                }
                                                arrayList3.clear();
                                                arrayList2 = arrayList;
                                                i15 = i11;
                                                z11 = z13;
                                                view7 = view3;
                                                animator = animator3;
                                            }
                                            z12 = z11;
                                            animator2 = animator;
                                            view2 = view7;
                                            if (i18 >= 0 && i18 < pVar2.getChildCount()) {
                                                pVar2.addView(rVar2, i18);
                                            } else {
                                                pVar2.addView(rVar2);
                                            }
                                            rVar2.f36622d = i10;
                                        } else {
                                            z12 = z11;
                                            animator2 = animator;
                                            view2 = view7;
                                            rVar2.f36623e = matrix9;
                                        }
                                        rVar = rVar2;
                                        rVar.f36622d++;
                                    } else {
                                        throw new IllegalArgumentException("Ghosted views must be parented by a ViewGroup");
                                    }
                                }
                                if (rVar != null) {
                                    rVar.a((ViewGroup) hashMap.get(obj2), view6);
                                    w wVar = this;
                                    while (true) {
                                        w wVar2 = wVar.f36638s;
                                        if (wVar2 == null) {
                                            break;
                                        }
                                        wVar = wVar2;
                                    }
                                    View view10 = view2;
                                    wVar.b(new c(view10, rVar));
                                    if (z12) {
                                        if (view6 != view10) {
                                            f0.b(view6, 0.0f);
                                        }
                                        f0.b(view10, 1.0f);
                                    }
                                }
                            } else {
                                animator2 = animator;
                                if (!z11) {
                                    viewGroup2.endViewTransition(view6);
                                }
                            }
                            return animator2;
                        }
                    }
                    z10 = false;
                    matrix = (Matrix) hashMap2.get("android:changeTransform:intermediateMatrix");
                    if (matrix != null) {
                    }
                    matrix2 = (Matrix) hashMap2.get("android:changeTransform:intermediateParentMatrix");
                    if (matrix2 != null) {
                    }
                    View view52 = c0Var2.f36535b;
                    if (z10) {
                    }
                    matrix3 = (Matrix) hashMap2.get("android:changeTransform:matrix");
                    matrix4 = (Matrix) hashMap3.get("android:changeTransform:matrix");
                    if (matrix3 == null) {
                    }
                    if (matrix4 == null) {
                    }
                    matrix5 = matrix4;
                    if (!matrix3.equals(matrix5)) {
                    }
                    z11 = N;
                    View view62 = c0Var.f36535b;
                    if (!z10) {
                    }
                    animator2 = animator;
                    if (!z11) {
                    }
                    return animator2;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // y4.w
    @NonNull
    public final String[] s() {
        return K;
    }
}
