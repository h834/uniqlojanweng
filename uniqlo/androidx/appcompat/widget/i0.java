package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import n0.a;

/* compiled from: DropDownListView.java */
/* loaded from: classes.dex */
public class i0 extends ListView {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f2591a;

    /* renamed from: b, reason: collision with root package name */
    public int f2592b;

    /* renamed from: c, reason: collision with root package name */
    public int f2593c;

    /* renamed from: d, reason: collision with root package name */
    public int f2594d;

    /* renamed from: e, reason: collision with root package name */
    public int f2595e;

    /* renamed from: f, reason: collision with root package name */
    public int f2596f;

    /* renamed from: i, reason: collision with root package name */
    public d f2597i;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2598p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f2599q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f2600r;

    /* renamed from: s, reason: collision with root package name */
    public z0.f f2601s;

    /* renamed from: t, reason: collision with root package name */
    public f f2602t;

    /* compiled from: DropDownListView.java */
    /* loaded from: classes.dex */
    public static class a {
        public static void a(View view, float f10, float f11) {
            view.drawableHotspotChanged(f10, f11);
        }
    }

    /* compiled from: DropDownListView.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public static final Method f2603a;

        /* renamed from: b, reason: collision with root package name */
        public static final Method f2604b;

        /* renamed from: c, reason: collision with root package name */
        public static final Method f2605c;

        /* renamed from: d, reason: collision with root package name */
        public static final boolean f2606d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, Boolean.TYPE, cls2, cls2);
                f2603a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f2604b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f2605c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f2606d = true;
            } catch (NoSuchMethodException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* compiled from: DropDownListView.java */
    /* loaded from: classes.dex */
    public static class c {
        public static boolean a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        public static void b(AbsListView absListView, boolean z10) {
            absListView.setSelectedChildViewEnabled(z10);
        }
    }

    /* compiled from: DropDownListView.java */
    /* loaded from: classes.dex */
    public static class d extends k.a {

        /* renamed from: b, reason: collision with root package name */
        public boolean f2607b;

        public d(Drawable drawable) {
            super(drawable);
            this.f2607b = true;
        }

        @Override // k.a, android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            if (this.f2607b) {
                super.draw(canvas);
            }
        }

        @Override // k.a, android.graphics.drawable.Drawable
        public final void setHotspot(float f10, float f11) {
            if (this.f2607b) {
                super.setHotspot(f10, f11);
            }
        }

        @Override // k.a, android.graphics.drawable.Drawable
        public final void setHotspotBounds(int i10, int i11, int i12, int i13) {
            if (this.f2607b) {
                super.setHotspotBounds(i10, i11, i12, i13);
            }
        }

        @Override // k.a, android.graphics.drawable.Drawable
        public final boolean setState(int[] iArr) {
            if (this.f2607b) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // k.a, android.graphics.drawable.Drawable
        public final boolean setVisible(boolean z10, boolean z11) {
            if (this.f2607b) {
                return super.setVisible(z10, z11);
            }
            return false;
        }
    }

    /* compiled from: DropDownListView.java */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public static final Field f2608a;

        static {
            Field field = null;
            try {
                field = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                field.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                e10.printStackTrace();
            }
            f2608a = field;
        }
    }

    /* compiled from: DropDownListView.java */
    /* loaded from: classes.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            i0 i0Var = i0.this;
            i0Var.f2602t = null;
            i0Var.drawableStateChanged();
        }
    }

    public i0(@NonNull Context context, boolean z10) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f2591a = new Rect();
        this.f2592b = 0;
        this.f2593c = 0;
        this.f2594d = 0;
        this.f2595e = 0;
        this.f2599q = z10;
        setCacheColorHint(0);
    }

    private void setSelectorEnabled(boolean z10) {
        d dVar = this.f2597i;
        if (dVar != null) {
            dVar.f2607b = z10;
        }
    }

    public final int a(int i10, int i11) {
        int makeMeasureSpec;
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        int i12 = listPaddingTop + listPaddingBottom;
        if (adapter == null) {
            return i12;
        }
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i13 = 0;
        View view = null;
        for (int i14 = 0; i14 < count; i14++) {
            int itemViewType = adapter.getItemViewType(i14);
            if (itemViewType != i13) {
                view = null;
                i13 = itemViewType;
            }
            view = adapter.getView(i14, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i15 = layoutParams.height;
            if (i15 > 0) {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
            } else {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            }
            view.measure(i10, makeMeasureSpec);
            view.forceLayout();
            if (i14 > 0) {
                i12 += dividerHeight;
            }
            i12 += view.getMeasuredHeight();
            if (i12 >= i11) {
                return i11;
            }
        }
        return i12;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0143 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(MotionEvent motionEvent, int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        View childAt;
        View childAt2;
        int actionMasked = motionEvent.getActionMasked();
        boolean z15 = false;
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z10 = true;
                    if (z10 || z15) {
                        this.f2600r = false;
                        setPressed(false);
                        drawableStateChanged();
                        childAt2 = getChildAt(this.f2596f - getFirstVisiblePosition());
                        if (childAt2 != null) {
                            childAt2.setPressed(false);
                        }
                    }
                    if (!z10) {
                        if (this.f2601s == null) {
                            this.f2601s = new z0.f(this);
                        }
                        z0.f fVar = this.f2601s;
                        boolean z16 = fVar.f37831x;
                        fVar.f37831x = true;
                        fVar.onTouch(this, motionEvent);
                    } else {
                        z0.f fVar2 = this.f2601s;
                        if (fVar2 != null) {
                            if (fVar2.f37831x) {
                                fVar2.d();
                            }
                            fVar2.f37831x = false;
                        }
                    }
                    return z10;
                }
                z10 = false;
                if (z10) {
                }
                this.f2600r = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f2596f - getFirstVisiblePosition());
                if (childAt2 != null) {
                }
                if (!z10) {
                }
                return z10;
            }
            z10 = true;
        } else {
            z10 = false;
        }
        int findPointerIndex = motionEvent.findPointerIndex(i10);
        if (findPointerIndex >= 0) {
            int x10 = (int) motionEvent.getX(findPointerIndex);
            int y10 = (int) motionEvent.getY(findPointerIndex);
            int pointToPosition = pointToPosition(x10, y10);
            if (pointToPosition == -1) {
                z15 = true;
            } else {
                View childAt3 = getChildAt(pointToPosition - getFirstVisiblePosition());
                float f10 = x10;
                float f11 = y10;
                this.f2600r = true;
                a.a(this, f10, f11);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i11 = this.f2596f;
                if (i11 != -1 && (childAt = getChildAt(i11 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f2596f = pointToPosition;
                a.a(childAt3, f10 - childAt3.getLeft(), f11 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                if (selector != null && pointToPosition != -1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f2591a;
                rect.set(left, top, right, bottom);
                rect.left -= this.f2592b;
                rect.top -= this.f2593c;
                rect.right += this.f2594d;
                rect.bottom += this.f2595e;
                if (r0.a.a()) {
                    z12 = c.a(this);
                } else {
                    Field field = e.f2608a;
                    if (field != null) {
                        try {
                            z12 = field.getBoolean(this);
                        } catch (IllegalAccessException e10) {
                            e10.printStackTrace();
                        }
                    }
                    z12 = false;
                }
                if (childAt3.isEnabled() != z12) {
                    boolean z17 = !z12;
                    if (r0.a.a()) {
                        c.b(this, z17);
                    } else {
                        Field field2 = e.f2608a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z17));
                            } catch (IllegalAccessException e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                    if (pointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z11) {
                    float exactCenterX = rect.exactCenterX();
                    float exactCenterY = rect.exactCenterY();
                    if (getVisibility() == 0) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z13 = false;
                    selector.setVisible(z14, false);
                    a.b.e(selector, exactCenterX, exactCenterY);
                } else {
                    z13 = false;
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && pointToPosition != -1) {
                    a.b.e(selector2, f10, f11);
                }
                setSelectorEnabled(z13);
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, pointToPosition, getItemIdAtPosition(pointToPosition));
                }
                z10 = true;
                z15 = false;
            }
            if (z10) {
            }
            this.f2600r = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f2596f - getFirstVisiblePosition());
            if (childAt2 != null) {
            }
            if (!z10) {
            }
            return z10;
        }
        z10 = false;
        if (z10) {
        }
        this.f2600r = false;
        setPressed(false);
        drawableStateChanged();
        childAt2 = getChildAt(this.f2596f - getFirstVisiblePosition());
        if (childAt2 != null) {
        }
        if (!z10) {
        }
        return z10;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f2591a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f2602t != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        Drawable selector = getSelector();
        if (selector != null && this.f2600r && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        if (!this.f2599q && !super.hasFocus()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        if (!this.f2599q && !super.hasWindowFocus()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean isFocused() {
        if (!this.f2599q && !super.isFocused()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        if ((this.f2599q && this.f2598p) || super.isInTouchMode()) {
            return true;
        }
        return false;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f2602t = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(@NonNull MotionEvent motionEvent) {
        int i10 = Build.VERSION.SDK_INT;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f2602t == null) {
            f fVar = new f();
            this.f2602t = fVar;
            post(fVar);
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
        } else {
            int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (pointToPosition != -1 && pointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (i10 >= 30 && b.f2606d) {
                        try {
                            b.f2603a.invoke(this, Integer.valueOf(pointToPosition), childAt, Boolean.FALSE, -1, -1);
                            b.f2604b.invoke(this, Integer.valueOf(pointToPosition));
                            b.f2605c.invoke(this, Integer.valueOf(pointToPosition));
                        } catch (IllegalAccessException e10) {
                            e10.printStackTrace();
                        } catch (InvocationTargetException e11) {
                            e11.printStackTrace();
                        }
                    } else {
                        setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                    }
                }
                Drawable selector = getSelector();
                if (selector != null && this.f2600r && isPressed()) {
                    selector.setState(getDrawableState());
                }
            }
        }
        return onHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f2596f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f2602t;
        if (fVar != null) {
            i0 i0Var = i0.this;
            i0Var.f2602t = null;
            i0Var.removeCallbacks(fVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z10) {
        this.f2598p = z10;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        d dVar;
        if (drawable != null) {
            dVar = new d(drawable);
        } else {
            dVar = null;
        }
        this.f2597i = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f2592b = rect.left;
        this.f2593c = rect.top;
        this.f2594d = rect.right;
        this.f2595e = rect.bottom;
    }
}
