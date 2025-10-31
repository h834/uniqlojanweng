package y4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: ChangeBounds.java */
/* loaded from: classes.dex */
public final class c extends w {
    public static final String[] H = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final b I;
    public static final C0528c J;
    public static final d K;
    public static final e L;
    public static final f M;

    /* compiled from: ChangeBounds.java */
    /* loaded from: classes.dex */
    public class a extends Property<Drawable, PointF> {

        /* renamed from: a, reason: collision with root package name */
        public final Rect f36524a;

        public a() {
            super(PointF.class, "boundsOrigin");
            this.f36524a = new Rect();
        }

        @Override // android.util.Property
        public final PointF get(Drawable drawable) {
            drawable.copyBounds(this.f36524a);
            return new PointF(r0.left, r0.top);
        }

        @Override // android.util.Property
        public final void set(Drawable drawable, PointF pointF) {
            Drawable drawable2 = drawable;
            PointF pointF2 = pointF;
            Rect rect = this.f36524a;
            drawable2.copyBounds(rect);
            rect.offsetTo(Math.round(pointF2.x), Math.round(pointF2.y));
            drawable2.setBounds(rect);
        }
    }

    /* compiled from: ChangeBounds.java */
    /* loaded from: classes.dex */
    public class b extends Property<i, PointF> {
        public b() {
            super(PointF.class, "topLeft");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            iVar2.getClass();
            iVar2.f36527a = Math.round(pointF2.x);
            int round = Math.round(pointF2.y);
            iVar2.f36528b = round;
            int i10 = iVar2.f36532f + 1;
            iVar2.f36532f = i10;
            if (i10 == iVar2.f36533g) {
                f0.a(iVar2.f36531e, iVar2.f36527a, round, iVar2.f36529c, iVar2.f36530d);
                iVar2.f36532f = 0;
                iVar2.f36533g = 0;
            }
        }
    }

    /* compiled from: ChangeBounds.java */
    /* renamed from: y4.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0528c extends Property<i, PointF> {
        public C0528c() {
            super(PointF.class, "bottomRight");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            iVar2.getClass();
            iVar2.f36529c = Math.round(pointF2.x);
            int round = Math.round(pointF2.y);
            iVar2.f36530d = round;
            int i10 = iVar2.f36533g + 1;
            iVar2.f36533g = i10;
            if (iVar2.f36532f == i10) {
                f0.a(iVar2.f36531e, iVar2.f36527a, iVar2.f36528b, iVar2.f36529c, round);
                iVar2.f36532f = 0;
                iVar2.f36533g = 0;
            }
        }
    }

    /* compiled from: ChangeBounds.java */
    /* loaded from: classes.dex */
    public class d extends Property<View, PointF> {
        public d() {
            super(PointF.class, "bottomRight");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            f0.a(view2, view2.getLeft(), view2.getTop(), Math.round(pointF2.x), Math.round(pointF2.y));
        }
    }

    /* compiled from: ChangeBounds.java */
    /* loaded from: classes.dex */
    public class e extends Property<View, PointF> {
        public e() {
            super(PointF.class, "topLeft");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            f0.a(view2, Math.round(pointF2.x), Math.round(pointF2.y), view2.getRight(), view2.getBottom());
        }
    }

    /* compiled from: ChangeBounds.java */
    /* loaded from: classes.dex */
    public class f extends Property<View, PointF> {
        public f() {
            super(PointF.class, "position");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            int round = Math.round(pointF2.x);
            int round2 = Math.round(pointF2.y);
            f0.a(view2, round, round2, view2.getWidth() + round, view2.getHeight() + round2);
        }
    }

    /* compiled from: ChangeBounds.java */
    /* loaded from: classes.dex */
    public class g extends AnimatorListenerAdapter {
        private i mViewBounds;

        public g(i iVar) {
            this.mViewBounds = iVar;
        }
    }

    /* compiled from: ChangeBounds.java */
    /* loaded from: classes.dex */
    public class h extends z {

        /* renamed from: a, reason: collision with root package name */
        public boolean f36525a = false;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f36526b;

        public h(ViewGroup viewGroup) {
            this.f36526b = viewGroup;
        }

        @Override // y4.z, y4.w.d
        public final void a() {
            e0.a(this.f36526b, false);
        }

        @Override // y4.z, y4.w.d
        public final void b() {
            e0.a(this.f36526b, false);
            this.f36525a = true;
        }

        @Override // y4.w.d
        public final void c(@NonNull w wVar) {
            if (!this.f36525a) {
                e0.a(this.f36526b, false);
            }
            wVar.y(this);
        }

        @Override // y4.z, y4.w.d
        public final void e() {
            e0.a(this.f36526b, true);
        }
    }

    /* compiled from: ChangeBounds.java */
    /* loaded from: classes.dex */
    public static class i {

        /* renamed from: a, reason: collision with root package name */
        public int f36527a;

        /* renamed from: b, reason: collision with root package name */
        public int f36528b;

        /* renamed from: c, reason: collision with root package name */
        public int f36529c;

        /* renamed from: d, reason: collision with root package name */
        public int f36530d;

        /* renamed from: e, reason: collision with root package name */
        public final View f36531e;

        /* renamed from: f, reason: collision with root package name */
        public int f36532f;

        /* renamed from: g, reason: collision with root package name */
        public int f36533g;

        public i(View view) {
            this.f36531e = view;
        }
    }

    static {
        new a();
        I = new b();
        J = new C0528c();
        K = new d();
        L = new e();
        M = new f();
    }

    public final void L(c0 c0Var) {
        WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
        View view = c0Var.f36535b;
        if (e0.g.c(view) || view.getWidth() != 0 || view.getHeight() != 0) {
            HashMap hashMap = c0Var.f36534a;
            hashMap.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            hashMap.put("android:changeBounds:parent", view.getParent());
        }
    }

    @Override // y4.w
    public final void e(@NonNull c0 c0Var) {
        L(c0Var);
    }

    @Override // y4.w
    public final void i(@NonNull c0 c0Var) {
        L(c0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y4.w
    public final Animator m(@NonNull ViewGroup viewGroup, c0 c0Var, c0 c0Var2) {
        int i10;
        c cVar;
        ObjectAnimator ofObject;
        if (c0Var != null && c0Var2 != null) {
            HashMap hashMap = c0Var.f36534a;
            HashMap hashMap2 = c0Var2.f36534a;
            ViewGroup viewGroup2 = (ViewGroup) hashMap.get("android:changeBounds:parent");
            ViewGroup viewGroup3 = (ViewGroup) hashMap2.get("android:changeBounds:parent");
            if (viewGroup2 != null && viewGroup3 != null) {
                Rect rect = (Rect) hashMap.get("android:changeBounds:bounds");
                Rect rect2 = (Rect) hashMap2.get("android:changeBounds:bounds");
                int i11 = rect.left;
                int i12 = rect2.left;
                int i13 = rect.top;
                int i14 = rect2.top;
                int i15 = rect.right;
                int i16 = rect2.right;
                int i17 = rect.bottom;
                int i18 = rect2.bottom;
                int i19 = i15 - i11;
                int i20 = i17 - i13;
                int i21 = i16 - i12;
                int i22 = i18 - i14;
                Rect rect3 = (Rect) hashMap.get("android:changeBounds:clip");
                Rect rect4 = (Rect) hashMap2.get("android:changeBounds:clip");
                if ((i19 != 0 && i20 != 0) || (i21 != 0 && i22 != 0)) {
                    if (i11 == i12 && i13 == i14) {
                        i10 = 0;
                    } else {
                        i10 = 1;
                    }
                    if (i15 != i16 || i17 != i18) {
                        i10++;
                    }
                } else {
                    i10 = 0;
                }
                if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
                    i10++;
                }
                int i23 = i10;
                if (i23 > 0) {
                    View view = c0Var2.f36535b;
                    f0.a(view, i11, i13, i15, i17);
                    if (i23 == 2) {
                        if (i19 == i21 && i20 == i22) {
                            cVar = this;
                            ofObject = ObjectAnimator.ofObject(view, M, (TypeConverter) null, cVar.D.a(i11, i13, i12, i14));
                        } else {
                            cVar = this;
                            i iVar = new i(view);
                            ObjectAnimator ofObject2 = ObjectAnimator.ofObject(iVar, I, (TypeConverter) null, cVar.D.a(i11, i13, i12, i14));
                            ObjectAnimator ofObject3 = ObjectAnimator.ofObject(iVar, J, (TypeConverter) null, cVar.D.a(i15, i17, i16, i18));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(ofObject2, ofObject3);
                            animatorSet.addListener(new g(iVar));
                            ofObject = animatorSet;
                        }
                    } else {
                        cVar = this;
                        if (i11 == i12 && i13 == i14) {
                            ofObject = ObjectAnimator.ofObject(view, K, (TypeConverter) null, cVar.D.a(i15, i17, i16, i18));
                        } else {
                            ofObject = ObjectAnimator.ofObject(view, L, (TypeConverter) null, cVar.D.a(i11, i13, i12, i14));
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                        e0.a(viewGroup4, true);
                        cVar.b(new h(viewGroup4));
                    }
                    return ofObject;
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
        return H;
    }
}
