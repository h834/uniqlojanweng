package com.google.android.flexbox;

import ag.x;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.flexbox.a;
import com.google.android.gms.common.api.a;
import fe.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import qa.c;
import v0.e0;
import v0.p0;

/* loaded from: classes.dex */
public class FlexboxLayout extends ViewGroup implements qa.a {

    /* renamed from: a, reason: collision with root package name */
    public int f8330a;

    /* renamed from: b, reason: collision with root package name */
    public int f8331b;

    /* renamed from: c, reason: collision with root package name */
    public int f8332c;

    /* renamed from: d, reason: collision with root package name */
    public int f8333d;

    /* renamed from: e, reason: collision with root package name */
    public int f8334e;

    /* renamed from: f, reason: collision with root package name */
    public int f8335f;

    /* renamed from: i, reason: collision with root package name */
    public Drawable f8336i;

    /* renamed from: p, reason: collision with root package name */
    public Drawable f8337p;

    /* renamed from: q, reason: collision with root package name */
    public int f8338q;

    /* renamed from: r, reason: collision with root package name */
    public int f8339r;

    /* renamed from: s, reason: collision with root package name */
    public int f8340s;

    /* renamed from: t, reason: collision with root package name */
    public int f8341t;
    public int[] u;

    /* renamed from: v, reason: collision with root package name */
    public SparseIntArray f8342v;

    /* renamed from: w, reason: collision with root package name */
    public final com.google.android.flexbox.a f8343w;

    /* renamed from: x, reason: collision with root package name */
    public List<c> f8344x;

    /* renamed from: y, reason: collision with root package name */
    public final a.C0104a f8345y;

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f8335f = -1;
        this.f8343w = new com.google.android.flexbox.a(this);
        this.f8344x = new ArrayList();
        this.f8345y = new a.C0104a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.f13771e, 0, 0);
        this.f8330a = obtainStyledAttributes.getInt(5, 0);
        this.f8331b = obtainStyledAttributes.getInt(6, 0);
        this.f8332c = obtainStyledAttributes.getInt(7, 0);
        this.f8333d = obtainStyledAttributes.getInt(1, 0);
        this.f8334e = obtainStyledAttributes.getInt(0, 0);
        this.f8335f = obtainStyledAttributes.getInt(8, -1);
        Drawable drawable = obtainStyledAttributes.getDrawable(2);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = obtainStyledAttributes.getDrawable(3);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = obtainStyledAttributes.getDrawable(4);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i10 = obtainStyledAttributes.getInt(9, 0);
        if (i10 != 0) {
            this.f8339r = i10;
            this.f8338q = i10;
        }
        int i11 = obtainStyledAttributes.getInt(11, 0);
        if (i11 != 0) {
            this.f8339r = i11;
        }
        int i12 = obtainStyledAttributes.getInt(10, 0);
        if (i12 != 0) {
            this.f8338q = i12;
        }
        obtainStyledAttributes.recycle();
    }

    @Override // qa.a
    public final void a(View view, int i10, int i11, c cVar) {
        if (p(i10, i11)) {
            if (j()) {
                int i12 = cVar.f28311e;
                int i13 = this.f8341t;
                cVar.f28311e = i12 + i13;
                cVar.f28312f += i13;
                return;
            }
            int i14 = cVar.f28311e;
            int i15 = this.f8340s;
            cVar.f28311e = i14 + i15;
            cVar.f28312f += i15;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f8342v == null) {
            this.f8342v = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.f8342v;
        com.google.android.flexbox.a aVar = this.f8343w;
        qa.a aVar2 = aVar.f8385a;
        int flexItemCount = aVar2.getFlexItemCount();
        ArrayList f10 = aVar.f(flexItemCount);
        a.b bVar = new a.b();
        if (view != null && (layoutParams instanceof qa.b)) {
            bVar.f8393b = ((qa.b) layoutParams).getOrder();
        } else {
            bVar.f8393b = 1;
        }
        if (i10 != -1 && i10 != flexItemCount) {
            if (i10 < aVar2.getFlexItemCount()) {
                bVar.f8392a = i10;
                for (int i11 = i10; i11 < flexItemCount; i11++) {
                    ((a.b) f10.get(i11)).f8392a++;
                }
            } else {
                bVar.f8392a = flexItemCount;
            }
        } else {
            bVar.f8392a = flexItemCount;
        }
        f10.add(bVar);
        this.u = com.google.android.flexbox.a.r(flexItemCount + 1, f10, sparseIntArray);
        super.addView(view, i10, layoutParams);
    }

    public final void b(Canvas canvas, boolean z10, boolean z11) {
        int i10;
        int i11;
        int right;
        int left;
        int paddingLeft = getPaddingLeft();
        int max = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f8344x.size();
        for (int i12 = 0; i12 < size; i12++) {
            c cVar = this.f8344x.get(i12);
            for (int i13 = 0; i13 < cVar.h; i13++) {
                int i14 = cVar.f28320o + i13;
                View o10 = o(i14);
                if (o10 != null && o10.getVisibility() != 8) {
                    a aVar = (a) o10.getLayoutParams();
                    if (p(i14, i13)) {
                        if (z10) {
                            left = o10.getRight() + ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                        } else {
                            left = (o10.getLeft() - ((ViewGroup.MarginLayoutParams) aVar).leftMargin) - this.f8341t;
                        }
                        n(canvas, left, cVar.f28308b, cVar.f28313g);
                    }
                    if (i13 == cVar.h - 1 && (this.f8339r & 4) > 0) {
                        if (z10) {
                            right = (o10.getLeft() - ((ViewGroup.MarginLayoutParams) aVar).leftMargin) - this.f8341t;
                        } else {
                            right = o10.getRight() + ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                        }
                        n(canvas, right, cVar.f28308b, cVar.f28313g);
                    }
                }
            }
            if (q(i12)) {
                if (z11) {
                    i11 = cVar.f28310d;
                } else {
                    i11 = cVar.f28308b - this.f8340s;
                }
                m(canvas, paddingLeft, i11, max);
            }
            if (r(i12) && (this.f8338q & 4) > 0) {
                if (z11) {
                    i10 = cVar.f28308b - this.f8340s;
                } else {
                    i10 = cVar.f28310d;
                }
                m(canvas, paddingLeft, i10, max);
            }
        }
    }

    @Override // qa.a
    public final View c(int i10) {
        return o(i10);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    @Override // qa.a
    public final int d(int i10, int i11, int i12) {
        return ViewGroup.getChildMeasureSpec(i10, i11, i12);
    }

    @Override // qa.a
    public final View e(int i10) {
        return getChildAt(i10);
    }

    @Override // qa.a
    public final int f(View view, int i10, int i11) {
        int i12;
        int i13 = 0;
        if (j()) {
            if (p(i10, i11)) {
                i13 = 0 + this.f8341t;
            }
            if ((this.f8339r & 4) > 0) {
                i12 = this.f8341t;
            } else {
                return i13;
            }
        } else {
            if (p(i10, i11)) {
                i13 = 0 + this.f8340s;
            }
            if ((this.f8338q & 4) > 0) {
                i12 = this.f8340s;
            } else {
                return i13;
            }
        }
        return i13 + i12;
    }

    @Override // qa.a
    public final int g(int i10, int i11, int i12) {
        return ViewGroup.getChildMeasureSpec(i10, i11, i12);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // qa.a
    public int getAlignContent() {
        return this.f8334e;
    }

    @Override // qa.a
    public int getAlignItems() {
        return this.f8333d;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.f8336i;
    }

    public Drawable getDividerDrawableVertical() {
        return this.f8337p;
    }

    @Override // qa.a
    public int getFlexDirection() {
        return this.f8330a;
    }

    @Override // qa.a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<c> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f8344x.size());
        for (c cVar : this.f8344x) {
            if (cVar.h - cVar.f28314i != 0) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    @Override // qa.a
    public List<c> getFlexLinesInternal() {
        return this.f8344x;
    }

    @Override // qa.a
    public int getFlexWrap() {
        return this.f8331b;
    }

    public int getJustifyContent() {
        return this.f8332c;
    }

    @Override // qa.a
    public int getLargestMainSize() {
        Iterator<c> it = this.f8344x.iterator();
        int i10 = Integer.MIN_VALUE;
        while (it.hasNext()) {
            i10 = Math.max(i10, it.next().f28311e);
        }
        return i10;
    }

    @Override // qa.a
    public int getMaxLine() {
        return this.f8335f;
    }

    public int getShowDividerHorizontal() {
        return this.f8338q;
    }

    public int getShowDividerVertical() {
        return this.f8339r;
    }

    @Override // qa.a
    public int getSumOfCrossSize() {
        int i10;
        int i11;
        int size = this.f8344x.size();
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            c cVar = this.f8344x.get(i13);
            if (q(i13)) {
                if (j()) {
                    i11 = this.f8340s;
                } else {
                    i11 = this.f8341t;
                }
                i12 += i11;
            }
            if (r(i13)) {
                if (j()) {
                    i10 = this.f8340s;
                } else {
                    i10 = this.f8341t;
                }
                i12 += i10;
            }
            i12 += cVar.f28313g;
        }
        return i12;
    }

    @Override // qa.a
    public final void i(c cVar) {
        if (j()) {
            if ((this.f8339r & 4) > 0) {
                int i10 = cVar.f28311e;
                int i11 = this.f8341t;
                cVar.f28311e = i10 + i11;
                cVar.f28312f += i11;
                return;
            }
            return;
        }
        if ((this.f8338q & 4) > 0) {
            int i12 = cVar.f28311e;
            int i13 = this.f8340s;
            cVar.f28311e = i12 + i13;
            cVar.f28312f += i13;
        }
    }

    @Override // qa.a
    public final boolean j() {
        int i10 = this.f8330a;
        if (i10 == 0 || i10 == 1) {
            return true;
        }
        return false;
    }

    @Override // qa.a
    public final int k(View view) {
        return 0;
    }

    public final void l(Canvas canvas, boolean z10, boolean z11) {
        int i10;
        int i11;
        int bottom;
        int top;
        int paddingTop = getPaddingTop();
        int max = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f8344x.size();
        for (int i12 = 0; i12 < size; i12++) {
            c cVar = this.f8344x.get(i12);
            for (int i13 = 0; i13 < cVar.h; i13++) {
                int i14 = cVar.f28320o + i13;
                View o10 = o(i14);
                if (o10 != null && o10.getVisibility() != 8) {
                    a aVar = (a) o10.getLayoutParams();
                    if (p(i14, i13)) {
                        if (z11) {
                            top = o10.getBottom() + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                        } else {
                            top = (o10.getTop() - ((ViewGroup.MarginLayoutParams) aVar).topMargin) - this.f8340s;
                        }
                        m(canvas, cVar.f28307a, top, cVar.f28313g);
                    }
                    if (i13 == cVar.h - 1 && (this.f8338q & 4) > 0) {
                        if (z11) {
                            bottom = (o10.getTop() - ((ViewGroup.MarginLayoutParams) aVar).topMargin) - this.f8340s;
                        } else {
                            bottom = o10.getBottom() + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                        }
                        m(canvas, cVar.f28307a, bottom, cVar.f28313g);
                    }
                }
            }
            if (q(i12)) {
                if (z10) {
                    i11 = cVar.f28309c;
                } else {
                    i11 = cVar.f28307a - this.f8341t;
                }
                n(canvas, i11, paddingTop, max);
            }
            if (r(i12) && (this.f8339r & 4) > 0) {
                if (z10) {
                    i10 = cVar.f28307a - this.f8341t;
                } else {
                    i10 = cVar.f28309c;
                }
                n(canvas, i10, paddingTop, max);
            }
        }
    }

    public final void m(Canvas canvas, int i10, int i11, int i12) {
        Drawable drawable = this.f8336i;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i10, i11, i12 + i10, this.f8340s + i11);
        this.f8336i.draw(canvas);
    }

    public final void n(Canvas canvas, int i10, int i11, int i12) {
        Drawable drawable = this.f8337p;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i10, i11, this.f8341t + i10, i12 + i11);
        this.f8337p.draw(canvas);
    }

    public final View o(int i10) {
        if (i10 >= 0) {
            int[] iArr = this.u;
            if (i10 < iArr.length) {
                return getChildAt(iArr[i10]);
            }
            return null;
        }
        return null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z10;
        boolean z11;
        if (this.f8337p == null && this.f8336i == null) {
            return;
        }
        if (this.f8338q == 0 && this.f8339r == 0) {
            return;
        }
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        int d5 = e0.e.d(this);
        int i10 = this.f8330a;
        boolean z12 = false;
        boolean z13 = true;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        if (d5 == 1) {
                            z12 = true;
                        }
                        if (this.f8331b == 2) {
                            z12 = !z12;
                        }
                        l(canvas, z12, true);
                        return;
                    }
                    return;
                }
                if (d5 != 1) {
                    z13 = false;
                }
                if (this.f8331b == 2) {
                    z13 = !z13;
                }
                l(canvas, z13, false);
                return;
            }
            if (d5 != 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (this.f8331b == 2) {
                z12 = true;
            }
            b(canvas, z11, z12);
            return;
        }
        if (d5 == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f8331b == 2) {
            z12 = true;
        }
        b(canvas, z10, z12);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        int d5 = e0.e.d(this);
        int i14 = this.f8330a;
        boolean z12 = false;
        if (i14 != 0) {
            if (i14 != 1) {
                if (i14 != 2) {
                    if (i14 == 3) {
                        if (d5 == 1) {
                            z12 = true;
                        }
                        if (this.f8331b == 2) {
                            z12 = !z12;
                        }
                        t(i10, i11, i12, i13, z12, true);
                        return;
                    }
                    throw new IllegalStateException("Invalid flex direction is set: " + this.f8330a);
                }
                if (d5 == 1) {
                    z12 = true;
                }
                if (this.f8331b == 2) {
                    z12 = !z12;
                }
                t(i10, i11, i12, i13, z12, false);
                return;
            }
            if (d5 != 1) {
                z12 = true;
            }
            s(z12, i10, i11, i12, i13);
            return;
        }
        if (d5 == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        s(z11, i10, i11, i12, i13);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e0  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i10, int i11) {
        boolean z10;
        int i12;
        a.C0104a c0104a;
        if (this.f8342v == null) {
            this.f8342v = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.f8342v;
        com.google.android.flexbox.a aVar = this.f8343w;
        qa.a aVar2 = aVar.f8385a;
        int flexItemCount = aVar2.getFlexItemCount();
        if (sparseIntArray.size() == flexItemCount) {
            for (int i13 = 0; i13 < flexItemCount; i13++) {
                View e10 = aVar2.e(i13);
                if (e10 == null || ((qa.b) e10.getLayoutParams()).getOrder() == sparseIntArray.get(i13)) {
                }
            }
            z10 = false;
            if (z10) {
                SparseIntArray sparseIntArray2 = this.f8342v;
                int flexItemCount2 = aVar.f8385a.getFlexItemCount();
                this.u = com.google.android.flexbox.a.r(flexItemCount2, aVar.f(flexItemCount2), sparseIntArray2);
            }
            i12 = this.f8330a;
            c0104a = this.f8345y;
            if (i12 == 0 && i12 != 1) {
                if (i12 != 2 && i12 != 3) {
                    throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f8330a);
                }
                this.f8344x.clear();
                c0104a.f8390a = null;
                c0104a.f8391b = 0;
                this.f8343w.b(this.f8345y, i11, i10, a.e.API_PRIORITY_OTHER, 0, -1, null);
                this.f8344x = c0104a.f8390a;
                aVar.h(i10, i11, 0);
                aVar.g(i10, i11, getPaddingRight() + getPaddingLeft());
                aVar.u(0);
                u(this.f8330a, i10, i11, c0104a.f8391b);
                return;
            }
            this.f8344x.clear();
            c0104a.f8390a = null;
            c0104a.f8391b = 0;
            this.f8343w.b(this.f8345y, i10, i11, a.e.API_PRIORITY_OTHER, 0, -1, null);
            this.f8344x = c0104a.f8390a;
            aVar.h(i10, i11, 0);
            if (this.f8333d == 3) {
                for (c cVar : this.f8344x) {
                    int i14 = Integer.MIN_VALUE;
                    for (int i15 = 0; i15 < cVar.h; i15++) {
                        View o10 = o(cVar.f28320o + i15);
                        if (o10 != null && o10.getVisibility() != 8) {
                            a aVar3 = (a) o10.getLayoutParams();
                            if (this.f8331b != 2) {
                                i14 = Math.max(i14, o10.getMeasuredHeight() + Math.max(cVar.f28317l - o10.getBaseline(), ((ViewGroup.MarginLayoutParams) aVar3).topMargin) + ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin);
                            } else {
                                i14 = Math.max(i14, o10.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) aVar3).topMargin + Math.max(o10.getBaseline() + (cVar.f28317l - o10.getMeasuredHeight()), ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin));
                            }
                        }
                    }
                    cVar.f28313g = i14;
                }
            }
            aVar.g(i10, i11, getPaddingBottom() + getPaddingTop());
            aVar.u(0);
            u(this.f8330a, i10, i11, c0104a.f8391b);
        }
        z10 = true;
        if (z10) {
        }
        i12 = this.f8330a;
        c0104a = this.f8345y;
        if (i12 == 0) {
        }
        this.f8344x.clear();
        c0104a.f8390a = null;
        c0104a.f8391b = 0;
        this.f8343w.b(this.f8345y, i10, i11, a.e.API_PRIORITY_OTHER, 0, -1, null);
        this.f8344x = c0104a.f8390a;
        aVar.h(i10, i11, 0);
        if (this.f8333d == 3) {
        }
        aVar.g(i10, i11, getPaddingBottom() + getPaddingTop());
        aVar.u(0);
        u(this.f8330a, i10, i11, c0104a.f8391b);
    }

    public final boolean p(int i10, int i11) {
        boolean z10;
        int i12 = 1;
        while (true) {
            if (i12 <= i11) {
                View o10 = o(i10 - i12);
                if (o10 != null && o10.getVisibility() != 8) {
                    z10 = false;
                    break;
                }
                i12++;
            } else {
                z10 = true;
                break;
            }
        }
        if (z10) {
            if (j()) {
                if ((this.f8339r & 1) != 0) {
                    return true;
                }
                return false;
            }
            if ((this.f8338q & 1) != 0) {
                return true;
            }
            return false;
        }
        if (j()) {
            if ((this.f8339r & 2) != 0) {
                return true;
            }
            return false;
        }
        if ((this.f8338q & 2) != 0) {
            return true;
        }
        return false;
    }

    public final boolean q(int i10) {
        boolean z10;
        if (i10 < 0 || i10 >= this.f8344x.size()) {
            return false;
        }
        int i11 = 0;
        while (true) {
            if (i11 < i10) {
                c cVar = this.f8344x.get(i11);
                if (cVar.h - cVar.f28314i > 0) {
                    z10 = false;
                    break;
                }
                i11++;
            } else {
                z10 = true;
                break;
            }
        }
        if (z10) {
            if (j()) {
                if ((this.f8338q & 1) == 0) {
                    return false;
                }
                return true;
            }
            if ((this.f8339r & 1) == 0) {
                return false;
            }
            return true;
        }
        if (j()) {
            if ((this.f8338q & 2) == 0) {
                return false;
            }
            return true;
        }
        if ((this.f8339r & 2) == 0) {
            return false;
        }
        return true;
    }

    public final boolean r(int i10) {
        if (i10 < 0 || i10 >= this.f8344x.size()) {
            return false;
        }
        for (int i11 = i10 + 1; i11 < this.f8344x.size(); i11++) {
            c cVar = this.f8344x.get(i11);
            if (cVar.h - cVar.f28314i > 0) {
                return false;
            }
        }
        if (j()) {
            if ((this.f8338q & 4) == 0) {
                return false;
            }
            return true;
        }
        if ((this.f8339r & 4) == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(boolean z10, int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        int i14;
        int i15;
        int i16;
        int i17;
        char c10;
        float f13;
        int i18;
        char c11;
        int i19;
        a aVar;
        float f14;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i20 = i12 - i10;
        int paddingBottom = (i13 - i11) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.f8344x.size();
        int i21 = 0;
        while (i21 < size) {
            c cVar = this.f8344x.get(i21);
            if (q(i21)) {
                int i22 = this.f8340s;
                paddingBottom -= i22;
                paddingTop += i22;
            }
            int i23 = this.f8332c;
            char c12 = 4;
            int i24 = 1;
            if (i23 != 0) {
                if (i23 != 1) {
                    if (i23 != 2) {
                        if (i23 != 3) {
                            if (i23 != 4) {
                                if (i23 == 5) {
                                    if (cVar.h - cVar.f28314i != 0) {
                                        f12 = (i20 - cVar.f28311e) / (r7 + 1);
                                    } else {
                                        f12 = 0.0f;
                                    }
                                    f10 = paddingLeft + f12;
                                    f11 = (i20 - paddingRight) - f12;
                                } else {
                                    throw new IllegalStateException("Invalid justifyContent is set: " + this.f8332c);
                                }
                            } else {
                                int i25 = cVar.h - cVar.f28314i;
                                if (i25 != 0) {
                                    f12 = (i20 - cVar.f28311e) / i25;
                                } else {
                                    f12 = 0.0f;
                                }
                                float f15 = f12 / 2.0f;
                                f10 = paddingLeft + f15;
                                f11 = (i20 - paddingRight) - f15;
                            }
                        } else {
                            f10 = paddingLeft;
                            int i26 = cVar.h - cVar.f28314i;
                            if (i26 != 1) {
                                f14 = i26 - 1;
                            } else {
                                f14 = 1.0f;
                            }
                            f12 = (i20 - cVar.f28311e) / f14;
                            f11 = i20 - paddingRight;
                        }
                        float max = Math.max(f12, 0.0f);
                        i14 = 0;
                        while (i14 < cVar.h) {
                            int i27 = cVar.f28320o + i14;
                            View o10 = o(i27);
                            if (o10 != null) {
                                if (o10.getVisibility() == 8) {
                                    i15 = paddingLeft;
                                    i16 = i24;
                                    i17 = i14;
                                    c10 = 4;
                                } else {
                                    a aVar2 = (a) o10.getLayoutParams();
                                    float f16 = f10 + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin;
                                    float f17 = f11 - ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                                    if (p(i27, i14)) {
                                        int i28 = this.f8341t;
                                        float f18 = i28;
                                        f16 += f18;
                                        i18 = i28;
                                        f13 = f17 - f18;
                                    } else {
                                        f13 = f17;
                                        i18 = 0;
                                    }
                                    if (i14 == cVar.h - i24) {
                                        c11 = 4;
                                        if ((this.f8339r & 4) > 0) {
                                            i19 = this.f8341t;
                                            if (this.f8331b != 2) {
                                                if (z10) {
                                                    i16 = i24;
                                                    i17 = i14;
                                                    i15 = paddingLeft;
                                                    aVar = aVar2;
                                                    c10 = c11;
                                                    this.f8343w.o(o10, cVar, Math.round(f13) - o10.getMeasuredWidth(), paddingBottom - o10.getMeasuredHeight(), Math.round(f13), paddingBottom);
                                                } else {
                                                    i15 = paddingLeft;
                                                    i16 = i24;
                                                    i17 = i14;
                                                    aVar = aVar2;
                                                    c10 = c11;
                                                    this.f8343w.o(o10, cVar, Math.round(f16), paddingBottom - o10.getMeasuredHeight(), o10.getMeasuredWidth() + Math.round(f16), paddingBottom);
                                                }
                                            } else {
                                                i15 = paddingLeft;
                                                i16 = i24;
                                                i17 = i14;
                                                aVar = aVar2;
                                                c10 = c11;
                                                if (z10) {
                                                    this.f8343w.o(o10, cVar, Math.round(f13) - o10.getMeasuredWidth(), paddingTop, Math.round(f13), o10.getMeasuredHeight() + paddingTop);
                                                } else {
                                                    this.f8343w.o(o10, cVar, Math.round(f16), paddingTop, o10.getMeasuredWidth() + Math.round(f16), o10.getMeasuredHeight() + paddingTop);
                                                }
                                            }
                                            f10 = f16 + o10.getMeasuredWidth() + max + ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                                            float measuredWidth = f13 - ((o10.getMeasuredWidth() + max) + ((ViewGroup.MarginLayoutParams) aVar).leftMargin);
                                            if (!z10) {
                                                cVar.a(o10, i19, 0, i18, 0);
                                            } else {
                                                cVar.a(o10, i18, 0, i19, 0);
                                            }
                                            f11 = measuredWidth;
                                        }
                                    } else {
                                        c11 = 4;
                                    }
                                    i19 = 0;
                                    if (this.f8331b != 2) {
                                    }
                                    f10 = f16 + o10.getMeasuredWidth() + max + ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                                    float measuredWidth2 = f13 - ((o10.getMeasuredWidth() + max) + ((ViewGroup.MarginLayoutParams) aVar).leftMargin);
                                    if (!z10) {
                                    }
                                    f11 = measuredWidth2;
                                }
                            } else {
                                i15 = paddingLeft;
                                i16 = i24;
                                i17 = i14;
                                c10 = c12;
                            }
                            i14 = i17 + 1;
                            paddingLeft = i15;
                            i24 = i16;
                            c12 = c10;
                        }
                        int i29 = paddingLeft;
                        int i30 = cVar.f28313g;
                        paddingTop += i30;
                        paddingBottom -= i30;
                        i21++;
                        paddingLeft = i29;
                    } else {
                        int i31 = cVar.f28311e;
                        f10 = paddingLeft + ((i20 - i31) / 2.0f);
                        f11 = (i20 - paddingRight) - ((i20 - i31) / 2.0f);
                    }
                } else {
                    int i32 = cVar.f28311e;
                    f11 = i32 - paddingLeft;
                    f10 = (i20 - i32) + paddingRight;
                }
            } else {
                f10 = paddingLeft;
                f11 = i20 - paddingRight;
            }
            f12 = 0.0f;
            float max2 = Math.max(f12, 0.0f);
            i14 = 0;
            while (i14 < cVar.h) {
            }
            int i292 = paddingLeft;
            int i302 = cVar.f28313g;
            paddingTop += i302;
            paddingBottom -= i302;
            i21++;
            paddingLeft = i292;
        }
    }

    public void setAlignContent(int i10) {
        if (this.f8334e != i10) {
            this.f8334e = i10;
            requestLayout();
        }
    }

    public void setAlignItems(int i10) {
        if (this.f8333d != i10) {
            this.f8333d = i10;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.f8336i) {
            return;
        }
        this.f8336i = drawable;
        if (drawable != null) {
            this.f8340s = drawable.getIntrinsicHeight();
        } else {
            this.f8340s = 0;
        }
        if (this.f8336i == null && this.f8337p == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.f8337p) {
            return;
        }
        this.f8337p = drawable;
        if (drawable != null) {
            this.f8341t = drawable.getIntrinsicWidth();
        } else {
            this.f8341t = 0;
        }
        if (this.f8336i == null && this.f8337p == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setFlexDirection(int i10) {
        if (this.f8330a != i10) {
            this.f8330a = i10;
            requestLayout();
        }
    }

    @Override // qa.a
    public void setFlexLines(List<c> list) {
        this.f8344x = list;
    }

    public void setFlexWrap(int i10) {
        if (this.f8331b != i10) {
            this.f8331b = i10;
            requestLayout();
        }
    }

    public void setJustifyContent(int i10) {
        if (this.f8332c != i10) {
            this.f8332c = i10;
            requestLayout();
        }
    }

    public void setMaxLine(int i10) {
        if (this.f8335f != i10) {
            this.f8335f = i10;
            requestLayout();
        }
    }

    public void setShowDivider(int i10) {
        setShowDividerVertical(i10);
        setShowDividerHorizontal(i10);
    }

    public void setShowDividerHorizontal(int i10) {
        if (i10 != this.f8338q) {
            this.f8338q = i10;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i10) {
        if (i10 != this.f8339r) {
            this.f8339r = i10;
            requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        float f10;
        int i14;
        float f11;
        float f12;
        int i15;
        int i16;
        boolean z12;
        char c10;
        float f13;
        float f14;
        int i17;
        char c11;
        int i18;
        a aVar;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i19 = i13 - i11;
        int i20 = (i12 - i10) - paddingRight;
        int size = this.f8344x.size();
        for (int i21 = 0; i21 < size; i21++) {
            c cVar = this.f8344x.get(i21);
            if (q(i21)) {
                int i22 = this.f8341t;
                paddingLeft += i22;
                i20 -= i22;
            }
            int i23 = this.f8332c;
            char c12 = 4;
            boolean z13 = true;
            if (i23 != 0) {
                if (i23 != 1) {
                    if (i23 != 2) {
                        if (i23 != 3) {
                            if (i23 != 4) {
                                if (i23 == 5) {
                                    if (cVar.h - cVar.f28314i != 0) {
                                        f12 = (i19 - cVar.f28311e) / (r10 + 1);
                                    } else {
                                        f12 = 0.0f;
                                    }
                                    f10 = paddingTop + f12;
                                    f11 = (i19 - paddingBottom) - f12;
                                } else {
                                    throw new IllegalStateException("Invalid justifyContent is set: " + this.f8332c);
                                }
                            } else {
                                int i24 = cVar.h - cVar.f28314i;
                                if (i24 != 0) {
                                    f12 = (i19 - cVar.f28311e) / i24;
                                } else {
                                    f12 = 0.0f;
                                }
                                float f15 = f12 / 2.0f;
                                f10 = paddingTop + f15;
                                f11 = (i19 - paddingBottom) - f15;
                            }
                        } else {
                            f10 = paddingTop;
                            int i25 = cVar.h - cVar.f28314i;
                            f12 = (i19 - cVar.f28311e) / (i25 != 1 ? i25 - 1 : 1.0f);
                            f11 = i19 - paddingBottom;
                        }
                        float max = Math.max(f12, 0.0f);
                        i15 = 0;
                        while (i15 < cVar.h) {
                            int i26 = cVar.f28320o + i15;
                            View o10 = o(i26);
                            if (o10 != null) {
                                if (o10.getVisibility() == 8) {
                                    i16 = i15;
                                    z12 = true;
                                    c10 = 4;
                                } else {
                                    a aVar2 = (a) o10.getLayoutParams();
                                    float f16 = f10 + ((ViewGroup.MarginLayoutParams) aVar2).topMargin;
                                    float f17 = f11 - ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                                    if (p(i26, i15)) {
                                        int i27 = this.f8340s;
                                        float f18 = i27;
                                        f13 = f16 + f18;
                                        i17 = i27;
                                        f14 = f17 - f18;
                                    } else {
                                        f13 = f16;
                                        f14 = f17;
                                        i17 = 0;
                                    }
                                    if (i15 == cVar.h - 1) {
                                        c11 = 4;
                                        if ((this.f8338q & 4) > 0) {
                                            i18 = this.f8340s;
                                            if (!z10) {
                                                if (z11) {
                                                    i16 = i15;
                                                    z12 = true;
                                                    aVar = aVar2;
                                                    c10 = c11;
                                                    this.f8343w.p(o10, cVar, true, i20 - o10.getMeasuredWidth(), Math.round(f14) - o10.getMeasuredHeight(), i20, Math.round(f14));
                                                } else {
                                                    i16 = i15;
                                                    z12 = true;
                                                    aVar = aVar2;
                                                    c10 = c11;
                                                    this.f8343w.p(o10, cVar, true, i20 - o10.getMeasuredWidth(), Math.round(f13), i20, o10.getMeasuredHeight() + Math.round(f13));
                                                }
                                            } else {
                                                i16 = i15;
                                                z12 = true;
                                                aVar = aVar2;
                                                c10 = c11;
                                                if (z11) {
                                                    this.f8343w.p(o10, cVar, false, paddingLeft, Math.round(f14) - o10.getMeasuredHeight(), o10.getMeasuredWidth() + paddingLeft, Math.round(f14));
                                                } else {
                                                    this.f8343w.p(o10, cVar, false, paddingLeft, Math.round(f13), o10.getMeasuredWidth() + paddingLeft, o10.getMeasuredHeight() + Math.round(f13));
                                                }
                                            }
                                            a aVar3 = aVar;
                                            float measuredHeight = o10.getMeasuredHeight() + max + ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin + f13;
                                            float measuredHeight2 = f14 - ((o10.getMeasuredHeight() + max) + ((ViewGroup.MarginLayoutParams) aVar3).topMargin);
                                            if (!z11) {
                                                cVar.a(o10, 0, i18, 0, i17);
                                            } else {
                                                cVar.a(o10, 0, i17, 0, i18);
                                            }
                                            f10 = measuredHeight;
                                            f11 = measuredHeight2;
                                        }
                                    } else {
                                        c11 = 4;
                                    }
                                    i18 = 0;
                                    if (!z10) {
                                    }
                                    a aVar32 = aVar;
                                    float measuredHeight3 = o10.getMeasuredHeight() + max + ((ViewGroup.MarginLayoutParams) aVar32).bottomMargin + f13;
                                    float measuredHeight22 = f14 - ((o10.getMeasuredHeight() + max) + ((ViewGroup.MarginLayoutParams) aVar32).topMargin);
                                    if (!z11) {
                                    }
                                    f10 = measuredHeight3;
                                    f11 = measuredHeight22;
                                }
                            } else {
                                i16 = i15;
                                z12 = z13;
                                c10 = c12;
                            }
                            i15 = i16 + 1;
                            z13 = z12;
                            c12 = c10;
                        }
                        int i28 = cVar.f28313g;
                        paddingLeft += i28;
                        i20 -= i28;
                    } else {
                        int i29 = cVar.f28311e;
                        f11 = (i19 - paddingBottom) - ((i19 - i29) / 2.0f);
                        f10 = paddingTop + ((i19 - i29) / 2.0f);
                        f12 = 0.0f;
                        float max2 = Math.max(f12, 0.0f);
                        i15 = 0;
                        while (i15 < cVar.h) {
                        }
                        int i282 = cVar.f28313g;
                        paddingLeft += i282;
                        i20 -= i282;
                    }
                } else {
                    int i30 = cVar.f28311e;
                    f10 = (i19 - i30) + paddingBottom;
                    i14 = i30 - paddingTop;
                }
            } else {
                f10 = paddingTop;
                i14 = i19 - paddingBottom;
            }
            f11 = i14;
            f12 = 0.0f;
            float max22 = Math.max(f12, 0.0f);
            i15 = 0;
            while (i15 < cVar.h) {
            }
            int i2822 = cVar.f28313g;
            paddingLeft += i2822;
            i20 -= i2822;
        }
    }

    public final void u(int i10, int i11, int i12, int i13) {
        int paddingBottom;
        int largestMainSize;
        int resolveSizeAndState;
        int resolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (i10 != 0 && i10 != 1) {
            if (i10 != 2 && i10 != 3) {
                throw new IllegalArgumentException(x.f("Invalid flex direction: ", i10));
            }
            paddingBottom = getLargestMainSize();
            largestMainSize = getPaddingRight() + getPaddingLeft() + getSumOfCrossSize();
        } else {
            paddingBottom = getPaddingBottom() + getPaddingTop() + getSumOfCrossSize();
            largestMainSize = getLargestMainSize();
        }
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode == 1073741824) {
                    if (size < largestMainSize) {
                        i13 = View.combineMeasuredStates(i13, 16777216);
                    }
                    resolveSizeAndState = View.resolveSizeAndState(size, i11, i13);
                } else {
                    throw new IllegalStateException(x.f("Unknown width mode is set: ", mode));
                }
            } else {
                resolveSizeAndState = View.resolveSizeAndState(largestMainSize, i11, i13);
            }
        } else {
            if (size < largestMainSize) {
                i13 = View.combineMeasuredStates(i13, 16777216);
            } else {
                size = largestMainSize;
            }
            resolveSizeAndState = View.resolveSizeAndState(size, i11, i13);
        }
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 != 0) {
                if (mode2 == 1073741824) {
                    if (size2 < paddingBottom) {
                        i13 = View.combineMeasuredStates(i13, 256);
                    }
                    resolveSizeAndState2 = View.resolveSizeAndState(size2, i12, i13);
                } else {
                    throw new IllegalStateException(x.f("Unknown height mode is set: ", mode2));
                }
            } else {
                resolveSizeAndState2 = View.resolveSizeAndState(paddingBottom, i12, i13);
            }
        } else {
            if (size2 < paddingBottom) {
                i13 = View.combineMeasuredStates(i13, 256);
            } else {
                size2 = paddingBottom;
            }
            resolveSizeAndState2 = View.resolveSizeAndState(size2, i12, i13);
        }
        setMeasuredDimension(resolveSizeAndState, resolveSizeAndState2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof a) {
            return new a((a) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new a((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new a(layoutParams);
    }

    /* loaded from: classes.dex */
    public static class a extends ViewGroup.MarginLayoutParams implements qa.b {
        public static final Parcelable.Creator<a> CREATOR = new C0103a();

        /* renamed from: a, reason: collision with root package name */
        public final int f8346a;

        /* renamed from: b, reason: collision with root package name */
        public final float f8347b;

        /* renamed from: c, reason: collision with root package name */
        public final float f8348c;

        /* renamed from: d, reason: collision with root package name */
        public final int f8349d;

        /* renamed from: e, reason: collision with root package name */
        public final float f8350e;

        /* renamed from: f, reason: collision with root package name */
        public int f8351f;

        /* renamed from: i, reason: collision with root package name */
        public int f8352i;

        /* renamed from: p, reason: collision with root package name */
        public final int f8353p;

        /* renamed from: q, reason: collision with root package name */
        public final int f8354q;

        /* renamed from: r, reason: collision with root package name */
        public final boolean f8355r;

        /* renamed from: com.google.android.flexbox.FlexboxLayout$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0103a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            public final a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final a[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8346a = 1;
            this.f8347b = 0.0f;
            this.f8348c = 1.0f;
            this.f8349d = -1;
            this.f8350e = -1.0f;
            this.f8351f = -1;
            this.f8352i = -1;
            this.f8353p = 16777215;
            this.f8354q = 16777215;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.f13772f);
            this.f8346a = obtainStyledAttributes.getInt(8, 1);
            this.f8347b = obtainStyledAttributes.getFloat(2, 0.0f);
            this.f8348c = obtainStyledAttributes.getFloat(3, 1.0f);
            this.f8349d = obtainStyledAttributes.getInt(0, -1);
            this.f8350e = obtainStyledAttributes.getFraction(1, 1, 1, -1.0f);
            this.f8351f = obtainStyledAttributes.getDimensionPixelSize(7, -1);
            this.f8352i = obtainStyledAttributes.getDimensionPixelSize(6, -1);
            this.f8353p = obtainStyledAttributes.getDimensionPixelSize(5, 16777215);
            this.f8354q = obtainStyledAttributes.getDimensionPixelSize(4, 16777215);
            this.f8355r = obtainStyledAttributes.getBoolean(9, false);
            obtainStyledAttributes.recycle();
        }

        @Override // qa.b
        public final int E() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // qa.b
        public final void F(int i10) {
            this.f8352i = i10;
        }

        @Override // qa.b
        public final float G() {
            return this.f8347b;
        }

        @Override // qa.b
        public final float L() {
            return this.f8350e;
        }

        @Override // qa.b
        public final int P() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // qa.b
        public final int R() {
            return this.f8352i;
        }

        @Override // qa.b
        public final boolean S() {
            return this.f8355r;
        }

        @Override // qa.b
        public final int U() {
            return this.f8354q;
        }

        @Override // qa.b
        public final int W() {
            return this.f8353p;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // qa.b
        public final int getOrder() {
            return this.f8346a;
        }

        @Override // qa.b
        public final int l() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // qa.b
        public final int p() {
            return this.f8349d;
        }

        @Override // qa.b
        public final float q() {
            return this.f8348c;
        }

        @Override // qa.b
        public final int t() {
            return this.f8351f;
        }

        @Override // qa.b
        public final int v() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f8346a);
            parcel.writeFloat(this.f8347b);
            parcel.writeFloat(this.f8348c);
            parcel.writeInt(this.f8349d);
            parcel.writeFloat(this.f8350e);
            parcel.writeInt(this.f8351f);
            parcel.writeInt(this.f8352i);
            parcel.writeInt(this.f8353p);
            parcel.writeInt(this.f8354q);
            parcel.writeByte(this.f8355r ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // qa.b
        public final void x(int i10) {
            this.f8351f = i10;
        }

        @Override // qa.b
        public final int y() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // qa.b
        public final int z() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        public a(a aVar) {
            super((ViewGroup.MarginLayoutParams) aVar);
            this.f8346a = 1;
            this.f8347b = 0.0f;
            this.f8348c = 1.0f;
            this.f8349d = -1;
            this.f8350e = -1.0f;
            this.f8351f = -1;
            this.f8352i = -1;
            this.f8353p = 16777215;
            this.f8354q = 16777215;
            this.f8346a = aVar.f8346a;
            this.f8347b = aVar.f8347b;
            this.f8348c = aVar.f8348c;
            this.f8349d = aVar.f8349d;
            this.f8350e = aVar.f8350e;
            this.f8351f = aVar.f8351f;
            this.f8352i = aVar.f8352i;
            this.f8353p = aVar.f8353p;
            this.f8354q = aVar.f8354q;
            this.f8355r = aVar.f8355r;
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f8346a = 1;
            this.f8347b = 0.0f;
            this.f8348c = 1.0f;
            this.f8349d = -1;
            this.f8350e = -1.0f;
            this.f8351f = -1;
            this.f8352i = -1;
            this.f8353p = 16777215;
            this.f8354q = 16777215;
        }

        public a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f8346a = 1;
            this.f8347b = 0.0f;
            this.f8348c = 1.0f;
            this.f8349d = -1;
            this.f8350e = -1.0f;
            this.f8351f = -1;
            this.f8352i = -1;
            this.f8353p = 16777215;
            this.f8354q = 16777215;
        }

        public a(Parcel parcel) {
            super(0, 0);
            this.f8346a = 1;
            this.f8347b = 0.0f;
            this.f8348c = 1.0f;
            this.f8349d = -1;
            this.f8350e = -1.0f;
            this.f8351f = -1;
            this.f8352i = -1;
            this.f8353p = 16777215;
            this.f8354q = 16777215;
            this.f8346a = parcel.readInt();
            this.f8347b = parcel.readFloat();
            this.f8348c = parcel.readFloat();
            this.f8349d = parcel.readInt();
            this.f8350e = parcel.readFloat();
            this.f8351f = parcel.readInt();
            this.f8352i = parcel.readInt();
            this.f8353p = parcel.readInt();
            this.f8354q = parcel.readInt();
            this.f8355r = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    @Override // qa.a
    public final void h(View view, int i10) {
    }
}
