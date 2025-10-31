package androidx.constraintlayout.widget;

import a0.e;
import a0.g;
import a0.h;
import a0.j;
import a0.k;
import a0.l;
import a0.m;
import a0.n;
import a0.o;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import b0.b;
import b0.p;
import com.google.android.gms.common.api.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import mp.t;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: x, reason: collision with root package name */
    public static d0.d f2791x;

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray<View> f2792a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList<androidx.constraintlayout.widget.b> f2793b;

    /* renamed from: c, reason: collision with root package name */
    public final h f2794c;

    /* renamed from: d, reason: collision with root package name */
    public int f2795d;

    /* renamed from: e, reason: collision with root package name */
    public int f2796e;

    /* renamed from: f, reason: collision with root package name */
    public int f2797f;

    /* renamed from: i, reason: collision with root package name */
    public int f2798i;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2799p;

    /* renamed from: q, reason: collision with root package name */
    public int f2800q;

    /* renamed from: r, reason: collision with root package name */
    public androidx.constraintlayout.widget.c f2801r;

    /* renamed from: s, reason: collision with root package name */
    public d0.a f2802s;

    /* renamed from: t, reason: collision with root package name */
    public int f2803t;
    public HashMap<String, Integer> u;

    /* renamed from: v, reason: collision with root package name */
    public final SparseArray<g> f2804v;

    /* renamed from: w, reason: collision with root package name */
    public final c f2805w;

    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2806a;

        static {
            int[] iArr = new int[g.b.values().length];
            f2806a = iArr;
            try {
                iArr[g.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2806a[g.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2806a[g.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2806a[g.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes.dex */
    public class c implements b.InterfaceC0069b {

        /* renamed from: a, reason: collision with root package name */
        public final ConstraintLayout f2847a;

        /* renamed from: b, reason: collision with root package name */
        public int f2848b;

        /* renamed from: c, reason: collision with root package name */
        public int f2849c;

        /* renamed from: d, reason: collision with root package name */
        public int f2850d;

        /* renamed from: e, reason: collision with root package name */
        public int f2851e;

        /* renamed from: f, reason: collision with root package name */
        public int f2852f;

        /* renamed from: g, reason: collision with root package name */
        public int f2853g;

        public c(ConstraintLayout constraintLayout) {
            this.f2847a = constraintLayout;
        }

        public static boolean a(int i10, int i11, int i12) {
            if (i10 == i11) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i10);
            View.MeasureSpec.getSize(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (mode2 == 1073741824) {
                if ((mode == Integer.MIN_VALUE || mode == 0) && i12 == size) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public final void b(g gVar, b.a aVar) {
            int makeMeasureSpec;
            int makeMeasureSpec2;
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            int i10;
            int i11;
            int i12;
            int i13;
            boolean z16;
            int baseline;
            int i14;
            boolean z17;
            boolean z18;
            boolean z19;
            boolean z20;
            int childMeasureSpec;
            int i15;
            boolean z21;
            boolean z22;
            boolean z23;
            int childMeasureSpec2;
            int i16;
            boolean z24;
            boolean z25;
            boolean z26;
            if (gVar == null) {
                return;
            }
            if (gVar.f49j0 == 8 && !gVar.G) {
                aVar.f6334e = 0;
                aVar.f6335f = 0;
                aVar.f6336g = 0;
                return;
            }
            if (gVar.W == null) {
                return;
            }
            g.b bVar = aVar.f6330a;
            g.b bVar2 = aVar.f6331b;
            int i17 = aVar.f6332c;
            int i18 = aVar.f6333d;
            int i19 = this.f2848b + this.f2849c;
            int i20 = this.f2850d;
            View view = (View) gVar.f47i0;
            int[] iArr = a.f2806a;
            int i21 = iArr[bVar.ordinal()];
            a0.e eVar = gVar.M;
            a0.e eVar2 = gVar.K;
            if (i21 != 1) {
                if (i21 != 2) {
                    if (i21 != 3) {
                        if (i21 != 4) {
                            makeMeasureSpec = 0;
                        } else {
                            makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2852f, i20, -2);
                            if (gVar.f66s == 1) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                            int i22 = aVar.f6338j;
                            if (i22 == 1 || i22 == 2) {
                                if (view.getMeasuredHeight() == gVar.l()) {
                                    z25 = true;
                                } else {
                                    z25 = false;
                                }
                                if (aVar.f6338j != 2 && z24 && ((!z24 || !z25) && !(view instanceof e) && !gVar.B())) {
                                    z26 = false;
                                } else {
                                    z26 = true;
                                }
                                if (z26) {
                                    childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(gVar.r(), 1073741824);
                                }
                            }
                        }
                    } else {
                        int i23 = this.f2852f;
                        if (eVar2 != null) {
                            i16 = eVar2.f30g + 0;
                        } else {
                            i16 = 0;
                        }
                        if (eVar != null) {
                            i16 += eVar.f30g;
                        }
                        childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i23, i20 + i16, -1);
                    }
                } else {
                    childMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f2852f, i20, -2);
                }
                makeMeasureSpec = childMeasureSpec2;
            } else {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17, 1073741824);
            }
            int i24 = iArr[bVar2.ordinal()];
            if (i24 != 1) {
                if (i24 != 2) {
                    if (i24 != 3) {
                        if (i24 != 4) {
                            makeMeasureSpec2 = 0;
                        } else {
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2853g, i19, -2);
                            if (gVar.f67t == 1) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            int i25 = aVar.f6338j;
                            if (i25 == 1 || i25 == 2) {
                                if (view.getMeasuredWidth() == gVar.r()) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (aVar.f6338j != 2 && z21 && ((!z21 || !z22) && !(view instanceof e) && !gVar.C())) {
                                    z23 = false;
                                } else {
                                    z23 = true;
                                }
                                if (z23) {
                                    childMeasureSpec = View.MeasureSpec.makeMeasureSpec(gVar.l(), 1073741824);
                                }
                            }
                        }
                    } else {
                        int i26 = this.f2853g;
                        if (eVar2 != null) {
                            i15 = gVar.L.f30g + 0;
                        } else {
                            i15 = 0;
                        }
                        if (eVar != null) {
                            i15 += gVar.N.f30g;
                        }
                        childMeasureSpec = ViewGroup.getChildMeasureSpec(i26, i19 + i15, -1);
                    }
                } else {
                    childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2853g, i19, -2);
                }
                makeMeasureSpec2 = childMeasureSpec;
            } else {
                makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i18, 1073741824);
            }
            h hVar = (h) gVar.W;
            ConstraintLayout constraintLayout = ConstraintLayout.this;
            if (hVar != null && m.b(constraintLayout.f2800q, 256) && view.getMeasuredWidth() == gVar.r() && view.getMeasuredWidth() < hVar.r() && view.getMeasuredHeight() == gVar.l() && view.getMeasuredHeight() < hVar.l() && view.getBaseline() == gVar.f40d0 && !gVar.A()) {
                if (a(gVar.I, makeMeasureSpec, gVar.r()) && a(gVar.J, makeMeasureSpec2, gVar.l())) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                if (z20) {
                    aVar.f6334e = gVar.r();
                    aVar.f6335f = gVar.l();
                    aVar.f6336g = gVar.f40d0;
                    return;
                }
            }
            g.b bVar3 = g.b.MATCH_CONSTRAINT;
            if (bVar == bVar3) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (bVar2 == bVar3) {
                z11 = true;
            } else {
                z11 = false;
            }
            g.b bVar4 = g.b.MATCH_PARENT;
            if (bVar2 != bVar4 && bVar2 != g.b.FIXED) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (bVar != bVar4 && bVar != g.b.FIXED) {
                z13 = false;
            } else {
                z13 = true;
            }
            if (z10 && gVar.Z > 0.0f) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (z11 && gVar.Z > 0.0f) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (view == null) {
                return;
            }
            b bVar5 = (b) view.getLayoutParams();
            int i27 = aVar.f6338j;
            if (i27 != 1 && i27 != 2 && z10 && gVar.f66s == 0 && z11 && gVar.f67t == 0) {
                i14 = -1;
                baseline = 0;
                z16 = false;
                i10 = 0;
                i11 = 0;
            } else {
                if ((view instanceof d0.e) && (gVar instanceof n)) {
                    ((d0.e) view).l((n) gVar, makeMeasureSpec, makeMeasureSpec2);
                } else {
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                }
                gVar.I = makeMeasureSpec;
                gVar.J = makeMeasureSpec2;
                gVar.f44g = false;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                int baseline2 = view.getBaseline();
                int i28 = gVar.f68v;
                if (i28 > 0) {
                    i10 = Math.max(i28, measuredWidth);
                } else {
                    i10 = measuredWidth;
                }
                int i29 = gVar.f69w;
                if (i29 > 0) {
                    i10 = Math.min(i29, i10);
                }
                int i30 = gVar.f71y;
                if (i30 > 0) {
                    i11 = Math.max(i30, measuredHeight);
                } else {
                    i11 = measuredHeight;
                }
                int i31 = makeMeasureSpec;
                int i32 = gVar.f72z;
                if (i32 > 0) {
                    i11 = Math.min(i32, i11);
                }
                if (!m.b(constraintLayout.f2800q, 1)) {
                    if (z14 && z12) {
                        i10 = (int) ((i11 * gVar.Z) + 0.5f);
                    } else if (z15 && z13) {
                        i11 = (int) ((i10 / gVar.Z) + 0.5f);
                    }
                }
                if (measuredWidth == i10 && measuredHeight == i11) {
                    baseline = baseline2;
                    i14 = -1;
                    z16 = false;
                } else {
                    if (measuredWidth != i10) {
                        i12 = 1073741824;
                        i13 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
                    } else {
                        i12 = 1073741824;
                        i13 = i31;
                    }
                    if (measuredHeight != i11) {
                        makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i11, i12);
                    }
                    view.measure(i13, makeMeasureSpec2);
                    gVar.I = i13;
                    gVar.J = makeMeasureSpec2;
                    z16 = false;
                    gVar.f44g = false;
                    int measuredWidth2 = view.getMeasuredWidth();
                    int measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    i10 = measuredWidth2;
                    i11 = measuredHeight2;
                    i14 = -1;
                }
            }
            if (baseline != i14) {
                z17 = true;
            } else {
                z17 = z16;
            }
            if (i10 == aVar.f6332c && i11 == aVar.f6333d) {
                z18 = z16;
            } else {
                z18 = true;
            }
            aVar.f6337i = z18;
            if (bVar5.f2812c0) {
                z19 = true;
            } else {
                z19 = z17;
            }
            if (z19 && baseline != -1 && gVar.f40d0 != baseline) {
                aVar.f6337i = true;
            }
            aVar.f6334e = i10;
            aVar.f6335f = i11;
            aVar.h = z19;
            aVar.f6336g = baseline;
        }
    }

    public ConstraintLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2792a = new SparseArray<>();
        this.f2793b = new ArrayList<>(4);
        this.f2794c = new h();
        this.f2795d = 0;
        this.f2796e = 0;
        this.f2797f = a.e.API_PRIORITY_OTHER;
        this.f2798i = a.e.API_PRIORITY_OTHER;
        this.f2799p = true;
        this.f2800q = 257;
        this.f2801r = null;
        this.f2802s = null;
        this.f2803t = -1;
        this.u = new HashMap<>();
        this.f2804v = new SparseArray<>();
        this.f2805w = new c(this);
        c(attributeSet, 0);
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int max2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        if (max2 > 0) {
            return max2;
        }
        return max;
    }

    public static d0.d getSharedValues() {
        if (f2791x == null) {
            f2791x = new d0.d();
        }
        return f2791x;
    }

    public final g b(View view) {
        if (view == this) {
            return this.f2794c;
        }
        if (view != null) {
            if (view.getLayoutParams() instanceof b) {
                return ((b) view.getLayoutParams()).f2837q0;
            }
            view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
            if (view.getLayoutParams() instanceof b) {
                return ((b) view.getLayoutParams()).f2837q0;
            }
            return null;
        }
        return null;
    }

    public final void c(AttributeSet attributeSet, int i10) {
        h hVar = this.f2794c;
        hVar.f47i0 = this;
        c cVar = this.f2805w;
        hVar.f78w0 = cVar;
        hVar.f76u0.f6346f = cVar;
        this.f2792a.put(getId(), this);
        this.f2801r = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, t.f23555c, i10, 0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = obtainStyledAttributes.getIndex(i11);
                if (index == 16) {
                    this.f2795d = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2795d);
                } else if (index == 17) {
                    this.f2796e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2796e);
                } else if (index == 14) {
                    this.f2797f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2797f);
                } else if (index == 15) {
                    this.f2798i = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2798i);
                } else if (index == 113) {
                    this.f2800q = obtainStyledAttributes.getInt(index, this.f2800q);
                } else if (index == 56) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            e(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f2802s = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        androidx.constraintlayout.widget.c cVar2 = new androidx.constraintlayout.widget.c();
                        this.f2801r = cVar2;
                        cVar2.h(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f2801r = null;
                    }
                    this.f2803t = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        hVar.F0 = this.f2800q;
        y.d.f36414p = hVar.W(512);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    public final boolean d() {
        boolean z10;
        if ((getContext().getApplicationInfo().flags & 4194304) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 || 1 != getLayoutDirection()) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<androidx.constraintlayout.widget.b> arrayList = this.f2793b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.get(i10).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i12 = (int) ((parseInt / 1080.0f) * width);
                        int i13 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i12;
                        float f11 = i13;
                        float f12 = i12 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float parseInt4 = i13 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f12, f11, f12, parseInt4, paint);
                        canvas.drawLine(f12, parseInt4, f10, parseInt4, paint);
                        canvas.drawLine(f10, parseInt4, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, parseInt4, paint);
                        canvas.drawLine(f10, parseInt4, f12, f11, paint);
                    }
                }
            }
        }
    }

    public void e(int i10) {
        this.f2802s = new d0.a(getContext(), this, i10);
    }

    public final void f(String str, Integer num) {
        if ((str instanceof String) && (num instanceof Integer)) {
            if (this.u == null) {
                this.u = new HashMap<>();
            }
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.u.put(str, Integer.valueOf(num.intValue()));
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.f2799p = true;
        super.forceLayout();
    }

    public final void g(g gVar, b bVar, SparseArray<g> sparseArray, int i10, e.b bVar2) {
        View view = this.f2792a.get(i10);
        g gVar2 = sparseArray.get(i10);
        if (gVar2 != null && view != null && (view.getLayoutParams() instanceof b)) {
            bVar.f2812c0 = true;
            e.b bVar3 = e.b.BASELINE;
            if (bVar2 == bVar3) {
                b bVar4 = (b) view.getLayoutParams();
                bVar4.f2812c0 = true;
                bVar4.f2837q0.F = true;
            }
            gVar.j(bVar3).b(gVar2.j(bVar2), bVar.D, bVar.C, true);
            gVar.F = true;
            gVar.j(e.b.TOP).j();
            gVar.j(e.b.BOTTOM).j();
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    public int getMaxHeight() {
        return this.f2798i;
    }

    public int getMaxWidth() {
        return this.f2797f;
    }

    public int getMinHeight() {
        return this.f2796e;
    }

    public int getMinWidth() {
        return this.f2795d;
    }

    public int getOptimizationLevel() {
        return this.f2794c.F0;
    }

    public String getSceneString() {
        int id2;
        StringBuilder sb2 = new StringBuilder();
        h hVar = this.f2794c;
        if (hVar.f50k == null) {
            int id3 = getId();
            if (id3 != -1) {
                hVar.f50k = getContext().getResources().getResourceEntryName(id3);
            } else {
                hVar.f50k = "parent";
            }
        }
        if (hVar.f51k0 == null) {
            hVar.f51k0 = hVar.f50k;
            Log.v("ConstraintLayout", " setDebugName " + hVar.f51k0);
        }
        Iterator<g> it = hVar.f119s0.iterator();
        while (it.hasNext()) {
            g next = it.next();
            View view = (View) next.f47i0;
            if (view != null) {
                if (next.f50k == null && (id2 = view.getId()) != -1) {
                    next.f50k = getContext().getResources().getResourceEntryName(id2);
                }
                if (next.f51k0 == null) {
                    next.f51k0 = next.f50k;
                    Log.v("ConstraintLayout", " setDebugName " + next.f51k0);
                }
            }
        }
        hVar.o(sb2);
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:266:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x02e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h() {
        int i10;
        boolean z10;
        int i11;
        int i12;
        g gVar;
        int i13;
        g gVar2;
        int i14;
        g gVar3;
        int i15;
        float f10;
        int i16;
        int i17;
        int i18;
        float parseFloat;
        int i19;
        String resourceName;
        int id2;
        g gVar4;
        ConstraintLayout constraintLayout = this;
        int childCount = getChildCount();
        int i20 = 0;
        int i21 = 0;
        while (true) {
            i10 = 1;
            if (i21 < childCount) {
                if (constraintLayout.getChildAt(i21).isLayoutRequested()) {
                    z10 = true;
                    break;
                }
                i21++;
            } else {
                z10 = false;
                break;
            }
        }
        if (z10) {
            boolean isInEditMode = isInEditMode();
            int childCount2 = getChildCount();
            for (int i22 = 0; i22 < childCount2; i22++) {
                g b9 = constraintLayout.b(constraintLayout.getChildAt(i22));
                if (b9 != null) {
                    b9.D();
                }
            }
            Object obj = null;
            SparseArray<View> sparseArray = constraintLayout.f2792a;
            h hVar = constraintLayout.f2794c;
            if (isInEditMode) {
                for (int i23 = 0; i23 < childCount2; i23++) {
                    View childAt = constraintLayout.getChildAt(i23);
                    try {
                        resourceName = getResources().getResourceName(childAt.getId());
                        constraintLayout.f(resourceName, Integer.valueOf(childAt.getId()));
                        int indexOf = resourceName.indexOf(47);
                        if (indexOf != -1) {
                            resourceName = resourceName.substring(indexOf + 1);
                        }
                        id2 = childAt.getId();
                    } catch (Resources.NotFoundException unused) {
                    }
                    if (id2 != 0) {
                        View view = sparseArray.get(id2);
                        if (view == null && (view = constraintLayout.findViewById(id2)) != null && view != constraintLayout && view.getParent() == constraintLayout) {
                            constraintLayout.onViewAdded(view);
                        }
                        if (view != constraintLayout) {
                            if (view == null) {
                                gVar4 = null;
                            } else {
                                gVar4 = ((b) view.getLayoutParams()).f2837q0;
                            }
                            gVar4.f51k0 = resourceName;
                        }
                    }
                    gVar4 = hVar;
                    gVar4.f51k0 = resourceName;
                }
            }
            if (constraintLayout.f2803t != -1) {
                for (int i24 = 0; i24 < childCount2; i24++) {
                    View childAt2 = constraintLayout.getChildAt(i24);
                    if (childAt2.getId() == constraintLayout.f2803t && (childAt2 instanceof d)) {
                        constraintLayout.f2801r = ((d) childAt2).getConstraintSet();
                    }
                }
            }
            androidx.constraintlayout.widget.c cVar = constraintLayout.f2801r;
            if (cVar != null) {
                cVar.b(constraintLayout);
            }
            hVar.f119s0.clear();
            ArrayList<androidx.constraintlayout.widget.b> arrayList = constraintLayout.f2793b;
            int size = arrayList.size();
            if (size > 0) {
                int i25 = 0;
                while (i25 < size) {
                    androidx.constraintlayout.widget.b bVar = arrayList.get(i25);
                    if (bVar.isInEditMode()) {
                        bVar.setIds(bVar.f2867e);
                    }
                    l lVar = bVar.f2866d;
                    if (lVar != null) {
                        lVar.f111t0 = i20;
                        Arrays.fill(lVar.f110s0, obj);
                        int i26 = i20;
                        while (i26 < bVar.f2864b) {
                            int i27 = bVar.f2863a[i26];
                            View view2 = sparseArray.get(i27);
                            if (view2 == null) {
                                Integer valueOf = Integer.valueOf(i27);
                                HashMap<Integer, String> hashMap = bVar.f2870p;
                                String str = hashMap.get(valueOf);
                                int h = bVar.h(constraintLayout, str);
                                if (h != 0) {
                                    bVar.f2863a[i26] = h;
                                    hashMap.put(Integer.valueOf(h), str);
                                    view2 = sparseArray.get(h);
                                }
                            }
                            View view3 = view2;
                            if (view3 != null) {
                                l lVar2 = bVar.f2866d;
                                g b10 = constraintLayout.b(view3);
                                lVar2.getClass();
                                if (b10 != lVar2 && b10 != null) {
                                    int i28 = lVar2.f111t0 + i10;
                                    g[] gVarArr = lVar2.f110s0;
                                    if (i28 > gVarArr.length) {
                                        lVar2.f110s0 = (g[]) Arrays.copyOf(gVarArr, gVarArr.length * 2);
                                    }
                                    g[] gVarArr2 = lVar2.f110s0;
                                    int i29 = lVar2.f111t0;
                                    gVarArr2[i29] = b10;
                                    lVar2.f111t0 = i29 + 1;
                                }
                            }
                            i26++;
                            i10 = 1;
                        }
                        bVar.f2866d.a();
                    }
                    i25++;
                    obj = null;
                    i20 = 0;
                    i10 = 1;
                }
            }
            for (int i30 = 0; i30 < childCount2; i30++) {
                View childAt3 = constraintLayout.getChildAt(i30);
                if (childAt3 instanceof e) {
                    e eVar = (e) childAt3;
                    if (eVar.f2968a == -1 && !eVar.isInEditMode()) {
                        eVar.setVisibility(eVar.f2970c);
                    }
                    View findViewById = constraintLayout.findViewById(eVar.f2968a);
                    eVar.f2969b = findViewById;
                    if (findViewById != null) {
                        ((b) findViewById.getLayoutParams()).f2817f0 = true;
                        eVar.f2969b.setVisibility(0);
                        eVar.setVisibility(0);
                    }
                }
            }
            SparseArray<g> sparseArray2 = constraintLayout.f2804v;
            sparseArray2.clear();
            sparseArray2.put(0, hVar);
            sparseArray2.put(getId(), hVar);
            for (int i31 = 0; i31 < childCount2; i31++) {
                View childAt4 = constraintLayout.getChildAt(i31);
                sparseArray2.put(childAt4.getId(), constraintLayout.b(childAt4));
            }
            int i32 = 0;
            while (i32 < childCount2) {
                View childAt5 = constraintLayout.getChildAt(i32);
                g b11 = constraintLayout.b(childAt5);
                if (b11 != null) {
                    b bVar2 = (b) childAt5.getLayoutParams();
                    hVar.f119s0.add(b11);
                    g gVar5 = b11.W;
                    if (gVar5 != null) {
                        ((o) gVar5).f119s0.remove(b11);
                        b11.D();
                    }
                    b11.W = hVar;
                    bVar2.a();
                    b11.f49j0 = childAt5.getVisibility();
                    if (bVar2.f2817f0) {
                        b11.G = true;
                        b11.f49j0 = 8;
                    }
                    b11.f47i0 = childAt5;
                    if (childAt5 instanceof androidx.constraintlayout.widget.b) {
                        ((androidx.constraintlayout.widget.b) childAt5).j(b11, hVar.f79x0);
                    }
                    if (bVar2.f2814d0) {
                        j jVar = (j) b11;
                        int i33 = bVar2.f2831n0;
                        int i34 = bVar2.f2833o0;
                        float f11 = bVar2.f2835p0;
                        if (f11 != -1.0f) {
                            if (f11 > -1.0f) {
                                jVar.f103s0 = f11;
                                jVar.f104t0 = -1;
                                jVar.f105u0 = -1;
                            }
                        } else if (i33 != -1) {
                            if (i33 > -1) {
                                jVar.f103s0 = -1.0f;
                                jVar.f104t0 = i33;
                                jVar.f105u0 = -1;
                            }
                        } else if (i34 != -1 && i34 > -1) {
                            jVar.f103s0 = -1.0f;
                            jVar.f104t0 = -1;
                            jVar.f105u0 = i34;
                        }
                    } else {
                        int i35 = bVar2.g0;
                        int i36 = bVar2.f2819h0;
                        int i37 = bVar2.f2821i0;
                        int i38 = bVar2.f2823j0;
                        int i39 = bVar2.f2825k0;
                        int i40 = bVar2.f2827l0;
                        float f12 = bVar2.f2829m0;
                        int i41 = bVar2.f2834p;
                        i11 = childCount2;
                        if (i41 != -1) {
                            g gVar6 = sparseArray2.get(i41);
                            if (gVar6 != null) {
                                float f13 = bVar2.f2838r;
                                int i42 = bVar2.f2836q;
                                e.b bVar3 = e.b.CENTER;
                                b11.w(bVar3, gVar6, bVar3, i42, 0);
                                b11.E = f13;
                            }
                        } else {
                            if (i35 != -1) {
                                g gVar7 = sparseArray2.get(i35);
                                if (gVar7 != null) {
                                    e.b bVar4 = e.b.LEFT;
                                    b11.w(bVar4, gVar7, bVar4, ((ViewGroup.MarginLayoutParams) bVar2).leftMargin, i39);
                                }
                            } else {
                                i12 = -1;
                                if (i36 != -1) {
                                    g gVar8 = sparseArray2.get(i36);
                                    if (gVar8 != null) {
                                        b11.w(e.b.LEFT, gVar8, e.b.RIGHT, ((ViewGroup.MarginLayoutParams) bVar2).leftMargin, i39);
                                    }
                                }
                                if (i37 == i12) {
                                    g gVar9 = sparseArray2.get(i37);
                                    if (gVar9 != null) {
                                        b11.w(e.b.RIGHT, gVar9, e.b.LEFT, ((ViewGroup.MarginLayoutParams) bVar2).rightMargin, i40);
                                    }
                                } else if (i38 != i12 && (gVar = sparseArray2.get(i38)) != null) {
                                    e.b bVar5 = e.b.RIGHT;
                                    b11.w(bVar5, gVar, bVar5, ((ViewGroup.MarginLayoutParams) bVar2).rightMargin, i40);
                                }
                                i13 = bVar2.f2820i;
                                if (i13 == -1) {
                                    g gVar10 = sparseArray2.get(i13);
                                    if (gVar10 != null) {
                                        e.b bVar6 = e.b.TOP;
                                        b11.w(bVar6, gVar10, bVar6, ((ViewGroup.MarginLayoutParams) bVar2).topMargin, bVar2.f2843x);
                                    }
                                } else {
                                    int i43 = bVar2.f2822j;
                                    if (i43 != -1 && (gVar2 = sparseArray2.get(i43)) != null) {
                                        b11.w(e.b.TOP, gVar2, e.b.BOTTOM, ((ViewGroup.MarginLayoutParams) bVar2).topMargin, bVar2.f2843x);
                                    }
                                }
                                i14 = bVar2.f2824k;
                                if (i14 == -1) {
                                    g gVar11 = sparseArray2.get(i14);
                                    if (gVar11 != null) {
                                        b11.w(e.b.BOTTOM, gVar11, e.b.TOP, ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin, bVar2.f2845z);
                                    }
                                } else {
                                    int i44 = bVar2.f2826l;
                                    if (i44 != -1 && (gVar3 = sparseArray2.get(i44)) != null) {
                                        e.b bVar7 = e.b.BOTTOM;
                                        b11.w(bVar7, gVar3, bVar7, ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin, bVar2.f2845z);
                                    }
                                }
                                i15 = bVar2.f2828m;
                                if (i15 == -1) {
                                    g(b11, bVar2, sparseArray2, i15, e.b.BASELINE);
                                } else {
                                    int i45 = bVar2.f2830n;
                                    if (i45 != -1) {
                                        g(b11, bVar2, sparseArray2, i45, e.b.TOP);
                                    } else {
                                        int i46 = bVar2.f2832o;
                                        if (i46 != -1) {
                                            g(b11, bVar2, sparseArray2, i46, e.b.BOTTOM);
                                        }
                                    }
                                }
                                if (f12 >= 0.0f) {
                                    b11.g0 = f12;
                                }
                                f10 = bVar2.F;
                                if (f10 >= 0.0f) {
                                    b11.f45h0 = f10;
                                }
                            }
                            i12 = -1;
                            if (i37 == i12) {
                            }
                            i13 = bVar2.f2820i;
                            if (i13 == -1) {
                            }
                            i14 = bVar2.f2824k;
                            if (i14 == -1) {
                            }
                            i15 = bVar2.f2828m;
                            if (i15 == -1) {
                            }
                            if (f12 >= 0.0f) {
                            }
                            f10 = bVar2.F;
                            if (f10 >= 0.0f) {
                            }
                        }
                        if (isInEditMode && ((i19 = bVar2.T) != -1 || bVar2.U != -1)) {
                            int i47 = bVar2.U;
                            b11.f36b0 = i19;
                            b11.f38c0 = i47;
                        }
                        if (!bVar2.f2808a0) {
                            if (((ViewGroup.MarginLayoutParams) bVar2).width == -1) {
                                if (bVar2.W) {
                                    b11.M(g.b.MATCH_CONSTRAINT);
                                } else {
                                    b11.M(g.b.MATCH_PARENT);
                                }
                                b11.j(e.b.LEFT).f30g = ((ViewGroup.MarginLayoutParams) bVar2).leftMargin;
                                b11.j(e.b.RIGHT).f30g = ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
                            } else {
                                b11.M(g.b.MATCH_CONSTRAINT);
                                b11.O(0);
                            }
                        } else {
                            b11.M(g.b.FIXED);
                            b11.O(((ViewGroup.MarginLayoutParams) bVar2).width);
                            if (((ViewGroup.MarginLayoutParams) bVar2).width == -2) {
                                b11.M(g.b.WRAP_CONTENT);
                            }
                        }
                        if (!bVar2.f2810b0) {
                            i16 = -1;
                            if (((ViewGroup.MarginLayoutParams) bVar2).height == -1) {
                                if (bVar2.X) {
                                    b11.N(g.b.MATCH_CONSTRAINT);
                                } else {
                                    b11.N(g.b.MATCH_PARENT);
                                }
                                b11.j(e.b.TOP).f30g = ((ViewGroup.MarginLayoutParams) bVar2).topMargin;
                                b11.j(e.b.BOTTOM).f30g = ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
                            } else {
                                b11.N(g.b.MATCH_CONSTRAINT);
                                b11.L(0);
                            }
                        } else {
                            i16 = -1;
                            b11.N(g.b.FIXED);
                            b11.L(((ViewGroup.MarginLayoutParams) bVar2).height);
                            if (((ViewGroup.MarginLayoutParams) bVar2).height == -2) {
                                b11.N(g.b.WRAP_CONTENT);
                            }
                        }
                        String str2 = bVar2.G;
                        if (str2 != null && str2.length() != 0) {
                            int length = str2.length();
                            int indexOf2 = str2.indexOf(44);
                            if (indexOf2 > 0 && indexOf2 < length - 1) {
                                String substring = str2.substring(0, indexOf2);
                                if (substring.equalsIgnoreCase("W")) {
                                    i17 = 0;
                                } else if (substring.equalsIgnoreCase("H")) {
                                    i17 = 1;
                                } else {
                                    i17 = i16;
                                }
                                i18 = indexOf2 + 1;
                            } else {
                                i17 = i16;
                                i18 = 0;
                            }
                            int indexOf3 = str2.indexOf(58);
                            if (indexOf3 >= 0 && indexOf3 < length - 1) {
                                String substring2 = str2.substring(i18, indexOf3);
                                String substring3 = str2.substring(indexOf3 + 1);
                                if (substring2.length() > 0 && substring3.length() > 0) {
                                    try {
                                        float parseFloat2 = Float.parseFloat(substring2);
                                        float parseFloat3 = Float.parseFloat(substring3);
                                        if (parseFloat2 > 0.0f && parseFloat3 > 0.0f) {
                                            if (i17 == 1) {
                                                parseFloat = Math.abs(parseFloat3 / parseFloat2);
                                            } else {
                                                parseFloat = Math.abs(parseFloat2 / parseFloat3);
                                            }
                                        }
                                    } catch (NumberFormatException unused2) {
                                    }
                                }
                                parseFloat = 0.0f;
                            } else {
                                String substring4 = str2.substring(i18);
                                if (substring4.length() > 0) {
                                    parseFloat = Float.parseFloat(substring4);
                                }
                                parseFloat = 0.0f;
                            }
                            if (parseFloat > 0.0f) {
                                b11.Z = parseFloat;
                                b11.f34a0 = i17;
                            }
                        } else {
                            b11.Z = 0.0f;
                        }
                        float f14 = bVar2.H;
                        float[] fArr = b11.f57n0;
                        fArr[0] = f14;
                        fArr[1] = bVar2.I;
                        b11.f53l0 = bVar2.J;
                        b11.f55m0 = bVar2.K;
                        int i48 = bVar2.Z;
                        if (i48 >= 0 && i48 <= 3) {
                            b11.f64r = i48;
                        }
                        int i49 = bVar2.L;
                        int i50 = bVar2.N;
                        int i51 = bVar2.P;
                        float f15 = bVar2.R;
                        b11.f66s = i49;
                        b11.f68v = i50;
                        if (i51 == Integer.MAX_VALUE) {
                            i51 = 0;
                        }
                        b11.f69w = i51;
                        b11.f70x = f15;
                        if (f15 > 0.0f && f15 < 1.0f && i49 == 0) {
                            b11.f66s = 2;
                        }
                        int i52 = bVar2.M;
                        int i53 = bVar2.O;
                        int i54 = bVar2.Q;
                        float f16 = bVar2.S;
                        b11.f67t = i52;
                        b11.f71y = i53;
                        if (i54 == Integer.MAX_VALUE) {
                            i54 = 0;
                        }
                        b11.f72z = i54;
                        b11.A = f16;
                        if (f16 > 0.0f && f16 < 1.0f && i52 == 0) {
                            b11.f67t = 2;
                        }
                        i32++;
                        constraintLayout = this;
                        childCount2 = i11;
                    }
                }
                i11 = childCount2;
                i32++;
                constraintLayout = this;
                childCount2 = i11;
            }
        }
        return z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            b bVar = (b) childAt.getLayoutParams();
            g gVar = bVar.f2837q0;
            if ((childAt.getVisibility() != 8 || bVar.f2814d0 || bVar.e0 || isInEditMode) && !bVar.f2817f0) {
                int s10 = gVar.s();
                int t7 = gVar.t();
                int r10 = gVar.r() + s10;
                int l10 = gVar.l() + t7;
                childAt.layout(s10, t7, r10, l10);
                if ((childAt instanceof e) && (content = ((e) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(s10, t7, r10, l10);
                }
            }
        }
        ArrayList<androidx.constraintlayout.widget.b> arrayList = this.f2793b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                arrayList.get(i15).getClass();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x07a1  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x075b  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0205 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x020f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i10, int i11) {
        g.b bVar;
        int i12;
        int max;
        g.b bVar2;
        c cVar;
        int i13;
        g.b bVar3;
        int i14;
        int i15;
        g.b bVar4;
        int i16;
        int r10;
        b0.e eVar;
        int i17;
        int i18;
        int i19;
        int size;
        boolean b9;
        boolean z10;
        boolean z11;
        boolean z12;
        b.InterfaceC0069b interfaceC0069b;
        boolean z13;
        int i20;
        int i21;
        boolean z14;
        int i22;
        int size2;
        int i23;
        int i24;
        char c10;
        h hVar;
        char c11;
        boolean z15;
        boolean z16;
        ArrayList<g> arrayList;
        int i25;
        int i26;
        h hVar2;
        b.InterfaceC0069b interfaceC0069b2;
        boolean z17;
        b0.l lVar;
        b0.n nVar;
        boolean z18;
        boolean z19;
        b0.e eVar2;
        int i27;
        int i28;
        int i29;
        int i30;
        boolean z20;
        boolean z21;
        int i31;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        if (!this.f2799p) {
            int childCount = getChildCount();
            int i32 = 0;
            while (true) {
                if (i32 >= childCount) {
                    break;
                }
                if (getChildAt(i32).isLayoutRequested()) {
                    this.f2799p = true;
                    break;
                }
                i32++;
            }
        }
        boolean d5 = d();
        h hVar3 = this.f2794c;
        hVar3.f79x0 = d5;
        boolean z26 = this.f2799p;
        b0.b bVar5 = hVar3.f75t0;
        if (z26) {
            this.f2799p = false;
            if (h()) {
                bVar5.c(hVar3);
            }
        }
        int i33 = this.f2800q;
        int mode = View.MeasureSpec.getMode(i10);
        int size3 = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size4 = View.MeasureSpec.getSize(i11);
        int max2 = Math.max(0, getPaddingTop());
        int max3 = Math.max(0, getPaddingBottom());
        int i34 = max2 + max3;
        int paddingWidth = getPaddingWidth();
        c cVar2 = this.f2805w;
        cVar2.f2848b = max2;
        cVar2.f2849c = max3;
        cVar2.f2850d = paddingWidth;
        cVar2.f2851e = i34;
        cVar2.f2852f = i10;
        cVar2.f2853g = i11;
        int max4 = Math.max(0, getPaddingStart());
        int max5 = Math.max(0, getPaddingEnd());
        if (max4 <= 0 && max5 <= 0) {
            max4 = Math.max(0, getPaddingLeft());
        } else if (d()) {
            max4 = max5;
        }
        int i35 = size3 - paddingWidth;
        int i36 = size4 - i34;
        int i37 = cVar2.f2851e;
        int i38 = cVar2.f2850d;
        g.b bVar6 = g.b.FIXED;
        int childCount2 = getChildCount();
        g.b bVar7 = bVar6;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    bVar2 = bVar7;
                } else {
                    i14 = Math.min(this.f2797f - i38, i35);
                    cVar = cVar2;
                    i13 = Integer.MIN_VALUE;
                    bVar3 = bVar7;
                    if (mode2 == i13) {
                        if (mode2 != 0) {
                            if (mode2 == 1073741824) {
                                i15 = Math.min(this.f2798i - i37, i36);
                            }
                            i15 = 0;
                        } else {
                            g.b bVar8 = g.b.WRAP_CONTENT;
                            if (childCount2 == 0) {
                                bVar7 = bVar8;
                                i15 = Math.max(0, this.f2796e);
                            } else {
                                bVar7 = bVar8;
                                i15 = 0;
                            }
                        }
                        r10 = hVar3.r();
                        eVar = hVar3.f76u0;
                        if (i14 == r10 || i15 != hVar3.l()) {
                            eVar.f6343c = true;
                        }
                        hVar3.f36b0 = 0;
                        hVar3.f38c0 = 0;
                        int i39 = this.f2797f - i38;
                        int[] iArr = hVar3.D;
                        iArr[0] = i39;
                        iArr[1] = this.f2798i - i37;
                        hVar3.e0 = 0;
                        hVar3.f43f0 = 0;
                        hVar3.M(bVar3);
                        hVar3.O(i14);
                        hVar3.N(bVar4);
                        hVar3.L(i15);
                        i17 = this.f2795d - i38;
                        if (i17 >= 0) {
                            i18 = 0;
                            hVar3.e0 = 0;
                        } else {
                            hVar3.e0 = i17;
                            i18 = 0;
                        }
                        i19 = this.f2796e - i37;
                        if (i19 >= 0) {
                            hVar3.f43f0 = i18;
                        } else {
                            hVar3.f43f0 = i19;
                        }
                        hVar3.f81z0 = max4;
                        hVar3.A0 = max2;
                        bVar5.getClass();
                        b.InterfaceC0069b interfaceC0069b3 = hVar3.f78w0;
                        size = hVar3.f119s0.size();
                        int r11 = hVar3.r();
                        int l10 = hVar3.l();
                        b9 = m.b(i33, 128);
                        if (b9 && !m.b(i33, 64)) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        if (z10) {
                            for (int i40 = 0; i40 < size; i40++) {
                                g gVar = hVar3.f119s0.get(i40);
                                g.b[] bVarArr = gVar.V;
                                g.b bVar9 = bVarArr[0];
                                g.b bVar10 = g.b.MATCH_CONSTRAINT;
                                if (bVar9 == bVar10) {
                                    z23 = true;
                                } else {
                                    z23 = false;
                                }
                                if (bVarArr[1] == bVar10) {
                                    z24 = true;
                                } else {
                                    z24 = false;
                                }
                                if (z23 && z24 && gVar.Z > 0.0f) {
                                    z25 = true;
                                } else {
                                    z25 = false;
                                }
                                if ((gVar.y() && z25) || ((gVar.z() && z25) || (gVar instanceof n) || gVar.y() || gVar.z())) {
                                    z10 = false;
                                    break;
                                }
                            }
                        }
                        if ((mode != 1073741824 && mode2 == 1073741824) || b9) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z10 & z11;
                        if (!z12) {
                            int min = Math.min(iArr[0], i35);
                            int min2 = Math.min(iArr[1], i16);
                            if (mode == 1073741824 && hVar3.r() != min) {
                                hVar3.O(min);
                                eVar2 = eVar;
                                eVar2.f6342b = true;
                            } else {
                                eVar2 = eVar;
                            }
                            if (mode2 == 1073741824 && hVar3.l() != min2) {
                                hVar3.L(min2);
                                eVar2.f6342b = true;
                            }
                            if (mode == 1073741824 && mode2 == 1073741824) {
                                boolean z27 = b9 & true;
                                boolean z28 = eVar2.f6342b;
                                h hVar4 = eVar2.f6341a;
                                if (!z28 && !eVar2.f6343c) {
                                    i31 = 0;
                                } else {
                                    Iterator<g> it = hVar4.f119s0.iterator();
                                    while (it.hasNext()) {
                                        g next = it.next();
                                        next.i();
                                        next.f33a = false;
                                        next.f39d.n();
                                        next.f41e.m();
                                    }
                                    hVar4.i();
                                    i31 = 0;
                                    hVar4.f33a = false;
                                    hVar4.f39d.n();
                                    hVar4.f41e.m();
                                    eVar2.f6343c = false;
                                }
                                eVar2.b(eVar2.f6344d);
                                hVar4.f36b0 = i31;
                                hVar4.f38c0 = i31;
                                g.b k10 = hVar4.k(i31);
                                g.b k11 = hVar4.k(1);
                                if (eVar2.f6342b) {
                                    eVar2.c();
                                }
                                int s10 = hVar4.s();
                                int t7 = hVar4.t();
                                z13 = z12;
                                hVar4.f39d.h.d(s10);
                                hVar4.f41e.h.d(t7);
                                eVar2.g();
                                g.b bVar11 = g.b.WRAP_CONTENT;
                                interfaceC0069b = interfaceC0069b3;
                                ArrayList<p> arrayList2 = eVar2.f6345e;
                                if (k10 != bVar11 && k11 != bVar11) {
                                    i20 = r11;
                                } else {
                                    if (z27) {
                                        Iterator<p> it2 = arrayList2.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                if (!it2.next().k()) {
                                                    z27 = false;
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                    }
                                    if (z27 && k10 == g.b.WRAP_CONTENT) {
                                        hVar4.M(g.b.FIXED);
                                        hVar4.O(eVar2.d(hVar4, 0));
                                        i20 = r11;
                                        hVar4.f39d.f6378e.d(hVar4.r());
                                    } else {
                                        i20 = r11;
                                    }
                                    if (z27 && k11 == g.b.WRAP_CONTENT) {
                                        hVar4.N(g.b.FIXED);
                                        hVar4.L(eVar2.d(hVar4, 1));
                                        hVar4.f41e.f6378e.d(hVar4.l());
                                    }
                                }
                                g.b[] bVarArr2 = hVar4.V;
                                g.b bVar12 = bVarArr2[0];
                                g.b bVar13 = g.b.FIXED;
                                i21 = l10;
                                if (bVar12 != bVar13 && bVar12 != g.b.MATCH_PARENT) {
                                    z22 = false;
                                } else {
                                    int r12 = hVar4.r() + s10;
                                    hVar4.f39d.f6381i.d(r12);
                                    hVar4.f39d.f6378e.d(r12 - s10);
                                    eVar2.g();
                                    g.b bVar14 = bVarArr2[1];
                                    if (bVar14 == bVar13 || bVar14 == g.b.MATCH_PARENT) {
                                        int l11 = hVar4.l() + t7;
                                        hVar4.f41e.f6381i.d(l11);
                                        hVar4.f41e.f6378e.d(l11 - t7);
                                    }
                                    eVar2.g();
                                    z22 = true;
                                }
                                Iterator<p> it3 = arrayList2.iterator();
                                while (it3.hasNext()) {
                                    p next2 = it3.next();
                                    if (next2.f6375b != hVar4 || next2.f6380g) {
                                        next2.e();
                                    }
                                }
                                Iterator<p> it4 = arrayList2.iterator();
                                while (it4.hasNext()) {
                                    p next3 = it4.next();
                                    if (z22 || next3.f6375b != hVar4) {
                                        if (!next3.h.f6356j || ((!next3.f6381i.f6356j && !(next3 instanceof b0.j)) || (!next3.f6378e.f6356j && !(next3 instanceof b0.c) && !(next3 instanceof b0.j)))) {
                                            z14 = false;
                                            break;
                                        }
                                    }
                                }
                                z14 = true;
                                hVar4.M(k10);
                                hVar4.N(k11);
                                i28 = 1073741824;
                                i22 = 2;
                            } else {
                                interfaceC0069b = interfaceC0069b3;
                                z13 = z12;
                                i20 = r11;
                                i21 = l10;
                                boolean z29 = eVar2.f6342b;
                                h hVar5 = eVar2.f6341a;
                                if (z29) {
                                    Iterator<g> it5 = hVar5.f119s0.iterator();
                                    while (it5.hasNext()) {
                                        g next4 = it5.next();
                                        next4.i();
                                        next4.f33a = false;
                                        b0.l lVar2 = next4.f39d;
                                        lVar2.f6378e.f6356j = false;
                                        lVar2.f6380g = false;
                                        lVar2.n();
                                        b0.n nVar2 = next4.f41e;
                                        nVar2.f6378e.f6356j = false;
                                        nVar2.f6380g = false;
                                        nVar2.m();
                                    }
                                    i27 = 0;
                                    hVar5.i();
                                    hVar5.f33a = false;
                                    b0.l lVar3 = hVar5.f39d;
                                    lVar3.f6378e.f6356j = false;
                                    lVar3.f6380g = false;
                                    lVar3.n();
                                    b0.n nVar3 = hVar5.f41e;
                                    nVar3.f6378e.f6356j = false;
                                    nVar3.f6380g = false;
                                    nVar3.m();
                                    eVar2.c();
                                } else {
                                    i27 = 0;
                                }
                                eVar2.b(eVar2.f6344d);
                                hVar5.f36b0 = i27;
                                hVar5.f38c0 = i27;
                                hVar5.f39d.h.d(i27);
                                hVar5.f41e.h.d(i27);
                                i28 = 1073741824;
                                if (mode == 1073741824) {
                                    i29 = 1;
                                    z14 = hVar3.U(i27, b9) & true;
                                    i30 = 1;
                                } else {
                                    i29 = 1;
                                    i30 = 0;
                                    z14 = true;
                                }
                                if (mode2 == 1073741824) {
                                    z14 &= hVar3.U(i29, b9);
                                    i22 = i30 + 1;
                                } else {
                                    i22 = i30;
                                }
                            }
                            if (z14) {
                                if (mode == i28) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                                if (mode2 == i28) {
                                    z21 = true;
                                } else {
                                    z21 = false;
                                }
                                hVar3.P(z20, z21);
                            }
                        } else {
                            interfaceC0069b = interfaceC0069b3;
                            z13 = z12;
                            i20 = r11;
                            i21 = l10;
                            z14 = false;
                            i22 = 0;
                        }
                        if (!z14 && i22 == 2) {
                            hVar = hVar3;
                        } else {
                            int i41 = hVar3.F0;
                            if (size > 0) {
                                int size5 = hVar3.f119s0.size();
                                boolean W = hVar3.W(64);
                                b.InterfaceC0069b interfaceC0069b4 = hVar3.f78w0;
                                for (int i42 = 0; i42 < size5; i42++) {
                                    g gVar2 = hVar3.f119s0.get(i42);
                                    if (!(gVar2 instanceof j) && !(gVar2 instanceof a0.b) && !gVar2.H && (!W || (lVar = gVar2.f39d) == null || (nVar = gVar2.f41e) == null || !lVar.f6378e.f6356j || !nVar.f6378e.f6356j)) {
                                        g.b k12 = gVar2.k(0);
                                        g.b k13 = gVar2.k(1);
                                        g.b bVar15 = g.b.MATCH_CONSTRAINT;
                                        if (k12 == bVar15 && gVar2.f66s != 1 && k13 == bVar15 && gVar2.f67t != 1) {
                                            z17 = true;
                                        } else {
                                            z17 = false;
                                        }
                                        if (!z17 && hVar3.W(1) && !(gVar2 instanceof n)) {
                                            if (k12 == bVar15 && gVar2.f66s == 0 && k13 != bVar15 && !gVar2.y()) {
                                                z17 = true;
                                            }
                                            if (k13 == bVar15 && gVar2.f67t == 0 && k12 != bVar15 && !gVar2.y()) {
                                                z17 = true;
                                            }
                                            if ((k12 == bVar15 || k13 == bVar15) && gVar2.Z > 0.0f) {
                                                z17 = true;
                                            }
                                        }
                                        if (!z17) {
                                            bVar5.a(0, gVar2, interfaceC0069b4);
                                        }
                                    }
                                }
                                ConstraintLayout constraintLayout = ((c) interfaceC0069b4).f2847a;
                                int childCount3 = constraintLayout.getChildCount();
                                for (int i43 = 0; i43 < childCount3; i43++) {
                                    View childAt = constraintLayout.getChildAt(i43);
                                    if (childAt instanceof e) {
                                        e eVar3 = (e) childAt;
                                        if (eVar3.f2969b != null) {
                                            b bVar16 = (b) eVar3.getLayoutParams();
                                            b bVar17 = (b) eVar3.f2969b.getLayoutParams();
                                            g gVar3 = bVar17.f2837q0;
                                            gVar3.f49j0 = 0;
                                            g gVar4 = bVar16.f2837q0;
                                            g.b bVar18 = gVar4.V[0];
                                            g.b bVar19 = g.b.FIXED;
                                            if (bVar18 != bVar19) {
                                                gVar4.O(gVar3.r());
                                            }
                                            g gVar5 = bVar16.f2837q0;
                                            if (gVar5.V[1] != bVar19) {
                                                gVar5.L(bVar17.f2837q0.l());
                                            }
                                            bVar17.f2837q0.f49j0 = 8;
                                        }
                                    }
                                }
                                ArrayList<androidx.constraintlayout.widget.b> arrayList3 = constraintLayout.f2793b;
                                int size6 = arrayList3.size();
                                if (size6 > 0) {
                                    for (int i44 = 0; i44 < size6; i44++) {
                                        arrayList3.get(i44).getClass();
                                    }
                                }
                            }
                            bVar5.c(hVar3);
                            ArrayList<g> arrayList4 = bVar5.f6327a;
                            size2 = arrayList4.size();
                            if (size <= 0) {
                                c10 = 0;
                                i23 = i20;
                                i24 = i21;
                                bVar5.b(hVar3, 0, i23, i24);
                            } else {
                                i23 = i20;
                                i24 = i21;
                                c10 = 0;
                            }
                            if (size2 <= 0) {
                                g.b[] bVarArr3 = hVar3.V;
                                g.b bVar20 = bVarArr3[c10];
                                g.b bVar21 = g.b.WRAP_CONTENT;
                                if (bVar20 == bVar21) {
                                    c11 = 1;
                                    z15 = true;
                                } else {
                                    c11 = 1;
                                    z15 = false;
                                }
                                if (bVarArr3[c11] == bVar21) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                int r13 = hVar3.r();
                                h hVar6 = bVar5.f6329c;
                                int max6 = Math.max(r13, hVar6.e0);
                                int max7 = Math.max(hVar3.l(), hVar6.f43f0);
                                int i45 = 0;
                                boolean z30 = false;
                                while (i45 < size2) {
                                    g gVar6 = arrayList4.get(i45);
                                    if (!(gVar6 instanceof n)) {
                                        i26 = i41;
                                        hVar2 = hVar3;
                                        interfaceC0069b2 = interfaceC0069b;
                                    } else {
                                        int r14 = gVar6.r();
                                        int l12 = gVar6.l();
                                        i26 = i41;
                                        hVar2 = hVar3;
                                        interfaceC0069b2 = interfaceC0069b;
                                        boolean a10 = bVar5.a(1, gVar6, interfaceC0069b2) | z30;
                                        int r15 = gVar6.r();
                                        boolean z31 = a10;
                                        int l13 = gVar6.l();
                                        if (r15 != r14) {
                                            gVar6.O(r15);
                                            if (z15 && gVar6.s() + gVar6.X > max6) {
                                                max6 = Math.max(max6, gVar6.j(e.b.RIGHT).e() + gVar6.s() + gVar6.X);
                                            }
                                            z31 = true;
                                        }
                                        if (l13 != l12) {
                                            gVar6.L(l13);
                                            if (z16 && gVar6.t() + gVar6.Y > max7) {
                                                max7 = Math.max(max7, gVar6.j(e.b.BOTTOM).e() + gVar6.t() + gVar6.Y);
                                            }
                                            z31 = true;
                                        }
                                        z30 = z31 | ((n) gVar6).A0;
                                    }
                                    i45++;
                                    interfaceC0069b = interfaceC0069b2;
                                    i41 = i26;
                                    hVar3 = hVar2;
                                }
                                int i46 = i41;
                                h hVar7 = hVar3;
                                b.InterfaceC0069b interfaceC0069b5 = interfaceC0069b;
                                int i47 = 0;
                                int i48 = 2;
                                while (i47 < i48) {
                                    int i49 = 0;
                                    while (i49 < size2) {
                                        g gVar7 = arrayList4.get(i49);
                                        if (((gVar7 instanceof k) && !(gVar7 instanceof n)) || (gVar7 instanceof j) || gVar7.f49j0 == 8 || ((z13 && gVar7.f39d.f6378e.f6356j && gVar7.f41e.f6378e.f6356j) || (gVar7 instanceof n))) {
                                            arrayList = arrayList4;
                                            i25 = size2;
                                        } else {
                                            int r16 = gVar7.r();
                                            int l14 = gVar7.l();
                                            arrayList = arrayList4;
                                            int i50 = gVar7.f40d0;
                                            i25 = size2;
                                            int i51 = 1;
                                            if (i47 == 1) {
                                                i51 = 2;
                                            }
                                            boolean a11 = bVar5.a(i51, gVar7, interfaceC0069b5) | z30;
                                            int r17 = gVar7.r();
                                            boolean z32 = a11;
                                            int l15 = gVar7.l();
                                            if (r17 != r16) {
                                                gVar7.O(r17);
                                                if (z15 && gVar7.s() + gVar7.X > max6) {
                                                    max6 = Math.max(max6, gVar7.j(e.b.RIGHT).e() + gVar7.s() + gVar7.X);
                                                }
                                                z32 = true;
                                            }
                                            if (l15 != l14) {
                                                gVar7.L(l15);
                                                if (z16 && gVar7.t() + gVar7.Y > max7) {
                                                    max7 = Math.max(max7, gVar7.j(e.b.BOTTOM).e() + gVar7.t() + gVar7.Y);
                                                }
                                                z32 = true;
                                            }
                                            if (gVar7.F && i50 != gVar7.f40d0) {
                                                z30 = true;
                                            } else {
                                                z30 = z32;
                                            }
                                        }
                                        i49++;
                                        arrayList4 = arrayList;
                                        size2 = i25;
                                    }
                                    ArrayList<g> arrayList5 = arrayList4;
                                    int i52 = size2;
                                    if (!z30) {
                                        break;
                                    }
                                    i47++;
                                    bVar5.b(hVar7, i47, i23, i24);
                                    i48 = 2;
                                    z30 = false;
                                    arrayList4 = arrayList5;
                                    size2 = i52;
                                }
                                hVar = hVar7;
                                i41 = i46;
                            } else {
                                hVar = hVar3;
                            }
                            hVar.F0 = i41;
                            y.d.f36414p = hVar.W(512);
                        }
                        int r18 = hVar.r();
                        int l16 = hVar.l();
                        z18 = hVar.G0;
                        z19 = hVar.H0;
                        c cVar3 = cVar;
                        int i53 = cVar3.f2851e;
                        int resolveSizeAndState = View.resolveSizeAndState(r18 + cVar3.f2850d, i10, 0);
                        int resolveSizeAndState2 = View.resolveSizeAndState(l16 + i53, i11, 0) & 16777215;
                        int min3 = Math.min(this.f2797f, resolveSizeAndState & 16777215);
                        int min4 = Math.min(this.f2798i, resolveSizeAndState2);
                        if (z18) {
                            min3 |= 16777216;
                        }
                        if (z19) {
                            min4 |= 16777216;
                        }
                        setMeasuredDimension(min3, min4);
                    }
                    bVar7 = g.b.WRAP_CONTENT;
                    if (childCount2 == 0) {
                        i15 = Math.max(0, this.f2796e);
                    } else {
                        i15 = i36;
                        bVar4 = bVar7;
                        i16 = i15;
                        r10 = hVar3.r();
                        eVar = hVar3.f76u0;
                        if (i14 == r10) {
                        }
                        eVar.f6343c = true;
                        hVar3.f36b0 = 0;
                        hVar3.f38c0 = 0;
                        int i392 = this.f2797f - i38;
                        int[] iArr2 = hVar3.D;
                        iArr2[0] = i392;
                        iArr2[1] = this.f2798i - i37;
                        hVar3.e0 = 0;
                        hVar3.f43f0 = 0;
                        hVar3.M(bVar3);
                        hVar3.O(i14);
                        hVar3.N(bVar4);
                        hVar3.L(i15);
                        i17 = this.f2795d - i38;
                        if (i17 >= 0) {
                        }
                        i19 = this.f2796e - i37;
                        if (i19 >= 0) {
                        }
                        hVar3.f81z0 = max4;
                        hVar3.A0 = max2;
                        bVar5.getClass();
                        b.InterfaceC0069b interfaceC0069b32 = hVar3.f78w0;
                        size = hVar3.f119s0.size();
                        int r112 = hVar3.r();
                        int l102 = hVar3.l();
                        b9 = m.b(i33, 128);
                        if (b9) {
                        }
                        z10 = true;
                        if (z10) {
                        }
                        if (mode != 1073741824) {
                        }
                        z11 = false;
                        z12 = z10 & z11;
                        if (!z12) {
                        }
                        if (!z14) {
                        }
                        int i412 = hVar3.F0;
                        if (size > 0) {
                        }
                        bVar5.c(hVar3);
                        ArrayList<g> arrayList42 = bVar5.f6327a;
                        size2 = arrayList42.size();
                        if (size <= 0) {
                        }
                        if (size2 <= 0) {
                        }
                        hVar.F0 = i412;
                        y.d.f36414p = hVar.W(512);
                        int r182 = hVar.r();
                        int l162 = hVar.l();
                        z18 = hVar.G0;
                        z19 = hVar.H0;
                        c cVar32 = cVar;
                        int i532 = cVar32.f2851e;
                        int resolveSizeAndState3 = View.resolveSizeAndState(r182 + cVar32.f2850d, i10, 0);
                        int resolveSizeAndState22 = View.resolveSizeAndState(l162 + i532, i11, 0) & 16777215;
                        int min32 = Math.min(this.f2797f, resolveSizeAndState3 & 16777215);
                        int min42 = Math.min(this.f2798i, resolveSizeAndState22);
                        if (z18) {
                        }
                        if (z19) {
                        }
                        setMeasuredDimension(min32, min42);
                    }
                    bVar4 = bVar7;
                    i16 = i36;
                    r10 = hVar3.r();
                    eVar = hVar3.f76u0;
                    if (i14 == r10) {
                    }
                    eVar.f6343c = true;
                    hVar3.f36b0 = 0;
                    hVar3.f38c0 = 0;
                    int i3922 = this.f2797f - i38;
                    int[] iArr22 = hVar3.D;
                    iArr22[0] = i3922;
                    iArr22[1] = this.f2798i - i37;
                    hVar3.e0 = 0;
                    hVar3.f43f0 = 0;
                    hVar3.M(bVar3);
                    hVar3.O(i14);
                    hVar3.N(bVar4);
                    hVar3.L(i15);
                    i17 = this.f2795d - i38;
                    if (i17 >= 0) {
                    }
                    i19 = this.f2796e - i37;
                    if (i19 >= 0) {
                    }
                    hVar3.f81z0 = max4;
                    hVar3.A0 = max2;
                    bVar5.getClass();
                    b.InterfaceC0069b interfaceC0069b322 = hVar3.f78w0;
                    size = hVar3.f119s0.size();
                    int r1122 = hVar3.r();
                    int l1022 = hVar3.l();
                    b9 = m.b(i33, 128);
                    if (b9) {
                    }
                    z10 = true;
                    if (z10) {
                    }
                    if (mode != 1073741824) {
                    }
                    z11 = false;
                    z12 = z10 & z11;
                    if (!z12) {
                    }
                    if (!z14) {
                    }
                    int i4122 = hVar3.F0;
                    if (size > 0) {
                    }
                    bVar5.c(hVar3);
                    ArrayList<g> arrayList422 = bVar5.f6327a;
                    size2 = arrayList422.size();
                    if (size <= 0) {
                    }
                    if (size2 <= 0) {
                    }
                    hVar.F0 = i4122;
                    y.d.f36414p = hVar.W(512);
                    int r1822 = hVar.r();
                    int l1622 = hVar.l();
                    z18 = hVar.G0;
                    z19 = hVar.H0;
                    c cVar322 = cVar;
                    int i5322 = cVar322.f2851e;
                    int resolveSizeAndState32 = View.resolveSizeAndState(r1822 + cVar322.f2850d, i10, 0);
                    int resolveSizeAndState222 = View.resolveSizeAndState(l1622 + i5322, i11, 0) & 16777215;
                    int min322 = Math.min(this.f2797f, resolveSizeAndState32 & 16777215);
                    int min422 = Math.min(this.f2798i, resolveSizeAndState222);
                    if (z18) {
                    }
                    if (z19) {
                    }
                    setMeasuredDimension(min322, min422);
                }
            } else {
                bVar2 = g.b.WRAP_CONTENT;
                if (childCount2 == 0) {
                    bVar = bVar2;
                    max = Math.max(0, this.f2795d);
                }
            }
            i12 = 0;
            int i54 = i12;
            bVar3 = bVar2;
            i14 = i54;
            cVar = cVar2;
            i13 = Integer.MIN_VALUE;
            if (mode2 == i13) {
            }
            bVar4 = bVar7;
            i16 = i36;
            r10 = hVar3.r();
            eVar = hVar3.f76u0;
            if (i14 == r10) {
            }
            eVar.f6343c = true;
            hVar3.f36b0 = 0;
            hVar3.f38c0 = 0;
            int i39222 = this.f2797f - i38;
            int[] iArr222 = hVar3.D;
            iArr222[0] = i39222;
            iArr222[1] = this.f2798i - i37;
            hVar3.e0 = 0;
            hVar3.f43f0 = 0;
            hVar3.M(bVar3);
            hVar3.O(i14);
            hVar3.N(bVar4);
            hVar3.L(i15);
            i17 = this.f2795d - i38;
            if (i17 >= 0) {
            }
            i19 = this.f2796e - i37;
            if (i19 >= 0) {
            }
            hVar3.f81z0 = max4;
            hVar3.A0 = max2;
            bVar5.getClass();
            b.InterfaceC0069b interfaceC0069b3222 = hVar3.f78w0;
            size = hVar3.f119s0.size();
            int r11222 = hVar3.r();
            int l10222 = hVar3.l();
            b9 = m.b(i33, 128);
            if (b9) {
            }
            z10 = true;
            if (z10) {
            }
            if (mode != 1073741824) {
            }
            z11 = false;
            z12 = z10 & z11;
            if (!z12) {
            }
            if (!z14) {
            }
            int i41222 = hVar3.F0;
            if (size > 0) {
            }
            bVar5.c(hVar3);
            ArrayList<g> arrayList4222 = bVar5.f6327a;
            size2 = arrayList4222.size();
            if (size <= 0) {
            }
            if (size2 <= 0) {
            }
            hVar.F0 = i41222;
            y.d.f36414p = hVar.W(512);
            int r18222 = hVar.r();
            int l16222 = hVar.l();
            z18 = hVar.G0;
            z19 = hVar.H0;
            c cVar3222 = cVar;
            int i53222 = cVar3222.f2851e;
            int resolveSizeAndState322 = View.resolveSizeAndState(r18222 + cVar3222.f2850d, i10, 0);
            int resolveSizeAndState2222 = View.resolveSizeAndState(l16222 + i53222, i11, 0) & 16777215;
            int min3222 = Math.min(this.f2797f, resolveSizeAndState322 & 16777215);
            int min4222 = Math.min(this.f2798i, resolveSizeAndState2222);
            if (z18) {
            }
            if (z19) {
            }
            setMeasuredDimension(min3222, min4222);
        }
        g.b bVar22 = g.b.WRAP_CONTENT;
        if (childCount2 == 0) {
            bVar = bVar22;
            max = Math.max(0, this.f2795d);
        } else {
            bVar = bVar22;
            i12 = i35;
            bVar2 = bVar;
            int i542 = i12;
            bVar3 = bVar2;
            i14 = i542;
            cVar = cVar2;
            i13 = Integer.MIN_VALUE;
            if (mode2 == i13) {
            }
            bVar4 = bVar7;
            i16 = i36;
            r10 = hVar3.r();
            eVar = hVar3.f76u0;
            if (i14 == r10) {
            }
            eVar.f6343c = true;
            hVar3.f36b0 = 0;
            hVar3.f38c0 = 0;
            int i392222 = this.f2797f - i38;
            int[] iArr2222 = hVar3.D;
            iArr2222[0] = i392222;
            iArr2222[1] = this.f2798i - i37;
            hVar3.e0 = 0;
            hVar3.f43f0 = 0;
            hVar3.M(bVar3);
            hVar3.O(i14);
            hVar3.N(bVar4);
            hVar3.L(i15);
            i17 = this.f2795d - i38;
            if (i17 >= 0) {
            }
            i19 = this.f2796e - i37;
            if (i19 >= 0) {
            }
            hVar3.f81z0 = max4;
            hVar3.A0 = max2;
            bVar5.getClass();
            b.InterfaceC0069b interfaceC0069b32222 = hVar3.f78w0;
            size = hVar3.f119s0.size();
            int r112222 = hVar3.r();
            int l102222 = hVar3.l();
            b9 = m.b(i33, 128);
            if (b9) {
            }
            z10 = true;
            if (z10) {
            }
            if (mode != 1073741824) {
            }
            z11 = false;
            z12 = z10 & z11;
            if (!z12) {
            }
            if (!z14) {
            }
            int i412222 = hVar3.F0;
            if (size > 0) {
            }
            bVar5.c(hVar3);
            ArrayList<g> arrayList42222 = bVar5.f6327a;
            size2 = arrayList42222.size();
            if (size <= 0) {
            }
            if (size2 <= 0) {
            }
            hVar.F0 = i412222;
            y.d.f36414p = hVar.W(512);
            int r182222 = hVar.r();
            int l162222 = hVar.l();
            z18 = hVar.G0;
            z19 = hVar.H0;
            c cVar32222 = cVar;
            int i532222 = cVar32222.f2851e;
            int resolveSizeAndState3222 = View.resolveSizeAndState(r182222 + cVar32222.f2850d, i10, 0);
            int resolveSizeAndState22222 = View.resolveSizeAndState(l162222 + i532222, i11, 0) & 16777215;
            int min32222 = Math.min(this.f2797f, resolveSizeAndState3222 & 16777215);
            int min42222 = Math.min(this.f2798i, resolveSizeAndState22222);
            if (z18) {
            }
            if (z19) {
            }
            setMeasuredDimension(min32222, min42222);
        }
        i12 = max;
        bVar2 = bVar;
        int i5422 = i12;
        bVar3 = bVar2;
        i14 = i5422;
        cVar = cVar2;
        i13 = Integer.MIN_VALUE;
        if (mode2 == i13) {
        }
        bVar4 = bVar7;
        i16 = i36;
        r10 = hVar3.r();
        eVar = hVar3.f76u0;
        if (i14 == r10) {
        }
        eVar.f6343c = true;
        hVar3.f36b0 = 0;
        hVar3.f38c0 = 0;
        int i3922222 = this.f2797f - i38;
        int[] iArr22222 = hVar3.D;
        iArr22222[0] = i3922222;
        iArr22222[1] = this.f2798i - i37;
        hVar3.e0 = 0;
        hVar3.f43f0 = 0;
        hVar3.M(bVar3);
        hVar3.O(i14);
        hVar3.N(bVar4);
        hVar3.L(i15);
        i17 = this.f2795d - i38;
        if (i17 >= 0) {
        }
        i19 = this.f2796e - i37;
        if (i19 >= 0) {
        }
        hVar3.f81z0 = max4;
        hVar3.A0 = max2;
        bVar5.getClass();
        b.InterfaceC0069b interfaceC0069b322222 = hVar3.f78w0;
        size = hVar3.f119s0.size();
        int r1122222 = hVar3.r();
        int l1022222 = hVar3.l();
        b9 = m.b(i33, 128);
        if (b9) {
        }
        z10 = true;
        if (z10) {
        }
        if (mode != 1073741824) {
        }
        z11 = false;
        z12 = z10 & z11;
        if (!z12) {
        }
        if (!z14) {
        }
        int i4122222 = hVar3.F0;
        if (size > 0) {
        }
        bVar5.c(hVar3);
        ArrayList<g> arrayList422222 = bVar5.f6327a;
        size2 = arrayList422222.size();
        if (size <= 0) {
        }
        if (size2 <= 0) {
        }
        hVar.F0 = i4122222;
        y.d.f36414p = hVar.W(512);
        int r1822222 = hVar.r();
        int l1622222 = hVar.l();
        z18 = hVar.G0;
        z19 = hVar.H0;
        c cVar322222 = cVar;
        int i5322222 = cVar322222.f2851e;
        int resolveSizeAndState32222 = View.resolveSizeAndState(r1822222 + cVar322222.f2850d, i10, 0);
        int resolveSizeAndState222222 = View.resolveSizeAndState(l1622222 + i5322222, i11, 0) & 16777215;
        int min322222 = Math.min(this.f2797f, resolveSizeAndState32222 & 16777215);
        int min422222 = Math.min(this.f2798i, resolveSizeAndState222222);
        if (z18) {
        }
        if (z19) {
        }
        setMeasuredDimension(min322222, min422222);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        g b9 = b(view);
        if ((view instanceof Guideline) && !(b9 instanceof j)) {
            b bVar = (b) view.getLayoutParams();
            j jVar = new j();
            bVar.f2837q0 = jVar;
            bVar.f2814d0 = true;
            jVar.S(bVar.V);
        }
        if (view instanceof androidx.constraintlayout.widget.b) {
            androidx.constraintlayout.widget.b bVar2 = (androidx.constraintlayout.widget.b) view;
            bVar2.k();
            ((b) view.getLayoutParams()).e0 = true;
            ArrayList<androidx.constraintlayout.widget.b> arrayList = this.f2793b;
            if (!arrayList.contains(bVar2)) {
                arrayList.add(bVar2);
            }
        }
        this.f2792a.put(view.getId(), view);
        this.f2799p = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f2792a.remove(view.getId());
        g b9 = b(view);
        this.f2794c.f119s0.remove(b9);
        b9.D();
        this.f2793b.remove(view);
        this.f2799p = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f2799p = true;
        super.requestLayout();
    }

    public void setConstraintSet(androidx.constraintlayout.widget.c cVar) {
        this.f2801r = cVar;
    }

    @Override // android.view.View
    public void setId(int i10) {
        int id2 = getId();
        SparseArray<View> sparseArray = this.f2792a;
        sparseArray.remove(id2);
        super.setId(i10);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.f2798i) {
            return;
        }
        this.f2798i = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.f2797f) {
            return;
        }
        this.f2797f = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.f2796e) {
            return;
        }
        this.f2796e = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.f2795d) {
            return;
        }
        this.f2795d = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(d0.b bVar) {
        d0.a aVar = this.f2802s;
        if (aVar != null) {
            aVar.getClass();
        }
    }

    public void setOptimizationLevel(int i10) {
        this.f2800q = i10;
        h hVar = this.f2794c;
        hVar.F0 = i10;
        y.d.f36414p = hVar.W(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public ConstraintLayout(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2792a = new SparseArray<>();
        this.f2793b = new ArrayList<>(4);
        this.f2794c = new h();
        this.f2795d = 0;
        this.f2796e = 0;
        this.f2797f = a.e.API_PRIORITY_OTHER;
        this.f2798i = a.e.API_PRIORITY_OTHER;
        this.f2799p = true;
        this.f2800q = 257;
        this.f2801r = null;
        this.f2802s = null;
        this.f2803t = -1;
        this.u = new HashMap<>();
        this.f2804v = new SparseArray<>();
        this.f2805w = new c(this);
        c(attributeSet, i10);
    }

    /* loaded from: classes.dex */
    public static class b extends ViewGroup.MarginLayoutParams {
        public int A;
        public int B;
        public final int C;
        public final int D;
        public float E;
        public float F;
        public String G;
        public float H;
        public float I;
        public int J;
        public int K;
        public int L;
        public int M;
        public int N;
        public int O;
        public int P;
        public int Q;
        public float R;
        public float S;
        public int T;
        public int U;
        public int V;
        public boolean W;
        public boolean X;
        public String Y;
        public int Z;

        /* renamed from: a, reason: collision with root package name */
        public int f2807a;

        /* renamed from: a0, reason: collision with root package name */
        public boolean f2808a0;

        /* renamed from: b, reason: collision with root package name */
        public int f2809b;

        /* renamed from: b0, reason: collision with root package name */
        public boolean f2810b0;

        /* renamed from: c, reason: collision with root package name */
        public float f2811c;

        /* renamed from: c0, reason: collision with root package name */
        public boolean f2812c0;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f2813d;

        /* renamed from: d0, reason: collision with root package name */
        public boolean f2814d0;

        /* renamed from: e, reason: collision with root package name */
        public int f2815e;
        public boolean e0;

        /* renamed from: f, reason: collision with root package name */
        public int f2816f;

        /* renamed from: f0, reason: collision with root package name */
        public boolean f2817f0;

        /* renamed from: g, reason: collision with root package name */
        public int f2818g;
        public int g0;
        public int h;

        /* renamed from: h0, reason: collision with root package name */
        public int f2819h0;

        /* renamed from: i, reason: collision with root package name */
        public int f2820i;

        /* renamed from: i0, reason: collision with root package name */
        public int f2821i0;

        /* renamed from: j, reason: collision with root package name */
        public int f2822j;

        /* renamed from: j0, reason: collision with root package name */
        public int f2823j0;

        /* renamed from: k, reason: collision with root package name */
        public int f2824k;

        /* renamed from: k0, reason: collision with root package name */
        public int f2825k0;

        /* renamed from: l, reason: collision with root package name */
        public int f2826l;

        /* renamed from: l0, reason: collision with root package name */
        public int f2827l0;

        /* renamed from: m, reason: collision with root package name */
        public int f2828m;

        /* renamed from: m0, reason: collision with root package name */
        public float f2829m0;

        /* renamed from: n, reason: collision with root package name */
        public int f2830n;

        /* renamed from: n0, reason: collision with root package name */
        public int f2831n0;

        /* renamed from: o, reason: collision with root package name */
        public int f2832o;

        /* renamed from: o0, reason: collision with root package name */
        public int f2833o0;

        /* renamed from: p, reason: collision with root package name */
        public int f2834p;

        /* renamed from: p0, reason: collision with root package name */
        public float f2835p0;

        /* renamed from: q, reason: collision with root package name */
        public int f2836q;

        /* renamed from: q0, reason: collision with root package name */
        public g f2837q0;

        /* renamed from: r, reason: collision with root package name */
        public float f2838r;

        /* renamed from: s, reason: collision with root package name */
        public int f2839s;

        /* renamed from: t, reason: collision with root package name */
        public int f2840t;
        public int u;

        /* renamed from: v, reason: collision with root package name */
        public int f2841v;

        /* renamed from: w, reason: collision with root package name */
        public final int f2842w;

        /* renamed from: x, reason: collision with root package name */
        public int f2843x;

        /* renamed from: y, reason: collision with root package name */
        public final int f2844y;

        /* renamed from: z, reason: collision with root package name */
        public int f2845z;

        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f2846a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f2846a = sparseIntArray;
                sparseIntArray.append(98, 64);
                sparseIntArray.append(75, 65);
                sparseIntArray.append(84, 8);
                sparseIntArray.append(85, 9);
                sparseIntArray.append(87, 10);
                sparseIntArray.append(88, 11);
                sparseIntArray.append(94, 12);
                sparseIntArray.append(93, 13);
                sparseIntArray.append(65, 14);
                sparseIntArray.append(64, 15);
                sparseIntArray.append(60, 16);
                sparseIntArray.append(62, 52);
                sparseIntArray.append(61, 53);
                sparseIntArray.append(66, 2);
                sparseIntArray.append(68, 3);
                sparseIntArray.append(67, 4);
                sparseIntArray.append(103, 49);
                sparseIntArray.append(104, 50);
                sparseIntArray.append(72, 5);
                sparseIntArray.append(73, 6);
                sparseIntArray.append(74, 7);
                sparseIntArray.append(55, 67);
                sparseIntArray.append(0, 1);
                sparseIntArray.append(89, 17);
                sparseIntArray.append(90, 18);
                sparseIntArray.append(71, 19);
                sparseIntArray.append(70, 20);
                sparseIntArray.append(108, 21);
                sparseIntArray.append(111, 22);
                sparseIntArray.append(109, 23);
                sparseIntArray.append(106, 24);
                sparseIntArray.append(110, 25);
                sparseIntArray.append(107, 26);
                sparseIntArray.append(105, 55);
                sparseIntArray.append(112, 54);
                sparseIntArray.append(80, 29);
                sparseIntArray.append(95, 30);
                sparseIntArray.append(69, 44);
                sparseIntArray.append(82, 45);
                sparseIntArray.append(97, 46);
                sparseIntArray.append(81, 47);
                sparseIntArray.append(96, 48);
                sparseIntArray.append(58, 27);
                sparseIntArray.append(57, 28);
                sparseIntArray.append(99, 31);
                sparseIntArray.append(76, 32);
                sparseIntArray.append(101, 33);
                sparseIntArray.append(100, 34);
                sparseIntArray.append(102, 35);
                sparseIntArray.append(78, 36);
                sparseIntArray.append(77, 37);
                sparseIntArray.append(79, 38);
                sparseIntArray.append(83, 39);
                sparseIntArray.append(92, 40);
                sparseIntArray.append(86, 41);
                sparseIntArray.append(63, 42);
                sparseIntArray.append(59, 43);
                sparseIntArray.append(91, 51);
                sparseIntArray.append(114, 66);
            }
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2807a = -1;
            this.f2809b = -1;
            this.f2811c = -1.0f;
            this.f2813d = true;
            this.f2815e = -1;
            this.f2816f = -1;
            this.f2818g = -1;
            this.h = -1;
            this.f2820i = -1;
            this.f2822j = -1;
            this.f2824k = -1;
            this.f2826l = -1;
            this.f2828m = -1;
            this.f2830n = -1;
            this.f2832o = -1;
            this.f2834p = -1;
            this.f2836q = 0;
            this.f2838r = 0.0f;
            this.f2839s = -1;
            this.f2840t = -1;
            this.u = -1;
            this.f2841v = -1;
            this.f2842w = Integer.MIN_VALUE;
            this.f2843x = Integer.MIN_VALUE;
            this.f2844y = Integer.MIN_VALUE;
            this.f2845z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = 0.5f;
            this.F = 0.5f;
            this.G = null;
            this.H = -1.0f;
            this.I = -1.0f;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 1.0f;
            this.S = 1.0f;
            this.T = -1;
            this.U = -1;
            this.V = -1;
            this.W = false;
            this.X = false;
            this.Y = null;
            this.Z = 0;
            this.f2808a0 = true;
            this.f2810b0 = true;
            this.f2812c0 = false;
            this.f2814d0 = false;
            this.e0 = false;
            this.f2817f0 = false;
            this.g0 = -1;
            this.f2819h0 = -1;
            this.f2821i0 = -1;
            this.f2823j0 = -1;
            this.f2825k0 = Integer.MIN_VALUE;
            this.f2827l0 = Integer.MIN_VALUE;
            this.f2829m0 = 0.5f;
            this.f2837q0 = new g();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f23555c);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                int i11 = a.f2846a.get(index);
                switch (i11) {
                    case 1:
                        this.V = obtainStyledAttributes.getInt(index, this.V);
                        break;
                    case 2:
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f2834p);
                        this.f2834p = resourceId;
                        if (resourceId == -1) {
                            this.f2834p = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.f2836q = obtainStyledAttributes.getDimensionPixelSize(index, this.f2836q);
                        break;
                    case 4:
                        float f10 = obtainStyledAttributes.getFloat(index, this.f2838r) % 360.0f;
                        this.f2838r = f10;
                        if (f10 < 0.0f) {
                            this.f2838r = (360.0f - f10) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.f2807a = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2807a);
                        break;
                    case 6:
                        this.f2809b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2809b);
                        break;
                    case 7:
                        this.f2811c = obtainStyledAttributes.getFloat(index, this.f2811c);
                        break;
                    case 8:
                        int resourceId2 = obtainStyledAttributes.getResourceId(index, this.f2815e);
                        this.f2815e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f2815e = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        int resourceId3 = obtainStyledAttributes.getResourceId(index, this.f2816f);
                        this.f2816f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f2816f = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        int resourceId4 = obtainStyledAttributes.getResourceId(index, this.f2818g);
                        this.f2818g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f2818g = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        int resourceId5 = obtainStyledAttributes.getResourceId(index, this.h);
                        this.h = resourceId5;
                        if (resourceId5 == -1) {
                            this.h = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        int resourceId6 = obtainStyledAttributes.getResourceId(index, this.f2820i);
                        this.f2820i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f2820i = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        int resourceId7 = obtainStyledAttributes.getResourceId(index, this.f2822j);
                        this.f2822j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f2822j = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        int resourceId8 = obtainStyledAttributes.getResourceId(index, this.f2824k);
                        this.f2824k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f2824k = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        int resourceId9 = obtainStyledAttributes.getResourceId(index, this.f2826l);
                        this.f2826l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f2826l = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        int resourceId10 = obtainStyledAttributes.getResourceId(index, this.f2828m);
                        this.f2828m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f2828m = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        int resourceId11 = obtainStyledAttributes.getResourceId(index, this.f2839s);
                        this.f2839s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f2839s = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        int resourceId12 = obtainStyledAttributes.getResourceId(index, this.f2840t);
                        this.f2840t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f2840t = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        int resourceId13 = obtainStyledAttributes.getResourceId(index, this.u);
                        this.u = resourceId13;
                        if (resourceId13 == -1) {
                            this.u = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        int resourceId14 = obtainStyledAttributes.getResourceId(index, this.f2841v);
                        this.f2841v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f2841v = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.f2842w = obtainStyledAttributes.getDimensionPixelSize(index, this.f2842w);
                        break;
                    case 22:
                        this.f2843x = obtainStyledAttributes.getDimensionPixelSize(index, this.f2843x);
                        break;
                    case 23:
                        this.f2844y = obtainStyledAttributes.getDimensionPixelSize(index, this.f2844y);
                        break;
                    case 24:
                        this.f2845z = obtainStyledAttributes.getDimensionPixelSize(index, this.f2845z);
                        break;
                    case 25:
                        this.A = obtainStyledAttributes.getDimensionPixelSize(index, this.A);
                        break;
                    case 26:
                        this.B = obtainStyledAttributes.getDimensionPixelSize(index, this.B);
                        break;
                    case 27:
                        this.W = obtainStyledAttributes.getBoolean(index, this.W);
                        break;
                    case 28:
                        this.X = obtainStyledAttributes.getBoolean(index, this.X);
                        break;
                    case 29:
                        this.E = obtainStyledAttributes.getFloat(index, this.E);
                        break;
                    case 30:
                        this.F = obtainStyledAttributes.getFloat(index, this.F);
                        break;
                    case 31:
                        int i12 = obtainStyledAttributes.getInt(index, 0);
                        this.L = i12;
                        if (i12 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        int i13 = obtainStyledAttributes.getInt(index, 0);
                        this.M = i13;
                        if (i13 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 33:
                        try {
                            this.N = obtainStyledAttributes.getDimensionPixelSize(index, this.N);
                            break;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.N) == -2) {
                                this.N = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.P = obtainStyledAttributes.getDimensionPixelSize(index, this.P);
                            break;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.P) == -2) {
                                this.P = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 35:
                        this.R = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.R));
                        this.L = 2;
                        break;
                    case 36:
                        try {
                            this.O = obtainStyledAttributes.getDimensionPixelSize(index, this.O);
                            break;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.O) == -2) {
                                this.O = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.Q = obtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                            break;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.Q) == -2) {
                                this.Q = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 38:
                        this.S = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.S));
                        this.M = 2;
                        break;
                    default:
                        switch (i11) {
                            case 44:
                                androidx.constraintlayout.widget.c.k(this, obtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.H = obtainStyledAttributes.getFloat(index, this.H);
                                break;
                            case 46:
                                this.I = obtainStyledAttributes.getFloat(index, this.I);
                                break;
                            case 47:
                                this.J = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.K = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.T = obtainStyledAttributes.getDimensionPixelOffset(index, this.T);
                                break;
                            case 50:
                                this.U = obtainStyledAttributes.getDimensionPixelOffset(index, this.U);
                                break;
                            case 51:
                                this.Y = obtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = obtainStyledAttributes.getResourceId(index, this.f2830n);
                                this.f2830n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f2830n = obtainStyledAttributes.getInt(index, -1);
                                    break;
                                } else {
                                    break;
                                }
                            case 53:
                                int resourceId16 = obtainStyledAttributes.getResourceId(index, this.f2832o);
                                this.f2832o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f2832o = obtainStyledAttributes.getInt(index, -1);
                                    break;
                                } else {
                                    break;
                                }
                            case 54:
                                this.D = obtainStyledAttributes.getDimensionPixelSize(index, this.D);
                                break;
                            case 55:
                                this.C = obtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            default:
                                switch (i11) {
                                    case 64:
                                        androidx.constraintlayout.widget.c.j(this, obtainStyledAttributes, index, 0);
                                        break;
                                    case 65:
                                        androidx.constraintlayout.widget.c.j(this, obtainStyledAttributes, index, 1);
                                        break;
                                    case 66:
                                        this.Z = obtainStyledAttributes.getInt(index, this.Z);
                                        break;
                                    case 67:
                                        this.f2813d = obtainStyledAttributes.getBoolean(index, this.f2813d);
                                        break;
                                }
                        }
                }
            }
            obtainStyledAttributes.recycle();
            a();
        }

        public final void a() {
            this.f2814d0 = false;
            this.f2808a0 = true;
            this.f2810b0 = true;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.W) {
                this.f2808a0 = false;
                if (this.L == 0) {
                    this.L = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.X) {
                this.f2810b0 = false;
                if (this.M == 0) {
                    this.M = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f2808a0 = false;
                if (i10 == 0 && this.L == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.W = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f2810b0 = false;
                if (i11 == 0 && this.M == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.X = true;
                }
            }
            if (this.f2811c != -1.0f || this.f2807a != -1 || this.f2809b != -1) {
                this.f2814d0 = true;
                this.f2808a0 = true;
                this.f2810b0 = true;
                if (!(this.f2837q0 instanceof j)) {
                    this.f2837q0 = new j();
                }
                ((j) this.f2837q0).S(this.V);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0082  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void resolveLayoutDirection(int i10) {
            boolean z10;
            int i11;
            int i12;
            int i13;
            int i14;
            int i15 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i16 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i10);
            boolean z11 = false;
            if (1 == getLayoutDirection()) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f2821i0 = -1;
            this.f2823j0 = -1;
            this.g0 = -1;
            this.f2819h0 = -1;
            this.f2825k0 = this.f2842w;
            this.f2827l0 = this.f2844y;
            float f10 = this.E;
            this.f2829m0 = f10;
            int i17 = this.f2807a;
            this.f2831n0 = i17;
            int i18 = this.f2809b;
            this.f2833o0 = i18;
            float f11 = this.f2811c;
            this.f2835p0 = f11;
            if (z10) {
                int i19 = this.f2839s;
                if (i19 != -1) {
                    this.f2821i0 = i19;
                } else {
                    int i20 = this.f2840t;
                    if (i20 != -1) {
                        this.f2823j0 = i20;
                    }
                    i11 = this.u;
                    if (i11 != -1) {
                        this.f2819h0 = i11;
                        z11 = true;
                    }
                    i12 = this.f2841v;
                    if (i12 != -1) {
                        this.g0 = i12;
                        z11 = true;
                    }
                    i13 = this.A;
                    if (i13 != Integer.MIN_VALUE) {
                        this.f2827l0 = i13;
                    }
                    i14 = this.B;
                    if (i14 != Integer.MIN_VALUE) {
                        this.f2825k0 = i14;
                    }
                    if (z11) {
                        this.f2829m0 = 1.0f - f10;
                    }
                    if (this.f2814d0 && this.V == 1 && this.f2813d) {
                        if (f11 == -1.0f) {
                            this.f2835p0 = 1.0f - f11;
                            this.f2831n0 = -1;
                            this.f2833o0 = -1;
                        } else if (i17 != -1) {
                            this.f2833o0 = i17;
                            this.f2831n0 = -1;
                            this.f2835p0 = -1.0f;
                        } else if (i18 != -1) {
                            this.f2831n0 = i18;
                            this.f2833o0 = -1;
                            this.f2835p0 = -1.0f;
                        }
                    }
                }
                z11 = true;
                i11 = this.u;
                if (i11 != -1) {
                }
                i12 = this.f2841v;
                if (i12 != -1) {
                }
                i13 = this.A;
                if (i13 != Integer.MIN_VALUE) {
                }
                i14 = this.B;
                if (i14 != Integer.MIN_VALUE) {
                }
                if (z11) {
                }
                if (this.f2814d0) {
                    if (f11 == -1.0f) {
                    }
                }
            } else {
                int i21 = this.f2839s;
                if (i21 != -1) {
                    this.f2819h0 = i21;
                }
                int i22 = this.f2840t;
                if (i22 != -1) {
                    this.g0 = i22;
                }
                int i23 = this.u;
                if (i23 != -1) {
                    this.f2821i0 = i23;
                }
                int i24 = this.f2841v;
                if (i24 != -1) {
                    this.f2823j0 = i24;
                }
                int i25 = this.A;
                if (i25 != Integer.MIN_VALUE) {
                    this.f2825k0 = i25;
                }
                int i26 = this.B;
                if (i26 != Integer.MIN_VALUE) {
                    this.f2827l0 = i26;
                }
            }
            if (this.u == -1 && this.f2841v == -1 && this.f2840t == -1 && this.f2839s == -1) {
                int i27 = this.f2818g;
                if (i27 != -1) {
                    this.f2821i0 = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                    }
                } else {
                    int i28 = this.h;
                    if (i28 != -1) {
                        this.f2823j0 = i28;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                        }
                    }
                }
                int i29 = this.f2815e;
                if (i29 != -1) {
                    this.g0 = i29;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin <= 0 && i15 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                        return;
                    }
                    return;
                }
                int i30 = this.f2816f;
                if (i30 != -1) {
                    this.f2819h0 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin <= 0 && i15 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                    }
                }
            }
        }

        public b(int i10, int i11) {
            super(i10, i11);
            this.f2807a = -1;
            this.f2809b = -1;
            this.f2811c = -1.0f;
            this.f2813d = true;
            this.f2815e = -1;
            this.f2816f = -1;
            this.f2818g = -1;
            this.h = -1;
            this.f2820i = -1;
            this.f2822j = -1;
            this.f2824k = -1;
            this.f2826l = -1;
            this.f2828m = -1;
            this.f2830n = -1;
            this.f2832o = -1;
            this.f2834p = -1;
            this.f2836q = 0;
            this.f2838r = 0.0f;
            this.f2839s = -1;
            this.f2840t = -1;
            this.u = -1;
            this.f2841v = -1;
            this.f2842w = Integer.MIN_VALUE;
            this.f2843x = Integer.MIN_VALUE;
            this.f2844y = Integer.MIN_VALUE;
            this.f2845z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = 0.5f;
            this.F = 0.5f;
            this.G = null;
            this.H = -1.0f;
            this.I = -1.0f;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 1.0f;
            this.S = 1.0f;
            this.T = -1;
            this.U = -1;
            this.V = -1;
            this.W = false;
            this.X = false;
            this.Y = null;
            this.Z = 0;
            this.f2808a0 = true;
            this.f2810b0 = true;
            this.f2812c0 = false;
            this.f2814d0 = false;
            this.e0 = false;
            this.f2817f0 = false;
            this.g0 = -1;
            this.f2819h0 = -1;
            this.f2821i0 = -1;
            this.f2823j0 = -1;
            this.f2825k0 = Integer.MIN_VALUE;
            this.f2827l0 = Integer.MIN_VALUE;
            this.f2829m0 = 0.5f;
            this.f2837q0 = new g();
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2807a = -1;
            this.f2809b = -1;
            this.f2811c = -1.0f;
            this.f2813d = true;
            this.f2815e = -1;
            this.f2816f = -1;
            this.f2818g = -1;
            this.h = -1;
            this.f2820i = -1;
            this.f2822j = -1;
            this.f2824k = -1;
            this.f2826l = -1;
            this.f2828m = -1;
            this.f2830n = -1;
            this.f2832o = -1;
            this.f2834p = -1;
            this.f2836q = 0;
            this.f2838r = 0.0f;
            this.f2839s = -1;
            this.f2840t = -1;
            this.u = -1;
            this.f2841v = -1;
            this.f2842w = Integer.MIN_VALUE;
            this.f2843x = Integer.MIN_VALUE;
            this.f2844y = Integer.MIN_VALUE;
            this.f2845z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = 0.5f;
            this.F = 0.5f;
            this.G = null;
            this.H = -1.0f;
            this.I = -1.0f;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 1.0f;
            this.S = 1.0f;
            this.T = -1;
            this.U = -1;
            this.V = -1;
            this.W = false;
            this.X = false;
            this.Y = null;
            this.Z = 0;
            this.f2808a0 = true;
            this.f2810b0 = true;
            this.f2812c0 = false;
            this.f2814d0 = false;
            this.e0 = false;
            this.f2817f0 = false;
            this.g0 = -1;
            this.f2819h0 = -1;
            this.f2821i0 = -1;
            this.f2823j0 = -1;
            this.f2825k0 = Integer.MIN_VALUE;
            this.f2827l0 = Integer.MIN_VALUE;
            this.f2829m0 = 0.5f;
            this.f2837q0 = new g();
        }
    }
}
