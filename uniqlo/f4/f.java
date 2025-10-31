package f4;

import android.view.View;
import android.widget.PopupWindow;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements View.OnLayoutChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13506a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13507b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f13506a = i10;
        this.f13507b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = this.f13506a;
        Object obj = this.f13507b;
        switch (i18) {
            case 0:
                androidx.media3.ui.c cVar = (androidx.media3.ui.c) obj;
                cVar.getClass();
                int i19 = i13 - i11;
                int i20 = i17 - i15;
                if (i12 - i10 != i16 - i14 || i19 != i20) {
                    PopupWindow popupWindow = cVar.f5348s;
                    if (popupWindow.isShowing()) {
                        cVar.r();
                        int width = cVar.getWidth() - popupWindow.getWidth();
                        int i21 = cVar.f5350t;
                        popupWindow.update(view, width - i21, (-popupWindow.getHeight()) - i21, -1, -1);
                        return;
                    }
                    return;
                }
                return;
            default:
                dp.b.s0((dp.b) obj);
                return;
        }
    }
}
