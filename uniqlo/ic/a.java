package ic;

import android.view.View;
import androidx.appcompat.view.menu.f;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: BottomNavigationMenuView.java */
/* loaded from: classes2.dex */
public final class a extends zc.b {
    public boolean B;

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                if (e0.e.d(this) == 1) {
                    int i18 = i14 - i16;
                    childAt.layout(i18 - childAt.getMeasuredWidth(), 0, i18, i15);
                } else {
                    childAt.layout(i16, 0, childAt.getMeasuredWidth() + i16, i15);
                }
                i16 += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        f menu = getMenu();
        View.MeasureSpec.getSize(i10);
        menu.l().size();
        getChildCount();
        throw null;
    }

    public void setItemHorizontalTranslationEnabled(boolean z10) {
        this.B = z10;
    }
}
