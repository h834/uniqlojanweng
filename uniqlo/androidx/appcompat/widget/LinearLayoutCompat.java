package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;
import v0.e0;

/* loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    public boolean f2379a;

    /* renamed from: b, reason: collision with root package name */
    public int f2380b;

    /* renamed from: c, reason: collision with root package name */
    public int f2381c;

    /* renamed from: d, reason: collision with root package name */
    public int f2382d;

    /* renamed from: e, reason: collision with root package name */
    public int f2383e;

    /* renamed from: f, reason: collision with root package name */
    public int f2384f;

    /* renamed from: i, reason: collision with root package name */
    public float f2385i;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2386p;

    /* renamed from: q, reason: collision with root package name */
    public int[] f2387q;

    /* renamed from: r, reason: collision with root package name */
    public int[] f2388r;

    /* renamed from: s, reason: collision with root package name */
    public Drawable f2389s;

    /* renamed from: t, reason: collision with root package name */
    public int f2390t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public int f2391v;

    /* renamed from: w, reason: collision with root package name */
    public int f2392w;

    /* loaded from: classes.dex */
    public static class a extends LinearLayout.LayoutParams {
        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(int i10, int i11) {
            super(i10, i11);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public LinearLayoutCompat(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public final void d(Canvas canvas, int i10) {
        this.f2389s.setBounds(getPaddingLeft() + this.f2392w, i10, (getWidth() - getPaddingRight()) - this.f2392w, this.u + i10);
        this.f2389s.draw(canvas);
    }

    public final void e(Canvas canvas, int i10) {
        this.f2389s.setBounds(i10, getPaddingTop() + this.f2392w, this.f2390t + i10, (getHeight() - getPaddingBottom()) - this.f2392w);
        this.f2389s.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        int i10 = this.f2382d;
        if (i10 == 0) {
            return new a(-2, -2);
        }
        if (i10 == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i10;
        if (this.f2380b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i11 = this.f2380b;
        if (childCount > i11) {
            View childAt = getChildAt(i11);
            int baseline = childAt.getBaseline();
            if (baseline == -1) {
                if (this.f2380b == 0) {
                    return -1;
                }
                throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
            }
            int i12 = this.f2381c;
            if (this.f2382d == 1 && (i10 = this.f2383e & 112) != 48) {
                if (i10 != 16) {
                    if (i10 == 80) {
                        i12 = ((getBottom() - getTop()) - getPaddingBottom()) - this.f2384f;
                    }
                } else {
                    i12 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f2384f) / 2;
                }
            }
            return i12 + ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
        }
        throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
    }

    public int getBaselineAlignedChildIndex() {
        return this.f2380b;
    }

    public Drawable getDividerDrawable() {
        return this.f2389s;
    }

    public int getDividerPadding() {
        return this.f2392w;
    }

    public int getDividerWidth() {
        return this.f2390t;
    }

    public int getGravity() {
        return this.f2383e;
    }

    public int getOrientation() {
        return this.f2382d;
    }

    public int getShowDividers() {
        return this.f2391v;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f2385i;
    }

    @Override // android.view.ViewGroup
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public final boolean i(int i10) {
        if (i10 == 0) {
            if ((this.f2391v & 1) == 0) {
                return false;
            }
            return true;
        }
        if (i10 == getChildCount()) {
            if ((this.f2391v & 4) == 0) {
                return false;
            }
            return true;
        }
        if ((this.f2391v & 2) == 0) {
            return false;
        }
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            if (getChildAt(i11).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i10;
        int left2;
        int bottom;
        if (this.f2389s == null) {
            return;
        }
        int i11 = 0;
        if (this.f2382d == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i11 < virtualChildCount) {
                View childAt = getChildAt(i11);
                if (childAt != null && childAt.getVisibility() != 8 && i(i11)) {
                    d(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin) - this.u);
                }
                i11++;
            }
            if (i(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                if (childAt2 == null) {
                    bottom = (getHeight() - getPaddingBottom()) - this.u;
                } else {
                    bottom = childAt2.getBottom() + ((LinearLayout.LayoutParams) ((a) childAt2.getLayoutParams())).bottomMargin;
                }
                d(canvas, bottom);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean a10 = g1.a(this);
        while (i11 < virtualChildCount2) {
            View childAt3 = getChildAt(i11);
            if (childAt3 != null && childAt3.getVisibility() != 8 && i(i11)) {
                a aVar = (a) childAt3.getLayoutParams();
                if (a10) {
                    left2 = childAt3.getRight() + ((LinearLayout.LayoutParams) aVar).rightMargin;
                } else {
                    left2 = (childAt3.getLeft() - ((LinearLayout.LayoutParams) aVar).leftMargin) - this.f2390t;
                }
                e(canvas, left2);
            }
            i11++;
        }
        if (i(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 == null) {
                if (a10) {
                    right = getPaddingLeft();
                } else {
                    left = getWidth() - getPaddingRight();
                    i10 = this.f2390t;
                    right = left - i10;
                }
            } else {
                a aVar2 = (a) childAt4.getLayoutParams();
                if (a10) {
                    left = childAt4.getLeft() - ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    i10 = this.f2390t;
                    right = left - i10;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                }
            }
            e(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0199  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int paddingLeft;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int paddingTop;
        int i23;
        int i24;
        int i25;
        int i26 = 8;
        int i27 = 5;
        if (this.f2382d == 1) {
            int paddingLeft2 = getPaddingLeft();
            int i28 = i12 - i10;
            int paddingRight = i28 - getPaddingRight();
            int paddingRight2 = (i28 - paddingLeft2) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i29 = this.f2383e;
            int i30 = i29 & 112;
            int i31 = 8388615 & i29;
            if (i30 != 16) {
                if (i30 != 80) {
                    paddingTop = getPaddingTop();
                } else {
                    paddingTop = ((getPaddingTop() + i13) - i11) - this.f2384f;
                }
            } else {
                paddingTop = getPaddingTop() + (((i13 - i11) - this.f2384f) / 2);
            }
            int i32 = 0;
            while (i32 < virtualChildCount) {
                View childAt = getChildAt(i32);
                if (childAt == null) {
                    paddingTop += 0;
                } else if (childAt.getVisibility() != i26) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    a aVar = (a) childAt.getLayoutParams();
                    int i33 = ((LinearLayout.LayoutParams) aVar).gravity;
                    if (i33 < 0) {
                        i33 = i31;
                    }
                    WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
                    int absoluteGravity = Gravity.getAbsoluteGravity(i33, e0.e.d(this)) & 7;
                    if (absoluteGravity != 1) {
                        if (absoluteGravity != i27) {
                            i25 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft2;
                            if (i(i32)) {
                                paddingTop += this.u;
                            }
                            int i34 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                            int i35 = i34 + 0;
                            childAt.layout(i25, i35, measuredWidth + i25, measuredHeight + i35);
                            i32 += 0;
                            paddingTop = measuredHeight + ((LinearLayout.LayoutParams) aVar).bottomMargin + 0 + i34;
                        } else {
                            i23 = paddingRight - measuredWidth;
                            i24 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                        }
                    } else {
                        i23 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft2 + ((LinearLayout.LayoutParams) aVar).leftMargin;
                        i24 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                    }
                    i25 = i23 - i24;
                    if (i(i32)) {
                    }
                    int i342 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                    int i352 = i342 + 0;
                    childAt.layout(i25, i352, measuredWidth + i25, measuredHeight + i352);
                    i32 += 0;
                    paddingTop = measuredHeight + ((LinearLayout.LayoutParams) aVar).bottomMargin + 0 + i342;
                }
                i32++;
                i26 = 8;
                i27 = 5;
            }
            return;
        }
        boolean a10 = g1.a(this);
        int paddingTop2 = getPaddingTop();
        int i36 = i13 - i11;
        int paddingBottom = i36 - getPaddingBottom();
        int paddingBottom2 = (i36 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i37 = this.f2383e;
        int i38 = 8388615 & i37;
        int i39 = i37 & 112;
        boolean z11 = this.f2379a;
        int[] iArr = this.f2387q;
        int[] iArr2 = this.f2388r;
        WeakHashMap<View, v0.p0> weakHashMap2 = v0.e0.f32846a;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i38, e0.e.d(this));
        if (absoluteGravity2 != 1) {
            if (absoluteGravity2 != 5) {
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = ((getPaddingLeft() + i12) - i10) - this.f2384f;
            }
        } else {
            paddingLeft = getPaddingLeft() + (((i12 - i10) - this.f2384f) / 2);
        }
        if (a10) {
            i15 = virtualChildCount2 - 1;
            i14 = -1;
        } else {
            i14 = 1;
            i15 = 0;
        }
        int i40 = paddingLeft;
        int i41 = 0;
        while (i41 < virtualChildCount2) {
            int i42 = (i14 * i41) + i15;
            View childAt2 = getChildAt(i42);
            if (childAt2 == null) {
                i40 += 0;
            } else if (childAt2.getVisibility() != 8) {
                int measuredWidth2 = childAt2.getMeasuredWidth();
                int measuredHeight2 = childAt2.getMeasuredHeight();
                a aVar2 = (a) childAt2.getLayoutParams();
                if (z11) {
                    i16 = i15;
                    i17 = virtualChildCount2;
                    if (((LinearLayout.LayoutParams) aVar2).height != -1) {
                        i18 = childAt2.getBaseline();
                        i19 = ((LinearLayout.LayoutParams) aVar2).gravity;
                        if (i19 < 0) {
                            i19 = i39;
                        }
                        i20 = i19 & 112;
                        i21 = i39;
                        if (i20 == 16) {
                            if (i20 != 48) {
                                if (i20 != 80) {
                                    i22 = paddingTop2;
                                } else {
                                    i22 = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) aVar2).bottomMargin;
                                    if (i18 != -1) {
                                        i22 -= iArr2[2] - (childAt2.getMeasuredHeight() - i18);
                                    }
                                }
                            } else {
                                i22 = ((LinearLayout.LayoutParams) aVar2).topMargin + paddingTop2;
                                if (i18 != -1) {
                                    i22 = (iArr[1] - i18) + i22;
                                }
                            }
                        } else {
                            i22 = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop2) + ((LinearLayout.LayoutParams) aVar2).topMargin) - ((LinearLayout.LayoutParams) aVar2).bottomMargin;
                        }
                        if (i(i42)) {
                            i40 += this.f2390t;
                        }
                        int i43 = i40 + ((LinearLayout.LayoutParams) aVar2).leftMargin;
                        int i44 = i43 + 0;
                        childAt2.layout(i44, i22, measuredWidth2 + i44, measuredHeight2 + i22);
                        i40 = measuredWidth2 + ((LinearLayout.LayoutParams) aVar2).rightMargin + 0 + i43;
                        i41 += 0;
                        i41++;
                        i15 = i16;
                        virtualChildCount2 = i17;
                        i39 = i21;
                    }
                } else {
                    i16 = i15;
                    i17 = virtualChildCount2;
                }
                i18 = -1;
                i19 = ((LinearLayout.LayoutParams) aVar2).gravity;
                if (i19 < 0) {
                }
                i20 = i19 & 112;
                i21 = i39;
                if (i20 == 16) {
                }
                if (i(i42)) {
                }
                int i432 = i40 + ((LinearLayout.LayoutParams) aVar2).leftMargin;
                int i442 = i432 + 0;
                childAt2.layout(i442, i22, measuredWidth2 + i442, measuredHeight2 + i22);
                i40 = measuredWidth2 + ((LinearLayout.LayoutParams) aVar2).rightMargin + 0 + i432;
                i41 += 0;
                i41++;
                i15 = i16;
                virtualChildCount2 = i17;
                i39 = i21;
            }
            i16 = i15;
            i17 = virtualChildCount2;
            i21 = i39;
            i41++;
            i15 = i16;
            virtualChildCount2 = i17;
            i39 = i21;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x08a4  */
    /* JADX WARN: Removed duplicated region for block: B:357:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:361:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x06e7  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i10, int i11) {
        boolean z10;
        char c10;
        int i12;
        int max;
        float f10;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        char c11;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        float f11;
        int i24;
        boolean z11;
        int i25;
        boolean z12;
        int baseline;
        int i26;
        int i27;
        int i28;
        int i29;
        float f12;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        boolean z13;
        boolean z14;
        a aVar;
        boolean z15;
        int i36;
        boolean z16;
        int i37;
        int i38;
        boolean z17;
        int i39;
        int max2;
        int baseline2;
        int i40;
        int i41;
        int i42;
        int i43;
        boolean z18;
        boolean z19;
        int i44;
        int i45;
        int i46;
        int i47;
        int i48;
        int i49;
        int i50;
        boolean z20;
        a aVar2;
        boolean z21;
        int i51;
        boolean z22;
        int combineMeasuredStates;
        boolean z23;
        int i52 = -2;
        int i53 = Integer.MIN_VALUE;
        int i54 = 8;
        int i55 = 1073741824;
        float f13 = 0.0f;
        int i56 = 0;
        boolean z24 = true;
        if (this.f2382d == 1) {
            this.f2384f = 0;
            int virtualChildCount = getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int i57 = this.f2380b;
            boolean z25 = this.f2386p;
            boolean z26 = true;
            int i58 = 0;
            int i59 = 0;
            int i60 = 0;
            int i61 = 0;
            int i62 = 0;
            int i63 = 0;
            boolean z27 = false;
            boolean z28 = false;
            float f14 = 0.0f;
            while (i58 < virtualChildCount) {
                View childAt = getChildAt(i58);
                if (childAt == null) {
                    this.f2384f += i56;
                } else if (childAt.getVisibility() == i54) {
                    i58 += 0;
                } else {
                    if (i(i58)) {
                        this.f2384f += this.u;
                    }
                    a aVar3 = (a) childAt.getLayoutParams();
                    float f15 = ((LinearLayout.LayoutParams) aVar3).weight;
                    f14 += f15;
                    if (mode2 == i55 && ((LinearLayout.LayoutParams) aVar3).height == 0 && f15 > f13) {
                        int i64 = this.f2384f;
                        this.f2384f = Math.max(i64, ((LinearLayout.LayoutParams) aVar3).topMargin + i64 + ((LinearLayout.LayoutParams) aVar3).bottomMargin);
                        i47 = i57;
                        i48 = mode2;
                        i49 = mode;
                        i50 = virtualChildCount;
                        aVar2 = aVar3;
                        z21 = true;
                        z20 = true;
                    } else {
                        if (((LinearLayout.LayoutParams) aVar3).height == 0 && f15 > f13) {
                            ((LinearLayout.LayoutParams) aVar3).height = i52;
                            i45 = 0;
                        } else {
                            i45 = i53;
                        }
                        if (f14 == f13) {
                            i46 = this.f2384f;
                        } else {
                            i46 = 0;
                        }
                        i47 = i57;
                        i48 = mode2;
                        i49 = mode;
                        i50 = virtualChildCount;
                        z20 = true;
                        aVar2 = aVar3;
                        measureChildWithMargins(childAt, i10, 0, i11, i46);
                        if (i45 != i53) {
                            ((LinearLayout.LayoutParams) aVar2).height = i45;
                        }
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i65 = this.f2384f;
                        this.f2384f = Math.max(i65, i65 + measuredHeight + ((LinearLayout.LayoutParams) aVar2).topMargin + ((LinearLayout.LayoutParams) aVar2).bottomMargin + 0);
                        if (z25) {
                            i61 = Math.max(measuredHeight, i61);
                        }
                        z21 = z27;
                    }
                    if (i47 >= 0 && i47 == i58 + 1) {
                        this.f2381c = this.f2384f;
                    }
                    if (i58 < i47 && ((LinearLayout.LayoutParams) aVar2).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    i51 = i49;
                    if (i51 != 1073741824 && ((LinearLayout.LayoutParams) aVar2).width == -1) {
                        z22 = z20;
                        z28 = z22;
                    } else {
                        z22 = false;
                    }
                    int i66 = ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                    int measuredWidth = childAt.getMeasuredWidth() + i66;
                    int max3 = Math.max(i63, measuredWidth);
                    combineMeasuredStates = View.combineMeasuredStates(i60, childAt.getMeasuredState());
                    if (z26 && ((LinearLayout.LayoutParams) aVar2).width == -1) {
                        z23 = z20;
                    } else {
                        z23 = false;
                    }
                    if (((LinearLayout.LayoutParams) aVar2).weight > 0.0f) {
                        if (!z22) {
                            i66 = measuredWidth;
                        }
                        i62 = Math.max(i62, i66);
                    } else {
                        int i67 = i62;
                        if (!z22) {
                            i66 = measuredWidth;
                        }
                        i59 = Math.max(i59, i66);
                        i62 = i67;
                    }
                    i58 += 0;
                    i63 = max3;
                    z27 = z21;
                    z26 = z23;
                    i58++;
                    mode = i51;
                    i57 = i47;
                    i60 = combineMeasuredStates;
                    z24 = z20;
                    mode2 = i48;
                    virtualChildCount = i50;
                    i56 = 0;
                    i52 = -2;
                    i53 = Integer.MIN_VALUE;
                    i54 = 8;
                    i55 = 1073741824;
                    f13 = 0.0f;
                }
                i47 = i57;
                i48 = mode2;
                i51 = mode;
                i50 = virtualChildCount;
                combineMeasuredStates = i60;
                z20 = true;
                i58++;
                mode = i51;
                i57 = i47;
                i60 = combineMeasuredStates;
                z24 = z20;
                mode2 = i48;
                virtualChildCount = i50;
                i56 = 0;
                i52 = -2;
                i53 = Integer.MIN_VALUE;
                i54 = 8;
                i55 = 1073741824;
                f13 = 0.0f;
            }
            int i68 = mode2;
            int i69 = mode;
            int i70 = virtualChildCount;
            boolean z29 = z24;
            int i71 = i59;
            int i72 = i60;
            int i73 = i61;
            int i74 = i62;
            int i75 = i63;
            if (this.f2384f > 0 && i(i70)) {
                this.f2384f += this.u;
            }
            int i76 = i68;
            if (z25 && (i76 == Integer.MIN_VALUE || i76 == 0)) {
                int i77 = 0;
                this.f2384f = 0;
                int i78 = 0;
                while (i78 < i70) {
                    View childAt2 = getChildAt(i78);
                    if (childAt2 == null) {
                        this.f2384f += i77;
                    } else if (childAt2.getVisibility() == 8) {
                        i78 += 0;
                    } else {
                        a aVar4 = (a) childAt2.getLayoutParams();
                        int i79 = this.f2384f;
                        this.f2384f = Math.max(i79, i79 + i73 + ((LinearLayout.LayoutParams) aVar4).topMargin + ((LinearLayout.LayoutParams) aVar4).bottomMargin + 0);
                    }
                    i78++;
                    i77 = 0;
                }
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop() + this.f2384f;
            this.f2384f = paddingBottom;
            int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i11, 0);
            int i80 = (16777215 & resolveSizeAndState) - this.f2384f;
            if (!z27 && (i80 == 0 || f14 <= 0.0f)) {
                i71 = Math.max(i71, i74);
                if (z25 && i76 != 1073741824) {
                    for (int i81 = 0; i81 < i70; i81++) {
                        View childAt3 = getChildAt(i81);
                        if (childAt3 != null && childAt3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) childAt3.getLayoutParams())).weight > 0.0f) {
                            childAt3.measure(View.MeasureSpec.makeMeasureSpec(childAt3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i73, 1073741824));
                        }
                    }
                }
            } else {
                float f16 = this.f2385i;
                if (f16 > 0.0f) {
                    f14 = f16;
                }
                this.f2384f = 0;
                int i82 = 0;
                while (i82 < i70) {
                    View childAt4 = getChildAt(i82);
                    if (childAt4.getVisibility() == 8) {
                        i41 = i76;
                    } else {
                        a aVar5 = (a) childAt4.getLayoutParams();
                        float f17 = ((LinearLayout.LayoutParams) aVar5).weight;
                        if (f17 > 0.0f) {
                            int i83 = (int) ((i80 * f17) / f14);
                            f14 -= f17;
                            int i84 = i80 - i83;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + ((LinearLayout.LayoutParams) aVar5).leftMargin + ((LinearLayout.LayoutParams) aVar5).rightMargin, ((LinearLayout.LayoutParams) aVar5).width);
                            if (((LinearLayout.LayoutParams) aVar5).height == 0) {
                                i44 = 1073741824;
                                if (i76 == 1073741824) {
                                    if (i83 <= 0) {
                                        i83 = 0;
                                    }
                                    childAt4.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i83, 1073741824));
                                    i72 = View.combineMeasuredStates(i72, childAt4.getMeasuredState() & (-256));
                                    i80 = i84;
                                }
                            } else {
                                i44 = 1073741824;
                            }
                            int measuredHeight2 = childAt4.getMeasuredHeight() + i83;
                            if (measuredHeight2 < 0) {
                                measuredHeight2 = 0;
                            }
                            childAt4.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight2, i44));
                            i72 = View.combineMeasuredStates(i72, childAt4.getMeasuredState() & (-256));
                            i80 = i84;
                        }
                        int i85 = ((LinearLayout.LayoutParams) aVar5).leftMargin + ((LinearLayout.LayoutParams) aVar5).rightMargin;
                        int measuredWidth2 = childAt4.getMeasuredWidth() + i85;
                        int max4 = Math.max(i75, measuredWidth2);
                        i41 = i76;
                        if (i69 != 1073741824) {
                            i42 = max4;
                            i43 = -1;
                            if (((LinearLayout.LayoutParams) aVar5).width == -1) {
                                z18 = z29;
                                if (!z18) {
                                    i85 = measuredWidth2;
                                }
                                int max5 = Math.max(i71, i85);
                                if (!z26 && ((LinearLayout.LayoutParams) aVar5).width == i43) {
                                    z19 = z29;
                                } else {
                                    z19 = false;
                                }
                                int i86 = this.f2384f;
                                this.f2384f = Math.max(i86, childAt4.getMeasuredHeight() + i86 + ((LinearLayout.LayoutParams) aVar5).topMargin + ((LinearLayout.LayoutParams) aVar5).bottomMargin + 0);
                                z26 = z19;
                                i75 = i42;
                                i71 = max5;
                            }
                        } else {
                            i42 = max4;
                            i43 = -1;
                        }
                        z18 = false;
                        if (!z18) {
                        }
                        int max52 = Math.max(i71, i85);
                        if (!z26) {
                        }
                        z19 = false;
                        int i862 = this.f2384f;
                        this.f2384f = Math.max(i862, childAt4.getMeasuredHeight() + i862 + ((LinearLayout.LayoutParams) aVar5).topMargin + ((LinearLayout.LayoutParams) aVar5).bottomMargin + 0);
                        z26 = z19;
                        i75 = i42;
                        i71 = max52;
                    }
                    i82++;
                    i76 = i41;
                }
                this.f2384f = getPaddingBottom() + getPaddingTop() + this.f2384f;
            }
            int i87 = i75;
            if (z26 || i69 == 1073741824) {
                i71 = i87;
            }
            setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + i71, getSuggestedMinimumWidth()), i10, i72), resolveSizeAndState);
            if (z28) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
                for (int i88 = 0; i88 < i70; i88++) {
                    View childAt5 = getChildAt(i88);
                    if (childAt5.getVisibility() != 8) {
                        a aVar6 = (a) childAt5.getLayoutParams();
                        if (((LinearLayout.LayoutParams) aVar6).width == -1) {
                            int i89 = ((LinearLayout.LayoutParams) aVar6).height;
                            ((LinearLayout.LayoutParams) aVar6).height = childAt5.getMeasuredHeight();
                            measureChildWithMargins(childAt5, makeMeasureSpec, 0, i11, 0);
                            ((LinearLayout.LayoutParams) aVar6).height = i89;
                        }
                    }
                }
                return;
            }
            return;
        }
        this.f2384f = 0;
        int virtualChildCount2 = getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i10);
        int mode4 = View.MeasureSpec.getMode(i11);
        if (this.f2387q == null || this.f2388r == null) {
            this.f2387q = new int[4];
            this.f2388r = new int[4];
        }
        int[] iArr = this.f2387q;
        int[] iArr2 = this.f2388r;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z30 = this.f2379a;
        boolean z31 = this.f2386p;
        if (mode3 == 1073741824) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z32 = true;
        int i90 = 0;
        float f18 = 0.0f;
        int i91 = 0;
        int i92 = 0;
        int i93 = 0;
        int i94 = 0;
        boolean z33 = false;
        boolean z34 = false;
        int i95 = 0;
        while (i92 < virtualChildCount2) {
            View childAt6 = getChildAt(i92);
            if (childAt6 == null) {
                this.f2384f += 0;
                i28 = i90;
                i29 = i91;
            } else {
                i28 = i90;
                i29 = i91;
                if (childAt6.getVisibility() == 8) {
                    i92 += 0;
                } else {
                    if (i(i92)) {
                        this.f2384f += this.f2390t;
                    }
                    a aVar7 = (a) childAt6.getLayoutParams();
                    float f19 = ((LinearLayout.LayoutParams) aVar7).weight;
                    float f20 = f18 + f19;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) aVar7).width == 0 && f19 > 0.0f) {
                        if (z10) {
                            i40 = i92;
                            this.f2384f = ((LinearLayout.LayoutParams) aVar7).leftMargin + ((LinearLayout.LayoutParams) aVar7).rightMargin + this.f2384f;
                        } else {
                            i40 = i92;
                            int i96 = this.f2384f;
                            this.f2384f = Math.max(i96, ((LinearLayout.LayoutParams) aVar7).leftMargin + i96 + ((LinearLayout.LayoutParams) aVar7).rightMargin);
                        }
                        if (z30) {
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt6.measure(makeMeasureSpec2, makeMeasureSpec2);
                            aVar = aVar7;
                            i32 = i28;
                            i33 = i29;
                            i35 = i40;
                            z13 = z31;
                            z14 = z30;
                        } else {
                            aVar = aVar7;
                            i32 = i28;
                            i33 = i29;
                            i35 = i40;
                            i36 = 1073741824;
                            z13 = z31;
                            z14 = z30;
                            z15 = true;
                            if (mode4 == i36 && ((LinearLayout.LayoutParams) aVar).height == -1) {
                                z16 = true;
                                z34 = true;
                            } else {
                                z16 = false;
                            }
                            i37 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                            int measuredHeight3 = childAt6.getMeasuredHeight() + i37;
                            int combineMeasuredStates2 = View.combineMeasuredStates(i94, childAt6.getMeasuredState());
                            if (!z14 && (baseline2 = childAt6.getBaseline()) != -1) {
                                int i97 = ((LinearLayout.LayoutParams) aVar).gravity;
                                if (i97 < 0) {
                                    i97 = this.f2383e;
                                }
                                int i98 = (((i97 & 112) >> 4) & (-2)) >> 1;
                                i38 = i37;
                                iArr[i98] = Math.max(iArr[i98], baseline2);
                                iArr2[i98] = Math.max(iArr2[i98], measuredHeight3 - baseline2);
                            } else {
                                i38 = i37;
                            }
                            int max6 = Math.max(i95, measuredHeight3);
                            if (!z32 && ((LinearLayout.LayoutParams) aVar).height == -1) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            if (((LinearLayout.LayoutParams) aVar).weight <= 0.0f) {
                                if (z16) {
                                    measuredHeight3 = i38;
                                }
                                i39 = Math.max(i33, measuredHeight3);
                                max2 = i32;
                            } else {
                                i39 = i33;
                                if (z16) {
                                    measuredHeight3 = i38;
                                }
                                max2 = Math.max(i32, measuredHeight3);
                            }
                            i95 = max6;
                            i90 = max2;
                            i94 = combineMeasuredStates2;
                            z33 = z15;
                            i92 = i35 + 0;
                            z32 = z17;
                            i91 = i39;
                            f18 = f20;
                            i92++;
                            z31 = z13;
                            z30 = z14;
                        }
                    } else {
                        int i99 = i92;
                        if (((LinearLayout.LayoutParams) aVar7).width == 0) {
                            f12 = 0.0f;
                            if (f19 > 0.0f) {
                                ((LinearLayout.LayoutParams) aVar7).width = -2;
                                i30 = 0;
                                if (f20 != f12) {
                                    i31 = this.f2384f;
                                } else {
                                    i31 = 0;
                                }
                                i32 = i28;
                                i33 = i29;
                                i34 = i30;
                                i35 = i99;
                                z13 = z31;
                                z14 = z30;
                                measureChildWithMargins(childAt6, i10, i31, i11, 0);
                                if (i34 == Integer.MIN_VALUE) {
                                    aVar = aVar7;
                                    ((LinearLayout.LayoutParams) aVar).width = i34;
                                } else {
                                    aVar = aVar7;
                                }
                                int measuredWidth3 = childAt6.getMeasuredWidth();
                                if (!z10) {
                                    this.f2384f = ((LinearLayout.LayoutParams) aVar).leftMargin + measuredWidth3 + ((LinearLayout.LayoutParams) aVar).rightMargin + 0 + this.f2384f;
                                } else {
                                    int i100 = this.f2384f;
                                    this.f2384f = Math.max(i100, i100 + measuredWidth3 + ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin + 0);
                                }
                                if (z13) {
                                    i93 = Math.max(measuredWidth3, i93);
                                }
                            }
                        } else {
                            f12 = 0.0f;
                        }
                        i30 = Integer.MIN_VALUE;
                        if (f20 != f12) {
                        }
                        i32 = i28;
                        i33 = i29;
                        i34 = i30;
                        i35 = i99;
                        z13 = z31;
                        z14 = z30;
                        measureChildWithMargins(childAt6, i10, i31, i11, 0);
                        if (i34 == Integer.MIN_VALUE) {
                        }
                        int measuredWidth32 = childAt6.getMeasuredWidth();
                        if (!z10) {
                        }
                        if (z13) {
                        }
                    }
                    z15 = z33;
                    i36 = 1073741824;
                    if (mode4 == i36) {
                    }
                    z16 = false;
                    i37 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                    int measuredHeight32 = childAt6.getMeasuredHeight() + i37;
                    int combineMeasuredStates22 = View.combineMeasuredStates(i94, childAt6.getMeasuredState());
                    if (!z14) {
                    }
                    i38 = i37;
                    int max62 = Math.max(i95, measuredHeight32);
                    if (!z32) {
                    }
                    z17 = false;
                    if (((LinearLayout.LayoutParams) aVar).weight <= 0.0f) {
                    }
                    i95 = max62;
                    i90 = max2;
                    i94 = combineMeasuredStates22;
                    z33 = z15;
                    i92 = i35 + 0;
                    z32 = z17;
                    i91 = i39;
                    f18 = f20;
                    i92++;
                    z31 = z13;
                    z30 = z14;
                }
            }
            z14 = z30;
            i90 = i28;
            i91 = i29;
            z13 = z31;
            i92++;
            z31 = z13;
            z30 = z14;
        }
        boolean z35 = z31;
        boolean z36 = z30;
        int i101 = i90;
        int i102 = i95;
        if (this.f2384f > 0 && i(virtualChildCount2)) {
            this.f2384f += this.f2390t;
        }
        int i103 = iArr[1];
        int i104 = i94;
        if (i103 == -1 && iArr[0] == -1 && iArr[2] == -1) {
            c10 = 3;
            if (iArr[3] == -1) {
                max = i102;
                i12 = mode4;
                if (z35 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
                    int i105 = 0;
                    this.f2384f = 0;
                    i27 = 0;
                    while (i27 < virtualChildCount2) {
                        View childAt7 = getChildAt(i27);
                        if (childAt7 == null) {
                            this.f2384f += i105;
                        } else if (childAt7.getVisibility() == 8) {
                            i27 += 0;
                        } else {
                            a aVar8 = (a) childAt7.getLayoutParams();
                            if (z10) {
                                this.f2384f = ((LinearLayout.LayoutParams) aVar8).leftMargin + i93 + ((LinearLayout.LayoutParams) aVar8).rightMargin + 0 + this.f2384f;
                            } else {
                                int i106 = this.f2384f;
                                this.f2384f = Math.max(i106, i106 + i93 + ((LinearLayout.LayoutParams) aVar8).leftMargin + ((LinearLayout.LayoutParams) aVar8).rightMargin + 0);
                            }
                        }
                        i27++;
                        i105 = 0;
                    }
                }
                int paddingRight = getPaddingRight() + getPaddingLeft() + this.f2384f;
                this.f2384f = paddingRight;
                int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i10, 0);
                int i107 = (16777215 & resolveSizeAndState2) - this.f2384f;
                if (z33 && (i107 == 0 || f18 <= 0.0f)) {
                    i19 = Math.max(i101, i91);
                    if (z35 && mode3 != 1073741824) {
                        for (int i108 = 0; i108 < virtualChildCount2; i108++) {
                            View childAt8 = getChildAt(i108);
                            if (childAt8 != null && childAt8.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) childAt8.getLayoutParams())).weight > 0.0f) {
                                childAt8.measure(View.MeasureSpec.makeMeasureSpec(i93, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt8.getMeasuredHeight(), 1073741824));
                            }
                        }
                    }
                    i15 = i11;
                    i13 = i104;
                    i16 = i12;
                    i18 = 0;
                } else {
                    f10 = this.f2385i;
                    if (f10 > 0.0f) {
                        f18 = f10;
                    }
                    iArr[3] = -1;
                    iArr[2] = -1;
                    iArr[1] = -1;
                    iArr[0] = -1;
                    iArr2[3] = -1;
                    iArr2[2] = -1;
                    iArr2[1] = -1;
                    iArr2[0] = -1;
                    this.f2384f = 0;
                    i13 = i104;
                    int i109 = -1;
                    i14 = 0;
                    while (i14 < virtualChildCount2) {
                        View childAt9 = getChildAt(i14);
                        if (childAt9 != null && childAt9.getVisibility() != 8) {
                            a aVar9 = (a) childAt9.getLayoutParams();
                            float f21 = ((LinearLayout.LayoutParams) aVar9).weight;
                            if (f21 > 0.0f) {
                                int i110 = (int) ((i107 * f21) / f18);
                                float f22 = f18 - f21;
                                int i111 = i107 - i110;
                                int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop() + ((LinearLayout.LayoutParams) aVar9).topMargin + ((LinearLayout.LayoutParams) aVar9).bottomMargin, ((LinearLayout.LayoutParams) aVar9).height);
                                if (((LinearLayout.LayoutParams) aVar9).width == 0) {
                                    i26 = 1073741824;
                                    if (mode3 == 1073741824) {
                                        if (i110 <= 0) {
                                            i110 = 0;
                                        }
                                        childAt9.measure(View.MeasureSpec.makeMeasureSpec(i110, 1073741824), childMeasureSpec2);
                                        i13 = View.combineMeasuredStates(i13, childAt9.getMeasuredState() & (-16777216));
                                        f18 = f22;
                                        i23 = i111;
                                    }
                                } else {
                                    i26 = 1073741824;
                                }
                                int measuredWidth4 = childAt9.getMeasuredWidth() + i110;
                                if (measuredWidth4 < 0) {
                                    measuredWidth4 = 0;
                                }
                                childAt9.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i26), childMeasureSpec2);
                                i13 = View.combineMeasuredStates(i13, childAt9.getMeasuredState() & (-16777216));
                                f18 = f22;
                                i23 = i111;
                            } else {
                                i23 = i107;
                            }
                            if (z10) {
                                f11 = f18;
                                this.f2384f = childAt9.getMeasuredWidth() + ((LinearLayout.LayoutParams) aVar9).leftMargin + ((LinearLayout.LayoutParams) aVar9).rightMargin + 0 + this.f2384f;
                                i24 = i23;
                            } else {
                                f11 = f18;
                                int i112 = this.f2384f;
                                i24 = i23;
                                this.f2384f = Math.max(i112, childAt9.getMeasuredWidth() + i112 + ((LinearLayout.LayoutParams) aVar9).leftMargin + ((LinearLayout.LayoutParams) aVar9).rightMargin + 0);
                            }
                            i22 = i12;
                            if (i22 != 1073741824 && ((LinearLayout.LayoutParams) aVar9).height == -1) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            i21 = mode3;
                            int i113 = ((LinearLayout.LayoutParams) aVar9).topMargin + ((LinearLayout.LayoutParams) aVar9).bottomMargin;
                            int measuredHeight4 = childAt9.getMeasuredHeight() + i113;
                            i109 = Math.max(i109, measuredHeight4);
                            if (!z11) {
                                i113 = measuredHeight4;
                            }
                            int max7 = Math.max(i101, i113);
                            if (z32) {
                                i25 = -1;
                                if (((LinearLayout.LayoutParams) aVar9).height == -1) {
                                    z12 = true;
                                    if (!z36 && (baseline = childAt9.getBaseline()) != i25) {
                                        int i114 = ((LinearLayout.LayoutParams) aVar9).gravity;
                                        if (i114 < 0) {
                                            i114 = this.f2383e;
                                        }
                                        int i115 = (((i114 & 112) >> 4) & (-2)) >> 1;
                                        iArr[i115] = Math.max(iArr[i115], baseline);
                                        iArr2[i115] = Math.max(iArr2[i115], measuredHeight4 - baseline);
                                    }
                                    z32 = z12;
                                    i20 = i24;
                                    i101 = max7;
                                    f18 = f11;
                                }
                            } else {
                                i25 = -1;
                            }
                            z12 = false;
                            if (!z36) {
                            }
                            z32 = z12;
                            i20 = i24;
                            i101 = max7;
                            f18 = f11;
                        } else {
                            i20 = i107;
                            i21 = mode3;
                            i22 = i12;
                        }
                        i14++;
                        i107 = i20;
                        i12 = i22;
                        mode3 = i21;
                    }
                    i15 = i11;
                    i16 = i12;
                    this.f2384f = getPaddingRight() + getPaddingLeft() + this.f2384f;
                    i17 = iArr[1];
                    if (i17 != -1 && iArr[0] == -1 && iArr[2] == -1) {
                        c11 = 3;
                        if (iArr[3] == -1) {
                            max = i109;
                            i18 = 0;
                            i19 = i101;
                        }
                    } else {
                        c11 = 3;
                    }
                    i18 = 0;
                    max = Math.max(i109, Math.max(iArr2[c11], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c11], Math.max(iArr[0], Math.max(i17, iArr[2]))));
                    i19 = i101;
                }
                if (!z32 || i16 == 1073741824) {
                    i19 = max;
                }
                setMeasuredDimension(resolveSizeAndState2 | ((-16777216) & i13), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + i19, getSuggestedMinimumHeight()), i15, i13 << 16));
                if (!z34) {
                    int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                    while (i18 < virtualChildCount2) {
                        View childAt10 = getChildAt(i18);
                        if (childAt10.getVisibility() != 8) {
                            a aVar10 = (a) childAt10.getLayoutParams();
                            if (((LinearLayout.LayoutParams) aVar10).height == -1) {
                                int i116 = ((LinearLayout.LayoutParams) aVar10).width;
                                ((LinearLayout.LayoutParams) aVar10).width = childAt10.getMeasuredWidth();
                                measureChildWithMargins(childAt10, i10, 0, makeMeasureSpec3, 0);
                                ((LinearLayout.LayoutParams) aVar10).width = i116;
                            }
                        }
                        i18++;
                    }
                    return;
                }
                return;
            }
        } else {
            c10 = 3;
        }
        i12 = mode4;
        max = Math.max(i102, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c10], Math.max(iArr[0], Math.max(i103, iArr[2]))));
        if (z35) {
            int i1052 = 0;
            this.f2384f = 0;
            i27 = 0;
            while (i27 < virtualChildCount2) {
            }
        }
        int paddingRight2 = getPaddingRight() + getPaddingLeft() + this.f2384f;
        this.f2384f = paddingRight2;
        int resolveSizeAndState22 = View.resolveSizeAndState(Math.max(paddingRight2, getSuggestedMinimumWidth()), i10, 0);
        int i1072 = (16777215 & resolveSizeAndState22) - this.f2384f;
        if (z33) {
        }
        f10 = this.f2385i;
        if (f10 > 0.0f) {
        }
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        this.f2384f = 0;
        i13 = i104;
        int i1092 = -1;
        i14 = 0;
        while (i14 < virtualChildCount2) {
        }
        i15 = i11;
        i16 = i12;
        this.f2384f = getPaddingRight() + getPaddingLeft() + this.f2384f;
        i17 = iArr[1];
        if (i17 != -1) {
        }
        c11 = 3;
        i18 = 0;
        max = Math.max(i1092, Math.max(iArr2[c11], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c11], Math.max(iArr[0], Math.max(i17, iArr[2]))));
        i19 = i101;
        if (!z32) {
        }
        i19 = max;
        setMeasuredDimension(resolveSizeAndState22 | ((-16777216) & i13), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + i19, getSuggestedMinimumHeight()), i15, i13 << 16));
        if (!z34) {
        }
    }

    public void setBaselineAligned(boolean z10) {
        this.f2379a = z10;
    }

    public void setBaselineAlignedChildIndex(int i10) {
        if (i10 >= 0 && i10 < getChildCount()) {
            this.f2380b = i10;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f2389s) {
            return;
        }
        this.f2389s = drawable;
        boolean z10 = false;
        if (drawable != null) {
            this.f2390t = drawable.getIntrinsicWidth();
            this.u = drawable.getIntrinsicHeight();
        } else {
            this.f2390t = 0;
            this.u = 0;
        }
        if (drawable == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        requestLayout();
    }

    public void setDividerPadding(int i10) {
        this.f2392w = i10;
    }

    public void setGravity(int i10) {
        if (this.f2383e != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & 112) == 0) {
                i10 |= 48;
            }
            this.f2383e = i10;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i10) {
        int i11 = i10 & 8388615;
        int i12 = this.f2383e;
        if ((8388615 & i12) != i11) {
            this.f2383e = i11 | ((-8388616) & i12);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z10) {
        this.f2386p = z10;
    }

    public void setOrientation(int i10) {
        if (this.f2382d != i10) {
            this.f2382d = i10;
            requestLayout();
        }
    }

    public void setShowDividers(int i10) {
        if (i10 != this.f2391v) {
            requestLayout();
        }
        this.f2391v = i10;
    }

    public void setVerticalGravity(int i10) {
        int i11 = i10 & 112;
        int i12 = this.f2383e;
        if ((i12 & 112) != i11) {
            this.f2383e = i11 | (i12 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f10) {
        this.f2385i = Math.max(0.0f, f10);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public LinearLayoutCompat(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LinearLayoutCompat(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Drawable drawable;
        int resourceId;
        this.f2379a = true;
        this.f2380b = -1;
        this.f2381c = 0;
        this.f2383e = 8388659;
        int[] iArr = mp.t.N;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        v0.e0.l(this, context, iArr, attributeSet, obtainStyledAttributes, i10);
        int i11 = obtainStyledAttributes.getInt(1, -1);
        if (i11 >= 0) {
            setOrientation(i11);
        }
        int i12 = obtainStyledAttributes.getInt(0, -1);
        if (i12 >= 0) {
            setGravity(i12);
        }
        boolean z10 = obtainStyledAttributes.getBoolean(2, true);
        if (!z10) {
            setBaselineAligned(z10);
        }
        this.f2385i = obtainStyledAttributes.getFloat(4, -1.0f);
        this.f2380b = obtainStyledAttributes.getInt(3, -1);
        this.f2386p = obtainStyledAttributes.getBoolean(7, false);
        if (obtainStyledAttributes.hasValue(5) && (resourceId = obtainStyledAttributes.getResourceId(5, 0)) != 0) {
            drawable = j.a.a(context, resourceId);
        } else {
            drawable = obtainStyledAttributes.getDrawable(5);
        }
        setDividerDrawable(drawable);
        this.f2391v = obtainStyledAttributes.getInt(8, 0);
        this.f2392w = obtainStyledAttributes.getDimensionPixelSize(6, 0);
        obtainStyledAttributes.recycle();
    }
}
