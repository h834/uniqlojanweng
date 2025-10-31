package androidx.constraintlayout.widget;

import a0.g;
import a0.l;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;
import mp.t;

/* compiled from: ConstraintHelper.java */
/* loaded from: classes.dex */
public abstract class b extends View {

    /* renamed from: a, reason: collision with root package name */
    public int[] f2863a;

    /* renamed from: b, reason: collision with root package name */
    public int f2864b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f2865c;

    /* renamed from: d, reason: collision with root package name */
    public l f2866d;

    /* renamed from: e, reason: collision with root package name */
    public String f2867e;

    /* renamed from: f, reason: collision with root package name */
    public String f2868f;

    /* renamed from: i, reason: collision with root package name */
    public View[] f2869i;

    /* renamed from: p, reason: collision with root package name */
    public final HashMap<Integer, String> f2870p;

    public b(Context context) {
        super(context);
        this.f2863a = new int[32];
        this.f2869i = null;
        this.f2870p = new HashMap<>();
        this.f2865c = context;
        i(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(String str) {
        Context context;
        ConstraintLayout constraintLayout;
        int i10;
        Integer num;
        HashMap<String, Integer> hashMap;
        if (str == null || str.length() == 0 || (context = this.f2865c) == null) {
            return;
        }
        String trim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        if (getParent() instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) getParent();
        } else {
            constraintLayout = null;
        }
        if (isInEditMode() && constraintLayout != null) {
            if ((trim instanceof String) && (hashMap = constraintLayout.u) != null && hashMap.containsKey(trim)) {
                num = constraintLayout.u.get(trim);
            } else {
                num = null;
            }
            if (num instanceof Integer) {
                i10 = num.intValue();
                if (i10 == 0 && constraintLayout != null) {
                    i10 = h(constraintLayout, trim);
                }
                if (i10 == 0) {
                    try {
                        i10 = d0.c.class.getField(trim).getInt(null);
                    } catch (Exception unused) {
                    }
                }
                if (i10 == 0) {
                    i10 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
                }
                if (i10 == 0) {
                    this.f2870p.put(Integer.valueOf(i10), trim);
                    d(i10);
                    return;
                } else {
                    Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
                    return;
                }
            }
        }
        i10 = 0;
        if (i10 == 0) {
            i10 = h(constraintLayout, trim);
        }
        if (i10 == 0) {
        }
        if (i10 == 0) {
        }
        if (i10 == 0) {
        }
    }

    public final void d(int i10) {
        if (i10 == getId()) {
            return;
        }
        int i11 = this.f2864b + 1;
        int[] iArr = this.f2863a;
        if (i11 > iArr.length) {
            this.f2863a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f2863a;
        int i12 = this.f2864b;
        iArr2[i12] = i10;
        this.f2864b = i12 + 1;
    }

    public final void e(String str) {
        ConstraintLayout constraintLayout;
        if (str == null || str.length() == 0 || this.f2865c == null) {
            return;
        }
        String trim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) getParent();
        } else {
            constraintLayout = null;
        }
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.b) && trim.equals(((ConstraintLayout.b) layoutParams).Y)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    d(childAt.getId());
                }
            }
        }
    }

    public final void f(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i10 = 0; i10 < this.f2864b; i10++) {
            View view = constraintLayout.f2792a.get(this.f2863a[i10]);
            if (view != null) {
                view.setVisibility(visibility);
                if (elevation > 0.0f) {
                    view.setTranslationZ(view.getTranslationZ() + elevation);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f2863a, this.f2864b);
    }

    public final int h(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String str2;
        if (str == null || constraintLayout == null || (resources = this.f2865c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            if (childAt.getId() != -1) {
                try {
                    str2 = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    str2 = null;
                }
                if (str.equals(str2)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    public void i(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, t.f23555c);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == 35) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f2867e = string;
                    setIds(string);
                } else if (index == 36) {
                    String string2 = obtainStyledAttributes.getString(index);
                    this.f2868f = string2;
                    setReferenceTags(string2);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public final void k() {
        if (this.f2866d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ((ConstraintLayout.b) layoutParams).f2837q0 = this.f2866d;
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f2867e;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f2868f;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String str) {
        this.f2867e = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f2864b = 0;
        while (true) {
            int indexOf = str.indexOf(44, i10);
            if (indexOf == -1) {
                c(str.substring(i10));
                return;
            } else {
                c(str.substring(i10, indexOf));
                i10 = indexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f2868f = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f2864b = 0;
        while (true) {
            int indexOf = str.indexOf(44, i10);
            if (indexOf == -1) {
                e(str.substring(i10));
                return;
            } else {
                e(str.substring(i10, indexOf));
                i10 = indexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f2867e = null;
        this.f2864b = 0;
        for (int i10 : iArr) {
            d(i10);
        }
    }

    @Override // android.view.View
    public final void setTag(int i10, Object obj) {
        super.setTag(i10, obj);
        if (obj == null && this.f2867e == null) {
            d(i10);
        }
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2863a = new int[32];
        this.f2869i = null;
        this.f2870p = new HashMap<>();
        this.f2865c = context;
        i(attributeSet);
    }

    public void g(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    public void j(g gVar, boolean z10) {
    }
}
